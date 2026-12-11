package D;

import B.C0009c0;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: D.q0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0102q0 implements InterfaceC0107t0 {

    /* renamed from: V, reason: collision with root package name */
    public Object f1158V;

    /* renamed from: U, reason: collision with root package name */
    public Object f1157U = new Object();

    /* renamed from: T, reason: collision with root package name */
    public int f1156T = 0;

    /* renamed from: S, reason: collision with root package name */
    public boolean f1155S = false;

    /* renamed from: W, reason: collision with root package name */
    public Object f1159W = new HashMap();

    /* renamed from: X, reason: collision with root package name */
    public Serializable f1160X = new CopyOnWriteArraySet();

    public C0102q0(Object obj) {
        this.f1158V = new AtomicReference(obj);
    }

    @Override // D.InterfaceC0107t0
    public void a(Executor executor, InterfaceC0105s0 interfaceC0105s0) {
        S0 s02;
        synchronized (this.f1157U) {
            d(interfaceC0105s0);
            s02 = new S0((AtomicReference) this.f1158V, executor, interfaceC0105s0);
            ((HashMap) this.f1159W).put(interfaceC0105s0, s02);
            ((CopyOnWriteArraySet) this.f1160X).add(s02);
        }
        s02.a(0);
    }

    public C0009c0 b() {
        F2.C.b(((E2.i) this.f1157U) != null, "Must set register function");
        F2.C.b(((E2.i) this.f1158V) != null, "Must set unregister function");
        F2.C.b(((C2.k) this.f1159W) != null, "Must set holder");
        E2.g gVar = (E2.g) ((C2.k) this.f1159W).f831b;
        F2.C.i(gVar, "Key must not be null");
        return new C0009c0(14, new E2.x(this, (C2.k) this.f1159W, (C2.d[]) this.f1160X, this.f1155S, this.f1156T), new C0009c0(this, gVar));
    }

    @Override // D.InterfaceC0107t0
    public ListenableFuture c() {
        Object obj = ((AtomicReference) this.f1158V).get();
        return obj instanceof C0089k ? new H.n(1, ((C0089k) obj).f1128a) : H.l.e(obj);
    }

    public void d(InterfaceC0105s0 interfaceC0105s0) {
        S0 s02 = (S0) ((HashMap) this.f1159W).remove(interfaceC0105s0);
        if (s02 != null) {
            s02.f981U.set(false);
            ((CopyOnWriteArraySet) this.f1160X).remove(s02);
        }
    }

    public void e(Object obj) {
        Iterator it;
        int i5;
        synchronized (this.f1157U) {
            try {
                if (Objects.equals(((AtomicReference) this.f1158V).getAndSet(obj), obj)) {
                    return;
                }
                int i6 = this.f1156T + 1;
                this.f1156T = i6;
                if (this.f1155S) {
                    return;
                }
                this.f1155S = true;
                Iterator it2 = ((CopyOnWriteArraySet) this.f1160X).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        ((S0) it2.next()).a(i6);
                    } else {
                        synchronized (this.f1157U) {
                            try {
                                if (this.f1156T == i6) {
                                    this.f1155S = false;
                                    return;
                                } else {
                                    it = ((CopyOnWriteArraySet) this.f1160X).iterator();
                                    i5 = this.f1156T;
                                }
                            } finally {
                            }
                        }
                        it2 = it;
                        i6 = i5;
                    }
                }
            } finally {
            }
        }
    }

    @Override // D.InterfaceC0107t0
    public void k(InterfaceC0105s0 interfaceC0105s0) {
        synchronized (this.f1157U) {
            d(interfaceC0105s0);
        }
    }
}
