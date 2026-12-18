# Golden Tench Log

A RuneLite overlay for aerial fishing at Lake Molch. See estimated catches, pearls earned, active time and hourly rates. A notification can alert you when a golden tench enters your inventory. The optional sanity meter is just for fun.

## Start tracking

Enable Golden Tench Log and go to the island. Wait one game tick before fishing. If you already started the hunt, enter your previous catches and pearls in settings. These offsets start at zero and are added to recorded totals. Recorded totals are saved per account within your RuneLite profile. Offsets are shared within the profile.

## What the numbers mean

- Tracked rolls count ticks with increased Fishing XP near the island. Other XP rewards can inflate this estimate. Grouped XP and capped XP can lead to missed catches.
- Pearls and tench are counted from inventory increases on the catch tick or the following tick. Items dropped on the ground may be missed. Moving items during catches can affect counts.
- Active time excludes gaps over 60 seconds between catches. Hourly rates use tracked activity and appear after one active minute.
- Chance by now estimates the probability of at least one golden tench over all estimated rolls using 1 - (19999/20000)^rolls. Each new roll still has a 1 in 20,000 chance.

## Development

Use JDK 17 and Gradle 9.9.4. Run gradle test for the calculation and save/restore tests. Run gradle run to start RuneLite in developer mode. Dependencies come from RuneLite and Maven Central.

The overlay has been rendered with simulated data. Live catch detection and notifications still need in-game verification. This project has not been reviewed by the Plugin Hub.
