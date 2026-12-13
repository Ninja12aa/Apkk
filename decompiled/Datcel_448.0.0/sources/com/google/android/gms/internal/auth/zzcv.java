package com.google.android.gms.internal.auth;

import android.util.Log;
import h.e;

/* loaded from: classes.dex */
final class zzcv extends zzdc {
    public zzcv(zzcz zzczVar, String str, Long l, boolean z8) {
        super(zzczVar, str, l, true, null);
    }

    @Override // com.google.android.gms.internal.auth.zzdc
    public final /* synthetic */ Object zza(Object obj) {
        try {
            return Long.valueOf(Long.parseLong((String) obj));
        } catch (NumberFormatException unused) {
            StringBuilder l = e.l("Invalid long value for ", this.zzc, ": ");
            l.append((String) obj);
            Log.e("PhenotypeFlag", l.toString());
            return null;
        }
    }
}
