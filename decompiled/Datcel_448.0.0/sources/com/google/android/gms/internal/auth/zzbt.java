package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.internal.C;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.api.q;
import com.google.android.gms.common.internal.D;
import q3.C1165a;

/* loaded from: classes.dex */
public final class zzbt {
    public final q getSpatulaHeader(o oVar) {
        D.g(oVar);
        return ((C) oVar).f9999b.doWrite((l) new zzbs(this, oVar));
    }

    public final q performProxyRequest(o oVar, C1165a c1165a) {
        D.g(oVar);
        D.g(c1165a);
        return ((C) oVar).f9999b.doWrite((l) new zzbq(this, oVar, c1165a));
    }
}
