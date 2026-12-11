package q1;

import G4.s;
import M.p;
import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.view.Window;
import android.view.WindowManager;
import i1.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import n1.C1638j;
import o1.InterfaceC1660a;

/* loaded from: classes.dex */
public final class k implements InterfaceC1660a {

    /* renamed from: c, reason: collision with root package name */
    public static volatile k f11539c;

    /* renamed from: d, reason: collision with root package name */
    public static final ReentrantLock f11540d = new ReentrantLock();

    /* renamed from: a, reason: collision with root package name */
    public final i f11541a;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f11542b = new CopyOnWriteArrayList();

    public k(i iVar) {
        this.f11541a = iVar;
        if (iVar != null) {
            iVar.d(new n(13, this));
        }
    }

    @Override // o1.InterfaceC1660a
    public final void a(Context context, X0.c cVar, p pVar) {
        Object obj;
        WindowManager.LayoutParams attributes;
        F4.p pVar2 = null;
        r1 = null;
        IBinder iBinder = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        s sVar = s.f1729S;
        if (activity != null) {
            ReentrantLock reentrantLock = f11540d;
            reentrantLock.lock();
            try {
                i iVar = this.f11541a;
                if (iVar == null) {
                    pVar.accept(new C1638j(sVar));
                    return;
                }
                CopyOnWriteArrayList copyOnWriteArrayList = this.f11542b;
                boolean z2 = false;
                if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (((j) it.next()).f11536a.equals(activity)) {
                            z2 = true;
                            break;
                        }
                    }
                }
                j jVar = new j(activity, cVar, pVar);
                copyOnWriteArrayList.add(jVar);
                if (z2) {
                    Iterator it2 = copyOnWriteArrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj = null;
                            break;
                        } else {
                            obj = it2.next();
                            if (activity.equals(((j) obj).f11536a)) {
                                break;
                            }
                        }
                    }
                    j jVar2 = (j) obj;
                    C1638j c1638j = jVar2 != null ? jVar2.f11538c : null;
                    if (c1638j != null) {
                        jVar.f11538c = c1638j;
                        jVar.f11537b.accept(c1638j);
                    }
                } else {
                    Window window = activity.getWindow();
                    if (window != null && (attributes = window.getAttributes()) != null) {
                        iBinder = attributes.token;
                    }
                    if (iBinder != null) {
                        iVar.c(iBinder, activity);
                    } else {
                        activity.getWindow().getDecorView().addOnAttachStateChangeListener(new h(iVar, activity));
                    }
                }
                reentrantLock.unlock();
                pVar2 = F4.p.f1660a;
            } finally {
                reentrantLock.unlock();
            }
        }
        if (pVar2 == null) {
            pVar.accept(new C1638j(sVar));
        }
    }

    @Override // o1.InterfaceC1660a
    public final void b(p pVar) {
        synchronized (f11540d) {
            try {
                if (this.f11541a == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = this.f11542b.iterator();
                while (it.hasNext()) {
                    j jVar = (j) it.next();
                    if (jVar.f11537b == pVar) {
                        arrayList.add(jVar);
                    }
                }
                this.f11542b.removeAll(arrayList);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Activity activity = ((j) it2.next()).f11536a;
                    CopyOnWriteArrayList copyOnWriteArrayList = this.f11542b;
                    if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                        Iterator it3 = copyOnWriteArrayList.iterator();
                        while (it3.hasNext()) {
                            if (((j) it3.next()).f11536a.equals(activity)) {
                                break;
                            }
                        }
                    }
                    i iVar = this.f11541a;
                    if (iVar != null) {
                        iVar.b(activity);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
