package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ICancelToken;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@KeepForSdk
@KeepName
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends Result> extends PendingResult {

    /* renamed from: o */
    static final ThreadLocal f7091o = new f1();

    /* renamed from: b */
    protected final a f7093b;

    /* renamed from: c */
    protected final WeakReference f7094c;

    /* renamed from: f */
    private ResultCallback f7097f;

    /* renamed from: h */
    private Result f7099h;

    /* renamed from: i */
    private Status f7100i;

    /* renamed from: j */
    private volatile boolean f7101j;

    /* renamed from: k */
    private boolean f7102k;

    /* renamed from: l */
    private boolean f7103l;

    /* renamed from: m */
    private ICancelToken f7104m;

    @KeepName
    private g1 mResultGuardian;

    /* renamed from: a */
    private final Object f7092a = new Object();

    /* renamed from: d */
    private final CountDownLatch f7095d = new CountDownLatch(1);

    /* renamed from: e */
    private final ArrayList f7096e = new ArrayList();

    /* renamed from: g */
    private final AtomicReference f7098g = new AtomicReference();

    /* renamed from: n */
    private boolean f7105n = false;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a extends f2.l {
        public a(Looper looper) {
            super(looper);
        }

        public final void a(ResultCallback resultCallback, Result result) {
            ThreadLocal threadLocal = BasePendingResult.f7091o;
            sendMessage(obtainMessage(1, new Pair((ResultCallback) t1.e.m(resultCallback), result)));
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i6 = message.what;
            if (i6 != 1) {
                if (i6 != 2) {
                    Log.wtf("BasePendingResult", "Don't know how to handle message: " + i6, new Exception());
                    return;
                }
                ((BasePendingResult) message.obj).f(Status.f7063l);
                return;
            }
            Pair pair = (Pair) message.obj;
            ResultCallback resultCallback = (ResultCallback) pair.first;
            Result result = (Result) pair.second;
            try {
                resultCallback.a(result);
            } catch (RuntimeException e6) {
                BasePendingResult.n(result);
                throw e6;
            }
        }
    }

    public BasePendingResult(GoogleApiClient googleApiClient) {
        Looper mainLooper;
        if (googleApiClient != null) {
            mainLooper = googleApiClient.g();
        } else {
            mainLooper = Looper.getMainLooper();
        }
        this.f7093b = new a(mainLooper);
        this.f7094c = new WeakReference(googleApiClient);
    }

    private final Result j() {
        Result result;
        synchronized (this.f7092a) {
            t1.e.r(!this.f7101j, "Result has already been consumed.");
            t1.e.r(h(), "Result is not ready.");
            result = this.f7099h;
            this.f7099h = null;
            this.f7097f = null;
            this.f7101j = true;
        }
        t0 t0Var = (t0) this.f7098g.getAndSet(null);
        if (t0Var != null) {
            t0Var.f7279a.f7282a.remove(this);
        }
        return (Result) t1.e.m(result);
    }

    private final void k(Result result) {
        this.f7099h = result;
        this.f7100i = result.d0();
        this.f7104m = null;
        this.f7095d.countDown();
        if (this.f7102k) {
            this.f7097f = null;
        } else {
            ResultCallback resultCallback = this.f7097f;
            if (resultCallback == null) {
                if (this.f7099h instanceof Releasable) {
                    this.mResultGuardian = new g1(this, null);
                }
            } else {
                this.f7093b.removeMessages(2);
                this.f7093b.a(resultCallback, j());
            }
        }
        ArrayList arrayList = this.f7096e;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((PendingResult.StatusListener) arrayList.get(i6)).a(this.f7100i);
        }
        this.f7096e.clear();
    }

    public static void n(Result result) {
        if (result instanceof Releasable) {
            try {
                ((Releasable) result).a();
            } catch (RuntimeException e6) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(result)), e6);
            }
        }
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public final void c(PendingResult.StatusListener statusListener) {
        boolean z6;
        if (statusListener != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        t1.e.b(z6, "Callback cannot be null.");
        synchronized (this.f7092a) {
            try {
                if (h()) {
                    statusListener.a(this.f7100i);
                } else {
                    this.f7096e.add(statusListener);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d() {
        synchronized (this.f7092a) {
            if (!this.f7102k && !this.f7101j) {
                ICancelToken iCancelToken = this.f7104m;
                if (iCancelToken != null) {
                    try {
                        iCancelToken.cancel();
                    } catch (RemoteException unused) {
                    }
                }
                n(this.f7099h);
                this.f7102k = true;
                k(e(Status.f7064m));
            }
        }
    }

    public abstract Result e(Status status);

    public final void f(Status status) {
        synchronized (this.f7092a) {
            try {
                if (!h()) {
                    i(e(status));
                    this.f7103l = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean g() {
        boolean z6;
        synchronized (this.f7092a) {
            z6 = this.f7102k;
        }
        return z6;
    }

    public final boolean h() {
        if (this.f7095d.getCount() == 0) {
            return true;
        }
        return false;
    }

    public final void i(Result result) {
        synchronized (this.f7092a) {
            try {
                if (!this.f7103l && !this.f7102k) {
                    h();
                    t1.e.r(!h(), "Results have already been set");
                    t1.e.r(!this.f7101j, "Result has already been consumed");
                    k(result);
                    return;
                }
                n(result);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m() {
        boolean z6 = true;
        if (!this.f7105n && !((Boolean) f7091o.get()).booleanValue()) {
            z6 = false;
        }
        this.f7105n = z6;
    }

    public final boolean o() {
        boolean g6;
        synchronized (this.f7092a) {
            try {
                if (((GoogleApiClient) this.f7094c.get()) != null) {
                    if (!this.f7105n) {
                    }
                    g6 = g();
                }
                d();
                g6 = g();
            } catch (Throwable th) {
                throw th;
            }
        }
        return g6;
    }

    public final void p(t0 t0Var) {
        this.f7098g.set(t0Var);
    }
}
