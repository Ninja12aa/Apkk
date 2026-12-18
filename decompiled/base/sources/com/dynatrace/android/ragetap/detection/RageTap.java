package com.dynatrace.android.ragetap.detection;

/* loaded from: classes.dex */
public class RageTap {
    private final TapData firstTap;
    private final TapData lastTap;
    private final int numOfTaps;

    public RageTap(TapData tapData, TapData tapData2, int i) {
        this.firstTap = tapData;
        this.lastTap = tapData2;
        this.numOfTaps = i;
    }

    public TapData getFirstTap() {
        return this.firstTap;
    }

    public TapData getLastTap() {
        return this.lastTap;
    }

    public int getNumOfTaps() {
        return this.numOfTaps;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            RageTap rageTap = (RageTap) obj;
            if (this.numOfTaps == rageTap.numOfTaps && this.firstTap.equals(rageTap.firstTap) && this.lastTap.equals(rageTap.lastTap)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.firstTap.hashCode() * 31) + this.lastTap.hashCode()) * 31) + this.numOfTaps;
    }

    public String toString() {
        return "RageTap{firstTap=" + this.firstTap + ", lastTap=" + this.lastTap + ", numOfTaps=" + this.numOfTaps + '}';
    }
}
