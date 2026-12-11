package g3;

import android.os.RemoteException;

/* renamed from: g3.m1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1385m1 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9656S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ C1391o1 f9657T;

    public /* synthetic */ RunnableC1385m1(C1391o1 c1391o1, int i5) {
        this.f9656S = i5;
        this.f9657T = c1391o1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9656S) {
            case 0:
                this.f9657T.I();
                break;
            case 1:
                C1391o1 c1391o1 = this.f9657T;
                J j = c1391o1.f9685V;
                C1396q0 c1396q0 = (C1396q0) c1391o1.f2277S;
                if (j == null) {
                    X x6 = c1396q0.f9713X;
                    C1396q0.i(x6);
                    x6.f9395X.a("Failed to send Dma consent settings to service");
                    break;
                } else {
                    try {
                        j.E(c1391o1.S(false));
                        c1391o1.P();
                        break;
                    } catch (RemoteException e6) {
                        X x7 = c1396q0.f9713X;
                        C1396q0.i(x7);
                        x7.f9395X.b(e6, "Failed to send Dma consent settings to the service");
                        return;
                    }
                }
            default:
                C1391o1 c1391o12 = this.f9657T;
                J j6 = c1391o12.f9685V;
                C1396q0 c1396q02 = (C1396q0) c1391o12.f2277S;
                if (j6 == null) {
                    X x8 = c1396q02.f9713X;
                    C1396q0.i(x8);
                    x8.f9395X.a("Failed to send storage consent settings to service");
                    break;
                } else {
                    try {
                        j6.j(c1391o12.S(false));
                        c1391o12.P();
                        break;
                    } catch (RemoteException e7) {
                        X x9 = c1396q02.f9713X;
                        C1396q0.i(x9);
                        x9.f9395X.b(e7, "Failed to send storage consent settings to the service");
                    }
                }
        }
    }
}
