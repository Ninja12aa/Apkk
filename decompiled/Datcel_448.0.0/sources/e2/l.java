package e2;

import O6.r;
import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.view.Window;
import android.view.WindowManager;
import b2.C0432k;
import c2.InterfaceC0519a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import x7.C1502k;
import y7.o;

/* loaded from: classes.dex */
public final class l implements InterfaceC0519a {

    /* renamed from: c, reason: collision with root package name */
    public static volatile l f11531c;

    /* renamed from: d, reason: collision with root package name */
    public static final ReentrantLock f11532d = new ReentrantLock();

    /* renamed from: a, reason: collision with root package name */
    public final j f11533a;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f11534b = new CopyOnWriteArrayList();

    public l(j jVar) {
        this.f11533a = jVar;
        if (jVar != null) {
            jVar.d(new Y6.f(this, 11));
        }
    }

    @Override // c2.InterfaceC0519a
    public final void a(r rVar) {
        synchronized (f11532d) {
            try {
                if (this.f11533a == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = this.f11534b.iterator();
                while (it.hasNext()) {
                    k kVar = (k) it.next();
                    if (kVar.f11529b == rVar) {
                        arrayList.add(kVar);
                    }
                }
                this.f11534b.removeAll(arrayList);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Activity activity = ((k) it2.next()).f11528a;
                    CopyOnWriteArrayList copyOnWriteArrayList = this.f11534b;
                    if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                        Iterator it3 = copyOnWriteArrayList.iterator();
                        while (it3.hasNext()) {
                            if (((k) it3.next()).f11528a.equals(activity)) {
                                break;
                            }
                        }
                    }
                    j jVar = this.f11533a;
                    if (jVar != null) {
                        jVar.b(activity);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // c2.InterfaceC0519a
    public final void b(Context context, L1.b bVar, r rVar) {
        Object obj;
        WindowManager.LayoutParams attributes;
        C1502k c1502k = null;
        r1 = null;
        IBinder iBinder = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        o oVar = o.f17859a;
        if (activity != null) {
            ReentrantLock reentrantLock = f11532d;
            reentrantLock.lock();
            try {
                j jVar = this.f11533a;
                if (jVar == null) {
                    rVar.accept(new C0432k(oVar));
                    return;
                }
                CopyOnWriteArrayList copyOnWriteArrayList = this.f11534b;
                boolean z8 = false;
                if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (((k) it.next()).f11528a.equals(activity)) {
                            z8 = true;
                            break;
                        }
                    }
                }
                k kVar = new k(activity, bVar, rVar);
                copyOnWriteArrayList.add(kVar);
                if (z8) {
                    Iterator it2 = copyOnWriteArrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj = null;
                            break;
                        } else {
                            obj = it2.next();
                            if (activity.equals(((k) obj).f11528a)) {
                                break;
                            }
                        }
                    }
                    k kVar2 = (k) obj;
                    C0432k c0432k = kVar2 != null ? kVar2.f11530c : null;
                    if (c0432k != null) {
                        kVar.f11530c = c0432k;
                        kVar.f11529b.accept(c0432k);
                    }
                } else {
                    Window window = activity.getWindow();
                    if (window != null && (attributes = window.getAttributes()) != null) {
                        iBinder = attributes.token;
                    }
                    if (iBinder != null) {
                        jVar.c(iBinder, activity);
                    } else {
                        activity.getWindow().getDecorView().addOnAttachStateChangeListener(new i(jVar, activity));
                    }
                }
                reentrantLock.unlock();
                c1502k = C1502k.f17666a;
            } finally {
                reentrantLock.unlock();
            }
        }
        if (c1502k == null) {
            rVar.accept(new C0432k(oVar));
        }
    }
}
