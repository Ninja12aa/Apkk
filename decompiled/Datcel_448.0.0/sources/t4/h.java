package t4;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import p4.l;
import p4.o;
import s4.C1240d;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: n, reason: collision with root package name */
    public static final HashMap f16311n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final Context f16312a;

    /* renamed from: b, reason: collision with root package name */
    public final p5.e f16313b;

    /* renamed from: g, reason: collision with root package name */
    public boolean f16318g;

    /* renamed from: h, reason: collision with root package name */
    public final Intent f16319h;
    public o l;
    public d m;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f16315d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f16316e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public final Object f16317f = new Object();

    /* renamed from: j, reason: collision with root package name */
    public final l f16321j = new l(this, 1);

    /* renamed from: k, reason: collision with root package name */
    public final AtomicInteger f16322k = new AtomicInteger(0);

    /* renamed from: c, reason: collision with root package name */
    public final String f16314c = "com.google.android.finsky.inappreviewservice.InAppReviewService";

    /* renamed from: i, reason: collision with root package name */
    public final WeakReference f16320i = new WeakReference(null);

    public h(Context context, p5.e eVar, Intent intent) {
        this.f16312a = context;
        this.f16313b = eVar;
        this.f16319h = intent;
    }

    public static void b(h hVar, C1240d c1240d) {
        d dVar = hVar.m;
        ArrayList arrayList = hVar.f16315d;
        p5.e eVar = hVar.f16313b;
        if (dVar != null || hVar.f16318g) {
            if (!hVar.f16318g) {
                c1240d.run();
                return;
            } else {
                eVar.d("Waiting to bind to the service.", new Object[0]);
                arrayList.add(c1240d);
                return;
            }
        }
        eVar.d("Initiate binding to the service.", new Object[0]);
        arrayList.add(c1240d);
        o oVar = new o(hVar, 1);
        hVar.l = oVar;
        hVar.f16318g = true;
        if (hVar.f16312a.bindService(hVar.f16319h, oVar, 1)) {
            return;
        }
        eVar.d("Failed to bind to the service.", new Object[0]);
        hVar.f16318g = false;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            e eVar2 = (e) it.next();
            B6.b bVar = new B6.b("Failed to bind to the service.");
            TaskCompletionSource taskCompletionSource = eVar2.f16305a;
            if (taskCompletionSource != null) {
                taskCompletionSource.trySetException(bVar);
            }
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap hashMap = f16311n;
        synchronized (hashMap) {
            try {
                if (!hashMap.containsKey(this.f16314c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f16314c, 10);
                    handlerThread.start();
                    hashMap.put(this.f16314c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) hashMap.get(this.f16314c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final void c() {
        HashSet hashSet = this.f16316e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(this.f16314c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
