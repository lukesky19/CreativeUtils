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
package com.github.lukesky19.creativeUtils;

import com.github.lukesky19.creativeUtils.listeners.*;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * The entry point to the plugin.
 */
public final class CreativeUtils extends JavaPlugin {
    /**
     * Constructor
     */
    public CreativeUtils() {}

    /**
     * Plugin startup logic.
     */
    @Override
    public void onEnable() {
        PluginManager pluginManager = this.getServer().getPluginManager();
        pluginManager.registerEvents(new CraftItemListener(), this);
        pluginManager.registerEvents(new HopperMoveItemListener(), this);
        pluginManager.registerEvents(new InventoryItemListener(this), this);
        pluginManager.registerEvents(new InventoryOpenListener(), this);
        pluginManager.registerEvents(new JukeboxListener(), this);
        pluginManager.registerEvents(new PlayerInteractListener(this), this);
        pluginManager.registerEvents(new ProjectileListener(), this);
        pluginManager.registerEvents(new SignCommandListener(), this);
    }
}