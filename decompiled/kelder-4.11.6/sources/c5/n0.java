package c5;

/* loaded from: classes.dex */
public final class n0 extends h5.r {

    /* renamed from: W, reason: collision with root package name */
    public final ThreadLocal f6623W;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public n0(I4.f r3, I4.k r4) {
        /*
            r2 = this;
            c5.o0 r0 = c5.o0.f6629S
            I4.i r1 = r4.f(r0)
            if (r1 != 0) goto Ld
            I4.k r0 = r4.m(r0)
            goto Le
        Ld:
            r0 = r4
        Le:
            r2.<init>(r3, r0)
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            r2.f6623W = r0
            I4.k r3 = r3.getContext()
            I4.g r0 = I4.g.f2129S
            I4.i r3 = r3.f(r0)
            boolean r3 = r3 instanceof c5.r
            if (r3 != 0) goto L31
            r3 = 0
            java.lang.Object r3 = h5.b.n(r4, r3)
            h5.b.g(r4, r3)
            r2.Z(r4, r3)
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c5.n0.<init>(I4.f, I4.k):void");
    }

    @Override // h5.r
    public final void W() {
        Y();
    }

    public final boolean X() {
        boolean z2 = this.threadLocalIsSet && this.f6623W.get() == null;
        this.f6623W.remove();
        return !z2;
    }

    public final void Y() {
        if (this.threadLocalIsSet) {
            F4.h hVar = (F4.h) this.f6623W.get();
            if (hVar != null) {
                h5.b.g((I4.k) hVar.f1646S, hVar.f1647T);
            }
            this.f6623W.remove();
        }
    }

    public final void Z(I4.k kVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f6623W.set(new F4.h(kVar, obj));
    }

    @Override // h5.r, c5.c0
    public final void l(Object obj) {
        Y();
        Object m6 = AbstractC0767v.m(obj);
        I4.f fVar = this.f9949V;
        I4.k context = fVar.getContext();
        Object n4 = h5.b.n(context, null);
        n0 r6 = n4 != h5.b.f9914d ? AbstractC0767v.r(fVar, context, n4) : null;
        try {
            fVar.resumeWith(m6);
            if (r6 == null || r6.X()) {
                h5.b.g(context, n4);
            }
        } catch (Throwable th) {
            if (r6 == null || r6.X()) {
                h5.b.g(context, n4);
            }
            throw th;
        }
    }
}
