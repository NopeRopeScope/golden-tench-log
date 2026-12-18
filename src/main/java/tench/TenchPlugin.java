package tench;
import com.google.inject.Provides;
import javax.inject.Inject;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.util.Locale;
import net.runelite.api.*;
import net.runelite.api.coords.WorldPoint;
import net.runelite.api.events.GameTick;
import net.runelite.api.events.GameStateChanged;
import net.runelite.client.Notifier;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.*;
import net.runelite.client.ui.overlay.components.*;

@PluginDescriptor(name="Golden Tench Log", description="Track aerial fishing at Lake Molch", tags={"fishing","hunter","molch"})
public class TenchPlugin extends Plugin {
 @Inject private Client client;
 @Inject private ConfigManager manager;
 @Inject private TenchConfig config;
 @Inject private OverlayManager overlays;
 @Inject private Notifier notifier;
 @Provides TenchConfig provideConfig(ConfigManager m){return m.getConfig(TenchConfig.class);}
 private final Board board=new Board();
 private String key;
 private Hunt hunt;
 private int xp=-1, pearls, gold;
 private long recent=-100;
 private long tick;
 private boolean visible;
 @Override protected void startUp(){overlays.add(board);}
 @Override protected void shutDown(){overlays.remove(board); leave();}
 private void leave(){
  visible=false;
  xp=-1;
  recent=-100;
  if(hunt!=null) hunt.last=-1;
 }
 @Subscribe public void onGameStateChanged(GameStateChanged e){
  if(e.getGameState()!=GameState.LOGGED_IN) leave();
 }
 @Subscribe public void onGameTick(GameTick event){
  tick++;
  Player player=client.getLocalPlayer();
  if(player==null || client.getGameState()!=GameState.LOGGED_IN){leave();return;}
  WorldPoint pos=player.getWorldLocation();
  if(pos.getPlane()!=0 || Math.abs(pos.getX()-1375)>24 || Math.abs(pos.getY()-3635)>24){leave();return;}
  ItemContainer bag=client.getItemContainer(InventoryID.INVENTORY);
  long account=client.getAccountHash();
  if(bag==null || account==-1){leave();return;}
  String id="hunt"+Long.toUnsignedString(account);
  if(!id.equals(key)){
   leave();
   key=id;
   hunt=Hunt.load(manager.getConfiguration("goldenTenchLog",key));
  }
  int p=0,g=0;
  for(Item item:bag.getItems()){
   if(item.getId()<0) continue;
   String name=client.getItemDefinition(item.getId()).getName();
   if("Molch pearl".equalsIgnoreCase(name)) p+=item.getQuantity();
   if("Golden tench".equalsIgnoreCase(name)) g+=item.getQuantity();
  }
  int current=client.getSkillExperience(Skill.FISHING);
  if(current<=0){leave();return;}
  boolean caught=xp>0 && current>xp;
  if(caught){
   hunt.catchFish(System.currentTimeMillis()/1000);
   recent=tick;
  }
  boolean dirty=caught;
  if(tick-recent<=1){
   if(p>pearls){hunt.pearls+=p-pearls;dirty=true;}
   if(g>gold){
    hunt.gold+=g-gold;
    dirty=true;
    if(config.alert()) notifier.notify("Golden tench caught at Lake Molch!");
   }
  }
  xp=current; pearls=p; gold=g;
  if(dirty) manager.setConfiguration("goldenTenchLog",key,hunt.save());
  visible=true;
 }
 private class Board extends OverlayPanel {
  Board(){setPosition(OverlayPosition.TOP_LEFT);}
  private void line(String label,String value){
   panelComponent.getChildren().add(LineComponent.builder().left(label).right(value).build());
  }
  @Override public Dimension render(Graphics2D graphics){
   if(!visible || hunt==null) return null;
   panelComponent.setPreferredSize(new Dimension(220,0));
   panelComponent.getChildren().add(TitleComponent.builder().text("GOLDEN TENCH").color(Color.ORANGE).build());
   long n=hunt.rolls+config.start(), s=hunt.seconds;
   line("Est. rolls",String.format(Locale.US,"%,d",n));
   line("Tracked rolls","+"+hunt.rolls);
   line("Pearls earned",""+(config.pearls()+hunt.pearls));
   line("Tench tracked",""+hunt.gold);
   line("Chance by now",String.format(Locale.US,"%.2f%%",Hunt.odds(n)));
   line("Active time",String.format(Locale.US,"%d:%02d:%02d",s/3600,s/60%60,s%60));
   line("Rolls / hour",s<60?"Warming up":""+Math.round(3600.0*hunt.rolls/s));
   line("Pearls / hour",s<60?"Warming up":String.format(Locale.US,"%.1f",3600.0*hunt.pearls/s));
   if(config.sanity()) line("Sanity",hunt.gold>0?"Restored":Math.max(0,100-n/400)+"%");
   return super.render(graphics);
  }
 }
}
