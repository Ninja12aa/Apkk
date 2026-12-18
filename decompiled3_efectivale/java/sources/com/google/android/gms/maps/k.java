package com.google.android.gms.maps;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class k extends o2.b {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ GoogleMap.OnMapClickListener f7881b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(GoogleMap googleMap, GoogleMap.OnMapClickListener onMapClickListener) {
        this.f7881b = onMapClickListener;
    }

    @Override // com.google.android.gms.maps.internal.zzam
    public final void c0(LatLng latLng) {
        this.f7881b.onMapClick(latLng);
    }
}
