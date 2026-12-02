package B;

import H.InterfaceC0078h0;
import H.InterfaceC0080i0;
import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class p0 implements InterfaceC0080i0, H {

    /* renamed from: H, reason: collision with root package name */
    public final Object f282H;

    /* renamed from: L, reason: collision with root package name */
    public final o0 f283L;

    /* renamed from: M, reason: collision with root package name */
    public int f284M;

    /* renamed from: Q, reason: collision with root package name */
    public final C0036y f285Q;

    /* renamed from: X, reason: collision with root package name */
    public boolean f286X;

    /* renamed from: Y, reason: collision with root package name */
    public final C0006d f287Y;

    /* renamed from: Z, reason: collision with root package name */
    public InterfaceC0078h0 f288Z;

    /* renamed from: a0, reason: collision with root package name */
    public Executor f289a0;

    /* renamed from: b0, reason: collision with root package name */
    public final LongSparseArray f290b0;

    /* renamed from: c0, reason: collision with root package name */
    public final LongSparseArray f291c0;

    /* renamed from: d0, reason: collision with root package name */
    public int f292d0;

    /* renamed from: e0, reason: collision with root package name */
    public final ArrayList f293e0;

    /* renamed from: f0, reason: collision with root package name */
    public final ArrayList f294f0;

    public p0(int i6, int i7, int i8, int i9) {
        C0006d c0006d = new C0006d(ImageReader.newInstance(i6, i7, i8, i9));
        this.f282H = new Object();
        this.f283L = new o0(0, this);
        this.f284M = 0;
        this.f285Q = new C0036y(2, this);
        this.f286X = false;
        this.f290b0 = new LongSparseArray();
        this.f291c0 = new LongSparseArray();
        this.f294f0 = new ArrayList();
        this.f287Y = c0006d;
        this.f292d0 = 0;
        this.f293e0 = new ArrayList(L());
    }

    @Override // H.InterfaceC0080i0
    public final void E() {
        synchronized (this.f282H) {
            this.f287Y.E();
            this.f288Z = null;
            this.f289a0 = null;
            this.f284M = 0;
        }
    }

    @Override // H.InterfaceC0080i0
    public final int L() {
        int L3;
        synchronized (this.f282H) {
            L3 = this.f287Y.L();
        }
        return L3;
    }

    @Override // H.InterfaceC0080i0
    public final InterfaceC0019j0 O() {
        synchronized (this.f282H) {
            try {
                if (this.f293e0.isEmpty()) {
                    return null;
                }
                if (this.f292d0 < this.f293e0.size()) {
                    ArrayList arrayList = this.f293e0;
                    int i6 = this.f292d0;
                    this.f292d0 = i6 + 1;
                    InterfaceC0019j0 interfaceC0019j0 = (InterfaceC0019j0) arrayList.get(i6);
                    this.f294f0.add(interfaceC0019j0);
                    return interfaceC0019j0;
                }
                throw new IllegalStateException("Maximum image number reached.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // B.H
    public final void a(I i6) {
        synchronized (this.f282H) {
            b(i6);
        }
    }

    @Override // H.InterfaceC0080i0
    public final InterfaceC0019j0 acquireLatestImage() {
        synchronized (this.f282H) {
            try {
                if (this.f293e0.isEmpty()) {
                    return null;
                }
                if (this.f292d0 < this.f293e0.size()) {
                    ArrayList arrayList = new ArrayList();
                    for (int i6 = 0; i6 < this.f293e0.size() - 1; i6++) {
                        if (!this.f294f0.contains(this.f293e0.get(i6))) {
                            arrayList.add((InterfaceC0019j0) this.f293e0.get(i6));
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC0019j0) it.next()).close();
                    }
                    int size = this.f293e0.size();
                    ArrayList arrayList2 = this.f293e0;
                    this.f292d0 = size;
                    InterfaceC0019j0 interfaceC0019j0 = (InterfaceC0019j0) arrayList2.get(size - 1);
                    this.f294f0.add(interfaceC0019j0);
                    return interfaceC0019j0;
                }
                throw new IllegalStateException("Maximum image number reached.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(I i6) {
        synchronized (this.f282H) {
            try {
                int indexOf = this.f293e0.indexOf(i6);
                if (indexOf >= 0) {
                    this.f293e0.remove(indexOf);
                    int i7 = this.f292d0;
                    if (indexOf <= i7) {
                        this.f292d0 = i7 - 1;
                    }
                }
                this.f294f0.remove(i6);
                if (this.f284M > 0) {
                    d(this.f287Y);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(z0 z0Var) {
        InterfaceC0078h0 interfaceC0078h0;
        Executor executor;
        synchronized (this.f282H) {
            try {
                if (this.f293e0.size() < L()) {
                    z0Var.a(this);
                    this.f293e0.add(z0Var);
                    interfaceC0078h0 = this.f288Z;
                    executor = this.f289a0;
                } else {
                    E1.x.a("TAG", "Maximum image number reached.");
                    z0Var.close();
                    interfaceC0078h0 = null;
                    executor = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (interfaceC0078h0 != null) {
            if (executor != null) {
                executor.execute(new RunnableC0004c(this, 3, interfaceC0078h0));
            } else {
                interfaceC0078h0.b(this);
            }
        }
    }

    @Override // H.InterfaceC0080i0
    public final void close() {
        synchronized (this.f282H) {
            try {
                if (this.f286X) {
                    return;
                }
                Iterator it = new ArrayList(this.f293e0).iterator();
                while (it.hasNext()) {
                    ((InterfaceC0019j0) it.next()).close();
                }
                this.f293e0.clear();
                this.f287Y.close();
                this.f286X = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(InterfaceC0080i0 interfaceC0080i0) {
        InterfaceC0019j0 interfaceC0019j0;
        synchronized (this.f282H) {
            try {
                if (this.f286X) {
                    return;
                }
                int size = this.f291c0.size() + this.f293e0.size();
                if (size >= interfaceC0080i0.L()) {
                    E1.x.a("MetadataImageReader", "Skip to acquire the next image because the acquired image count has reached the max images count.");
                    return;
                }
                do {
                    try {
                        interfaceC0019j0 = interfaceC0080i0.O();
                        if (interfaceC0019j0 != null) {
                            this.f284M--;
                            size++;
                            this.f291c0.put(interfaceC0019j0.k().d(), interfaceC0019j0);
                            e();
                        }
                    } catch (IllegalStateException e5) {
                        E1.x.b("MetadataImageReader", "Failed to acquire next image.", e5);
                        interfaceC0019j0 = null;
                    }
                    if (interfaceC0019j0 == null || this.f284M <= 0) {
                        break;
                    }
                } while (size < interfaceC0080i0.L());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        synchronized (this.f282H) {
            try {
                for (int size = this.f290b0.size() - 1; size >= 0; size--) {
                    InterfaceC0007d0 interfaceC0007d0 = (InterfaceC0007d0) this.f290b0.valueAt(size);
                    long d6 = interfaceC0007d0.d();
                    InterfaceC0019j0 interfaceC0019j0 = (InterfaceC0019j0) this.f291c0.get(d6);
                    if (interfaceC0019j0 != null) {
                        this.f291c0.remove(d6);
                        this.f290b0.removeAt(size);
                        c(new z0(interfaceC0019j0, null, interfaceC0007d0));
                    }
                }
                f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f() {
        synchronized (this.f282H) {
            try {
                if (this.f291c0.size() != 0 && this.f290b0.size() != 0) {
                    long keyAt = this.f291c0.keyAt(0);
                    Long valueOf = Long.valueOf(keyAt);
                    long keyAt2 = this.f290b0.keyAt(0);
                    AbstractC1394c.b(!Long.valueOf(keyAt2).equals(valueOf));
                    if (keyAt2 > keyAt) {
                        for (int size = this.f291c0.size() - 1; size >= 0; size--) {
                            if (this.f291c0.keyAt(size) < keyAt2) {
                                ((InterfaceC0019j0) this.f291c0.valueAt(size)).close();
                                this.f291c0.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.f290b0.size() - 1; size2 >= 0; size2--) {
                            if (this.f290b0.keyAt(size2) < keyAt) {
                                this.f290b0.removeAt(size2);
                            }
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Override // H.InterfaceC0080i0
    public final int getHeight() {
        int height;
        synchronized (this.f282H) {
            height = this.f287Y.getHeight();
        }
        return height;
    }

    @Override // H.InterfaceC0080i0
    public final Surface getSurface() {
        Surface surface;
        synchronized (this.f282H) {
            surface = this.f287Y.getSurface();
        }
        return surface;
    }

    @Override // H.InterfaceC0080i0
    public final int getWidth() {
        int width;
        synchronized (this.f282H) {
            width = this.f287Y.getWidth();
        }
        return width;
    }

    @Override // H.InterfaceC0080i0
    public final void s(InterfaceC0078h0 interfaceC0078h0, Executor executor) {
        synchronized (this.f282H) {
            interfaceC0078h0.getClass();
            this.f288Z = interfaceC0078h0;
            executor.getClass();
            this.f289a0 = executor;
            this.f287Y.s(this.f285Q, executor);
        }
    }

    @Override // H.InterfaceC0080i0
    public final int w() {
        int w6;
        synchronized (this.f282H) {
            w6 = this.f287Y.w();
        }
        return w6;
    }
}
