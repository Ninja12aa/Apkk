package com.google.android.gms.internal.identity;

import p259q5.C3201k;

/* JADX INFO: renamed from: com.google.android.gms.internal.location.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1529e implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3201k f17229a;

    public C1529e(C3201k c3201k) {
        this.f17229a = c3201k;
    }

    @Override // com.google.android.gms.internal.identity.K
    public final synchronized void a(C3201k c3201k) {
        C3201k c3201k2 = this.f17229a;
        if (c3201k2 != c3201k) {
            c3201k2.f35130b = null;
            this.f17229a = c3201k;
        }
    }

    @Override // com.google.android.gms.internal.identity.K
    public final synchronized C3201k zza() {
        return this.f17229a;
    }

    @Override // com.google.android.gms.internal.identity.K
    public final void zzc() {
    }
}
