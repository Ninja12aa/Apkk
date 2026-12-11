package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import r3.InterfaceC1720y;

/* renamed from: com.google.android.gms.internal.measurement.t7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0963t7 implements InterfaceC1720y {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f7581S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ C0981v7 f7582T;

    public /* synthetic */ C0963t7(C0981v7 c0981v7, int i5) {
        this.f7581S = i5;
        this.f7582T = c0981v7;
    }

    @Override // r3.InterfaceC1720y
    public final ListenableFuture call() {
        ListenableFuture a3;
        C0981v7 c0981v7 = this.f7582T;
        int i5 = 4;
        switch (this.f7581S) {
            case 0:
                try {
                    return r3.K.d(c0981v7.d((Uri) r3.K.b((ListenableFuture) c0981v7.f7616b)));
                } catch (IOException e6) {
                    m3.g gVar = (m3.g) c0981v7.f7621g;
                    gVar.getClass();
                    if ((e6 instanceof C0830f7) || (e6.getCause() instanceof C0830f7)) {
                        return r3.K.c(e6);
                    }
                    C0999x7 c0999x7 = (C0999x7) gVar.f10925S;
                    c0999x7.getClass();
                    boolean z2 = e6.getCause() instanceof C0974v0;
                    r3.X x6 = (r3.X) c0981v7.f7619e;
                    if (z2) {
                        r3.N d4 = r3.K.d(c0999x7.f7664a);
                        C0954s7 c0954s7 = new C0954s7(c0981v7, 2);
                        int i6 = X7.f7196a;
                        a3 = r3.K.a(r3.K.g(d4, new B6(i5, I7.a(), c0954s7), x6), IOException.class, new C0918o6(5, e6), r3.C.f11609S);
                    } else {
                        a3 = r3.K.c(e6);
                    }
                    C0954s7 c0954s72 = new C0954s7(c0981v7, 1);
                    int i7 = X7.f7196a;
                    return r3.K.g(a3, new B6(i5, I7.a(), c0954s72), x6);
                }
            default:
                C0954s7 c0954s73 = new C0954s7(c0981v7, 3);
                int i8 = X7.f7196a;
                return r3.K.e(r3.K.g((ListenableFuture) c0981v7.f7616b, new B6(i5, I7.a(), c0954s73), (r3.X) c0981v7.f7619e));
        }
    }
}
