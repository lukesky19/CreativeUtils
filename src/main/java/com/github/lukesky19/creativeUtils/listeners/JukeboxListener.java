/*
    CreativeUtils disables or prevents certain actions for creative servers.
    Copyright (C) 2026 lukeskywlker19

    This program is free software: you can redistribute it and/or modify
    it under the terms of the GNU Affero General Public License as published
    by the Free Software Foundation, either version 3 of the License, or
    (at your option) any later version.

    This program is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU Affero General Public License for more details.

    You should have received a copy of the GNU Affero General Public License
    along with this program.  If not, see <https://www.gnu.org/licenses/>.
*/
package com.github.lukesky19.creativeUtils.listeners;

import org.bukkit.block.Block;
import org.bukkit.block.BlockState;
import org.bukkit.block.Jukebox;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

/**
 * Listens for when a player interacts with a jukebox and if the jukebox has a disc,
 * cancel the event and put the item in the player's inventory (or delete it if full).
 */
public class JukeboxListener implements Listener {
    /**
     * Constructor
     */
    public JukeboxListener() {}

    /**
     * Listens for when a player interacts with a jukebox and if the jukebox has a disc,
     * cancel the event and put the item in the player's inventory (or delete it if full).
     * @param playerInteractEvent A {@link PlayerInteractEvent}.
     */
    @EventHandler(priority = EventPriority.LOWEST)
    public void onPlayerInteract(PlayerInteractEvent playerInteractEvent) {
        // Get the Player
        Player player = playerInteractEvent.getPlayer();

        // Get clicked block and return if null
        Block block = playerInteractEvent.getClickedBlock();
        if(block == null) return;
        BlockState blockState = block.getState(false);

        // Only consider Jukebox blocks
        if(blockState instanceof Jukebox jukebox) {
            // Ignore if the jukebox lacks a record
            if(!jukebox.hasRecord()) return;

            // Get Record ItemStack
            ItemStack record = jukebox.getRecord();
            // Ignore if empty (AIR)
            if(record.isEmpty()) return;

            // Cancel event
            playerInteractEvent.setCancelled(true);

            // Stop the jukebox playing
            jukebox.stopPlaying();

            // Clear record
            jukebox.setRecord(null);

            // Update the jukebox
            jukebox.update();

            // Return the record to the player
            player.getInventory().addItem(record);
        }
    }
}