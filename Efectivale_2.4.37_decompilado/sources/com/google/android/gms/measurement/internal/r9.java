package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzfs;
import com.google.android.gms.internal.measurement.zzgc;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class r9 {

    /* renamed from: a, reason: collision with root package name */
    zzgc f8614a;

    /* renamed from: b, reason: collision with root package name */
    List f8615b;

    /* renamed from: c, reason: collision with root package name */
    List f8616c;

    /* renamed from: d, reason: collision with root package name */
    long f8617d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ u9 f8618e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ r9(u9 u9Var, q9 q9Var) {
        this.f8618e = u9Var;
    }

    private static final long b(zzfs zzfsVar) {
        return ((zzfsVar.zzd() / 1000) / 60) / 60;
    }

    public final boolean a(long j6, zzfs zzfsVar) {
        t1.e.m(zzfsVar);
        if (this.f8616c == null) {
            this.f8616c = new ArrayList();
        }
        if (this.f8615b == null) {
            this.f8615b = new ArrayList();
        }
        if (!this.f8616c.isEmpty() && b((zzfs) this.f8616c.get(0)) != b(zzfsVar)) {
            return false;
        }
        long zzbw = this.f8617d + zzfsVar.zzbw();
        this.f8618e.U();
        if (zzbw >= Math.max(0, ((Integer) b3.f8080j.a(null)).intValue())) {
            return false;
        }
        this.f8617d = zzbw;
        this.f8616c.add(zzfsVar);
        this.f8615b.add(Long.valueOf(j6));
        int size = this.f8616c.size();
        this.f8618e.U();
        if (size >= Math.max(1, ((Integer) b3.f8082k.a(null)).intValue())) {
            return false;
        }
        return true;
    }
}
