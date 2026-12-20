package com.google.android.gms.common.api.internal;

import F5.h;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import p243p5.k;
import p243p5.l;
import p243p5.o;
import p243p5.p;
import p259q5.S0;
import p259q5.T0;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
@KeepName
public abstract class BasePendingResult<R extends o> extends k<R> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final S0 f17126j = new S0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final WeakReference f17128b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public o f17132f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f17133g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f17134h;

    @KeepName
    private T0 resultGuardian;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f17127a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CountDownLatch f17129c = new CountDownLatch(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f17130d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference f17131e = new AtomicReference();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f17135i = false;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static class a<R extends o> extends h {
        public a() {
            this(Looper.getMainLooper());
        }

        public a(@NonNull Looper looper) {
            super(looper);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            int i10 = message.what;
            if (i10 != 1) {
                if (i10 != 2) {
                    Log.wtf("BasePendingResult", p183l7.h.i(new StringBuilder(String.valueOf(i10).length() + 34), "Don't know how to handle message: ", i10), new Exception());
                    return;
                } else {
                    ((BasePendingResult) message.obj).d(Status.f17120g);
                    return;
                }
            }
            Pair pair = (Pair) message.obj;
            p pVar = (p) pair.first;
            o oVar = (o) pair.second;
            try {
                pVar.a(oVar);
            } catch (RuntimeException e10) {
                BasePendingResult.i(oVar);
                throw e10;
            }
        }
    }

    @Deprecated
    public BasePendingResult() {
        new a(Looper.getMainLooper());
        this.f17128b = new WeakReference(null);
    }

    @Deprecated
    public BasePendingResult(@NonNull Looper looper) {
        new a(looper);
        this.f17128b = new WeakReference(null);
    }

    public BasePendingResult(@NonNull a<R> aVar) {
        C3247p.i(aVar, "CallbackHandler must not be null");
        this.f17128b = new WeakReference(null);
    }

    public BasePendingResult(p243p5.h hVar) {
        new a(hVar != null ? hVar.f() : Looper.getMainLooper());
        this.f17128b = new WeakReference(hVar);
    }

    public static void i(o oVar) {
        if (oVar instanceof l) {
            try {
                ((l) oVar).release();
            } catch (RuntimeException e10) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(oVar)), e10);
            }
        }
    }

    public final void b() {
        synchronized (this.f17127a) {
            try {
                if (this.f17133g) {
                    return;
                }
                i(this.f17132f);
                this.f17133g = true;
                g(c(Status.f17121h));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    public abstract Status c(@NonNull Status status);

    @Deprecated
    public final void d(@NonNull Status status) {
        synchronized (this.f17127a) {
            try {
                if (!e()) {
                    a(c(status));
                    this.f17134h = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean e() {
        return this.f17129c.getCount() == 0;
    }

    @Override // p259q5.InterfaceC3187d
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final void a(@NonNull R r10) {
        synchronized (this.f17127a) {
            try {
                if (this.f17134h || this.f17133g) {
                    i(r10);
                    return;
                }
                e();
                C3247p.j("Results have already been set", !e());
                C3247p.j("Result has already been consumed", !false);
                g(r10);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(o oVar) {
        this.f17132f = oVar;
        oVar.q();
        this.f17129c.countDown();
        if (!this.f17133g && (this.f17132f instanceof l)) {
            this.resultGuardian = new T0(this, null);
        }
        ArrayList arrayList = this.f17130d;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((k.a) arrayList.get(i10)).onComplete();
        }
        arrayList.clear();
    }

    public final void h() {
        boolean z10 = true;
        if (!this.f17135i && !((Boolean) f17126j.get()).booleanValue()) {
            z10 = false;
        }
        this.f17135i = z10;
    }
}
