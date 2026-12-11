package e5;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes.dex */
public final class k extends h5.s {

    /* renamed from: e, reason: collision with root package name */
    public final c f8789e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f8790f;

    public k(long j, k kVar, c cVar, int i5) {
        super(j, kVar, i5);
        this.f8789e = cVar;
        this.f8790f = new AtomicReferenceArray(e.f8766b * 2);
    }

    @Override // h5.s
    public final int f() {
        return e.f8766b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0059, code lost:
    
        m(r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x005c, code lost:
    
        if (r0 == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x005e, code lost:
    
        kotlin.jvm.internal.l.c(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0061, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return;
     */
    @Override // h5.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(int r5, I4.k r6) {
        /*
            r4 = this;
            int r6 = e5.e.f8766b
            if (r5 < r6) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 == 0) goto La
            int r5 = r5 - r6
        La:
            java.util.concurrent.atomic.AtomicReferenceArray r6 = r4.f8790f
            int r1 = r5 * 2
            r6.get(r1)
        L11:
            java.lang.Object r6 = r4.k(r5)
            boolean r1 = r6 instanceof c5.p0
            e5.c r2 = r4.f8789e
            r3 = 0
            if (r1 != 0) goto L62
            boolean r1 = r6 instanceof e5.u
            if (r1 == 0) goto L21
            goto L62
        L21:
            H0.o r1 = e5.e.j
            if (r6 == r1) goto L59
            H0.o r1 = e5.e.f8774k
            if (r6 != r1) goto L2a
            goto L59
        L2a:
            H0.o r1 = e5.e.f8771g
            if (r6 == r1) goto L11
            H0.o r1 = e5.e.f8770f
            if (r6 != r1) goto L33
            goto L11
        L33:
            H0.o r5 = e5.e.f8773i
            if (r6 == r5) goto L7c
            H0.o r5 = e5.e.f8768d
            if (r6 != r5) goto L3c
            goto L7c
        L3c:
            H0.o r5 = e5.e.f8775l
            if (r6 != r5) goto L41
            goto L7c
        L41:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "unexpected state: "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L59:
            r4.m(r5, r3)
            if (r0 == 0) goto L7c
            kotlin.jvm.internal.l.c(r2)
            return
        L62:
            if (r0 == 0) goto L67
            H0.o r1 = e5.e.j
            goto L69
        L67:
            H0.o r1 = e5.e.f8774k
        L69:
            boolean r6 = r4.j(r5, r6, r1)
            if (r6 == 0) goto L11
            r4.m(r5, r3)
            r6 = r0 ^ 1
            r4.l(r5, r6)
            if (r0 == 0) goto L7c
            kotlin.jvm.internal.l.c(r2)
        L7c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e5.k.g(int, I4.k):void");
    }

    public final boolean j(int i5, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.f8790f;
        int i6 = (i5 * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i6, obj, obj2)) {
            if (atomicReferenceArray.get(i6) != obj) {
                return false;
            }
        }
        return true;
    }

    public final Object k(int i5) {
        return this.f8790f.get((i5 * 2) + 1);
    }

    public final void l(int i5, boolean z2) {
        if (z2) {
            c cVar = this.f8789e;
            kotlin.jvm.internal.l.c(cVar);
            cVar.C((this.f9951c * e.f8766b) + i5);
        }
        h();
    }

    public final void m(int i5, Object obj) {
        this.f8790f.set(i5 * 2, obj);
    }

    public final void n(int i5, H0.o oVar) {
        this.f8790f.set((i5 * 2) + 1, oVar);
    }
}
