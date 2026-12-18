package tench;
import net.runelite.client.config.*;
@ConfigGroup("goldenTenchLog")
public interface TenchConfig extends Config {
 @ConfigItem(keyName="start", name="Prior catches", description="Estimated rolls before tracking began", position=0)
 default int start(){return 0;}
 @ConfigItem(keyName="pearls", name="Prior pearls", description="Pearls earned before tracking began", position=1)
 default int pearls(){return 0;}
 @ConfigItem(keyName="alert", name="Tench notification", description="Use RuneLite notifications on a catch", position=2)
 default boolean alert(){return true;}
 @ConfigItem(keyName="sanity", name="Sanity meter", description="Just for fun", position=3)
 default boolean sanity(){return true;}
}
