package A6;

import C0.C0008b;
import C0.C0010c;
import C0.L;
import E0.A;
import E0.C;
import I.AbstractC0056e;
import I.C0055d;
import I.RunnableC0054c;
import J2.C0091s;
import J2.DialogC0088o;
import J2.r;
import J5.D;
import J5.P;
import Y0.C0320c;
import Y0.s;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.C0410v;
import androidx.lifecycle.EnumC0402m;
import androidx.lifecycle.H;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.XMLReaderUtils;
import v2.C1388d;
import w0.AbstractC1404c;
import y0.AbstractC1527v;
import y0.C1525t;
import y0.RunnableC1507b;
import y5.C1540a;

/* loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f163a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f164b;

    public /* synthetic */ m(Object obj, int i9) {
        this.f163a = i9;
        this.f164b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Handler handler;
        boolean isEmpty;
        int i9 = 20;
        int i10 = 1;
        switch (this.f163a) {
            case 0:
                ((n) this.f164b).f166b.b();
                return;
            case 1:
                C0010c c0010c = (C0010c) this.f164b;
                ((Context) c0010c.f819b).unregisterReceiver((C0008b) c0010c.f820c);
                return;
            case 2:
                C0008b c0008b = (C0008b) this.f164b;
                if (c0008b.f807c.f818a) {
                    c0008b.f805a.f636a.V(3, false);
                    return;
                }
                return;
            case 3:
                L l = (L) this.f164b;
                l.getClass();
                String str = AbstractC1527v.f17731a;
                Integer valueOf = Integer.valueOf(AbstractC1404c.k(l.f672e).generateAudioSessionId());
                D2.n nVar = l.f643C;
                nVar.f1419f = valueOf;
                RunnableC1507b runnableC1507b = new RunnableC1507b(nVar, valueOf, 0 == true ? 1 : 0);
                C1525t c1525t = (C1525t) nVar.f1416c;
                if (c1525t.f17726a.getLooper().getThread().isAlive()) {
                    c1525t.c(runnableC1507b);
                    return;
                }
                return;
            case 4:
                ((C5.e) this.f164b).a(false);
                return;
            case 5:
                C6.e eVar = ((C6.d) this.f164b).f1155f;
                if (eVar.k0()) {
                    eVar.f();
                    return;
                }
                return;
            case 6:
                D0.f fVar = (D0.f) this.f164b;
                fVar.M(fVar.H(), 1028, new D0.c(0 == true ? 1 : 0));
                fVar.f1261f.d();
                return;
            case 7:
                break;
            case 8:
                A a2 = (A) this.f164b;
                if (a2.f1836j0 >= 300000) {
                    ((C) a2.f1846s.f4340a).f1866c1 = true;
                    a2.f1836j0 = 0L;
                    return;
                }
                return;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                H2.e this$0 = (H2.e) this.f164b;
                if (O2.a.b(H2.e.class)) {
                    return;
                }
                try {
                    kotlin.jvm.internal.k.f(this$0, "this$0");
                    WeakReference weakReference = this$0.f2833a;
                    try {
                        View n2 = D2.e.n((Activity) weakReference.get());
                        Activity activity = (Activity) weakReference.get();
                        if (n2 != null && activity != null) {
                            Iterator it = H2.c.a(n2).iterator();
                            while (it.hasNext()) {
                                View view = (View) it.next();
                                if (!C1388d.b(view)) {
                                    String d4 = H2.c.d(view);
                                    if (d4.length() > 0 && d4.length() <= 300) {
                                        HashSet hashSet = H2.f.f2836e;
                                        String localClassName = activity.getLocalClassName();
                                        kotlin.jvm.internal.k.e(localClassName, "activity.localClassName");
                                        H2.a.b(view, n2, localClassName);
                                    }
                                }
                            }
                            return;
                        }
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                } catch (Throwable th) {
                    O2.a.a(th, H2.e.class);
                    return;
                }
            case 10:
                Activity activity2 = (Activity) this.f164b;
                if (activity2.isFinishing()) {
                    return;
                }
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= 28) {
                    Class cls = AbstractC0056e.f2938a;
                    activity2.recreate();
                    return;
                }
                Class cls2 = AbstractC0056e.f2938a;
                ?? r32 = 27;
                ?? r42 = 26;
                ?? r52 = i11 == 26 || i11 == 27;
                Method method = AbstractC0056e.f2943f;
                if ((r52 == false || method != null) && (AbstractC0056e.f2942e != null || AbstractC0056e.f2941d != null)) {
                    try {
                        Object obj2 = AbstractC0056e.f2940c.get(activity2);
                        if (obj2 != null && (obj = AbstractC0056e.f2939b.get(activity2)) != null) {
                            Application application = activity2.getApplication();
                            C0055d c0055d = new C0055d(activity2);
                            application.registerActivityLifecycleCallbacks(c0055d);
                            Handler handler2 = AbstractC0056e.f2944g;
                            handler2.post(new RunnableC0054c((int) (0 == true ? 1 : 0), c0055d, obj2));
                            try {
                                if ((i11 == 26 || i11 == 27) == true) {
                                    try {
                                        Boolean bool = Boolean.FALSE;
                                        r42 = application;
                                        handler = handler2;
                                        r32 = c0055d;
                                        method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        handler = handler2;
                                        r42 = application;
                                        r32 = c0055d;
                                        handler.post(new RunnableC0054c(i10, r42, r32, 0 == true ? 1 : 0));
                                        throw th;
                                    }
                                } else {
                                    r42 = application;
                                    r32 = c0055d;
                                    handler = handler2;
                                    activity2.recreate();
                                }
                                handler.post(new RunnableC0054c(i10, r42, r32, 0 == true ? 1 : 0));
                                return;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                }
                activity2.recreate();
                return;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                ((L5.c) this.f164b).T();
                return;
            case 12:
                I6.b bVar = (I6.b) this.f164b;
                Z6.h hVar = bVar.f3261b;
                ConnectivityManager connectivityManager = (ConnectivityManager) bVar.f3260a.f4340a;
                hVar.b(L5.c.I(connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())));
                return;
            case 13:
                DialogC0088o.g((DialogC0088o) this.f164b);
                return;
            case 14:
                r rVar = (r) this.f164b;
                rVar.f3613a.c(C0091s.b(rVar.f3614b));
                return;
            case 15:
                C4.k kVar = (C4.k) this.f164b;
                synchronized (((ArrayDeque) kVar.f1099d)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) kVar.f1096a).edit();
                    String str2 = (String) kVar.f1097b;
                    StringBuilder sb = new StringBuilder();
                    Iterator it2 = ((ArrayDeque) kVar.f1099d).iterator();
                    while (it2.hasNext()) {
                        sb.append((String) it2.next());
                        sb.append((String) kVar.f1098c);
                    }
                    edit.putString(str2, sb.toString()).commit();
                }
                return;
            case 16:
                StringBuilder sb2 = new StringBuilder("Service took too long to process intent: ");
                P p9 = (P) this.f164b;
                sb2.append(p9.f3884a.getAction());
                sb2.append(" finishing.");
                Log.w("FirebaseMessaging", sb2.toString());
                p9.f3885b.trySetResult(null);
                return;
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                L0.g gVar = (L0.g) this.f164b;
                synchronized (gVar.f4166a) {
                    try {
                        if (gVar.m) {
                            return;
                        }
                        long j9 = gVar.l - 1;
                        gVar.l = j9;
                        if (j9 > 0) {
                            return;
                        }
                        if (j9 >= 0) {
                            gVar.a();
                            return;
                        }
                        IllegalStateException illegalStateException = new IllegalStateException();
                        synchronized (gVar.f4166a) {
                            gVar.f4177n = illegalStateException;
                        }
                        return;
                    } finally {
                    }
                }
            case 18:
                ((HandlerThread) this.f164b).quit();
                return;
            case 19:
                ((Q0.c) this.f164b).y();
                return;
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                Q6.h hVar2 = (Q6.h) this.f164b;
                ExecutorService executorService = hVar2.f5488a;
                ConcurrentLinkedQueue concurrentLinkedQueue = hVar2.f5489b;
                AtomicBoolean atomicBoolean = hVar2.f5490c;
                if (atomicBoolean.compareAndSet(false, true)) {
                    try {
                        Runnable runnable = (Runnable) concurrentLinkedQueue.poll();
                        if (runnable != null) {
                            runnable.run();
                        }
                        if (isEmpty) {
                            return;
                        } else {
                            return;
                        }
                    } finally {
                        atomicBoolean.set(false);
                        if (!concurrentLinkedQueue.isEmpty()) {
                            executorService.execute(new m(hVar2, i9));
                        }
                    }
                }
                return;
            case 21:
                R2.i this$02 = (R2.i) this.f164b;
                kotlin.jvm.internal.k.f(this$02, "this$0");
                this$02.i0();
                return;
            case 22:
                ((T6.e) ((T6.c) this.f164b).f6533c).f6540e.prefetchDefaultFontManager();
                return;
            case 23:
                ((CarouselLayoutManager) this.f164b).j0();
                return;
            case 24:
                ((C0320c) this.f164b).f7660g.d();
                return;
            case 25:
                ((s) this.f164b).f7762k--;
                return;
            case 26:
                J5.s sVar = ((J5.r) ((Map.Entry) this.f164b).getKey()).f3943a;
                if (sVar.b()) {
                    D d7 = FirebaseMessaging.l;
                    ((FirebaseMessaging) sVar.f3948e).k();
                    return;
                }
                return;
            case 27:
                H this$03 = (H) this.f164b;
                kotlin.jvm.internal.k.f(this$03, "this$0");
                int i12 = this$03.f9051b;
                C0410v c0410v = this$03.f9055f;
                if (i12 == 0) {
                    this$03.f9052c = true;
                    c0410v.e(EnumC0402m.ON_PAUSE);
                }
                if (this$03.f9050a == 0 && this$03.f9052c) {
                    c0410v.e(EnumC0402m.ON_STOP);
                    this$03.f9053d = true;
                    return;
                }
                return;
            case 28:
                View view2 = (View) this.f164b;
                ((InputMethodManager) view2.getContext().getSystemService(InputMethodManager.class)).showSoftInput(view2, 1);
                return;
            default:
                c8.f fVar2 = (c8.f) this.f164b;
                try {
                    boolean[] zArr = {true};
                    int i13 = 3000;
                    while (zArr[0]) {
                        new Handler(Looper.getMainLooper()).post(new Z4.d(6, fVar2, zArr));
                        i13--;
                        if (i13 <= 0) {
                            throw new Exception("Timeout waiting for the job to finish");
                        }
                        if (zArr[0]) {
                            Thread.sleep(200L);
                        }
                    }
                } catch (Exception e9) {
                    new Handler(Looper.getMainLooper()).post(new Z4.d(7, fVar2, e9));
                }
                fVar2.f9872c = null;
                return;
        }
        while (true) {
            D6.e eVar2 = (D6.e) this.f164b;
            ArrayList arrayList = eVar2.f1539f;
            if (arrayList.isEmpty() || eVar2.l != null) {
                return;
            }
            ((E6.e) arrayList.get(0)).f2088a.run();
            arrayList.remove(0);
        }
    }

    public /* synthetic */ m(Map.Entry entry, C1540a c1540a) {
        this.f163a = 26;
        this.f164b = entry;
    }
}
