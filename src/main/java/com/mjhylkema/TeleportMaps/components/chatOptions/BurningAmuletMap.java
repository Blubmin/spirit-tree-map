package com.mjhylkema.TeleportMaps.components.chatOptions;

import com.mjhylkema.TeleportMaps.TeleportMapsConfig;
import com.mjhylkema.TeleportMaps.TeleportMapsPlugin;
import net.runelite.api.Client;
import net.runelite.client.callback.ClientThread;

import javax.inject.Inject;
import java.awt.Dimension;
import java.awt.Point;
import java.util.Set;

public class BurningAmuletMap extends ChatOptionsOverlay {
  @Inject
  public BurningAmuletMap(TeleportMapsPlugin plugin, TeleportMapsConfig config, Client client, ClientThread clientThread) {
    super(plugin, config, client, clientThread, Parameters.builder()
      .configKey(TeleportMapsConfig.KEY_SHOW_BURNING_AMULET_MAP)
      .enabled(config::showBurningAmuletMap)
      .definitionsResource("/BurningAmuletMap/BurningAmuletDefinitions.json")
      .itemIds(Set.of(21175, 21173, 21171, 21169, 21166))
      .itemOpId(4)
      .mapSprite(new MapSprite(-19600, new Dimension(509, 317)))
      .iconSprites(new IconSprites(-19905, -19906, -19908, new Dimension(21, 33)))
      .closeButtonPosition(new Point(445, 23))
      .lockedMessageFormat("The amulet is unable to take you to %s.")
      .build());
  }
}
