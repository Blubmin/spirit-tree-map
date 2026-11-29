package com.mjhylkema.TeleportMaps.components.chatOptions;

import com.mjhylkema.TeleportMaps.TeleportMapsConfig;
import com.mjhylkema.TeleportMaps.TeleportMapsPlugin;
import net.runelite.api.Client;
import net.runelite.client.callback.ClientThread;

import javax.inject.Inject;
import java.awt.Dimension;
import java.awt.Point;
import java.util.Set;

/**
 * Kharedst's memoirs and the book of the dead share the same teleports across Kourend, so they
 * share one map and differ only in the item and its destination icon.
 */
public class KharedstsMemoirsMap extends ChatOptionsOverlay {
  private static final Variant BOOK_OF_THE_DEAD = new Variant(
    Set.of(25818), 2,
    new IconSprites(-19913, -19914, -19916, new Dimension(29, 29)));

  @Inject
  public KharedstsMemoirsMap(TeleportMapsPlugin plugin, TeleportMapsConfig config, Client client, ClientThread clientThread) {
    super(plugin, config, client, clientThread, Parameters.builder()
      .configKey(TeleportMapsConfig.KEY_SHOW_KHAREDSTS_MEMOIRS_MAP)
      .enabled(config::showKharedstsMemoirsMap)
      .definitionsResource("/KharedstsMemoirsMap/KharedstsMemoirsDefinitions.json")
      .itemIds(Set.of(21760))
      .itemOpId(2)
      .iconSprites(new IconSprites(-19909, -19910, -19912, new Dimension(29, 29)))
      .variant(BOOK_OF_THE_DEAD)
      // Reuses the Xeric's talisman map of Great Kourend
      .mapSprite(new MapSprite(-19400, new Dimension(509, 317)))
      .closeButtonPosition(new Point(445, 23))
      .lockedMessageFormat("You haven't unlocked %s yet.")
      .build());
  }
}
