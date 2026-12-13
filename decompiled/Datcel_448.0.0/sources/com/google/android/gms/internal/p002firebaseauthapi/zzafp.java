package com.google.android.gms.internal.p002firebaseauthapi;

import B3.b;
import U4.e;
import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.gms.common.internal.D;

/* loaded from: classes.dex */
public final class zzafp {
    private final String zza;
    private final String zzb;

    public zzafp(Context context) {
        this(context, context.getPackageName());
    }

    public final String zza() {
        return this.zzb;
    }

    public final String zzb() {
        return this.zza;
    }

    private zzafp(Context context, String str) {
        D.g(context);
        D.d(str);
        this.zza = str;
        try {
            byte[] c3 = b.c(context, str);
            if (c3 != null) {
                this.zzb = b.a(c3);
            } else {
                e.o("single cert required: ", str, "FBA-PackageInfo");
                this.zzb = null;
            }
        } catch (PackageManager.NameNotFoundException unused) {
            e.o("no pkg: ", str, "FBA-PackageInfo");
            this.zzb = null;
        }
    }
}
