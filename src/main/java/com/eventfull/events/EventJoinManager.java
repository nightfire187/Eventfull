package com.eventfull.events;

import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public class EventJoinManager {

    /*
     * Join event
     */
    public static void joinEvent(
            Player player,
            BaseEvent event) {

        /*
         * Already joined
         */
        if (event.isParticipant(
                player.getUniqueId())) {

            player.sendMessage(
                    ChatColor.RED
                    + "You are already in this event.");

            return;
        }

        /*
         * Event must be running
         */
        if (event.getState()
                != EventState.RUNNING) {

            player.sendMessage(
                    ChatColor.RED
                    + "This event is not running.");

            return;
        }

        /*
         * Max players
         */
        if (event.getParticipants().size()
                >= event.getMaxPlayers()) {

            player.sendMessage(
                    ChatColor.RED
                    + "This event is full.");

            return;
        }

        /*
         * Add participant
         */
        event.addParticipant(
                player.getUniqueId());

        /*
         * Teleport to lobby
         */
        if (event.getLobbySpawn() != null) {

            player.teleport(
                    event.getLobbySpawn());
        }

        player.sendMessage(
                ChatColor.GREEN
                + "Joined event.");
    }

    /*
     * Leave event
     */
    public static void leaveEvent(
            Player player,
            BaseEvent event) {

        if (!event.isParticipant(
                player.getUniqueId())) {

            player.sendMessage(
                    ChatColor.RED
                    + "You are not in this event.");

            return;
        }

        event.removeParticipant(
                player.getUniqueId());

        player.sendMessage(
                ChatColor.YELLOW
                + "You left the event.");
    }
}
