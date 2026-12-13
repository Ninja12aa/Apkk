package com.google.android.gms.common.internal;

import u3.C1283b;

/* loaded from: classes.dex */
public final class E extends Exception {

    /* renamed from: a, reason: collision with root package name */
    public final C1283b f10109a;

    public E(C1283b c1283b) {
        D.a("ResolvableConnectionException can only be created with a connection result containing a resolution.", (c1283b.f16532b == 0 || c1283b.f16533c == null) ? false : true);
        this.f10109a = c1283b;
    }
}
