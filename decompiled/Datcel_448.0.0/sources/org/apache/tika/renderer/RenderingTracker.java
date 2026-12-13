package org.apache.tika.renderer;

/* loaded from: classes.dex */
public class RenderingTracker {
    private int id = 0;

    public synchronized int getNextId() {
        int i9;
        i9 = this.id + 1;
        this.id = i9;
        return i9;
    }
}
