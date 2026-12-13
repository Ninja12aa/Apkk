package V0;

import C0.u0;
import v0.C1372o;
import x4.AbstractC1441B;

/* loaded from: classes.dex */
public final class h implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f6953a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f6954b;

    public h(C1372o c1372o, int i9) {
        this.f6953a = (c1372o.f16963e & 1) != 0;
        this.f6954b = u0.p(i9, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        h hVar = (h) obj;
        return AbstractC1441B.f17481a.c(this.f6954b, hVar.f6954b).c(this.f6953a, hVar.f6953a).e();
    }
}
