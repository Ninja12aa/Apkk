package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.util.Log;

/* loaded from: classes.dex */
public final class zzex {
    static volatile zzfn<Boolean> zza = zzfn.zzc();
    private static final Object zzb = new Object();

    /* JADX WARN: Can't wrap try/catch for region: R(10:18|(5:32|(2:34|(1:36))|27|28|29)(1:20)|21|22|23|24|(1:26)|27|28|29) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean zza(Context context, Uri uri) {
        String authority = uri.getAuthority();
        boolean z10 = false;
        if (!"com.google.android.gms.phenotype".equals(authority)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(authority).length() + 91);
            sb2.append(authority);
            sb2.append(" is an unsupported authority. Only com.google.android.gms.phenotype authority is supported.");
            Log.e("PhenotypeClientHelper", sb2.toString());
            return false;
        }
        if (!zza.zza()) {
            synchronized (zzb) {
                try {
                    if (zza.zza()) {
                        return zza.zzb().booleanValue();
                    }
                    if (!"com.google.android.gms".equals(context.getPackageName())) {
                        ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.phenotype", 0);
                        if (resolveContentProvider != null) {
                            if (!"com.google.android.gms".equals(resolveContentProvider.packageName)) {
                            }
                        }
                        zza = zzfn.zzd(Boolean.valueOf(z10));
                    }
                    if ((context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) != 0) {
                        z10 = true;
                    }
                    zza = zzfn.zzd(Boolean.valueOf(z10));
                } finally {
                }
            }
        }
        return zza.zzb().booleanValue();
    }
}
