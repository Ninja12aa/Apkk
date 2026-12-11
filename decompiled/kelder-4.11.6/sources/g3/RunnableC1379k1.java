package g3;

import android.os.RemoteException;
import java.util.Objects;

/* renamed from: g3.k1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1379k1 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9630S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ V1 f9631T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C1391o1 f9632U;

    public RunnableC1379k1(C1391o1 c1391o1, V1 v1, int i5) {
        this.f9630S = i5;
        switch (i5) {
            case 1:
                this.f9631T = v1;
                Objects.requireNonNull(c1391o1);
                this.f9632U = c1391o1;
                break;
            default:
                this.f9631T = v1;
                this.f9632U = c1391o1;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9630S) {
            case 0:
                C1391o1 c1391o1 = this.f9632U;
                J j = c1391o1.f9685V;
                C1396q0 c1396q0 = (C1396q0) c1391o1.f2277S;
                if (j == null) {
                    X x6 = c1396q0.f9713X;
                    C1396q0.i(x6);
                    x6.f9395X.a("Discarding data. Failed to send app launch");
                    break;
                } else {
                    try {
                        V1 v1 = this.f9631T;
                        C1365g c1365g = c1396q0.f9711V;
                        F f6 = G.f9103W0;
                        if (c1365g.N(null, f6)) {
                            c1391o1.U(j, null, v1);
                        }
                        j.o(v1);
                        c1396q0.l().H();
                        c1396q0.f9711V.N(null, f6);
                        c1391o1.U(j, null, v1);
                        c1391o1.P();
                        break;
                    } catch (RemoteException e6) {
                        X x7 = c1396q0.f9713X;
                        C1396q0.i(x7);
                        x7.f9395X.b(e6, "Failed to send app launch to the service");
                        return;
                    }
                }
            default:
                C1391o1 c1391o12 = this.f9632U;
                J j6 = c1391o12.f9685V;
                C1396q0 c1396q02 = (C1396q0) c1391o12.f2277S;
                if (j6 == null) {
                    X x8 = c1396q02.f9713X;
                    C1396q0.i(x8);
                    x8.f9395X.a("Failed to send consent settings to service");
                    break;
                } else {
                    try {
                        j6.B(this.f9631T);
                        c1391o12.P();
                        break;
                    } catch (RemoteException e7) {
                        X x9 = c1396q02.f9713X;
                        C1396q0.i(x9);
                        x9.f9395X.b(e7, "Failed to send consent settings to the service");
                    }
                }
        }
    }
}
