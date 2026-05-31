package com.eventfull.rollback;

import java.util.List;

/*
 * Holds snapshot data BEFORE async save
 */
public class RegionSnapshotTask {

    private final String name;
    private final List<BlockSnapshot> blocks;

    public RegionSnapshotTask(String name, List<BlockSnapshot> blocks) {
        this.name = name;
        this.blocks = blocks;
    }

    public String getName() {
        return name;
    }

    public List<BlockSnapshot> getBlocks() {
        return blocks;
    }
}