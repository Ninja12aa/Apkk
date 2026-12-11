package F2;

import android.accounts.Account;
import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: F2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0133i extends AbstractC0129e implements D2.c {

    /* renamed from: z, reason: collision with root package name */
    public final Set f1580z;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AbstractC0133i(android.content.Context r10, android.os.Looper r11, int r12, u.o0 r13, D2.h r14, D2.i r15) {
        /*
            r9 = this;
            F2.O r3 = F2.O.a(r10)
            C2.f r4 = C2.f.f819e
            F2.C.h(r14)
            F2.C.h(r15)
            F2.o r6 = new F2.o
            r6.<init>(r14)
            F2.o r7 = new F2.o
            r7.<init>(r15)
            java.lang.Object r14 = r13.f12064d
            r8 = r14
            java.lang.String r8 = (java.lang.String) r8
            r0 = r9
            r1 = r10
            r2 = r11
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r10 = r13.f12062b
            java.util.Set r10 = (java.util.Set) r10
            java.util.Iterator r11 = r10.iterator()
        L2a:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L45
            java.lang.Object r12 = r11.next()
            com.google.android.gms.common.api.Scope r12 = (com.google.android.gms.common.api.Scope) r12
            boolean r12 = r10.contains(r12)
            if (r12 == 0) goto L3d
            goto L2a
        L3d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Expanding scopes is not permitted, use implied scopes instead"
            r10.<init>(r11)
            throw r10
        L45:
            r0.f1580z = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: F2.AbstractC0133i.<init>(android.content.Context, android.os.Looper, int, u.o0, D2.h, D2.i):void");
    }

    @Override // F2.AbstractC0129e
    public final Account g() {
        return null;
    }

    @Override // F2.AbstractC0129e
    public final Executor j() {
        return null;
    }

    @Override // F2.AbstractC0129e
    public final Set m() {
        return this.f1580z;
    }
}
