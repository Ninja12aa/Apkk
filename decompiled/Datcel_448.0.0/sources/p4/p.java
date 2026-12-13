package p4;

import V7.v;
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

/* loaded from: classes.dex */
public final class p {

    /* renamed from: n, reason: collision with root package name */
    public static final HashMap f14933n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final Context f14934a;

    /* renamed from: b, reason: collision with root package name */
    public final v f14935b;

    /* renamed from: g, reason: collision with root package name */
    public boolean f14940g;

    /* renamed from: h, reason: collision with root package name */
    public final Intent f14941h;
    public o l;
    public h m;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f14937d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f14938e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public final Object f14939f = new Object();

    /* renamed from: j, reason: collision with root package name */
    public final l f14943j = new l(this, 0);

    /* renamed from: k, reason: collision with root package name */
    public final AtomicInteger f14944k = new AtomicInteger(0);

    /* renamed from: c, reason: collision with root package name */
    public final String f14936c = "AppUpdateService";

    /* renamed from: i, reason: collision with root package name */
    public final WeakReference f14942i = new WeakReference(null);

    public p(Context context, v vVar, Intent intent) {
        this.f14934a = context;
        this.f14935b = vVar;
        this.f14941h = intent;
    }

    public static void b(p pVar, k kVar) {
        h hVar = pVar.m;
        ArrayList arrayList = pVar.f14937d;
        v vVar = pVar.f14935b;
        if (hVar != null || pVar.f14940g) {
            if (!pVar.f14940g) {
                kVar.run();
                return;
            } else {
                vVar.d("Waiting to bind to the service.", new Object[0]);
                arrayList.add(kVar);
                return;
            }
        }
        vVar.d("Initiate binding to the service.", new Object[0]);
        arrayList.add(kVar);
        o oVar = new o(pVar, 0);
        pVar.l = oVar;
        pVar.f14940g = true;
        if (pVar.f14934a.bindService(pVar.f14941h, oVar, 1)) {
            return;
        }
        vVar.d("Failed to bind to the service.", new Object[0]);
        pVar.f14940g = false;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            k kVar2 = (k) it.next();
            B6.b bVar = new B6.b("Failed to bind to the service.");
            TaskCompletionSource taskCompletionSource = kVar2.f14924a;
            if (taskCompletionSource != null) {
                taskCompletionSource.trySetException(bVar);
            }
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap hashMap = f14933n;
        synchronized (hashMap) {
            try {
                if (!hashMap.containsKey(this.f14936c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f14936c, 10);
                    handlerThread.start();
                    hashMap.put(this.f14936c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) hashMap.get(this.f14936c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final void c(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f14939f) {
            this.f14938e.remove(taskCompletionSource);
        }
        a().post(new m(this, 0));
    }

    public final void d() {
        HashSet hashSet = this.f14938e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(this.f14936c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
