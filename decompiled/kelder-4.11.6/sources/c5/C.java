package c5;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public abstract class C extends j5.i {

    /* renamed from: U, reason: collision with root package name */
    public int f6561U;

    public C(int i5) {
        super(0L, false);
        this.f6561U = i5;
    }

    public abstract I4.f d();

    public Throwable e(Object obj) {
        C0762p c0762p = obj instanceof C0762p ? (C0762p) obj : null;
        if (c0762p != null) {
            return c0762p.f6631a;
        }
        return null;
    }

    public final void g(Throwable th) {
        AbstractC0767v.i(d().getContext(), new F4.g("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0042, code lost:
    
        r4 = (c5.U) r5.f(c5.C0764s.f6636T);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r11 = this;
            I4.f r0 = r11.d()     // Catch: java.lang.Throwable -> L21 c5.A -> L24
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>"
            kotlin.jvm.internal.l.d(r0, r1)     // Catch: java.lang.Throwable -> L21 c5.A -> L24
            h5.g r0 = (h5.g) r0     // Catch: java.lang.Throwable -> L21 c5.A -> L24
            K4.c r1 = r0.f9925W     // Catch: java.lang.Throwable -> L21 c5.A -> L24
            java.lang.Object r0 = r0.f9927Y     // Catch: java.lang.Throwable -> L21 c5.A -> L24
            I4.k r2 = r1.getContext()     // Catch: java.lang.Throwable -> L21 c5.A -> L24
            java.lang.Object r0 = h5.b.n(r2, r0)     // Catch: java.lang.Throwable -> L21 c5.A -> L24
            H0.o r3 = h5.b.f9914d     // Catch: java.lang.Throwable -> L21 c5.A -> L24
            r4 = 0
            if (r0 == r3) goto L27
            c5.n0 r3 = c5.AbstractC0767v.r(r1, r2, r0)     // Catch: java.lang.Throwable -> L21 c5.A -> L24
            goto L28
        L21:
            r0 = move-exception
            goto L8d
        L24:
            r0 = move-exception
            goto L91
        L27:
            r3 = r4
        L28:
            I4.k r5 = r1.getContext()     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r6 = r11.i()     // Catch: java.lang.Throwable -> L4b
            java.lang.Throwable r7 = r11.e(r6)     // Catch: java.lang.Throwable -> L4b
            if (r7 != 0) goto L4d
            int r8 = r11.f6561U     // Catch: java.lang.Throwable -> L4b
            r9 = 1
            if (r8 == r9) goto L40
            r10 = 2
            if (r8 != r10) goto L3f
            goto L40
        L3f:
            r9 = 0
        L40:
            if (r9 == 0) goto L4d
            c5.s r4 = c5.C0764s.f6636T     // Catch: java.lang.Throwable -> L4b
            I4.i r4 = r5.f(r4)     // Catch: java.lang.Throwable -> L4b
            c5.U r4 = (c5.U) r4     // Catch: java.lang.Throwable -> L4b
            goto L4d
        L4b:
            r1 = move-exception
            goto L81
        L4d:
            if (r4 == 0) goto L64
            boolean r5 = r4.a()     // Catch: java.lang.Throwable -> L4b
            if (r5 != 0) goto L64
            java.util.concurrent.CancellationException r4 = r4.n()     // Catch: java.lang.Throwable -> L4b
            r11.c(r4)     // Catch: java.lang.Throwable -> L4b
            F4.i r4 = X2.AbstractC0323t.a(r4)     // Catch: java.lang.Throwable -> L4b
            r1.resumeWith(r4)     // Catch: java.lang.Throwable -> L4b
            goto L75
        L64:
            if (r7 == 0) goto L6e
            F4.i r4 = X2.AbstractC0323t.a(r7)     // Catch: java.lang.Throwable -> L4b
            r1.resumeWith(r4)     // Catch: java.lang.Throwable -> L4b
            goto L75
        L6e:
            java.lang.Object r4 = r11.f(r6)     // Catch: java.lang.Throwable -> L4b
            r1.resumeWith(r4)     // Catch: java.lang.Throwable -> L4b
        L75:
            if (r3 == 0) goto L7d
            boolean r1 = r3.X()     // Catch: java.lang.Throwable -> L21 c5.A -> L24
            if (r1 == 0) goto L9e
        L7d:
            h5.b.g(r2, r0)     // Catch: java.lang.Throwable -> L21 c5.A -> L24
            return
        L81:
            if (r3 == 0) goto L89
            boolean r3 = r3.X()     // Catch: java.lang.Throwable -> L21 c5.A -> L24
            if (r3 == 0) goto L8c
        L89:
            h5.b.g(r2, r0)     // Catch: java.lang.Throwable -> L21 c5.A -> L24
        L8c:
            throw r1     // Catch: java.lang.Throwable -> L21 c5.A -> L24
        L8d:
            r11.g(r0)
            goto L9e
        L91:
            I4.f r1 = r11.d()
            I4.k r1 = r1.getContext()
            java.lang.Throwable r0 = r0.f6559S
            c5.AbstractC0767v.i(r1, r0)
        L9e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c5.C.run():void");
    }

    public void c(CancellationException cancellationException) {
    }

    public Object f(Object obj) {
        return obj;
    }
}
