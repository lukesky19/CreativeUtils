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

import com.destroystokyo.paper.event.player.PlayerLaunchProjectileEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityShootBowEvent;

/**
 * Listens for and cancels any projectiles launched.
 */
public class ProjectileListener implements Listener {
    /**
     * Constructor
     */
    public ProjectileListener() {}

    /**
     * Listens for when a player shoots a projectile and cancels it.
     * @param playerLaunchProjectileEvent A {@link PlayerLaunchProjectileEvent}.
     */
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onPlayerProjectileLaunch(PlayerLaunchProjectileEvent playerLaunchProjectileEvent) {
        playerLaunchProjectileEvent.setCancelled(true);
    }

    /**
     * Listens for when an entity shoots a projectile from a bow and cancels it.
     * @param entityShootBowEvent An {@link EntityShootBowEvent}.
     */
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onBowProjectileLaunch(EntityShootBowEvent entityShootBowEvent) {
        entityShootBowEvent.setCancelled(true);
    }
}