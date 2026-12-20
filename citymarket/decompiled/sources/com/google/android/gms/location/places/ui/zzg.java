package com.google.android.gms.location.places.ui;

import android.view.View;

/* loaded from: classes2.dex */
final class zzg implements View.OnClickListener {
    private final /* synthetic */ SupportPlaceAutocompleteFragment zzdm;

    zzg(SupportPlaceAutocompleteFragment supportPlaceAutocompleteFragment) {
        this.zzdm = supportPlaceAutocompleteFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z10;
        z10 = this.zzdm.zzdh;
        if (z10) {
            return;
        }
        this.zzdm.zzn();
    }
}
