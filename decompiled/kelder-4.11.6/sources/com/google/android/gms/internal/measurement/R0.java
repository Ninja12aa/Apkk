package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class R0 extends RuntimeException {
    public R0() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final C0974v0 a() {
        return new C0974v0(getMessage());
    }
}
