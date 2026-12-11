package g3;

import android.os.RemoteException;

/* renamed from: g3.j1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1376j1 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9611S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ V1 f9612T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C1391o1 f9613U;

    public /* synthetic */ RunnableC1376j1(C1391o1 c1391o1, V1 v1, int i5) {
        this.f9611S = i5;
        this.f9612T = v1;
        this.f9613U = c1391o1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9611S) {
            case 0:
                C1391o1 c1391o1 = this.f9613U;
                J j = c1391o1.f9685V;
                C1396q0 c1396q0 = (C1396q0) c1391o1.f2277S;
                if (j != null) {
                    try {
                        j.m(this.f9612T);
                    } catch (RemoteException e6) {
                        X x6 = c1396q0.f9713X;
                        C1396q0.i(x6);
                        x6.f9395X.b(e6, "Failed to reset data on the service: remote exception");
                    }
                    c1391o1.P();
                    break;
                } else {
                    X x7 = c1396q0.f9713X;
                    C1396q0.i(x7);
                    x7.f9395X.a("Failed to reset data on the service: not connected to service");
                    break;
                }
            case 1:
                C1391o1 c1391o12 = this.f9613U;
                J j6 = c1391o12.f9685V;
                C1396q0 c1396q02 = (C1396q0) c1391o12.f2277S;
                if (j6 == null) {
                    X x8 = c1396q02.f9713X;
                    C1396q0.i(x8);
                    x8.f9398a0.a("Failed to send app backgrounded");
                    break;
                } else {
                    try {
                        j6.v(this.f9612T);
                        c1391o12.P();
                        break;
                    } catch (RemoteException e7) {
                        X x9 = c1396q02.f9713X;
                        C1396q0.i(x9);
                        x9.f9395X.b(e7, "Failed to send app backgrounded to the service");
                        return;
                    }
                }
            default:
                C1391o1 c1391o13 = this.f9613U;
                J j7 = c1391o13.f9685V;
                C1396q0 c1396q03 = (C1396q0) c1391o13.f2277S;
                if (j7 == null) {
                    X x10 = c1396q03.f9713X;
                    C1396q0.i(x10);
                    x10.f9395X.a("Failed to send measurementEnabled to service");
                    break;
                } else {
                    try {
                        j7.D(this.f9612T);
                        c1391o13.P();
                        break;
                    } catch (RemoteException e8) {
                        X x11 = c1396q03.f9713X;
                        C1396q0.i(x11);
                        x11.f9395X.b(e8, "Failed to send measurementEnabled to the service");
                    }
                }
        }
    }
}
