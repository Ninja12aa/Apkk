package g3;

import java.util.Objects;

/* loaded from: classes.dex */
public final class J0 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ boolean f9186S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ T0 f9187T;

    public J0(T0 t02, boolean z2) {
        this.f9186S = z2;
        Objects.requireNonNull(t02);
        this.f9187T = t02;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
    
        if (r3 != r4) goto L19;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r9 = this;
            g3.T0 r0 = r9.f9187T
            java.lang.Object r1 = r0.f2277S
            g3.q0 r1 = (g3.C1396q0) r1
            boolean r2 = r1.a()
            java.lang.Boolean r3 = r1.q0
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L1a
            java.lang.Boolean r3 = r1.q0
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L1a
            r3 = r5
            goto L1b
        L1a:
            r3 = r4
        L1b:
            boolean r6 = r9.f9186S
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r6)
            r1.q0 = r7
            if (r3 != r6) goto L35
            g3.X r3 = r1.f9713X
            g3.C1396q0.i(r3)
            g3.V r3 = r3.f9403f0
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r6)
            java.lang.String r8 = "Default data collection state already set to"
            r3.b(r7, r8)
        L35:
            boolean r3 = r1.a()
            if (r3 == r2) goto L4e
            boolean r3 = r1.a()
            java.lang.Boolean r7 = r1.q0
            if (r7 == 0) goto L4c
            java.lang.Boolean r7 = r1.q0
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L4c
            r4 = r5
        L4c:
            if (r3 == r4) goto L62
        L4e:
            g3.X r1 = r1.f9713X
            g3.C1396q0.i(r1)
            g3.V r1 = r1.f9400c0
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r6)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.String r4 = "Default data collection is different than actual status"
            r1.c(r3, r4, r2)
        L62:
            r0.U()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.J0.run():void");
    }
}
