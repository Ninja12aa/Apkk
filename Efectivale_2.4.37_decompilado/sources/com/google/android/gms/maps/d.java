package com.google.android.gms.maps;

import com.google.android.gms.maps.GoogleMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d extends o2.g {

    /* renamed from: b, reason: collision with root package name */
    private final GoogleMap.CancelableCallback f7870b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(GoogleMap.CancelableCallback cancelableCallback) {
        this.f7870b = cancelableCallback;
    }

    @Override // com.google.android.gms.maps.internal.zzd
    public final void zzb() {
        this.f7870b.onCancel();
    }

    @Override // com.google.android.gms.maps.internal.zzd
    public final void zzc() {
        this.f7870b.a();
    }
}
