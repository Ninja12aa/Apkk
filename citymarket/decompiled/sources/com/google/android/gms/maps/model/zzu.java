package com.google.android.gms.maps.model;

import com.google.android.gms.internal.maps.zzai;

/* loaded from: classes2.dex */
final class zzu extends zzai {
    final /* synthetic */ TileProvider zza;

    zzu(TileOverlayOptions tileOverlayOptions, TileProvider tileProvider) {
        this.zza = tileProvider;
    }

    @Override // com.google.android.gms.internal.maps.zzaj
    public final Tile zzb(int i10, int i11, int i12) {
        return this.zza.getTile(i10, i11, i12);
    }
}
