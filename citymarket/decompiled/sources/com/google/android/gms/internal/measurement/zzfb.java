package com.google.android.gms.internal.measurement;

import android.util.Log;

/* loaded from: classes.dex */
final class zzfb extends zzfh<Long> {
    zzfb(zzff zzffVar, String str, Long l10, boolean z10) {
        super(zzffVar, str, l10, true, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzfh
    final /* bridge */ /* synthetic */ Long zza(Object obj) {
        try {
            return Long.valueOf(Long.parseLong((String) obj));
        } catch (NumberFormatException unused) {
            String zzd = super.zzd();
            String str = (String) obj;
            StringBuilder sb2 = new StringBuilder(String.valueOf(zzd).length() + 25 + str.length());
            sb2.append("Invalid long value for ");
            sb2.append(zzd);
            sb2.append(": ");
            sb2.append(str);
            Log.e("PhenotypeFlag", sb2.toString());
            return null;
        }
    }
}
