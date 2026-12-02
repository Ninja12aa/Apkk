package org.reactnative.camera.utils;

/* loaded from: classes3.dex */
public class ImageDimensions {
    private int mFacing;
    private int mHeight;
    private int mRotation;
    private int mWidth;

    public ImageDimensions(int width, int height) {
        this(width, height, 0);
    }

    public ImageDimensions(int width, int height, int rotation) {
        this(width, height, rotation, -1);
    }

    public ImageDimensions(int width, int height, int rotation, int facing) {
        this.mWidth = width;
        this.mHeight = height;
        this.mFacing = facing;
        this.mRotation = rotation;
    }

    public boolean isLandscape() {
        return this.mRotation % 180 == 90;
    }

    public int getWidth() {
        if (isLandscape()) {
            return this.mHeight;
        }
        return this.mWidth;
    }

    public int getHeight() {
        if (isLandscape()) {
            return this.mWidth;
        }
        return this.mHeight;
    }

    public int getRotation() {
        return this.mRotation;
    }

    public int getFacing() {
        return this.mFacing;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ImageDimensions) {
            ImageDimensions imageDimensions = (ImageDimensions) obj;
            return imageDimensions.getWidth() == getWidth() && imageDimensions.getHeight() == getHeight() && imageDimensions.getFacing() == getFacing() && imageDimensions.getRotation() == getRotation();
        }
        return super.equals(obj);
    }
}
