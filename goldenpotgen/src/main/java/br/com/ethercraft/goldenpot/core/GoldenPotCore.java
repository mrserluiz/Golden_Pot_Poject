package br.com.ethercraft.goldenpot.core;

import java.util.*;
import java.util.function.Predicate;

/** Main-thread lifecycle registry. No provider API or rendering dependencies. */
public final class GoldenPotCore implements AutoCloseable {
 public enum State { DISABLED, MISSING, WAITING, ACTIVE, FAILED, STOPPED }
 public interface Module {
  String id();
  default Set<String> providers(){return Set.of();}
  default Set<String> dependencies(){return Set.of();}
  void start() throws Exception;
  void stop() throws Exception;
 }
 public record Status(String id, State state, String detail) {}
 private final Map<String,Module> modules=new LinkedHashMap<>();
 private final Map<String,Status> statuses=new LinkedHashMap<>();
 private final List<Module> active=new ArrayList<>();
 private final Predicate<String> available;
 private final Predicate<String> enabled;
 private boolean started, closed;
 public GoldenPotCore(Predicate<String> available, Predicate<String> enabled){
  this.available=Objects.requireNonNull(available);this.enabled=Objects.requireNonNull(enabled);
 }
 public void register(Module module){
  Objects.requireNonNull(module);
  if(started||closed)throw new IllegalStateException("Registry sealed");
  String id=Objects.requireNonNull(module.id());
  if(!id.matches("[a-z][a-z0-9-]*")||modules.putIfAbsent(id,module)!=null)throw new IllegalArgumentException("Invalid or duplicate module: "+id);
  set(id,State.WAITING,"Not started");
 }
 private void set(String id,State state,String detail){statuses.put(id,new Status(id,state,detail));}
 public void start(){
  if(started||closed)throw new IllegalStateException("Core already started or closed");
  started=true;
  for(var m:modules.values()){
   if(!enabled.test(m.id()))set(m.id(),State.DISABLED,"Disabled by configuration");
   else if(!m.providers().stream().allMatch(available))set(m.id(),State.MISSING,"Required provider unavailable: "+m.providers());
  }
  boolean progress;
  do{
   progress=false;
   for(var m:modules.values()){
    if(statuses.get(m.id()).state()!=State.WAITING)continue;
    if(!m.dependencies().stream().allMatch(d->statuses.containsKey(d)&&statuses.get(d).state()==State.ACTIVE))continue;
    try{m.start();active.add(m);set(m.id(),State.ACTIVE,"Started");}
    catch(Exception|LinkageError e){
     try{m.stop();}catch(Exception|LinkageError cleanup){e.addSuppressed(cleanup);}
     set(m.id(),State.FAILED,e.toString());
    }
    progress=true;
   }
  }while(progress);
  for(var m:modules.values())if(statuses.get(m.id()).state()==State.WAITING)set(m.id(),State.WAITING,"Unresolved dependency: "+m.dependencies());
 }
 public List<Status> snapshot(){return List.copyOf(statuses.values());}
 @Override public void close(){
  if(closed)return;closed=true;
  for(int i=active.size()-1;i>=0;i--){
   var m=active.get(i);
   try{m.stop();set(m.id(),State.STOPPED,"Stopped");}
   catch(Exception|LinkageError e){set(m.id(),State.FAILED,"Stop failed: "+e);}
  }
  active.clear();
 }
}
