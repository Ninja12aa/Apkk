package com.google.protobuf;

/* loaded from: classes.dex */
public final class H0 extends RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;

    public H0() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
