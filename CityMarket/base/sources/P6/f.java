package P6;

import W5.C1246k;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final HashMap f5925o = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f5927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5928c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5932g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Intent f5933h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final B f5934i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public e f5938m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public s f5939n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f5929d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f5930e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f5931f = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final w f5936k = new IBinder.DeathRecipient() { // from class: P6.w
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            f fVar = this.f5951a;
            fVar.f5927b.a("reportBinderDeath", new Object[0]);
            A a10 = (A) fVar.f5935j.get();
            if (a10 != null) {
                fVar.f5927b.a("calling onBinderDied", new Object[0]);
                a10.a();
            } else {
                fVar.f5927b.a("%s : Binder has died.", fVar.f5928c);
                Iterator it = fVar.f5929d.iterator();
                while (it.hasNext()) {
                    ((v) it.next()).a(new RemoteException(String.valueOf(fVar.f5928c).concat(" : Binder has died.")));
                }
                fVar.f5929d.clear();
            }
            synchronized (fVar.f5931f) {
                fVar.c();
            }
        }
    };

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicInteger f5937l = new AtomicInteger(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final WeakReference f5935j = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r7v4, types: [P6.w] */
    public f(Context context, u uVar, String str, Intent intent, B b10, A a10) {
        this.f5926a = context;
        this.f5927b = uVar;
        this.f5928c = str;
        this.f5933h = intent;
        this.f5934i = b10;
    }

    public static /* bridge */ /* synthetic */ void b(f fVar, v vVar) {
        s sVar = fVar.f5939n;
        ArrayList arrayList = fVar.f5929d;
        u uVar = fVar.f5927b;
        if (sVar != null || fVar.f5932g) {
            if (!fVar.f5932g) {
                vVar.run();
                return;
            } else {
                uVar.a("Waiting to bind to the service.", new Object[0]);
                arrayList.add(vVar);
                return;
            }
        }
        uVar.a("Initiate binding to the service.", new Object[0]);
        arrayList.add(vVar);
        e eVar = new e(fVar, null);
        fVar.f5938m = eVar;
        fVar.f5932g = true;
        if (fVar.f5926a.bindService(fVar.f5933h, eVar, 1)) {
            return;
        }
        uVar.a("Failed to bind to the service.", new Object[0]);
        fVar.f5932g = false;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((v) it.next()).a(new g());
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap map = f5925o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f5928c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f5928c, 10);
                    handlerThread.start();
                    map.put(this.f5928c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f5928c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final void c() {
        HashSet hashSet = this.f5930e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((C1246k) it.next()).c(new RemoteException(String.valueOf(this.f5928c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
