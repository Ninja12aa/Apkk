package com.google.android.gms.internal.measurement;

import android.os.Binder;

/* loaded from: classes.dex */
public abstract /* synthetic */ class zzgq {
    public static Object zza(zzgp zzgpVar) {
        try {
            return zzgpVar.zza();
        } catch (SecurityException unused) {
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return zzgpVar.zza();
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
    }
}
