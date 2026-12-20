package p076ec;

import A3.f;
import android.os.HandlerThread;
import com.google.firebase.crashlytics.internal.common.A;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

/* JADX INFO: compiled from: DatabaseWorkerPool.java */
/* JADX INFO: loaded from: classes3.dex */
public class k implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedList<h> f26950d = new LinkedList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f26951e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet f26952f = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f26953g = new HashMap();

    public k(String str, int i10, int i11) {
        this.f26947a = str;
        this.f26948b = i10;
        this.f26949c = i11;
    }

    @Override // p076ec.j
    public final synchronized void a(h hVar) {
        this.f26950d.add(hVar);
        Iterator it = new HashSet(this.f26951e).iterator();
        while (it.hasNext()) {
            e((i) it.next());
        }
    }

    @Override // p076ec.j
    public final synchronized void c() {
        try {
            for (i iVar : this.f26951e) {
                synchronized (iVar) {
                    HandlerThread handlerThread = iVar.f26942c;
                    if (handlerThread != null) {
                        handlerThread.quit();
                        iVar.f26942c = null;
                        iVar.f26943d = null;
                    }
                }
            }
            for (i iVar2 : this.f26952f) {
                synchronized (iVar2) {
                    HandlerThread handlerThread2 = iVar2.f26942c;
                    if (handlerThread2 != null) {
                        handlerThread2.quit();
                        iVar2.f26942c = null;
                        iVar2.f26943d = null;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized h d(i iVar) {
        h next;
        i iVar2;
        try {
            ListIterator<h> listIterator = this.f26950d.listIterator();
            do {
                if (!listIterator.hasNext()) {
                    return null;
                }
                next = listIterator.next();
                iVar2 = next.a() != null ? (i) this.f26953g.get(next.a()) : null;
                if (iVar2 == null) {
                    break;
                }
            } while (iVar2 != iVar);
            listIterator.remove();
            return next;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void e(i iVar) {
        try {
            h hVarD = d(iVar);
            if (hVarD != null) {
                this.f26952f.add(iVar);
                this.f26951e.remove(iVar);
                if (hVarD.a() != null) {
                    this.f26953g.put(hVarD.a(), iVar);
                }
                iVar.f26943d.post(new f(29, iVar, hVarD));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p076ec.j
    public final synchronized void start() {
        for (int i10 = 0; i10 < this.f26948b; i10++) {
            i iVar = new i(this.f26947a + i10, this.f26949c);
            iVar.a(new A(6, this, iVar));
            this.f26951e.add(iVar);
        }
    }
}
