package Jc;

import Rc.j;
import Tc.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: ListCompositeDisposable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements Gc.b, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedList f3885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f3886b;

    public c() {
    }

    public c(Iterable<? extends Gc.b> iterable) {
        io.reactivex.internal.functions.a.b(iterable, "resources is null");
        this.f3885a = new LinkedList();
        for (Gc.b bVar : iterable) {
            io.reactivex.internal.functions.a.b(bVar, "Disposable item is null");
            this.f3885a.add(bVar);
        }
    }

    public c(Gc.b... bVarArr) {
        io.reactivex.internal.functions.a.b(bVarArr, "resources is null");
        this.f3885a = new LinkedList();
        for (Gc.b bVar : bVarArr) {
            io.reactivex.internal.functions.a.b(bVar, "Disposable item is null");
            this.f3885a.add(bVar);
        }
    }

    @Override // Jc.b
    public final boolean a(Gc.b bVar) {
        io.reactivex.internal.functions.a.C0351a c0351a = io.reactivex.internal.functions.a.f29212a;
        if (!this.f3886b) {
            synchronized (this) {
                try {
                    if (!this.f3886b) {
                        LinkedList linkedList = this.f3885a;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.f3885a = linkedList;
                        }
                        linkedList.add(bVar);
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        bVar.dispose();
        return false;
    }

    @Override // Jc.b
    public final boolean b(Gc.b bVar) {
        if (!c(bVar)) {
            return false;
        }
        ((j) bVar).dispose();
        return true;
    }

    @Override // Jc.b
    public final boolean c(Gc.b bVar) {
        io.reactivex.internal.functions.a.C0351a c0351a = io.reactivex.internal.functions.a.f29212a;
        if (this.f3886b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f3886b) {
                    return false;
                }
                LinkedList linkedList = this.f3885a;
                if (linkedList != null && linkedList.remove(bVar)) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // Gc.b
    public final void dispose() {
        if (this.f3886b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f3886b) {
                    return;
                }
                this.f3886b = true;
                LinkedList linkedList = this.f3885a;
                ArrayList arrayList = null;
                this.f3885a = null;
                if (linkedList == null) {
                    return;
                }
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    try {
                        ((Gc.b) it.next()).dispose();
                    } catch (Throwable th) {
                        Hc.b.a(th);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(th);
                    }
                }
                if (arrayList != null) {
                    if (arrayList.size() != 1) {
                        throw new Hc.a(arrayList);
                    }
                    throw f.c((Throwable) arrayList.get(0));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
