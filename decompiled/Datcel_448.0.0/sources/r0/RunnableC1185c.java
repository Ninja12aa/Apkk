package r0;

import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import java.util.concurrent.ScheduledExecutorService;
import l5.g;
import q0.C1151a;
import s3.d;
import t3.l;
import t3.m;
import t3.n;
import v6.C1396b;
import v6.i;

/* renamed from: r0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1185c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15663a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15664b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15665c;

    public /* synthetic */ RunnableC1185c(Runnable runnable, Object obj, int i9) {
        this.f15663a = i9;
        this.f15665c = runnable;
        this.f15664b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15663a) {
            case 0:
                RunnableC1183a runnableC1183a = (RunnableC1183a) this.f15665c;
                Object obj = this.f15664b;
                if (runnableC1183a.f15659c.get()) {
                    d dVar = runnableC1183a.f15661e;
                    if (dVar.f16008h == runnableC1183a) {
                        SystemClock.uptimeMillis();
                        dVar.f16008h = null;
                        dVar.b();
                    }
                } else {
                    d dVar2 = runnableC1183a.f15661e;
                    if (dVar2.f16007g != runnableC1183a) {
                        if (dVar2.f16008h == runnableC1183a) {
                            SystemClock.uptimeMillis();
                            dVar2.f16008h = null;
                            dVar2.b();
                        }
                    } else if (!dVar2.f16003c) {
                        SystemClock.uptimeMillis();
                        dVar2.f16007g = null;
                        C1151a c1151a = dVar2.f16001a;
                        if (c1151a != null) {
                            if (Looper.myLooper() == Looper.getMainLooper()) {
                                c1151a.j(obj);
                            } else {
                                c1151a.h(obj);
                            }
                        }
                    }
                }
                runnableC1183a.f15658b = 3;
                return;
            case 1:
                m mVar = (m) this.f15664b;
                IBinder iBinder = (IBinder) this.f15665c;
                synchronized (mVar) {
                    if (iBinder == null) {
                        mVar.a("Null service connection");
                    } else {
                        try {
                            mVar.f16287c = new g(iBinder);
                            mVar.f16285a = 2;
                            ((ScheduledExecutorService) mVar.f16290f.f16300d).execute(new l(mVar, 0));
                        } catch (RemoteException e9) {
                            mVar.a(e9.getMessage());
                        }
                    }
                }
                return;
            case 2:
                m mVar2 = (m) this.f15664b;
                int i9 = ((n) this.f15665c).f16291a;
                synchronized (mVar2) {
                    n nVar = (n) mVar2.f16289e.get(i9);
                    if (nVar != null) {
                        Log.w("MessengerIpcClient", "Timing out request: " + i9);
                        mVar2.f16289e.remove(i9);
                        nVar.b(new E0.l("Timed out waiting for response", null));
                        mVar2.c();
                    }
                }
                return;
            case 3:
                ((v6.c) ((C1396b) this.f15665c).f17142c).f17150u.u((byte[]) this.f15664b);
                return;
            case 4:
                ((v6.g) ((C1396b) this.f15665c).f17142c).f17168t.u((byte[]) this.f15664b);
                return;
            case 5:
                ((i) ((C1396b) this.f15665c).f17142c).f17182u.u((byte[]) this.f15664b);
                return;
            default:
                ((v6.m) ((C1396b) this.f15665c).f17142c).f17209y.u((byte[]) this.f15664b);
                return;
        }
    }

    public /* synthetic */ RunnableC1185c(m mVar, Object obj, int i9) {
        this.f15663a = i9;
        this.f15664b = mVar;
        this.f15665c = obj;
    }
}
