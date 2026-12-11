package B;

import D.InterfaceC0086i0;
import D.InterfaceC0088j0;
import android.media.ImageReader;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class n0 implements InterfaceC0088j0, H {

    /* renamed from: S, reason: collision with root package name */
    public final Object f240S;

    /* renamed from: T, reason: collision with root package name */
    public final m0 f241T;

    /* renamed from: U, reason: collision with root package name */
    public int f242U;

    /* renamed from: V, reason: collision with root package name */
    public final J f243V;

    /* renamed from: W, reason: collision with root package name */
    public boolean f244W;

    /* renamed from: X, reason: collision with root package name */
    public final C0010d f245X;

    /* renamed from: Y, reason: collision with root package name */
    public InterfaceC0086i0 f246Y;

    /* renamed from: Z, reason: collision with root package name */
    public Executor f247Z;

    /* renamed from: a0, reason: collision with root package name */
    public final LongSparseArray f248a0;

    /* renamed from: b0, reason: collision with root package name */
    public final LongSparseArray f249b0;

    /* renamed from: c0, reason: collision with root package name */
    public int f250c0;

    /* renamed from: d0, reason: collision with root package name */
    public final ArrayList f251d0;

    /* renamed from: e0, reason: collision with root package name */
    public final ArrayList f252e0;

    public n0(int i5, int i6, int i7, int i8) {
        C0010d c0010d = new C0010d(ImageReader.newInstance(i5, i6, i7, i8));
        this.f240S = new Object();
        this.f241T = new m0(0, this);
        this.f242U = 0;
        this.f243V = new J(1, this);
        this.f244W = false;
        this.f248a0 = new LongSparseArray();
        this.f249b0 = new LongSparseArray();
        this.f252e0 = new ArrayList();
        this.f245X = c0010d;
        this.f250c0 = 0;
        this.f251d0 = new ArrayList(h());
    }

    @Override // B.H
    public final void a(I i5) {
        synchronized (this.f240S) {
            b(i5);
        }
    }

    @Override // D.InterfaceC0088j0
    public final InterfaceC0021i0 acquireLatestImage() {
        synchronized (this.f240S) {
            try {
                if (this.f251d0.isEmpty()) {
                    return null;
                }
                if (this.f250c0 >= this.f251d0.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = new ArrayList();
                for (int i5 = 0; i5 < this.f251d0.size() - 1; i5++) {
                    if (!this.f252e0.contains(this.f251d0.get(i5))) {
                        arrayList.add((InterfaceC0021i0) this.f251d0.get(i5));
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0021i0) it.next()).close();
                }
                int size = this.f251d0.size();
                ArrayList arrayList2 = this.f251d0;
                this.f250c0 = size;
                InterfaceC0021i0 interfaceC0021i0 = (InterfaceC0021i0) arrayList2.get(size - 1);
                this.f252e0.add(interfaceC0021i0);
                return interfaceC0021i0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(I i5) {
        synchronized (this.f240S) {
            try {
                int indexOf = this.f251d0.indexOf(i5);
                if (indexOf >= 0) {
                    this.f251d0.remove(indexOf);
                    int i6 = this.f250c0;
                    if (indexOf <= i6) {
                        this.f250c0 = i6 - 1;
                    }
                }
                this.f252e0.remove(i5);
                if (this.f242U > 0) {
                    f(this.f245X);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(v0 v0Var) {
        InterfaceC0086i0 interfaceC0086i0;
        Executor executor;
        synchronized (this.f240S) {
            try {
                if (this.f251d0.size() < h()) {
                    v0Var.a(this);
                    this.f251d0.add(v0Var);
                    interfaceC0086i0 = this.f246Y;
                    executor = this.f247Z;
                } else {
                    B5.a.b("TAG", "Maximum image number reached.");
                    v0Var.close();
                    interfaceC0086i0 = null;
                    executor = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (interfaceC0086i0 != null) {
            if (executor != null) {
                executor.execute(new RunnableC0008c(2, this, interfaceC0086i0));
            } else {
                interfaceC0086i0.b(this);
            }
        }
    }

    @Override // D.InterfaceC0088j0
    public final void close() {
        synchronized (this.f240S) {
            try {
                if (this.f244W) {
                    return;
                }
                Iterator it = new ArrayList(this.f251d0).iterator();
                while (it.hasNext()) {
                    ((InterfaceC0021i0) it.next()).close();
                }
                this.f251d0.clear();
                this.f245X.close();
                this.f244W = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // D.InterfaceC0088j0
    public final int d() {
        int d4;
        synchronized (this.f240S) {
            d4 = this.f245X.d();
        }
        return d4;
    }

    @Override // D.InterfaceC0088j0
    public final void e() {
        synchronized (this.f240S) {
            this.f245X.e();
            this.f246Y = null;
            this.f247Z = null;
            this.f242U = 0;
        }
    }

    public final void f(InterfaceC0088j0 interfaceC0088j0) {
        InterfaceC0021i0 interfaceC0021i0;
        synchronized (this.f240S) {
            try {
                if (this.f244W) {
                    return;
                }
                int size = this.f249b0.size() + this.f251d0.size();
                if (size >= interfaceC0088j0.h()) {
                    B5.a.b("MetadataImageReader", "Skip to acquire the next image because the acquired image count has reached the max images count.");
                    return;
                }
                do {
                    try {
                        interfaceC0021i0 = interfaceC0088j0.j();
                        if (interfaceC0021i0 != null) {
                            this.f242U--;
                            size++;
                            this.f249b0.put(interfaceC0021i0.g().c(), interfaceC0021i0);
                            g();
                        }
                    } catch (IllegalStateException e6) {
                        String g2 = B5.a.g("MetadataImageReader");
                        if (B5.a.f(3, g2)) {
                            Log.d(g2, "Failed to acquire next image.", e6);
                        }
                        interfaceC0021i0 = null;
                    }
                    if (interfaceC0021i0 == null || this.f242U <= 0) {
                        break;
                    }
                } while (size < interfaceC0088j0.h());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        synchronized (this.f240S) {
            try {
                for (int size = this.f248a0.size() - 1; size >= 0; size--) {
                    InterfaceC0017g0 interfaceC0017g0 = (InterfaceC0017g0) this.f248a0.valueAt(size);
                    long c6 = interfaceC0017g0.c();
                    InterfaceC0021i0 interfaceC0021i0 = (InterfaceC0021i0) this.f249b0.get(c6);
                    if (interfaceC0021i0 != null) {
                        this.f249b0.remove(c6);
                        this.f248a0.removeAt(size);
                        c(new v0(interfaceC0021i0, null, interfaceC0017g0));
                    }
                }
                k();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // D.InterfaceC0088j0
    public final int getHeight() {
        int height;
        synchronized (this.f240S) {
            height = this.f245X.getHeight();
        }
        return height;
    }

    @Override // D.InterfaceC0088j0
    public final Surface getSurface() {
        Surface surface;
        synchronized (this.f240S) {
            surface = this.f245X.getSurface();
        }
        return surface;
    }

    @Override // D.InterfaceC0088j0
    public final int getWidth() {
        int width;
        synchronized (this.f240S) {
            width = this.f245X.getWidth();
        }
        return width;
    }

    @Override // D.InterfaceC0088j0
    public final int h() {
        int h6;
        synchronized (this.f240S) {
            h6 = this.f245X.h();
        }
        return h6;
    }

    @Override // D.InterfaceC0088j0
    public final void i(InterfaceC0086i0 interfaceC0086i0, Executor executor) {
        synchronized (this.f240S) {
            interfaceC0086i0.getClass();
            this.f246Y = interfaceC0086i0;
            executor.getClass();
            this.f247Z = executor;
            this.f245X.i(this.f243V, executor);
        }
    }

    @Override // D.InterfaceC0088j0
    public final InterfaceC0021i0 j() {
        synchronized (this.f240S) {
            try {
                if (this.f251d0.isEmpty()) {
                    return null;
                }
                if (this.f250c0 >= this.f251d0.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = this.f251d0;
                int i5 = this.f250c0;
                this.f250c0 = i5 + 1;
                InterfaceC0021i0 interfaceC0021i0 = (InterfaceC0021i0) arrayList.get(i5);
                this.f252e0.add(interfaceC0021i0);
                return interfaceC0021i0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k() {
        synchronized (this.f240S) {
            try {
                if (this.f249b0.size() != 0 && this.f248a0.size() != 0) {
                    long keyAt = this.f249b0.keyAt(0);
                    Long valueOf = Long.valueOf(keyAt);
                    long keyAt2 = this.f248a0.keyAt(0);
                    v0.e.a(!Long.valueOf(keyAt2).equals(valueOf));
                    if (keyAt2 > keyAt) {
                        for (int size = this.f249b0.size() - 1; size >= 0; size--) {
                            if (this.f249b0.keyAt(size) < keyAt2) {
                                ((InterfaceC0021i0) this.f249b0.valueAt(size)).close();
                                this.f249b0.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.f248a0.size() - 1; size2 >= 0; size2--) {
                            if (this.f248a0.keyAt(size2) < keyAt) {
                                this.f248a0.removeAt(size2);
                            }
                        }
                    }
                }
            } finally {
            }
        }
    }
}
