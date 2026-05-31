package com.eventfull.rollback;

import java.util.ArrayList;
import java.util.List;

/*
 * Represents an entire saved region
 */
public class RegionSnapshot {

    /*
     * Saved blocks
     */
    private final List<BlockSnapshot> blocks =
            new ArrayList<>();

    /*
     * Add block snapshot
     */
    public void addBlock(BlockSnapshot snapshot) {

        blocks.add(snapshot);
    }

    /*
     * Get blocks
     */
    public List<BlockSnapshot> getBlocks() {

        return blocks;
    }
}
