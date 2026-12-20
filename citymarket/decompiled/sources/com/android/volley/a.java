package com.android.volley;

import android.content.Intent;

/* loaded from: classes.dex */
public class a extends u {

    /* renamed from: c, reason: collision with root package name */
    private Intent f6144c;

    public a(k kVar) {
        super(kVar);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f6144c != null ? "User needs to (re)enter credentials." : super.getMessage();
    }
}
