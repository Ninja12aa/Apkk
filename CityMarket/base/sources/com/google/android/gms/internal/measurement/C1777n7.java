package com.google.android.gms.internal.measurement;

import S5.C1198v2;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1777n7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public R8 f18178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f18179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f18180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f18181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final S5.p6 f18182e;

    public C1777n7(S5.p6 p6Var) {
        this.f18182e = p6Var;
    }

    public final boolean a(long j10, F8 f10) {
        if (this.f18180c == null) {
            this.f18180c = new ArrayList();
        }
        if (this.f18179b == null) {
            this.f18179b = new ArrayList();
        }
        if (!this.f18180c.isEmpty()) {
            if (((((F8) this.f18180c.get(0)).G() / 1000) / 60) / 60 != ((f10.G() / 1000) / 60) / 60) {
                return false;
            }
        }
        long jE = this.f18181d + ((long) f10.e(null));
        boolean zIsEmpty = this.f18180c.isEmpty();
        S5.p6 p6Var = this.f18182e;
        if (!zIsEmpty) {
            p6Var.f0();
            if (jE >= Math.max(0, ((Integer) C1198v2.f7741j.a(null)).intValue())) {
                return false;
            }
        }
        this.f18181d = jE;
        this.f18180c.add(f10);
        this.f18179b.add(Long.valueOf(j10));
        R8 r10 = this.f18178a;
        return this.f18180c.size() < Math.max(1, p6Var.f0().o(r10 != null ? r10.y() : null, C1198v2.f7744k));
    }
}
