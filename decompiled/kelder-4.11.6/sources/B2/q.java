package B2;

import B.InterfaceC0021i0;
import D.W0;
import V.C0185a;
import X2.P3;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.util.Range;
import android.util.SparseIntArray;
import com.google.android.gms.internal.measurement.B6;
import com.google.android.gms.internal.measurement.H5;
import com.google.android.gms.internal.measurement.I7;
import com.google.android.gms.internal.measurement.M;
import com.google.android.gms.internal.measurement.X7;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import k0.WindowOnFrameMetricsAvailableListenerC1483d;
import k3.C1504q;
import r3.C;
import r3.InterfaceC1720y;
import r3.K;
import u.o0;

/* loaded from: classes.dex */
public class q implements v0.d, InterfaceC1720y {

    /* renamed from: W, reason: collision with root package name */
    public static q f370W;

    /* renamed from: X, reason: collision with root package name */
    public static HandlerThread f371X;

    /* renamed from: Y, reason: collision with root package name */
    public static Handler f372Y;

    /* renamed from: S, reason: collision with root package name */
    public int f373S;

    /* renamed from: T, reason: collision with root package name */
    public Object f374T;

    /* renamed from: U, reason: collision with root package name */
    public final Object f375U;

    /* renamed from: V, reason: collision with root package name */
    public Object f376V;

    public /* synthetic */ q(B6 b6, M m6, int i5, ArrayList arrayList) {
        this.f374T = b6;
        this.f375U = m6;
        this.f373S = i5;
        this.f376V = arrayList;
    }

    public static synchronized q d(Context context) {
        q qVar;
        synchronized (q.class) {
            try {
                if (f370W == null) {
                    f370W = new q(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new M2.a("MessengerIpcClient"))));
                }
                qVar = f370W;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qVar;
    }

    public Object a() {
        Object removeLast;
        synchronized (this.f375U) {
            removeLast = ((ArrayDeque) this.f374T).removeLast();
        }
        return removeLast;
    }

    public void b(Object obj) {
        Object a3;
        synchronized (this.f375U) {
            try {
                a3 = ((ArrayDeque) this.f374T).size() >= this.f373S ? a() : null;
                ((ArrayDeque) this.f374T).addFirst(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (((com.google.firebase.c) this.f376V) == null || a3 == null) {
            return;
        }
        ((InterfaceC0021i0) a3).close();
    }

    public boolean c() {
        boolean isEmpty;
        synchronized (this.f375U) {
            isEmpty = ((ArrayDeque) this.f374T).isEmpty();
        }
        return isEmpty;
    }

    @Override // r3.InterfaceC1720y
    public ListenableFuture call() {
        int i5 = 1;
        B6 b6 = (B6) this.f374T;
        b6.getClass();
        ListenableFuture d4 = K.d((M) this.f375U);
        for (int i6 = 0; i6 < this.f373S; i6++) {
            if (((Boolean) K.b((Future) ((ArrayList) this.f376V).get(i6))).booleanValue()) {
                if (((n3.h) b6.f6753b).get(i6) != null) {
                    throw new ClassCastException();
                }
                H5 h52 = new H5(i5);
                int i7 = X7.f7196a;
                d4 = K.g(d4, new B6(4, I7.a(), h52), C.f11609S);
            }
        }
        return d4;
    }

    public synchronized C1504q e(p pVar) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Queueing ".concat(pVar.toString()));
            }
            if (!((o) this.f376V).d(pVar)) {
                o oVar = new o(this);
                this.f376V = oVar;
                oVar.d(pVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return pVar.f366b.f10495a;
    }

    @Override // v0.d
    public Object get() {
        Range range = ((C0185a) this.f375U).f3324a;
        B5.a.b("AudioEncCfgDefaultRslvr", "Using fallback AUDIO bitrate");
        Y.i iVar = (Y.i) this.f376V;
        int c6 = P3.c(156000, iVar.f4093c, 2, iVar.f4092b, 48000, range);
        o0 o0Var = new o0();
        o0Var.f12062b = -1;
        o0Var.f12061a = (String) this.f374T;
        o0Var.f12062b = Integer.valueOf(this.f373S);
        o0Var.f12063c = W0.f1008S;
        o0Var.f12066f = Integer.valueOf(iVar.f4093c);
        o0Var.f12065e = Integer.valueOf(iVar.f4092b);
        o0Var.f12064d = Integer.valueOf(c6);
        return o0Var.b();
    }

    public q(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f376V = new o(this);
        this.f373S = 1;
        this.f375U = scheduledExecutorService;
        this.f374T = context.getApplicationContext();
    }

    public q(int i5, com.google.firebase.c cVar) {
        this.f375U = new Object();
        this.f373S = i5;
        this.f374T = new ArrayDeque(i5);
        this.f376V = cVar;
    }

    public q(String str, int i5, C0185a c0185a, Y.i iVar) {
        this.f374T = str;
        this.f373S = i5;
        this.f375U = c0185a;
        this.f376V = iVar;
    }

    public q() {
        this.f374T = new SparseIntArray[9];
        this.f375U = new ArrayList();
        this.f376V = new WindowOnFrameMetricsAvailableListenerC1483d(this);
        this.f373S = 1;
    }
}
