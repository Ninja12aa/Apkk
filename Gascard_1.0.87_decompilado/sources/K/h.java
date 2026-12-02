package K;

import B0.P;
import O3.B;
import P5.AbstractC0603x;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Typeface;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.widget.ProgressBar;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.common.api.GoogleApiActivity;
import f5.C0984g;
import io.sentry.util.q;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;
import k4.C1373a;
import n.C1421g;
import n.C1427j;
import q2.C1560d;
import u2.C1799I;
import u2.InterfaceC1812k;
import u2.r;
import v2.o;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f1609H;

    /* renamed from: L, reason: collision with root package name */
    public Object f1610L;

    /* renamed from: M, reason: collision with root package name */
    public final Object f1611M;

    public /* synthetic */ h(Object obj, int i6, Object obj2) {
        this.f1609H = i6;
        this.f1610L = obj;
        this.f1611M = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object, u2.i] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object, u2.i] */
    private final void a() {
        if (((r) this.f1611M).f13548L) {
            s2.b bVar = ((C1799I) this.f1610L).f13502b;
            boolean z3 = false;
            if (bVar.f12765L != 0 && bVar.f12766M != null) {
                r rVar = (r) this.f1611M;
                ?? r42 = rVar.f13547H;
                Activity a6 = rVar.a();
                PendingIntent pendingIntent = bVar.f12766M;
                v.g(pendingIntent);
                int i6 = ((C1799I) this.f1610L).f13501a;
                int i7 = GoogleApiActivity.f6527L;
                Intent intent = new Intent(a6, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", pendingIntent);
                intent.putExtra("failing_client_id", i6);
                intent.putExtra("notify_manager", false);
                r42.startActivityForResult(intent, 1);
                return;
            }
            r rVar2 = (r) this.f1611M;
            Activity a7 = rVar2.a();
            if (rVar2.f13551X.b(bVar.f12765L, a7, null) != null) {
                r rVar3 = (r) this.f1611M;
                rVar3.f13551X.h(rVar3.a(), rVar3.f13547H, bVar.f12765L, (r) this.f1611M);
                return;
            }
            if (bVar.f12765L == 18) {
                r rVar4 = (r) this.f1611M;
                s2.e eVar = rVar4.f13551X;
                Activity a8 = rVar4.a();
                eVar.getClass();
                ProgressBar progressBar = new ProgressBar(a8, null, R.attr.progressBarStyleLarge);
                progressBar.setIndeterminate(true);
                progressBar.setVisibility(0);
                AlertDialog.Builder builder = new AlertDialog.Builder(a8);
                builder.setView(progressBar);
                builder.setMessage(o.c(a8, 18));
                builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
                AlertDialog create = builder.create();
                s2.e.f(a8, create, "GooglePlayServicesUpdatingDialog", rVar4);
                r rVar5 = (r) this.f1611M;
                Context applicationContext = rVar5.a().getApplicationContext();
                q qVar = new q(this, create, 17, z3);
                rVar5.f13551X.getClass();
                IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                intentFilter.addDataScheme("package");
                B b6 = new B(2, qVar);
                I2.c.d(applicationContext, b6, intentFilter);
                b6.f3156c = applicationContext;
                if (!s2.i.c(applicationContext)) {
                    r rVar6 = (r) this.f1611M;
                    rVar6.f13549M.set(null);
                    I2.e eVar2 = rVar6.f13553Z.f13532n;
                    eVar2.sendMessage(eVar2.obtainMessage(3));
                    if (create.isShowing()) {
                        create.dismiss();
                    }
                    synchronized (b6) {
                        try {
                            Context context = (Context) b6.f3156c;
                            if (context != null) {
                                context.unregisterReceiver(b6);
                            }
                            b6.f3156c = null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                }
                return;
            }
            r rVar7 = (r) this.f1611M;
            int i8 = ((C1799I) this.f1610L).f13501a;
            rVar7.f13549M.set(null);
            rVar7.f13553Z.h(bVar, i8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004e, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0050, code lost:
    
        ((java.lang.Runnable) r9.f1610L).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005e, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005f, code lost:
    
        x3.j.f14068Y.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r9.f1610L), (java.lang.Throwable) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007c, code lost:
    
        r9.f1610L = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007e, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0045, code lost:
    
        if (r1 == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b() {
        boolean z3 = false;
        boolean z4 = false;
        while (true) {
            try {
                synchronized (((x3.j) this.f1611M).f14070L) {
                    if (!z3) {
                        x3.j jVar = (x3.j) this.f1611M;
                        x3.i iVar = jVar.f14071M;
                        x3.i iVar2 = x3.i.RUNNING;
                        if (iVar != iVar2) {
                            jVar.f14072Q++;
                            jVar.f14071M = iVar2;
                            z3 = true;
                        }
                    }
                    Runnable runnable = (Runnable) ((x3.j) this.f1611M).f14070L.poll();
                    this.f1610L = runnable;
                    if (runnable == null) {
                        ((x3.j) this.f1611M).f14071M = x3.i.IDLE;
                    }
                }
                if (!z4) {
                    return;
                }
            } finally {
                if (z4) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v50, types: [r2.n, java.lang.Exception] */
    @Override // java.lang.Runnable
    public final void run() {
        io.flutter.plugin.editing.a aVar;
        io.flutter.plugins.googlemaps.r rVar;
        C1421g c1421g;
        boolean z3;
        switch (this.f1609H) {
            case 0:
                c cVar = (c) this.f1611M;
                try {
                    cVar.c(i.a((Future) this.f1610L));
                    return;
                } catch (Error e5) {
                    e = e5;
                    cVar.C(e);
                    return;
                } catch (RuntimeException e6) {
                    e = e6;
                    cVar.C(e);
                    return;
                } catch (ExecutionException e7) {
                    Throwable cause = e7.getCause();
                    if (cause == null) {
                        cVar.C(e7);
                        return;
                    } else {
                        cVar.C(cause);
                        return;
                    }
                }
            case 1:
                F0.a aVar2 = (F0.a) this.f1611M;
                Object obj = this.f1610L;
                if (aVar2.f936M.get()) {
                    C1560d c1560d = aVar2.f938X;
                    if (c1560d.f12426h == aVar2) {
                        SystemClock.uptimeMillis();
                        c1560d.f12426h = null;
                        c1560d.b();
                    }
                } else {
                    C1560d c1560d2 = aVar2.f938X;
                    if (c1560d2.f12425g != aVar2) {
                        if (c1560d2.f12426h == aVar2) {
                            SystemClock.uptimeMillis();
                            c1560d2.f12426h = null;
                            c1560d2.b();
                        }
                    } else if (!c1560d2.f12421c) {
                        SystemClock.uptimeMillis();
                        c1560d2.f12425g = null;
                        E0.a aVar3 = c1560d2.f12419a;
                        if (aVar3 != null) {
                            if (Looper.myLooper() == Looper.getMainLooper()) {
                                aVar3.l(obj);
                            } else {
                                aVar3.i(obj);
                            }
                        }
                    }
                }
                aVar2.f935L = F0.e.FINISHED;
                return;
            case 2:
                int i6 = 0;
                while (true) {
                    try {
                        ((Runnable) this.f1610L).run();
                    } catch (Throwable th) {
                        try {
                            AbstractC0603x.f(th, v5.k.f13850H);
                        } catch (Throwable th2) {
                            U5.h hVar = (U5.h) this.f1611M;
                            synchronized (hVar.f4512Y) {
                                U5.h.f4508Z.decrementAndGet(hVar);
                                throw th2;
                            }
                        }
                    }
                    Runnable R3 = ((U5.h) this.f1611M).R();
                    if (R3 != null) {
                        this.f1610L = R3;
                        i6++;
                        if (i6 >= 16) {
                            U5.h hVar2 = (U5.h) this.f1611M;
                            P5.r rVar2 = hVar2.f4509M;
                            try {
                                if (rVar2.P(hVar2)) {
                                    U5.h hVar3 = (U5.h) this.f1611M;
                                    U5.b.i(hVar3.f4509M, hVar3, this);
                                    return;
                                }
                            } catch (Throwable th3) {
                                throw new P5.B(th3, rVar2, hVar2);
                            }
                        }
                    } else {
                        return;
                    }
                }
            case 3:
                b3.l lVar = (b3.l) this.f1611M;
                b3.o oVar = lVar.f6239Q;
                try {
                    b3.i iVar = (b3.i) lVar.f6238M.i((b3.i) this.f1610L);
                    if (iVar == null) {
                        lVar.P(new NullPointerException("Continuation returned null"));
                        return;
                    }
                    J.a aVar4 = b3.k.f6235b;
                    iVar.b(aVar4, lVar);
                    iVar.a(aVar4, lVar);
                    b3.o oVar2 = (b3.o) iVar;
                    oVar2.f6245b.n(new b3.m((Executor) aVar4, (b3.c) lVar));
                    oVar2.t();
                    return;
                } catch (b3.g e8) {
                    if (e8.getCause() instanceof Exception) {
                        oVar.o((Exception) e8.getCause());
                        return;
                    } else {
                        oVar.o(e8);
                        return;
                    }
                } catch (Exception e9) {
                    oVar.o(e9);
                    return;
                }
            case 4:
                synchronized (((b3.m) this.f1611M).f6242M) {
                    b3.e eVar = (b3.e) ((b3.m) this.f1611M).f6243Q;
                    Exception c6 = ((b3.i) this.f1610L).c();
                    v.g(c6);
                    eVar.P(c6);
                }
                return;
            case 5:
                b3.m mVar = (b3.m) this.f1611M;
                try {
                    b3.o a6 = ((b3.h) mVar.f6242M).a(((b3.i) this.f1610L).d());
                    if (a6 == null) {
                        mVar.P(new NullPointerException("Continuation returned null"));
                        return;
                    }
                    J.a aVar5 = b3.k.f6235b;
                    a6.b(aVar5, mVar);
                    a6.a(aVar5, mVar);
                    a6.f6245b.n(new b3.m((Executor) aVar5, (b3.c) mVar));
                    a6.t();
                    return;
                } catch (b3.g e10) {
                    if (e10.getCause() instanceof Exception) {
                        mVar.P((Exception) e10.getCause());
                        return;
                    } else {
                        mVar.P(e10);
                        return;
                    }
                } catch (CancellationException unused) {
                    mVar.B();
                    return;
                } catch (Exception e11) {
                    mVar.P(e11);
                    return;
                }
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                A2.f fVar = (A2.f) this.f1610L;
                Typeface typeface = (Typeface) this.f1611M;
                E4.b bVar = (E4.b) fVar.f35L;
                if (bVar != null) {
                    bVar.c(typeface);
                    return;
                }
                return;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                C1421g c1421g2 = (C1421g) this.f1610L;
                C1427j c1427j = (C1427j) this.f1611M;
                m.h hVar4 = c1427j.f11944M;
                if (hVar4 != null && (aVar = hVar4.f11628e) != null && (rVar = ((ActionMenuView) aVar.f7823L).f5634p0) != null) {
                    Toolbar toolbar = (Toolbar) rVar.f8262H;
                    C1427j c1427j2 = toolbar.f5706H.f5633o0;
                    if (c1427j2 == null || (c1421g = c1427j2.f11958k0) == null || !c1421g.b()) {
                        Iterator it = ((CopyOnWriteArrayList) toolbar.f5701C0.f7338Q).iterator();
                        while (it.hasNext()) {
                            ((P) it.next()).f430a.t();
                        }
                    }
                }
                ActionMenuView actionMenuView = c1427j.f11948Z;
                if (actionMenuView != null && actionMenuView.getWindowToken() != null) {
                    if (!c1421g2.b()) {
                        if (c1421g2.f11676e != null) {
                            c1421g2.d(0, 0, false, false);
                        }
                    }
                    c1427j.f11958k0 = c1421g2;
                }
                c1427j.f11960m0 = null;
                return;
            case 8:
                Callable callable = (Callable) this.f1610L;
                b3.j jVar = (b3.j) this.f1611M;
                try {
                    jVar.b(callable.call());
                    return;
                } catch (C1373a e12) {
                    jVar.a(e12);
                    return;
                } catch (Exception e13) {
                    jVar.a(new C1373a("Internal error has occurred when executing ML Kit tasks", e13));
                    return;
                }
            case 9:
                C0984g c0984g = (C0984g) this.f1610L;
                if (((Thread) ((AtomicReference) c0984g.f7544d).getAndSet(Thread.currentThread())) == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                v.j(z3);
                try {
                    ((Runnable) this.f1611M).run();
                    ((AtomicReference) c0984g.f7544d).set(null);
                    c0984g.d();
                    return;
                } catch (Throwable th4) {
                    try {
                        ((AtomicReference) c0984g.f7544d).set(null);
                        c0984g.d();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            case 10:
                r2.l lVar2 = (r2.l) this.f1610L;
                int i7 = ((r2.m) this.f1611M).f12523a;
                synchronized (lVar2) {
                    r2.m mVar2 = (r2.m) lVar2.f12521e.get(i7);
                    if (mVar2 != 0) {
                        Log.w("MessengerIpcClient", "Timing out request: " + i7);
                        lVar2.f12521e.remove(i7);
                        mVar2.b(new Exception("Timed out waiting for response", null));
                        lVar2.c();
                    }
                }
                return;
            case 11:
                u2.l lVar3 = (u2.l) this.f1610L;
                InterfaceC1812k interfaceC1812k = (InterfaceC1812k) this.f1611M;
                Object obj2 = lVar3.f13537b;
                if (obj2 != null) {
                    interfaceC1812k.G(obj2);
                    return;
                }
                return;
            case 12:
                a();
                return;
            default:
                try {
                    b();
                    return;
                } catch (Error e14) {
                    synchronized (((x3.j) this.f1611M).f14070L) {
                        ((x3.j) this.f1611M).f14071M = x3.i.IDLE;
                        throw e14;
                    }
                }
        }
    }

    public String toString() {
        switch (this.f1609H) {
            case 0:
                return h.class.getSimpleName() + "," + ((c) this.f1611M);
            case 13:
                Runnable runnable = (Runnable) this.f1610L;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                return "SequentialExecutorWorker{state=" + ((x3.j) this.f1611M).f14071M + "}";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ h(Object obj, Object obj2, int i6, boolean z3) {
        this.f1609H = i6;
        this.f1611M = obj;
        this.f1610L = obj2;
    }

    public h(x3.j jVar) {
        this.f1609H = 13;
        this.f1611M = jVar;
    }
}
