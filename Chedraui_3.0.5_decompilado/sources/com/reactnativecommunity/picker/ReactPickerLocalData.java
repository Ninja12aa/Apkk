package com.reactnativecommunity.picker;

/* loaded from: classes2.dex */
public class ReactPickerLocalData {
    private final int height;

    public ReactPickerLocalData(int height) {
        this.height = height;
    }

    public int getHeight() {
        return this.height;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        return o != null && getClass() == o.getClass() && this.height == ((ReactPickerLocalData) o).height;
    }

    public int hashCode() {
        return this.height + 31;
    }

    public String toString() {
        return "RectPickerLocalData{height=" + this.height + '}';
    }
}
