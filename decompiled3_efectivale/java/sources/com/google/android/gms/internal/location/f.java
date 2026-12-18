package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.ListenerHolder;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class f implements zzcs {

    /* renamed from: a, reason: collision with root package name */
    private ListenerHolder f7644a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(ListenerHolder listenerHolder) {
        this.f7644a = listenerHolder;
    }

    @Override // com.google.android.gms.internal.location.zzcs
    public final synchronized void a(ListenerHolder listenerHolder) {
        ListenerHolder listenerHolder2 = this.f7644a;
        if (listenerHolder2 != listenerHolder) {
            listenerHolder2.a();
            this.f7644a = listenerHolder;
        }
    }

    @Override // com.google.android.gms.internal.location.zzcs
    public final synchronized ListenerHolder zza() {
        return this.f7644a;
    }

    @Override // com.google.android.gms.internal.location.zzcs
    public final void zzb() {
    }
}
