package B0;

import B.AbstractC0025m0;
import L0.C0116c;
import L0.C0120g;
import O2.AbstractC0242i7;
import O2.EnumC0261k6;
import O2.M8;
import a3.C0670a;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.google.android.libraries.barhopper.RecognitionOptions;
import d3.InterfaceFutureC0908a;
import e4.C0926b;
import io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.cache.IEnvelopeCache;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B0.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0053p implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f609H;

    /* renamed from: L, reason: collision with root package name */
    public final Object f610L;

    public /* synthetic */ RunnableC0053p(int i6, Object obj) {
        this.f609H = i6;
        this.f610L = obj;
    }

    private final void a() {
        synchronized (((b3.m) this.f610L).f6242M) {
            ((b3.c) ((b3.m) this.f610L).f6243Q).B();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [m5.j] */
    private final void b() {
        m5.k kVar;
        while (true) {
            io.flutter.plugins.firebase.messaging.a aVar = (io.flutter.plugins.firebase.messaging.a) ((e3.m) this.f610L).f7336L;
            m5.l lVar = aVar.f8001H;
            if (lVar == null || (kVar = lVar.b()) == null) {
                synchronized (aVar.f8005X) {
                    try {
                        if (aVar.f8005X.size() > 0) {
                            kVar = (m5.j) aVar.f8005X.remove(0);
                        } else {
                            kVar = null;
                        }
                    } finally {
                    }
                }
            }
            if (kVar != null) {
                io.flutter.plugins.firebase.messaging.a aVar2 = (io.flutter.plugins.firebase.messaging.a) ((e3.m) this.f610L).f7336L;
                Intent intent = kVar.getIntent();
                FlutterFirebaseMessagingBackgroundService flutterFirebaseMessagingBackgroundService = (FlutterFirebaseMessagingBackgroundService) aVar2;
                FlutterFirebaseMessagingBackgroundService.f7997b0.getClass();
                if (AbstractC0242i7.f2952a.getSharedPreferences("io.flutter.firebase.messaging.callback", 0).getLong("callback_handle", 0L) != 0) {
                    List list = FlutterFirebaseMessagingBackgroundService.f7996a0;
                    synchronized (list) {
                        try {
                            if (!FlutterFirebaseMessagingBackgroundService.f7997b0.f11757H.get()) {
                                Log.i("FLTFireMsgService", "Service has not yet started, messages will be queued.");
                                list.add(intent);
                            } else {
                                CountDownLatch countDownLatch = new CountDownLatch(1);
                                new Handler(flutterFirebaseMessagingBackgroundService.getMainLooper()).post(new U1.y(intent, 25, countDownLatch));
                                try {
                                    countDownLatch.await();
                                } catch (InterruptedException e5) {
                                    Log.i("FLTFireMsgService", "Exception waiting to execute Dart callback", e5);
                                }
                            }
                        } finally {
                        }
                    }
                } else {
                    Log.w("FLTFireMsgService", "A background message could not be handled in Dart as no onBackgroundMessage handler has been registered.");
                }
                kVar.a();
            } else {
                ((Handler) ((e3.m) this.f610L).f7338Q).post(new RunnableC0053p(26, this));
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004c, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004d, code lost:
    
        r3.run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0053, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0054, code lost:
    
        E1.x.d("SequentialExecutor", "Exception while executing runnable " + r3, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0043, code lost:
    
        if (r1 == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c() {
        boolean z3 = false;
        boolean z4 = false;
        while (true) {
            try {
                synchronized (((J.i) this.f610L).f1521H) {
                    if (!z3) {
                        J.i iVar = (J.i) this.f610L;
                        J.h hVar = iVar.f1524Q;
                        J.h hVar2 = J.h.RUNNING;
                        if (hVar != hVar2) {
                            iVar.f1525X++;
                            iVar.f1524Q = hVar2;
                            z3 = true;
                        }
                    }
                    Runnable runnable = (Runnable) ((J.i) this.f610L).f1521H.poll();
                    if (runnable == null) {
                        ((J.i) this.f610L).f1524Q = J.h.IDLE;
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

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        ScheduledFuture scheduledFuture;
        Object obj;
        switch (this.f609H) {
            case 0:
                DialogInterfaceOnCancelListenerC0057u dialogInterfaceOnCancelListenerC0057u = (DialogInterfaceOnCancelListenerC0057u) this.f610L;
                dialogInterfaceOnCancelListenerC0057u.f619Q0.onDismiss(dialogInterfaceOnCancelListenerC0057u.f626Y0);
                return;
            case 1:
                C c6 = (C) this.f610L;
                if (c6.f350C0 != null) {
                    c6.k().getClass();
                    return;
                }
                return;
            case 2:
                ((Y) this.f610L).A(true);
                return;
            case 3:
                C1567k c1567k = (C1567k) this.f610L;
                if (((J.b) c1567k.f12440Q).f1508H.getAndSet(null) != null) {
                    ((Handler) c1567k.f12438L).removeCallbacks((J.b) c1567k.f12440Q);
                    return;
                }
                return;
            case 4:
                try {
                    c();
                    return;
                } catch (Error e5) {
                    synchronized (((J.i) this.f610L).f1521H) {
                        ((J.i) this.f610L).f1524Q = J.h.IDLE;
                        throw e5;
                    }
                }
            case 5:
                ((InterfaceFutureC0908a) this.f610L).cancel(true);
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                K.m mVar = (K.m) this.f610L;
                mVar.f1620L = null;
                mVar.f1619H = null;
                return;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                C0120g c0120g = (C0120g) this.f610L;
                ValueAnimator valueAnimator = c0120g.f1823u;
                int i6 = c0120g.f1824v;
                if (i6 != 1) {
                    if (i6 != 2) {
                        return;
                    }
                } else {
                    valueAnimator.cancel();
                }
                c0120g.f1824v = 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                valueAnimator.setDuration(500);
                valueAnimator.start();
                return;
            case 8:
                L0.r rVar = ((RecyclerView) this.f610L).f6153z0;
                if (rVar != null) {
                    C0116c c0116c = (C0116c) rVar;
                    ArrayList arrayList = c0116c.f1789e;
                    ArrayList arrayList2 = c0116c.f1793i;
                    ArrayList arrayList3 = c0116c.f1794k;
                    ArrayList arrayList4 = c0116c.j;
                    boolean isEmpty = arrayList.isEmpty();
                    ArrayList arrayList5 = c0116c.f1791g;
                    boolean isEmpty2 = arrayList5.isEmpty();
                    ArrayList arrayList6 = c0116c.f1792h;
                    boolean isEmpty3 = arrayList6.isEmpty();
                    ArrayList arrayList7 = c0116c.f1790f;
                    boolean isEmpty4 = arrayList7.isEmpty();
                    if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
                        Iterator it = arrayList.iterator();
                        if (!it.hasNext()) {
                            arrayList.clear();
                            if (!isEmpty2) {
                                ArrayList arrayList8 = new ArrayList();
                                arrayList8.addAll(arrayList5);
                                arrayList4.add(arrayList8);
                                arrayList5.clear();
                                if (isEmpty) {
                                    Iterator it2 = arrayList8.iterator();
                                    if (!it2.hasNext()) {
                                        arrayList8.clear();
                                        arrayList4.remove(arrayList8);
                                    } else {
                                        AbstractC0025m0.x(it2.next());
                                        throw null;
                                    }
                                } else {
                                    AbstractC0025m0.x(arrayList8.get(0));
                                    throw null;
                                }
                            }
                            if (!isEmpty3) {
                                ArrayList arrayList9 = new ArrayList();
                                arrayList9.addAll(arrayList6);
                                arrayList3.add(arrayList9);
                                arrayList6.clear();
                                if (isEmpty) {
                                    Iterator it3 = arrayList9.iterator();
                                    if (!it3.hasNext()) {
                                        arrayList9.clear();
                                        arrayList3.remove(arrayList9);
                                    } else {
                                        AbstractC0025m0.x(it3.next());
                                        throw null;
                                    }
                                } else {
                                    AbstractC0025m0.x(arrayList9.get(0));
                                    throw null;
                                }
                            }
                            if (!isEmpty4) {
                                ArrayList arrayList10 = new ArrayList();
                                arrayList10.addAll(arrayList7);
                                arrayList2.add(arrayList10);
                                arrayList7.clear();
                                if (isEmpty && isEmpty2 && isEmpty3) {
                                    Iterator it4 = arrayList10.iterator();
                                    if (!it4.hasNext()) {
                                        arrayList10.clear();
                                        arrayList2.remove(arrayList10);
                                        return;
                                    } else {
                                        it4.next().getClass();
                                        throw new ClassCastException();
                                    }
                                }
                                long j6 = 0;
                                if (!isEmpty2) {
                                    j = c0116c.f1848c;
                                } else {
                                    j = 0;
                                }
                                if (!isEmpty3) {
                                    j6 = c0116c.f1849d;
                                }
                                Math.max(j, j6);
                                throw AbstractC0025m0.g(arrayList10, 0);
                            }
                            return;
                        }
                        it.next().getClass();
                        throw new ClassCastException();
                    }
                    return;
                }
                return;
            case 9:
                ((StaggeredGridLayoutManager) this.f610L).J();
                return;
            case 10:
                M8 m8 = (M8) this.f610L;
                synchronized (m8.f2502c) {
                    try {
                        if (m8.f2515q == 2 && !m8.f2501b.get() && (scheduledFuture = m8.f2512n) != null && !scheduledFuture.isCancelled()) {
                            if (m8.j > 1.0f && m8.a() >= m8.f2500a.f2434h) {
                                M8.f2499s.b("Reset zoom = 1");
                                m8.b(1.0f, EnumC0261k6.SCANNER_AUTO_ZOOM_AUTO_RESET, null);
                            }
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            case 11:
                C0670a c0670a = (C0670a) this.f610L;
                synchronized (c0670a.f5462a) {
                    try {
                        if (c0670a.b()) {
                            Log.e("WakeLock", String.valueOf(c0670a.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                            c0670a.d();
                            if (c0670a.b()) {
                                c0670a.f5464c = 1;
                                c0670a.e();
                                return;
                            }
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            case 12:
                synchronized (((androidx.lifecycle.B) this.f610L).f5980a) {
                    obj = ((androidx.lifecycle.B) this.f610L).f5985f;
                    ((androidx.lifecycle.B) this.f610L).f5985f = androidx.lifecycle.B.f5979k;
                }
                ((androidx.lifecycle.B) this.f610L).l(obj);
                return;
            case 13:
                a();
                return;
            case 14:
                C0926b c0926b = (C0926b) this.f610L;
                io.sentry.internal.debugmeta.b bVar = c0926b.f7362L;
                if (bVar != null) {
                    V2.g gVar = (V2.g) bVar.f9933L;
                    try {
                        U2.i iVar = new U2.i(bVar, (U2.b) c0926b);
                        Parcel o6 = gVar.o();
                        M2.o.d(o6, iVar);
                        gVar.r(o6, 32);
                        try {
                            U2.i iVar2 = new U2.i(bVar, (U2.c) c0926b);
                            Parcel o7 = gVar.o();
                            M2.o.d(o7, iVar2);
                            gVar.r(o7, 84);
                            try {
                                U2.i iVar3 = new U2.i(bVar, (U2.d) c0926b);
                                Parcel o8 = gVar.o();
                                M2.o.d(o8, iVar3);
                                gVar.r(o8, 30);
                                try {
                                    U2.i iVar4 = new U2.i(bVar, (U2.e) c0926b);
                                    Parcel o9 = gVar.o();
                                    M2.o.d(o9, iVar4);
                                    gVar.r(o9, 31);
                                    try {
                                        U2.i iVar5 = new U2.i(bVar, c0926b);
                                        Parcel o10 = gVar.o();
                                        M2.o.d(o10, iVar5);
                                        gVar.r(o10, 33);
                                        return;
                                    } catch (RemoteException e6) {
                                        throw new RuntimeException(e6);
                                    }
                                } catch (RemoteException e7) {
                                    throw new RuntimeException(e7);
                                }
                            } catch (RemoteException e8) {
                                throw new RuntimeException(e8);
                            }
                        } catch (RemoteException e9) {
                            throw new RuntimeException(e9);
                        }
                    } catch (RemoteException e10) {
                        throw new RuntimeException(e10);
                    }
                }
                return;
            case 15:
                SentryOptions sentryOptions = (SentryOptions) this.f610L;
                String cacheDirPath = sentryOptions.getCacheDirPath();
                if (cacheDirPath == null) {
                    sentryOptions.getLogger().r(SentryLevel.INFO, "Cache dir is not set, not moving the previous session.", new Object[0]);
                    return;
                }
                IEnvelopeCache envelopeDiskCache = sentryOptions.getEnvelopeDiskCache();
                if (envelopeDiskCache instanceof io.sentry.cache.c) {
                    int i7 = io.sentry.cache.c.f9816d0;
                    io.sentry.cache.c cVar = (io.sentry.cache.c) envelopeDiskCache;
                    cVar.h(new File(cacheDirPath, "session.json"), new File(cacheDirPath, "previous_session.json"));
                    cVar.f9817Y.countDown();
                    return;
                }
                return;
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                ((io.sentry.android.replay.capture.a) this.f610L).invoke();
                return;
            case 17:
                ((io.sentry.android.replay.capture.c) this.f610L).invoke();
                return;
            case 18:
                ((io.sentry.android.replay.capture.c) this.f610L).invoke();
                return;
            case 19:
                ((io.sentry.android.replay.capture.c) this.f610L).invoke();
                return;
            case 20:
                ((io.sentry.android.replay.capture.a) this.f610L).invoke();
                return;
            case 21:
                ((io.sentry.android.replay.capture.a) this.f610L).invoke();
                return;
            case 22:
                ((io.sentry.android.replay.capture.a) this.f610L).invoke();
                return;
            case 23:
                l3.q qVar = (l3.q) this.f610L;
                ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) qVar.f11526M;
                do {
                    qVar.l();
                } while (concurrentLinkedQueue.size() >= 100);
                ((AtomicBoolean) qVar.f11528X).set(false);
                if (!concurrentLinkedQueue.isEmpty()) {
                    qVar.p(false);
                    return;
                }
                return;
            case 24:
                u.f0 f0Var = (u.f0) this.f610L;
                ConcurrentLinkedQueue concurrentLinkedQueue2 = (ConcurrentLinkedQueue) f0Var.f13241M;
                do {
                    f0Var.i();
                } while (concurrentLinkedQueue2.size() >= 1000);
                ((AtomicBoolean) f0Var.f13243X).set(false);
                if (!concurrentLinkedQueue2.isEmpty()) {
                    f0Var.m(false);
                    return;
                }
                return;
            case 25:
                Object obj2 = ((A2.f) this.f610L).f35L;
                return;
            case 26:
                ((io.flutter.plugins.firebase.messaging.a) ((e3.m) ((RunnableC0053p) this.f610L).f610L).f7336L).c();
                return;
            case 27:
                b();
                return;
            case 28:
                n.Q q6 = (n.Q) this.f610L;
                q6.h0 = null;
                q6.drawableStateChanged();
                return;
            default:
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) this.f610L;
                if (searchView$SearchAutoComplete.f5654b0) {
                    ((InputMethodManager) searchView$SearchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchView$SearchAutoComplete, 0);
                    searchView$SearchAutoComplete.f5654b0 = false;
                    return;
                }
                return;
        }
    }

    public RunnableC0053p(A2.f fVar, int i6) {
        this.f609H = 25;
        this.f610L = fVar;
    }
}
