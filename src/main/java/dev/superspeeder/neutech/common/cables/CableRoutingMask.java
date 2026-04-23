package dev.superspeeder.neutech.common.cables;

/**
 * Where can cables be routed inside a block?
 *
 * Every block is split into 3x3x3 parts.
 *
 */
public class CableRoutingMask {
    private CableRoutingMask() {
        throw new UnsupportedOperationException("Cannot instantiate helper class");
    }

    public static final int MASK_0_0_0 = 1;
    public static final int MASK_0_0_1 = 1 << 1;
    public static final int MASK_0_0_2 = 1 << 2;
    public static final int MASK_0_1_0 = 1 << 3;
    public static final int MASK_0_1_1 = 1 << 4;
    public static final int MASK_0_1_2 = 1 << 5;
    public static final int MASK_0_2_0 = 1 << 6;
    public static final int MASK_0_2_1 = 1 << 7;
    public static final int MASK_0_2_2 = 1 << 8;
    public static final int MASK_1_0_0 = 1 << 9;
    public static final int MASK_1_0_1 = 1 << 10;
    public static final int MASK_1_0_2 = 1 << 11;
    public static final int MASK_1_1_0 = 1 << 12;
    public static final int MASK_1_1_1 = 1 << 13;
    public static final int MASK_1_1_2 = 1 << 14;
    public static final int MASK_1_2_0 = 1 << 15;
    public static final int MASK_1_2_1 = 1 << 16;
    public static final int MASK_1_2_2 = 1 << 17;
    public static final int MASK_2_0_0 = 1 << 18;
    public static final int MASK_2_0_1 = 1 << 19;
    public static final int MASK_2_0_2 = 1 << 20;
    public static final int MASK_2_1_0 = 1 << 21;
    public static final int MASK_2_1_1 = 1 << 22;
    public static final int MASK_2_1_2 = 1 << 23;
    public static final int MASK_2_2_0 = 1 << 24;
    public static final int MASK_2_2_1 = 1 << 25;
    public static final int MASK_2_2_2 = 1 << 26;
}
