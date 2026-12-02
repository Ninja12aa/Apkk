package A;

import B.InterfaceC0019j0;
import B.X;
import B.o0;
import B.t0;
import B0.C;
import H.C0079i;
import M1.C0149v;
import M1.C0150w;
import M1.DialogC0144p;
import O3.L;
import P.l;
import P.n;
import U1.C0622l;
import a0.m;
import android.app.Activity;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.os.Process;
import android.util.Log;
import android.view.View;
import com.google.android.libraries.barhopper.RecognitionOptions;
import g5.C1013g;
import io.flutter.plugin.common.MethodChannel;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import q2.C1567k;
import u.C1737A;
import u.C1761v;
import u.EnumC1763x;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f8H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f9L;

    public /* synthetic */ d(int i6, Object obj) {
        this.f8H = i6;
        this.f9L = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean isEmpty;
        switch (this.f8H) {
            case 0:
                e eVar = (e) this.f9L;
                a0.i iVar = eVar.f16g;
                if (iVar != null) {
                    iVar.a(null);
                    eVar.f16g = null;
                    return;
                }
                return;
            case 1:
                Runnable runnable = (Runnable) this.f9L;
                Process.setThreadPriority(-3);
                runnable.run();
                return;
            case 2:
                X x6 = (X) this.f9L;
                synchronized (x6.f210p0) {
                    try {
                        x6.f212r0 = null;
                        InterfaceC0019j0 interfaceC0019j0 = x6.f211q0;
                        if (interfaceC0019j0 != null) {
                            x6.f211q0 = null;
                            x6.f(interfaceC0019j0);
                        }
                    } finally {
                    }
                }
                return;
            case 3:
                ((t0) this.f9L).p();
                return;
            case 4:
                C c6 = (C) this.f9L;
                c6.f357I0.f577X.i(c6.f365Q);
                c6.f365Q = null;
                return;
            case 5:
                ((C1567k) ((o0) this.f9L).f281b).getClass();
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                ((G.e) this.f9L).c();
                return;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                C1761v c1761v = (C1761v) this.f9L;
                if (c1761v.f13402c.f13093X == EnumC1763x.PENDING_OPEN || c1761v.f13402c.f13093X == EnumC1763x.OPENING_WITH_ERROR) {
                    c1761v.f13402c.J(false);
                    return;
                }
                return;
            case 8:
                io.flutter.plugin.editing.a aVar = (io.flutter.plugin.editing.a) this.f9L;
                if (((C1737A) aVar.f7823L).f13093X == EnumC1763x.OPENED) {
                    ((C1737A) aVar.f7823L).C();
                    return;
                }
                return;
            case 9:
                ((m) this.f9L).cancel(true);
                return;
            case 10:
                ((a0.i) this.f9L).a(null);
                return;
            case 11:
                ((ScheduledFuture) this.f9L).cancel(true);
                return;
            case 12:
                K1.e eVar2 = (K1.e) this.f9L;
                if (!R1.a.b(K1.e.class)) {
                    try {
                        WeakReference weakReference = eVar2.f1643H;
                        View a6 = G1.e.a((Activity) weakReference.get());
                        Activity activity = (Activity) weakReference.get();
                        if (a6 != null && activity != null) {
                            Iterator it = K1.c.a(a6).iterator();
                            while (it.hasNext()) {
                                View view = (View) it.next();
                                if (!y1.g.b(view)) {
                                    String d6 = K1.c.d(view);
                                    if (d6.length() > 0 && d6.length() <= 300) {
                                        HashSet hashSet = K1.f.f1646X;
                                        String localClassName = activity.getLocalClassName();
                                        G5.i.e("activity.localClassName", localClassName);
                                        K1.a.b(view, a6, localClassName);
                                    }
                                }
                            }
                            return;
                        }
                        return;
                    } catch (Exception unused) {
                        return;
                    } catch (Throwable th) {
                        R1.a.a(th, K1.e.class);
                        return;
                    }
                }
                return;
            case 13:
                ((MethodChannel.Result) this.f9L).b();
                return;
            case 14:
                DialogC0144p.g((DialogC0144p) this.f9L);
                return;
            case 15:
                C0149v c0149v = (C0149v) this.f9L;
                c0149v.f2092a.d(C0150w.b(c0149v.f2093b));
                return;
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                M4.e eVar3 = (M4.e) this.f9L;
                ArrayList arrayList = eVar3.f2129f;
                while (!arrayList.isEmpty() && eVar3.f2134l == null) {
                    ((N4.e) arrayList.get(0)).f2257a.run();
                    arrayList.remove(0);
                }
                return;
            case 17:
                C0079i c0079i = (C0079i) this.f9L;
                synchronized (((ArrayDeque) c0079i.f1329Q)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) c0079i.f1326H).edit();
                    String str = (String) c0079i.f1327L;
                    StringBuilder sb = new StringBuilder();
                    Iterator it2 = ((ArrayDeque) c0079i.f1329Q).iterator();
                    while (it2.hasNext()) {
                        sb.append((String) it2.next());
                        sb.append((String) c0079i.f1328M);
                    }
                    edit.putString(str, sb.toString()).commit();
                }
                return;
            case 18:
                L l4 = (L) this.f9L;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + l4.f3195a.getAction() + " finishing.");
                l4.f3196b.d(null);
                return;
            case 19:
                O4.b bVar = (O4.b) this.f9L;
                C1013g c1013g = bVar.f3294L;
                ConnectivityManager connectivityManager = (ConnectivityManager) bVar.f3293H.f24L;
                c1013g.b(j.T(connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())));
                return;
            case 20:
                ((P.m) this.f9L).close();
                return;
            case 21:
                P.c cVar = (P.c) this.f9L;
                cVar.j = true;
                cVar.a();
                return;
            case 22:
                n nVar = (n) ((C1567k) this.f9L).f12440Q;
                if (nVar != null) {
                    Iterator it3 = nVar.values().iterator();
                    while (it3.hasNext()) {
                        ((l) it3.next()).b();
                    }
                    return;
                }
                return;
            case 23:
                Q.e eVar4 = (Q.e) this.f9L;
                eVar4.f3847f = true;
                eVar4.a();
                return;
            case 24:
                n nVar2 = (n) ((C0079i) this.f9L).f1329Q;
                if (nVar2 != null) {
                    Iterator it4 = nVar2.values().iterator();
                    while (it4.hasNext()) {
                        ((l) it4.next()).b();
                    }
                    return;
                }
                return;
            case 25:
                ((R4.m) this.f9L).f3960m = false;
                return;
            case 26:
                C0622l c0622l = (C0622l) this.f9L;
                G5.i.f("this$0", c0622l);
                c0622l.Y();
                return;
            case 27:
                L4.a aVar2 = (L4.a) this.f9L;
                aVar2.p();
                V.e eVar5 = (V.e) aVar2.f1922f;
                Set<V.a> set = (HashSet) aVar2.f1925i;
                synchronized (eVar5.f4548a) {
                    if (set == null) {
                        try {
                            set = eVar5.f4549b.keySet();
                        } finally {
                        }
                    }
                    for (V.a aVar3 : set) {
                        if (eVar5.f4549b.containsKey(aVar3)) {
                            eVar5.j((V.b) eVar5.f4549b.get(aVar3));
                        }
                    }
                }
                return;
            case 28:
                X4.g gVar = (X4.g) this.f9L;
                ExecutorService executorService = gVar.f5193a;
                ConcurrentLinkedQueue concurrentLinkedQueue = gVar.f5194b;
                AtomicBoolean atomicBoolean = gVar.f5195c;
                if (atomicBoolean.compareAndSet(false, true)) {
                    int i6 = 28;
                    try {
                        Runnable runnable2 = (Runnable) concurrentLinkedQueue.poll();
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                        if (!isEmpty) {
                            return;
                        } else {
                            return;
                        }
                    } finally {
                        atomicBoolean.set(false);
                        if (!concurrentLinkedQueue.isEmpty()) {
                            executorService.execute(new d(i6, gVar));
                        }
                    }
                }
                return;
            default:
                ((a5.d) ((a5.b) this.f9L).f5508c).f5516f.prefetchDefaultFontManager();
                return;
        }
    }
}
