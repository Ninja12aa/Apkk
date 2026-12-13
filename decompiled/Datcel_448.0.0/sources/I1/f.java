package I1;

import a1.n;
import y0.AbstractC1506a;
import y0.C1521p;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final int f3234a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3235b;

    public /* synthetic */ f(int i9, long j9, boolean z8) {
        this.f3234a = i9;
        this.f3235b = j9;
    }

    public static f b(n nVar, C1521p c1521p) {
        nVar.t(c1521p.f17717a, 0, 8, false);
        c1521p.J(0);
        return new f(c1521p.k(), c1521p.o(), false);
    }

    public boolean a() {
        int i9 = this.f3234a;
        return i9 == 0 || i9 == 1;
    }

    public f(int i9, long j9) {
        AbstractC1506a.c(j9 >= 0);
        this.f3234a = i9;
        this.f3235b = j9;
    }
}
