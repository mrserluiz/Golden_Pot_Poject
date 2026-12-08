package br.com.ethercraft.goldenpot.core;
import java.util.*;
public final class CoreSmokeTest {
 static GoldenPotCore.Module module(String id,Set<String> providers,Set<String> deps,List<String> trace,boolean fail){
  return new GoldenPotCore.Module(){
   public String id(){return id;}
   public Set<String> providers(){return providers;}
   public Set<String> dependencies(){return deps;}
   public void start(){trace.add("+"+id);if(fail)throw new IllegalStateException("test");}
   public void stop(){trace.add("-"+id);}
  };
 }
 public static void main(String[] args){
  var trace=new ArrayList<String>();
  var c=new GoldenPotCore("present"::equals,id->!id.equals("disabled"));
  c.register(module("child",Set.of(),Set.of("parent"),trace,false));
  c.register(module("parent",Set.of("present"),Set.of(),trace,false));
  c.register(module("missing",Set.of("absent"),Set.of(),trace,false));
  c.register(module("disabled",Set.of(),Set.of(),trace,false));
  c.register(module("failure",Set.of(),Set.of(),trace,true));
  c.register(module("blocked",Set.of(),Set.of("failure"),trace,false));
  c.start();
  var states=new HashMap<String,GoldenPotCore.State>();
  c.snapshot().forEach(s->states.put(s.id(),s.state()));
  if(!states.equals(Map.of("child",GoldenPotCore.State.ACTIVE,"parent",GoldenPotCore.State.ACTIVE,"missing",GoldenPotCore.State.MISSING,"disabled",GoldenPotCore.State.DISABLED,"failure",GoldenPotCore.State.FAILED,"blocked",GoldenPotCore.State.WAITING)))throw new AssertionError(states);
  c.close();c.close();
  if(!trace.equals(List.of("+parent","+failure","-failure","+child","-child","-parent")))throw new AssertionError(trace);
  System.out.println("Core smoke test passed");
 }
}
