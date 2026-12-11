package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import k3.AbstractC1497j;

/* renamed from: com.google.android.gms.internal.measurement.k5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0878k5 extends r3.r {

    /* renamed from: Z, reason: collision with root package name */
    public AbstractC1497j f7417Z;

    @Override // r3.r
    public final void c() {
        this.f7417Z = null;
    }

    @Override // r3.r
    public final String k() {
        AbstractC1497j abstractC1497j = this.f7417Z;
        return abstractC1497j == null ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : abstractC1497j.toString();
    }
}
