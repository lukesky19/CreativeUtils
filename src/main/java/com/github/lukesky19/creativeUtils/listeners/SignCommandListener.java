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

import io.papermc.paper.event.player.PlayerSignCommandPreprocessEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

/**
 * Listens for when a player clicks a sign that would execute a command, and cancels it.
 */
public class SignCommandListener implements Listener {
    /**
     * Constructor
     */
    public SignCommandListener() {}

    /**
     * Listens for when a player clicks a sign that would execute a command, and cancels it.
     * @param playerSignCommandPreprocessEvent A {@link PlayerSignCommandPreprocessEvent}.
     */
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onSignCommandExecution(PlayerSignCommandPreprocessEvent playerSignCommandPreprocessEvent) {
        playerSignCommandPreprocessEvent.setCancelled(true);
    }
}
