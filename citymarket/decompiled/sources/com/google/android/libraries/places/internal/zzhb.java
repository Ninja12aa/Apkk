package com.google.android.libraries.places.internal;

import com.google.firebase.analytics.FirebaseAnalytics;

/* loaded from: classes2.dex */
final class zzhb extends zzhd {
    final /* synthetic */ zzhc zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzhb(zzhc zzhcVar, zzhe zzheVar, CharSequence charSequence) {
        super(zzheVar, "2.6.0");
        this.zza = zzhcVar;
    }

    @Override // com.google.android.libraries.places.internal.zzhd
    final int zzc(int i10) {
        return i10 + 1;
    }

    @Override // com.google.android.libraries.places.internal.zzhd
    final int zzd(int i10) {
        int length = "2.6.0".length();
        zzha.zzb(i10, length, FirebaseAnalytics.Param.INDEX);
        while (i10 < length) {
            if ("2.6.0".charAt(i10) == '.') {
                return i10;
            }
            i10++;
        }
        return -1;
    }
}
