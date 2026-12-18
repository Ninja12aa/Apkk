package com.google.android.gms.internal.location;

import android.location.Location;
import com.google.android.gms.common.api.Status;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class p extends s0 {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.d f7661b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(v vVar, com.google.android.gms.tasks.d dVar) {
        this.f7661b = dVar;
    }

    @Override // com.google.android.gms.internal.location.zzq
    public final void p(Status status, Location location) {
        r1.e.b(status, location, this.f7661b);
    }
}
