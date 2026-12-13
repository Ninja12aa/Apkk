package com.google.android.gms.common.api;

import u3.C1285d;

/* loaded from: classes.dex */
public final class w extends UnsupportedOperationException {

    /* renamed from: a, reason: collision with root package name */
    public final C1285d f10092a;

    public w(C1285d c1285d) {
        this.f10092a = c1285d;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.f10092a));
    }
}
