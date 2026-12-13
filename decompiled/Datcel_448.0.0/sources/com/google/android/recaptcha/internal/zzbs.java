package com.google.android.recaptcha.internal;

import android.content.Context;
import u3.g;

/* loaded from: classes.dex */
public final class zzbs {
    private final g zza;

    public zzbs() {
        this.zza = g.f16544b;
    }

    public final int zza(Context context) {
        int b9 = this.zza.b(context);
        return (b9 == 1 || b9 == 3 || b9 == 9) ? 4 : 3;
    }

    public zzbs(g gVar) {
        this.zza = gVar;
    }
}
