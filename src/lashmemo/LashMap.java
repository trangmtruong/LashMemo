/*
 * Name: Mia Truong
 * Course: CISC 191 - Intermediate Java Programming
 * Project: LashMemo (client records app for lash artists)
 * File: LashMap.java
 * Purpose: A lash map: the overall shape and style of a set, plus its three layers.
 * Date: December 2026
 */
package lashmemo;

/**
 * A lash map: the overall shape and style of a set, plus its three layers.
 *
 * Aggregation: LashMap HAS-MANY LashLayers (exactly 3: top, middle, bottom).
 * Implements: Saveable.
 *
 * @author Mia Truong
 */
public class LashMap implements Saveable {

    /** Position of the top layer in the layers array. */
    public static final int TOP = 0;

    /** Position of the middle layer in the layers array. */
    public static final int MIDDLE = 1;

    /** Position of the bottom layer in the layers array. */
    public static final int BOTTOM = 2;

    /** How many layers every lash map has. */
    public static final int LAYER_COUNT = 3;

    /** Names of the layers, in the same order as the array. */
    private static final String[] LAYER_NAMES = {"Top", "Middle", "Bottom"};

    /** Overall shape, like "Cat eye", "Kitten eye", or "Open eye". */
    private String shape;

    /** Overall style, like "Wispy", "Anime", or "Wet". */
    private String style;

    /** The three layers of the map. LashMap HAS-MANY LashLayers. */
    private LashLayer[] layers;

    /**
     * Creates a lash map with empty layers.
     *
     * @param shape overall lash shape
     * @param style overall lash style
     */
    public LashMap(String shape, String style) {
        this.shape = shape;
        this.style = style;
        this.layers = new LashLayer[LAYER_COUNT];
    }

    /**
     * Sets one layer of the map.
     *
     * @param position TOP, MIDDLE, or BOTTOM
     * @param layer    the layer to store
     */
    public void setLayer(int position, LashLayer layer) {
        layers[position] = layer;
    }

    /**
     * Gets one layer of the map.
     *
     * @param position TOP, MIDDLE, or BOTTOM
     * @return the layer at that position (may be null if not set yet)
     */
    public LashLayer getLayer(int position) {
        return layers[position];
    }

    /**
     * Gets a layer's name, so other classes don't keep their own copy.
     *
     * @param position TOP, MIDDLE, or BOTTOM
     * @return "Top", "Middle", or "Bottom"
     */
    public static String getLayerName(int position) {
        return LAYER_NAMES[position];
    }

    /**

     * Returns the lash shape.

     *

     * @return the lash shape

     */
    public String getShape() {
        return shape;
    }

    /**

     * Returns the lash style.

     *

     * @return the lash style

     */
    public String getStyle() {
        return style;
    }

    /**
     * Describes the whole map, for example:
     * "Wispy cat eye" followed by one line per layer.
     *
     * @return a multi-line description of the map
     */
    @Override
    public String toString() {
        String result = (style + " " + shape).trim();
        for (int i = 0; i < layers.length; i++) {
            if (layers[i] != null) {
                result += "\n" + LAYER_NAMES[i] + ": " + layers[i];
            }
        }
        return result;
    }

    /**
     * Converts the map into save-file fields: shape, style, then
     * min length, max length, and diameter for each layer.
     * An empty layer is saved as "-|-|-".
     *
     * @return the lash map as save-file fields
     */
    @Override
    public String toFileString() {
        String result = Saveable.clean(shape) + SEPARATOR + Saveable.clean(style);
        for (LashLayer layer : layers) {
            if (layer == null) {
                result += SEPARATOR + "-" + SEPARATOR + "-" + SEPARATOR + "-";
            } else {
                result += SEPARATOR + layer.getMinLength()
                        + SEPARATOR + layer.getMaxLength()
                        + SEPARATOR + layer.getDiameter();
            }
        }
        return result;
    }
}
