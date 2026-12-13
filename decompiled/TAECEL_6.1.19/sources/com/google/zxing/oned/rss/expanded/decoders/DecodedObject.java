package com.google.zxing.oned.rss.expanded.decoders;

/* loaded from: classes2.dex */
abstract class DecodedObject {
    private final int newPosition;

    final int getNewPosition() {
        return this.newPosition;
    }

    DecodedObject(int i) {
        this.newPosition = i;
    }
}
