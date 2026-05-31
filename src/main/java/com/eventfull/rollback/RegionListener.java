package com.eventfull.rollback;

import org.bukkit.ChatColor;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

import com.eventfull.events.SetupSessionManager;
import com.eventfull.gui.EventSetupGUI;
import com.eventfull.inventory.StickStickManager;
import com.eventfull.rollback.RegionSelection;
import com.eventfull.rollback.RegionManager;

import com.eventfull.rollback.SelectionMode;
import com.eventfull.rollback.SelectionSessionManager;

/*
 * Handles setup stick actions
 */
public class RegionListener implements Listener {

    /*
     * Handle region selection
     */
    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
    	

        /*
         * Item used
         */
        ItemStack item = event.getItem();

        /*
         * Not our stick
         */
        if (!StickStickManager.isStick(item))
            return;

        /*
         * Prevent normal use
         */
        event.setCancelled(true);

        /*
         * Clicked block
         */
        Block block = event.getClickedBlock();

        if (block == null)
            return;

        var player = event.getPlayer();

        /*
         * Player selection
         */
        RegionSelection selection =
                RegionManager.getSelection(
                        player.getUniqueId());

        /*
         * Left click = pos1
         */
        if (event.getAction()
                == Action.LEFT_CLICK_BLOCK) {

            selection.setPos1(
                    block.getLocation());

            event.getPlayer().sendMessage(
                    ChatColor.GREEN +
                    "Position 1 set.");
        }

        /*
         * Right click = pos2
         */
        if (event.getAction()
                == Action.RIGHT_CLICK_BLOCK) {

            selection.setPos2(
                    block.getLocation());

            event.getPlayer().sendMessage(
                    ChatColor.AQUA +
                    "Position 2 set.");
        }
        
        /*
         * Region complete
         */
        if (selection.isComplete()) {

            player.sendMessage(
                    ChatColor.GOLD +
                    "Region selection complete.");

            /*
             * Arena setup mode
             */
            if (SelectionSessionManager.getMode(
                    player.getUniqueId())
                    == SelectionMode.EVENT_ARENA) {

                /*
                 * Get setup session
                 */
                var setup =
                        SetupSessionManager.getSession(
                                player.getUniqueId());

                if (setup != null) {

                    /*
                     * Link region to event
                     */
                    setup.getEvent().setArenaRegion(selection);
                    player.sendMessage(
                            ChatColor.GREEN +
                            "Arena linked to: "
                            + setup.getEvent().getEventName());

                    player.sendMessage(
                            ChatColor.GREEN
                            + "Arena linked to event.");

                    /*
                     * Clear setup mode
                     */
                    SelectionSessionManager.clearMode(
                            player.getUniqueId());

                    /*
                     * Reopen setup GUI
                     */
                    EventSetupGUI.open(
                            player,
                            setup.getEvent());
                }
            }
        }

    }

    /*
     * Prevent dropping stick
     */
    @EventHandler
    public void onDrop(PlayerDropItemEvent event) {

        /*
         * Prevent dropping setup stick
         */
        if (StickStickManager.isStick(
                event.getItemDrop().getItemStack())) {

            event.setCancelled(true);

            event.getPlayer().sendMessage(
                    ChatColor.RED +
                    "You cannot drop this item.");
        }
    }
}