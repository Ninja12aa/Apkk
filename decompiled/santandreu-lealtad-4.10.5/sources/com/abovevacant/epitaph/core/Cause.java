package com.abovevacant.epitaph.core;

/* loaded from: classes2.dex */
public final class Cause {
    public final String humanReadable;
    public final MemoryError memoryError;

    public Cause(final String humanReadable, final MemoryError memoryError) {
        this.humanReadable = humanReadable;
        this.memoryError = memoryError;
    }
}
