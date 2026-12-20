package com.google.android.libraries.places.widget.internal.ui;

import androidx.activity.h;
import com.google.android.libraries.places.internal.zzgf;

/* loaded from: classes2.dex */
final class zzf extends h {
    final /* synthetic */ AutocompleteImplFragment zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzf(AutocompleteImplFragment autocompleteImplFragment, boolean z10) {
        super(true);
        this.zza = autocompleteImplFragment;
    }

    @Override // androidx.activity.h
    public final void handleOnBackPressed() {
        zzgf zzgfVar;
        zzgfVar = this.zza.zze;
        zzgfVar.zzj();
    }
}
