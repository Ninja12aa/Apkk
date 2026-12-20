package com.google.android.gms.internal.measurement;

import android.util.Log;

/* loaded from: classes.dex */
final class zzfd extends zzfh<Double> {
    zzfd(zzff zzffVar, String str, Double d10, boolean z10) {
        super(zzffVar, "measurement.test.double_flag", d10, true, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzfh
    final /* bridge */ /* synthetic */ Double zza(Object obj) {
        try {
            return Double.valueOf(Double.parseDouble((String) obj));
        } catch (NumberFormatException unused) {
            String zzd = super.zzd();
            String str = (String) obj;
            StringBuilder sb2 = new StringBuilder(String.valueOf(zzd).length() + 27 + str.length());
            sb2.append("Invalid double value for ");
            sb2.append(zzd);
            sb2.append(": ");
            sb2.append(str);
            Log.e("PhenotypeFlag", sb2.toString());
            return null;
        }
    }
}
