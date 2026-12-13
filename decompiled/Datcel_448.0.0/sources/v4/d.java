package v4;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: o, reason: collision with root package name */
    public static final HashMap f17114o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final Context f17115a;

    /* renamed from: b, reason: collision with root package name */
    public final y f17116b;

    /* renamed from: c, reason: collision with root package name */
    public final String f17117c;

    /* renamed from: g, reason: collision with root package name */
    public boolean f17121g;

    /* renamed from: h, reason: collision with root package name */
    public final Intent f17122h;

    /* renamed from: i, reason: collision with root package name */
    public final B f17123i;
    public p4.o m;

    /* renamed from: n, reason: collision with root package name */
    public IInterface f17126n;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f17118d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f17119e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public final Object f17120f = new Object();

    /* renamed from: k, reason: collision with root package name */
    public final p4.l f17125k = new p4.l(this, 2);
    public final AtomicInteger l = new AtomicInteger(0);

    /* renamed from: j, reason: collision with root package name */
    public final WeakReference f17124j = new WeakReference(null);

    public d(Context context, y yVar, String str, Intent intent, B b9) {
        this.f17115a = context;
        this.f17116b = yVar;
        this.f17117c = str;
        this.f17122h = intent;
        this.f17123i = b9;
    }

    public static void b(d dVar, z zVar) {
        IInterface iInterface = dVar.f17126n;
        ArrayList arrayList = dVar.f17118d;
        y yVar = dVar.f17116b;
        if (iInterface != null || dVar.f17121g) {
            if (!dVar.f17121g) {
                zVar.run();
                return;
            } else {
                yVar.b("Waiting to bind to the service.", new Object[0]);
                arrayList.add(zVar);
                return;
            }
        }
        yVar.b("Initiate binding to the service.", new Object[0]);
        arrayList.add(zVar);
        p4.o oVar = new p4.o(dVar, 2);
        dVar.m = oVar;
        dVar.f17121g = true;
        if (dVar.f17115a.bindService(dVar.f17122h, oVar, 1)) {
            return;
        }
        yVar.b("Failed to bind to the service.", new Object[0]);
        dVar.f17121g = false;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((z) it.next()).a(new e("Failed to bind to the service."));
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap hashMap = f17114o;
        synchronized (hashMap) {
            try {
                if (!hashMap.containsKey(this.f17117c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f17117c, 10);
                    handlerThread.start();
                    hashMap.put(this.f17117c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) hashMap.get(this.f17117c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final void c(z zVar, TaskCompletionSource taskCompletionSource) {
        a().post(new A(this, zVar.c(), taskCompletionSource, zVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f17120f) {
            this.f17119e.remove(taskCompletionSource);
        }
        a().post(new c(this, 1));
    }

    public final void e() {
        HashSet hashSet = this.f17119e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(this.f17117c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
