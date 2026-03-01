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

import com.github.lukesky19.creativeUtils.CreativeUtils;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ItemType;
import org.bukkit.inventory.PlayerInventory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashSet;
import java.util.Set;

/**
 * Listens for when a player clicks any item in a non-GUI inventory and deletes restricted items.
 */
public class InventoryItemListener implements Listener {
    private final @NotNull CreativeUtils plugin;
    private final @NotNull Set<ItemType> restrictedItems = new HashSet<>();

    /**
     * Constructor
     * @param plugin A {@link CreativeUtils} instance.
     */
    public InventoryItemListener(@NotNull CreativeUtils plugin) {
        this.plugin = plugin;
        restrictedItems.add(ItemType.COMMAND_BLOCK);
        restrictedItems.add(ItemType.CHAIN_COMMAND_BLOCK);
        restrictedItems.add(ItemType.REPEATING_COMMAND_BLOCK);
        restrictedItems.add(ItemType.WRITABLE_BOOK);
        restrictedItems.add(ItemType.WRITTEN_BOOK);
    }

    /**
     * Listens for when a player clicks an item in an inventory and deletes any restricted items.
     * @param inventoryClickEvent An {@link InventoryClickEvent}.
     */
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onInventoryClick(InventoryClickEvent inventoryClickEvent) {
        if(!(inventoryClickEvent.getWhoClicked() instanceof Player player)) return;
        @Nullable Inventory inventory = inventoryClickEvent.getClickedInventory();
        if(inventory == null) return;
        @Nullable Location location = inventory.getLocation();
        if(location == null || !(inventory instanceof PlayerInventory)) return;

        @Nullable ItemStack currentItem = inventoryClickEvent.getCurrentItem();
        @NotNull ItemStack cursorItem = inventoryClickEvent.getCursor();

        if(isRestricted(currentItem) || isRestricted(cursorItem)) {
            inventoryClickEvent.setCancelled(true);

            plugin.getServer().getScheduler().runTask(plugin, () -> {
                player.setItemOnCursor(ItemType.AIR.createItemStack());

                inventory.setItem(inventoryClickEvent.getSlot(), ItemType.AIR.createItemStack());
            });
        }
    }

    /**
     * Is the {@link ItemStack}'s {@link ItemType} restricted?
     * @param itemStack The {@link ItemStack}.
     * @return true if restricted, false if not.
     */
    private boolean isRestricted(@Nullable ItemStack itemStack) {
        if(itemStack == null || itemStack.isEmpty()) return false;
        @Nullable ItemType itemType = itemStack.getType().asItemType();
        if(itemType == null) return false;

        return restrictedItems.contains(itemType);
    }
}