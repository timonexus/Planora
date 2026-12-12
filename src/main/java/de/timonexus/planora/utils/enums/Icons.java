package de.timonexus.planora.utils.enums;

import java.awt.Image;

import javax.swing.JLabel;

import de.timonexus.planora.utils.ImageLoader;

public enum Icons {
    WINDOW_CLOSE_BRIGHT("/icons/close_bright.png", 15),
    WINDOW_CLOSE_DARK("/icons/close_dark.png", 15),
    WINDOW_MINIMIZE_BRIGHT("/icons/minimize_bright.png", 15),
    WINDOW_MINIMIZE_DARK("/icons/minimize_dark.png", 15),
    WINDOW_MAXIMIZE_BRIGHT("/icons/maximize_bright.png", 15),
    WINDOW_MAXIMIZE_DARK("/icons/maximize_dark.png", 15),
    ;

    private final String path;
    private final int size;
    private final ImageLoader imageLoader;

    Icons(String nPath, int nSize) {
        this.path = nPath;
        this.size = nSize;
        this.imageLoader = new ImageLoader();
    }

    public String getPath() {
        return path;
    }

    public int getSize() {
        return size;
    }

    public JLabel getIconLabel() {
        return imageLoader.getIconLabel(path, size);
    }

    public Image getImage() {
        return imageLoader.getImage(path, size);
    }
}