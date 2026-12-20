package com.google.android.gms.internal.identity;

import N5.h;
import android.location.Location;
import p259q5.C3201k;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class P implements C3201k.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Location f17188a;

    public P(S s10, Location location) {
        this.f17188a = location;
    }

    @Override // p259q5.C3201k.b
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        ((h) obj).onLocationChanged(this.f17188a);
    }
}
