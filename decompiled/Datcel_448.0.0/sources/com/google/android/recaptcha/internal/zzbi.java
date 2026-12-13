package com.google.android.recaptcha.internal;

import Q7.A0;
import Q7.C;
import Q7.E;
import Q7.M;
import Q7.Z;
import V7.o;
import X7.e;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class zzbi {
    private final C zza;
    private final C zzb;
    private final C zzc;
    private final C zzd;

    public zzbi() {
        A0 a02 = new A0();
        e eVar = M.f5529a;
        this.zza = new V7.e(E2.e.C(a02, o.f7148a));
        V7.e b9 = E.b(new Z(Executors.newSingleThreadExecutor()));
        E.p(b9, new zzbh(null));
        this.zzb = b9;
        this.zzc = E.b(M.f5530b);
        V7.e b10 = E.b(new Z(Executors.newSingleThreadExecutor()));
        E.p(b10, new zzbg(null));
        this.zzd = b10;
    }

    public final C zza() {
        return this.zzc;
    }

    public final C zzb() {
        return this.zza;
    }

    public final C zzc() {
        return this.zzd;
    }

    public final C zzd() {
        return this.zzb;
    }
}
