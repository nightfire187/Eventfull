package com.eventfull.events;

import java.util.UUID;

import org.bukkit.Location;

import com.eventfull.rollback.EventRollbackManager;
import com.eventfull.rollback.RegionSelection;

import java.util.HashSet;
import java.util.Set;

/*
 * Base event class
 * ALL event types will extend this
 */
public class BaseEvent {
	
	/*
	 * Unique event ID
	 */
	private final UUID eventId =
	        UUID.randomUUID();

	/*
	 * Event name
	 */
	private String eventName;

	/*
	 * Event type
	 */
	private final EventType type;

	/*
	 * Event owner
	 */
	private final UUID host;

	/*
	 * Rollback enabled
	 */
	private boolean rollbackEnabled = true;

	/*
	 * Max participants
	 */
	private int maxPlayers = 16;

	/*
	 * Event active
	 */
	private boolean active = false;

	/*
	 * Lobby spawn
	 */
	private Location lobbySpawn;

	/*
	 * Spectator spawn
	 */
	private Location spectatorSpawn;

	/*
	 * Arena selection
	 */
	private RegionSelection arenaRegion;
	/*
	 * Arena snapshot ID
	 */
	private String snapshotId;
	

    /*
     * Constructor
     */
    public BaseEvent(
            String eventName,
            EventType type,
            UUID host) {

        this.eventName = eventName;
        this.type = type;
        this.host = host;
    }
    
    
    /*
     * Participants
     */
    private final Set<UUID> participants =
            new HashSet<>();
    addParticipant(...)
    removeParticipant(...)
    isParticipant(...)
    
    /*
     * Participant count
     */
    public int getParticipantCount() {

        return participants.size();
    }

    /*
     * Event full check
     */
    public boolean isFull() {

        return participants.size() >= maxPlayers;
    }

    /*
     * Event moderators
     */
    private final Set<UUID> moderators =
            new HashSet<>();

    /*
     * Event state
     */
    private EventState state =
            EventState.WAITING;

    /*
     * Add participant
     */
    public void addParticipant(UUID uuid) {

        participants.add(uuid);
    }

    /*
     * Remove participant
     */
    public void removeParticipant(UUID uuid) {

        participants.remove(uuid);
    }

    /*
     * Add moderator
     */
    public void addModerator(UUID uuid) {

        moderators.add(uuid);
    }

    /*
     * Remove moderator
     */
    public void removeModerator(UUID uuid) {

        moderators.remove(uuid);
    }

    /*
     * Check if player is moderator
     */
    public boolean isModerator(UUID uuid) {

        return moderators.contains(uuid);
    }

    /*
     * Check if player is participant
     */
    public boolean isParticipant(UUID uuid) {

        return participants.contains(uuid);
    }

    /*
     * Start event
     */
    public void start() {

        System.out.println("STARTING EVENT: " + eventName);

        System.out.println(
                "Arena region = "
                + (arenaRegion != null));

        if (state == EventState.RUNNING)
            return;

        if (arenaRegion == null) {
            System.out.println(
                    "Start blocked: arena region null");
            return;
        }

        if (rollbackEnabled) {
            System.out.println(
                    "Creating snapshot...");
            EventRollbackManager.createSnapshot(this);
        }

        state = EventState.RUNNING;

        System.out.println(
                "Event started successfully");
    }

    /*
     * Pause event
     */
    public void pause() {

        if (state != EventState.RUNNING)
            return;

        this.state = EventState.PAUSED;
    }
    public boolean canStart() {
        return state == EventState.WAITING && arenaRegion != null;
    }

    /*
     * Finish event
     */
    public void finish() {

        if (state == EventState.ENDED) {
            return;
        }

        this.state = EventState.ENDED;

        if (rollbackEnabled && snapshotId != null) {
            com.eventfull.rollback.EventRollbackManager.restoreSnapshot(this);
        }
    }
    public boolean canFinish() {
        return state == EventState.RUNNING;
        
    }
    
    /*
     * Getters and setters
     */

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public EventType getType() {
        return type;
    }

    public UUID getHost() {
        return host;
    }

    public boolean isRollbackEnabled() {
        return rollbackEnabled;
    }

    public void setRollbackEnabled(boolean rollbackEnabled) {
        this.rollbackEnabled = rollbackEnabled;
    }

    public int getMaxPlayers() {
        return maxPlayers;
    }

    public void setMaxPlayers(int maxPlayers) {
        this.maxPlayers = maxPlayers;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Location getLobbySpawn() {
        return lobbySpawn;
    }

    public void setLobbySpawn(Location lobbySpawn) {
        this.lobbySpawn = lobbySpawn;
    }

    public Location getSpectatorSpawn() {
        return spectatorSpawn;
    }

    public void setSpectatorSpawn(Location spectatorSpawn) {
        this.spectatorSpawn = spectatorSpawn;
    }

    public RegionSelection getArenaRegion() {
        return arenaRegion;
    }

    public void setArenaRegion(RegionSelection arenaRegion) {
        this.arenaRegion = arenaRegion;
    }
    
    public UUID getEventId() {

        return eventId;
    }
    /*
     * Get event state
     */
    public EventState getState() {

        return state;
    }

    /*
     * Set event state
     */
    public void setState(EventState state) {

        this.state = state;
    }
    /*
     * Get participants
     */
    public Set<UUID> getParticipants() {

        return participants;
    }
    public String getSnapshotId() {

        return snapshotId;
    }

    public void setSnapshotId(String snapshotId) {

        this.snapshotId = snapshotId;
    }
    
}
