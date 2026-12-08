package br.com.ethercraft.goldenpot;

import br.com.ethercraft.goldenpot.core.GoldenPotCore;
import org.bukkit.command.*;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.*;

public final class RebirthPlugin extends JavaPlugin {
 private GoldenPotCore core;
 private static final List<String> PROVIDERS=List.of("CraftEngine","BetterModel","Geyser-Spigot","floodgate","SkinsRestorer","Skript","Multiverse-Inventories","Accessory","Vault");
 @Override public void onEnable(){
  core=new GoldenPotCore(name->getServer().getPluginManager().isPluginEnabled(name),id->getConfig().getBoolean("modules."+id+".enabled",true));
  // Register real adapters only when their contracts are implemented and validated.
  core.start();
  getLogger().info("GoldenPot Rebirth core enabled; provider detection only. No visual or inventory changes.");
 }
 @Override public void onDisable(){if(core!=null)core.close();}
 @Override public boolean onCommand(CommandSender sender,Command command,String label,String[] args){
  if(!sender.hasPermission("goldenpot.admin")){sender.sendMessage("Sem permissão.");return true;}
  String sub=args.length==0?"status":args[0].toLowerCase(Locale.ROOT);
  switch(sub){
   case "status" -> {sender.sendMessage("GoldenPot Rebirth — Core");sender.sendMessage("Modo diagnóstico; nenhum adaptador visual implementado.");for(var s:core.snapshot())sender.sendMessage(s.id()+": "+s.state()+" — "+s.detail());}
   case "adapters" -> {for(String name:PROVIDERS){var p=getServer().getPluginManager().getPlugin(name);sender.sendMessage(name+": "+(p==null?"ausente":(p.isEnabled()?"detectado/ativo":"desativado")+" ("+p.getDescription().getVersion()+")")+" — integração não validada");}}
   default -> sender.sendMessage("/gp status | /gp adapters");
  }
  return true;
 }
}
