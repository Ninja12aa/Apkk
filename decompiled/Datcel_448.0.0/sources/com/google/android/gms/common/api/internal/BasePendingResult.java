package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.s;
import com.google.android.gms.common.internal.InterfaceC0579n;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

@KeepName
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends com.google.android.gms.common.api.s> extends com.google.android.gms.common.api.q {
    static final ThreadLocal zaa = new E4.b(8);
    public static final /* synthetic */ int zad = 0;

    @KeepName
    private U resultGuardian;
    protected final HandlerC0546e zab;
    protected final WeakReference zac;
    private com.google.android.gms.common.api.t zah;
    private com.google.android.gms.common.api.s zaj;
    private Status zak;
    private volatile boolean zal;
    private boolean zam;
    private boolean zan;
    private InterfaceC0579n zao;
    private volatile L zap;
    private final Object zae = new Object();
    private final CountDownLatch zaf = new CountDownLatch(1);
    private final ArrayList zag = new ArrayList();
    private final AtomicReference zai = new AtomicReference();
    private boolean zaq = false;

    public BasePendingResult(com.google.android.gms.common.api.o oVar) {
        this.zab = new HandlerC0546e(oVar != null ? ((C) oVar).f9999b.getLooper() : Looper.getMainLooper());
        this.zac = new WeakReference(oVar);
    }

    public static void zal(com.google.android.gms.common.api.s sVar) {
    }

    public final com.google.android.gms.common.api.s a() {
        com.google.android.gms.common.api.s sVar;
        synchronized (this.zae) {
            com.google.android.gms.common.internal.D.i("Result has already been consumed.", !this.zal);
            com.google.android.gms.common.internal.D.i("Result is not ready.", isReady());
            sVar = this.zaj;
            this.zaj = null;
            this.zah = null;
            this.zal = true;
        }
        if (this.zai.getAndSet(null) != null) {
            throw new ClassCastException();
        }
        com.google.android.gms.common.internal.D.g(sVar);
        return sVar;
    }

    public final void addStatusListener(com.google.android.gms.common.api.p pVar) {
        com.google.android.gms.common.internal.D.a("Callback cannot be null.", pVar != null);
        synchronized (this.zae) {
            try {
                if (isReady()) {
                    pVar.a(this.zak);
                } else {
                    this.zag.add(pVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final R await() {
        com.google.android.gms.common.internal.D.f("await must not be called on the UI thread");
        com.google.android.gms.common.internal.D.i("Result has already been consumed", !this.zal);
        com.google.android.gms.common.internal.D.i("Cannot await if then() has been called.", this.zap == null);
        try {
            this.zaf.await();
        } catch (InterruptedException unused) {
            forceFailureUnlessReady(Status.f9975f);
        }
        com.google.android.gms.common.internal.D.i("Result is not ready.", isReady());
        return (R) a();
    }

    public final void b(com.google.android.gms.common.api.s sVar) {
        this.zaj = sVar;
        this.zak = sVar.getStatus();
        this.zaf.countDown();
        if (this.zam) {
            this.zah = null;
        } else {
            com.google.android.gms.common.api.t tVar = this.zah;
            if (tVar != null) {
                HandlerC0546e handlerC0546e = this.zab;
                handlerC0546e.removeMessages(2);
                handlerC0546e.a(tVar, a());
            }
        }
        ArrayList arrayList = this.zag;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((com.google.android.gms.common.api.p) arrayList.get(i9)).a(this.zak);
        }
        arrayList.clear();
    }

    public void cancel() {
        synchronized (this.zae) {
            try {
                if (!this.zam && !this.zal) {
                    zal(this.zaj);
                    this.zam = true;
                    b(createFailedResult(Status.f9978v));
                }
            } finally {
            }
        }
    }

    public abstract com.google.android.gms.common.api.s createFailedResult(Status status);

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public final void forceFailureUnlessReady(Status status) {
        synchronized (this.zae) {
            try {
                if (!isReady()) {
                    setResult(createFailedResult(status));
                    this.zan = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean isCanceled() {
        boolean z8;
        synchronized (this.zae) {
            z8 = this.zam;
        }
        return z8;
    }

    public final boolean isReady() {
        return this.zaf.getCount() == 0;
    }

    public final void setCancelToken(InterfaceC0579n interfaceC0579n) {
        synchronized (this.zae) {
        }
    }

    public final void setResult(R r9) {
        synchronized (this.zae) {
            try {
                if (this.zan || this.zam) {
                    zal(r9);
                    return;
                }
                isReady();
                com.google.android.gms.common.internal.D.i("Results have already been set", !isReady());
                com.google.android.gms.common.internal.D.i("Result has already been consumed", !this.zal);
                b(r9);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setResultCallback(com.google.android.gms.common.api.t tVar) {
        synchronized (this.zae) {
            try {
                if (tVar == null) {
                    this.zah = null;
                    return;
                }
                boolean z8 = true;
                com.google.android.gms.common.internal.D.i("Result has already been consumed.", !this.zal);
                if (this.zap != null) {
                    z8 = false;
                }
                com.google.android.gms.common.internal.D.i("Cannot set callbacks if then() has been called.", z8);
                if (isCanceled()) {
                    return;
                }
                if (isReady()) {
                    this.zab.a(tVar, a());
                } else {
                    this.zah = tVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final <S extends com.google.android.gms.common.api.s> com.google.android.gms.common.api.v then(com.google.android.gms.common.api.u uVar) {
        L l;
        com.google.android.gms.common.internal.D.i("Result has already been consumed.", !this.zal);
        synchronized (this.zae) {
            try {
                com.google.android.gms.common.internal.D.i("Cannot call then() twice.", this.zap == null);
                com.google.android.gms.common.internal.D.i("Cannot call then() if callbacks are set.", this.zah == null);
                com.google.android.gms.common.internal.D.i("Cannot call then() if result was canceled.", !this.zam);
                this.zaq = true;
                this.zap = new L(this.zac);
                L l8 = this.zap;
                synchronized (l8.f10022b) {
                    l = new L(l8.f10023c);
                    l8.f10021a = l;
                }
                if (isReady()) {
                    this.zab.a(this.zap, a());
                } else {
                    this.zah = this.zap;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return l;
    }

    public final boolean zaj() {
        boolean isCanceled;
        synchronized (this.zae) {
            try {
                if (((com.google.android.gms.common.api.o) this.zac.get()) != null) {
                    if (!this.zaq) {
                    }
                    isCanceled = isCanceled();
                }
                cancel();
                isCanceled = isCanceled();
            } catch (Throwable th) {
                throw th;
            }
        }
        return isCanceled;
    }

    public final void zak() {
        boolean z8 = true;
        if (!this.zaq && !((Boolean) zaa.get()).booleanValue()) {
            z8 = false;
        }
        this.zaq = z8;
    }

    public final /* synthetic */ com.google.android.gms.common.api.s zam() {
        return this.zaj;
    }

    public final void zan(M m) {
        this.zai.set(m);
    }

    @Override // com.google.android.gms.common.api.q
    public final R await(long j9, TimeUnit timeUnit) {
        if (j9 > 0) {
            com.google.android.gms.common.internal.D.f("await must not be called on the UI thread when time is greater than zero.");
        }
        com.google.android.gms.common.internal.D.i("Result has already been consumed.", !this.zal);
        com.google.android.gms.common.internal.D.i("Cannot await if then() has been called.", this.zap == null);
        try {
            if (!this.zaf.await(j9, timeUnit)) {
                forceFailureUnlessReady(Status.f9977u);
            }
        } catch (InterruptedException unused) {
            forceFailureUnlessReady(Status.f9975f);
        }
        com.google.android.gms.common.internal.D.i("Result is not ready.", isReady());
        return (R) a();
    }

    public final void setResultCallback(com.google.android.gms.common.api.t tVar, long j9, TimeUnit timeUnit) {
        synchronized (this.zae) {
            try {
                if (tVar == null) {
                    this.zah = null;
                    return;
                }
                boolean z8 = true;
                com.google.android.gms.common.internal.D.i("Result has already been consumed.", !this.zal);
                if (this.zap != null) {
                    z8 = false;
                }
                com.google.android.gms.common.internal.D.i("Cannot set callbacks if then() has been called.", z8);
                if (isCanceled()) {
                    return;
                }
                if (isReady()) {
                    this.zab.a(tVar, a());
                } else {
                    this.zah = tVar;
                    HandlerC0546e handlerC0546e = this.zab;
                    handlerC0546e.sendMessageDelayed(handlerC0546e.obtainMessage(2, this), timeUnit.toMillis(j9));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
