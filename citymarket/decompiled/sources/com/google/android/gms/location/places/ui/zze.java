package com.google.android.gms.location.places.ui;

import android.view.View;

/* loaded from: classes2.dex */
final class zze implements View.OnClickListener {
    private final /* synthetic */ PlaceAutocompleteFragment zzdl;

    zze(PlaceAutocompleteFragment placeAutocompleteFragment) {
        this.zzdl = placeAutocompleteFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z10;
        z10 = this.zzdl.zzdh;
        if (z10) {
            return;
        }
        this.zzdl.zzn();
    }
}
