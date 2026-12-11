package C0;

import f5.InterfaceC1329e;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class A0 implements InterfaceC0049f0 {

    /* renamed from: a, reason: collision with root package name */
    public final k5.d f487a = new k5.d();

    /* renamed from: b, reason: collision with root package name */
    public final J3.c f488b = new J3.c(12);

    /* renamed from: c, reason: collision with root package name */
    public final C0065w f489c = new C0065w(new z0(2, null));

    public A0(String str) {
    }

    @Override // C0.InterfaceC0049f0
    public final Object a(K4.c cVar) {
        return new Integer(((AtomicInteger) this.f488b.f2167T).get());
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0054, code lost:
    
        if (r9.d(r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // C0.InterfaceC0049f0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(R4.l r8, K4.c r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof C0.x0
            if (r0 == 0) goto L13
            r0 = r9
            C0.x0 r0 = (C0.x0) r0
            int r1 = r0.f752W
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f752W = r1
            goto L18
        L13:
            C0.x0 r0 = new C0.x0
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f750U
            J4.a r1 = J4.a.f2168S
            int r2 = r0.f752W
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L45
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r8 = r0.f748S
            k5.a r8 = (k5.a) r8
            X2.AbstractC0323t.b(r9)     // Catch: java.lang.Throwable -> L2f
            goto L67
        L2f:
            r9 = move-exception
            goto L71
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L39:
            k5.d r8 = r0.f749T
            java.lang.Object r2 = r0.f748S
            R4.l r2 = (R4.l) r2
            X2.AbstractC0323t.b(r9)
            r9 = r8
            r8 = r2
            goto L57
        L45:
            X2.AbstractC0323t.b(r9)
            r0.f748S = r8
            k5.d r9 = r7.f487a
            r0.f749T = r9
            r0.f752W = r4
            java.lang.Object r2 = r9.d(r0)
            if (r2 != r1) goto L57
            goto L63
        L57:
            r0.f748S = r9     // Catch: java.lang.Throwable -> L6d
            r0.f749T = r5     // Catch: java.lang.Throwable -> L6d
            r0.f752W = r3     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r8 = r8.invoke(r0)     // Catch: java.lang.Throwable -> L6d
            if (r8 != r1) goto L64
        L63:
            return r1
        L64:
            r6 = r9
            r9 = r8
            r8 = r6
        L67:
            k5.d r8 = (k5.d) r8
            r8.f(r5)
            return r9
        L6d:
            r8 = move-exception
            r6 = r9
            r9 = r8
            r8 = r6
        L71:
            k5.d r8 = (k5.d) r8
            r8.f(r5)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.A0.b(R4.l, K4.c):java.lang.Object");
    }

    @Override // C0.InterfaceC0049f0
    public final InterfaceC1329e c() {
        return this.f489c;
    }

    @Override // C0.InterfaceC0049f0
    public final Object d(S s6) {
        return new Integer(((AtomicInteger) this.f488b.f2167T).incrementAndGet());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // C0.InterfaceC0049f0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(R4.p r7, K4.c r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof C0.y0
            if (r0 == 0) goto L13
            r0 = r8
            C0.y0 r0 = (C0.y0) r0
            int r1 = r0.f762W
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f762W = r1
            goto L18
        L13:
            C0.y0 r0 = new C0.y0
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f760U
            J4.a r1 = J4.a.f2168S
            int r2 = r0.f762W
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            boolean r7 = r0.f759T
            k5.d r0 = r0.f758S
            X2.AbstractC0323t.b(r8)     // Catch: java.lang.Throwable -> L2c
            goto L53
        L2c:
            r8 = move-exception
            goto L5d
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            X2.AbstractC0323t.b(r8)
            k5.d r8 = r6.f487a
            boolean r2 = r8.e()
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L59
            r0.f758S = r8     // Catch: java.lang.Throwable -> L59
            r0.f759T = r2     // Catch: java.lang.Throwable -> L59
            r0.f762W = r3     // Catch: java.lang.Throwable -> L59
            java.lang.Object r7 = r7.invoke(r5, r0)     // Catch: java.lang.Throwable -> L59
            if (r7 != r1) goto L50
            return r1
        L50:
            r0 = r8
            r8 = r7
            r7 = r2
        L53:
            if (r7 == 0) goto L58
            r0.f(r4)
        L58:
            return r8
        L59:
            r7 = move-exception
            r0 = r8
            r8 = r7
            r7 = r2
        L5d:
            if (r7 == 0) goto L62
            r0.f(r4)
        L62:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.A0.e(R4.p, K4.c):java.lang.Object");
    }
}
