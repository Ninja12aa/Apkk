package kotlinx.coroutines.internal;

import ia.a2;

/* loaded from: classes3.dex */
final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public final r9.g f30342a;

    /* renamed from: b, reason: collision with root package name */
    private final Object[] f30343b;

    /* renamed from: c, reason: collision with root package name */
    private final a2[] f30344c;

    /* renamed from: d, reason: collision with root package name */
    private int f30345d;

    public d0(r9.g gVar, int i10) {
        this.f30342a = gVar;
        this.f30343b = new Object[i10];
        this.f30344c = new a2[i10];
    }

    public final void a(a2 a2Var, Object obj) {
        Object[] objArr = this.f30343b;
        int i10 = this.f30345d;
        objArr[i10] = obj;
        a2[] a2VarArr = this.f30344c;
        this.f30345d = i10 + 1;
        a2VarArr[i10] = a2Var;
    }

    public final void b(r9.g gVar) {
        int length = this.f30344c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i10 = length - 1;
            a2 a2Var = this.f30344c[length];
            aa.k.c(a2Var);
            a2Var.e(gVar, this.f30343b[length]);
            if (i10 < 0) {
                return;
            } else {
                length = i10;
            }
        }
    }
}
