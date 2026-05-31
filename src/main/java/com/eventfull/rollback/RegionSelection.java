package com.eventfull.rollback;

import org.bukkit.Location;

/*
 * Represents a selected region
 */
public class RegionSelection {

    /*
     * Position 1
     */
    private Location pos1;

    /*
     * Position 2
     */
    private Location pos2;

    /*
     * Set first position
     */
    public void setPos1(Location pos1) {

        this.pos1 = pos1;
    }

    /*
     * Set second position
     */
    public void setPos2(Location pos2) {

        this.pos2 = pos2;
    }
    

    public Location getPos1() {
        return pos1;
    }

    public Location getPos2() {
        return pos2;
    }

    /*
     * Check if region complete
     */
    public boolean isComplete() {

        return pos1 != null && pos2 != null;
    }
}