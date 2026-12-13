package com.google.android.gms.internal.auth;

import android.util.Log;
import h.e;

/* loaded from: classes.dex */
final class zzcx extends zzdc {
    public zzcx(zzcz zzczVar, String str, Double d4, boolean z8) {
        super(zzczVar, str, d4, true, null);
    }

    @Override // com.google.android.gms.internal.auth.zzdc
    public final /* synthetic */ Object zza(Object obj) {
        try {
            return Double.valueOf(Double.parseDouble((String) obj));
        } catch (NumberFormatException unused) {
            StringBuilder l = e.l("Invalid double value for ", this.zzc, ": ");
            l.append((String) obj);
            Log.e("PhenotypeFlag", l.toString());
            return null;
        }
    }
}
