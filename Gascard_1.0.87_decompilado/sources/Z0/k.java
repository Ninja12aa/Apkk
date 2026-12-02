package Z0;

import B0.K;
import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.view.Window;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import s5.C1686n;
import t5.p;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k implements X0.a {

    /* renamed from: c, reason: collision with root package name */
    public static volatile k f5316c;

    /* renamed from: d, reason: collision with root package name */
    public static final ReentrantLock f5317d = new ReentrantLock();

    /* renamed from: a, reason: collision with root package name */
    public final a f5318a;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f5319b = new CopyOnWriteArrayList();

    public k(i iVar) {
        this.f5318a = iVar;
        if (iVar != null) {
            iVar.d(new Q3.c(23, this));
        }
    }

    @Override // X0.a
    public final void a(G.c cVar) {
        synchronized (f5317d) {
            try {
                if (this.f5318a == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = this.f5319b.iterator();
                while (it.hasNext()) {
                    j jVar = (j) it.next();
                    if (jVar.f5314b == cVar) {
                        arrayList.add(jVar);
                    }
                }
                this.f5319b.removeAll(arrayList);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Activity activity = ((j) it2.next()).f5313a;
                    CopyOnWriteArrayList copyOnWriteArrayList = this.f5319b;
                    if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                        Iterator it3 = copyOnWriteArrayList.iterator();
                        while (it3.hasNext()) {
                            if (((j) it3.next()).f5313a.equals(activity)) {
                                break;
                            }
                        }
                    }
                    a aVar = this.f5318a;
                    if (aVar != null) {
                        ((i) aVar).b(activity);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // X0.a
    public final void b(Context context, J0.d dVar, G.c cVar) {
        Activity activity;
        Object obj;
        WindowManager.LayoutParams attributes;
        C1686n c1686n = null;
        r1 = null;
        IBinder iBinder = null;
        W0.j jVar = null;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        p pVar = p.f13078H;
        if (activity != null) {
            ReentrantLock reentrantLock = f5317d;
            reentrantLock.lock();
            try {
                a aVar = this.f5318a;
                if (aVar == null) {
                    cVar.accept(new W0.j(pVar));
                    return;
                }
                CopyOnWriteArrayList copyOnWriteArrayList = this.f5319b;
                boolean z3 = false;
                if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (((j) it.next()).f5313a.equals(activity)) {
                            z3 = true;
                            break;
                        }
                    }
                }
                j jVar2 = new j(activity, dVar, cVar);
                copyOnWriteArrayList.add(jVar2);
                if (!z3) {
                    i iVar = (i) aVar;
                    Window window = activity.getWindow();
                    if (window != null && (attributes = window.getAttributes()) != null) {
                        iBinder = attributes.token;
                    }
                    if (iBinder != null) {
                        iVar.c(iBinder, activity);
                    } else {
                        activity.getWindow().getDecorView().addOnAttachStateChangeListener(new K(iVar, activity));
                    }
                } else {
                    Iterator it2 = copyOnWriteArrayList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            obj = it2.next();
                            if (activity.equals(((j) obj).f5313a)) {
                                break;
                            }
                        } else {
                            obj = null;
                            break;
                        }
                    }
                    j jVar3 = (j) obj;
                    if (jVar3 != null) {
                        jVar = jVar3.f5315c;
                    }
                    if (jVar != null) {
                        jVar2.f5315c = jVar;
                        jVar2.f5314b.accept(jVar);
                    }
                }
                reentrantLock.unlock();
                c1686n = C1686n.f12852a;
            } finally {
                reentrantLock.unlock();
            }
        }
        if (c1686n == null) {
            cVar.accept(new W0.j(pVar));
        }
    }
}
