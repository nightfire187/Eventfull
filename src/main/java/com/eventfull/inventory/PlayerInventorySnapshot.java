package com.eventfull.inventory;

import org.bukkit.inventory.ItemStack;

/*
 * Represents a full player inventory backup
 */
public class PlayerInventorySnapshot {

    /*
     * Main inventory contents
     */
    private final ItemStack[] contents;

    /*
     * Armor contents
     */
    private final ItemStack[] armor;

    /*
     * Offhand item
     */
    private final ItemStack offhand;

    /*
     * XP
     */
    private final float exp;

    /*
     * Level
     */
    private final int level;

    /*
     * Food level
     */
    private final int food;

    /*
     * Health
     */
    private final double health;

    /*
     * Constructor
     */
    public PlayerInventorySnapshot(
            ItemStack[] contents,
            ItemStack[] armor,
            ItemStack offhand,
            float exp,
            int level,
            int food,
            double health) {

        this.contents = contents;

        this.armor = armor;

        this.offhand = offhand;

        this.exp = exp;

        this.level = level;

        this.food = food;

        this.health = health;
    }

    public ItemStack[] getContents() {
        return contents;
    }

    public ItemStack[] getArmor() {
        return armor;
    }

    public ItemStack getOffhand() {
        return offhand;
    }

    public float getExp() {
        return exp;
    }

    public int getLevel() {
        return level;
    }

    public int getFood() {
        return food;
    }

    public double getHealth() {
        return health;
    }
}