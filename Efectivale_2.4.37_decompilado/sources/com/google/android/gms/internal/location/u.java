package com.google.android.gms.internal.location;

import android.location.Location;
import com.google.android.gms.common.api.internal.ListenerHolder;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class u extends m2.t {

    /* renamed from: b, reason: collision with root package name */
    private final zzcs f7668b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(zzcs zzcsVar) {
        this.f7668b = zzcsVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final u F0(ListenerHolder listenerHolder) {
        this.f7668b.a(listenerHolder);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void G0() {
        this.f7668b.zza().a();
    }

    @Override // com.google.android.gms.location.zzu
    public final void d(Location location) {
        this.f7668b.zza().c(new s(this, location));
    }

    @Override // com.google.android.gms.location.zzu
    public final void zze() {
        this.f7668b.zza().c(new t(this));
    }
}
