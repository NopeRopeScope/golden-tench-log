package tench;
import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;
public class Launch {
 public static void main(String[] args) throws Exception {
  ExternalPluginManager.loadBuiltin(TenchPlugin.class);
  RuneLite.main(args);
 }
}
