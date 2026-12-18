package com.google.android.gms.maps;

import com.google.android.gms.maps.internal.IGoogleMapDelegate;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class f extends o2.c {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ OnMapReadyCallback f7871b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(g gVar, OnMapReadyCallback onMapReadyCallback) {
        this.f7871b = onMapReadyCallback;
    }

    @Override // com.google.android.gms.maps.internal.zzas
    public final void s(IGoogleMapDelegate iGoogleMapDelegate) {
        this.f7871b.onMapReady(new GoogleMap(iGoogleMapDelegate));
    }
}
