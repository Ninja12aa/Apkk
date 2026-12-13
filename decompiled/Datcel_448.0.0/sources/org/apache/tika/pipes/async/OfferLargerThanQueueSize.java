package org.apache.tika.pipes.async;

import u7.AbstractC1330t;

/* loaded from: classes.dex */
public class OfferLargerThanQueueSize extends IllegalArgumentException {
    private final int queueSize;
    private final int sizeOffered;

    public OfferLargerThanQueueSize(int i9, int i10) {
        this.sizeOffered = i9;
        this.queueSize = i10;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return AbstractC1330t.b("sizeOffered (", this.sizeOffered, ") is greater than queue size (", this.queueSize, ")");
    }

    public int getQueueSize() {
        return this.queueSize;
    }

    public int getSizeOffered() {
        return this.sizeOffered;
    }
}
