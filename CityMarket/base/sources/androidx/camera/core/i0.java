package androidx.camera.core;

import O.AbstractC0961l;
import O.InterfaceC0963n;
import android.media.ImageReader;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MetadataImageReader.java */
/* JADX INFO: loaded from: classes.dex */
public class i0 implements O.S, J.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f13631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f13632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I9.a f13634d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13635e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final O.S f13636f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public O.S.a f13637g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Executor f13638h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LongSparseArray<W> f13639i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LongSparseArray<InterfaceC1414b0> f13640j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13641k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f13642l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f13643m;

    /* JADX INFO: compiled from: MetadataImageReader.java */
    public class a extends AbstractC0961l {
        public a() {
        }

        @Override // O.AbstractC0961l
        public final void b(int i10, InterfaceC0963n interfaceC0963n) {
            i0 i0Var = i0.this;
            synchronized (i0Var.f13631a) {
                try {
                    if (i0Var.f13635e) {
                        return;
                    }
                    i0Var.f13639i.put(interfaceC0963n.getTimestamp(), new S.c(interfaceC0963n));
                    i0Var.j();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public i0(int i10, int i11, int i12, int i13) {
        this(new C1415c(ImageReader.newInstance(i10, i11, i12, i13)));
    }

    public i0(O.S s10) {
        this.f13631a = new Object();
        this.f13632b = new a();
        this.f13633c = 0;
        this.f13634d = new I9.a(this, 6);
        this.f13635e = false;
        this.f13639i = new LongSparseArray<>();
        this.f13640j = new LongSparseArray<>();
        this.f13643m = new ArrayList();
        this.f13636f = s10;
        this.f13641k = 0;
        this.f13642l = new ArrayList(b());
    }

    @Override // androidx.camera.core.J.a
    public final void a(J j10) {
        synchronized (this.f13631a) {
            g(j10);
        }
    }

    @Override // O.S
    public final InterfaceC1414b0 acquireLatestImage() {
        synchronized (this.f13631a) {
            try {
                if (this.f13642l.isEmpty()) {
                    return null;
                }
                if (this.f13641k >= this.f13642l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < this.f13642l.size() - 1; i10++) {
                    if (!this.f13643m.contains(this.f13642l.get(i10))) {
                        arrayList.add((InterfaceC1414b0) this.f13642l.get(i10));
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1414b0) it.next()).close();
                }
                int size = this.f13642l.size();
                ArrayList arrayList2 = this.f13642l;
                this.f13641k = size;
                InterfaceC1414b0 interfaceC1414b0 = (InterfaceC1414b0) arrayList2.get(size - 1);
                this.f13643m.add(interfaceC1414b0);
                return interfaceC1414b0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // O.S
    public final int b() {
        int iB;
        synchronized (this.f13631a) {
            iB = this.f13636f.b();
        }
        return iB;
    }

    @Override // O.S
    public final int c() {
        int iC;
        synchronized (this.f13631a) {
            iC = this.f13636f.c();
        }
        return iC;
    }

    @Override // O.S
    public final void close() {
        synchronized (this.f13631a) {
            try {
                if (this.f13635e) {
                    return;
                }
                Iterator it = new ArrayList(this.f13642l).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1414b0) it.next()).close();
                }
                this.f13642l.clear();
                this.f13636f.close();
                this.f13635e = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // O.S
    public final void d() {
        synchronized (this.f13631a) {
            this.f13636f.d();
            this.f13637g = null;
            this.f13638h = null;
            this.f13633c = 0;
        }
    }

    @Override // O.S
    public final void e(O.S.a aVar, Executor executor) {
        synchronized (this.f13631a) {
            aVar.getClass();
            this.f13637g = aVar;
            executor.getClass();
            this.f13638h = executor;
            this.f13636f.e(this.f13634d, executor);
        }
    }

    @Override // O.S
    public final InterfaceC1414b0 f() {
        synchronized (this.f13631a) {
            try {
                if (this.f13642l.isEmpty()) {
                    return null;
                }
                if (this.f13641k >= this.f13642l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = this.f13642l;
                int i10 = this.f13641k;
                this.f13641k = i10 + 1;
                InterfaceC1414b0 interfaceC1414b0 = (InterfaceC1414b0) arrayList.get(i10);
                this.f13643m.add(interfaceC1414b0);
                return interfaceC1414b0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(J j10) {
        synchronized (this.f13631a) {
            try {
                int iIndexOf = this.f13642l.indexOf(j10);
                if (iIndexOf >= 0) {
                    this.f13642l.remove(iIndexOf);
                    int i10 = this.f13641k;
                    if (iIndexOf <= i10) {
                        this.f13641k = i10 - 1;
                    }
                }
                this.f13643m.remove(j10);
                if (this.f13633c > 0) {
                    i(this.f13636f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // O.S
    public final int getHeight() {
        int height;
        synchronized (this.f13631a) {
            height = this.f13636f.getHeight();
        }
        return height;
    }

    @Override // O.S
    public final Surface getSurface() {
        Surface surface;
        synchronized (this.f13631a) {
            surface = this.f13636f.getSurface();
        }
        return surface;
    }

    @Override // O.S
    public final int getWidth() {
        int width;
        synchronized (this.f13631a) {
            width = this.f13636f.getWidth();
        }
        return width;
    }

    public final void h(t0 t0Var) {
        O.S.a aVar;
        Executor executor;
        synchronized (this.f13631a) {
            try {
                if (this.f13642l.size() < b()) {
                    t0Var.a(this);
                    this.f13642l.add(t0Var);
                    aVar = this.f13637g;
                    executor = this.f13638h;
                } else {
                    h0.a("TAG", "Maximum image number reached.");
                    t0Var.close();
                    aVar = null;
                    executor = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            if (executor != null) {
                executor.execute(new A3.d(23, this, aVar));
            } else {
                aVar.d(this);
            }
        }
    }

    public final void i(O.S s10) {
        InterfaceC1414b0 interfaceC1414b0F;
        synchronized (this.f13631a) {
            try {
                if (this.f13635e) {
                    return;
                }
                int size = this.f13640j.size() + this.f13642l.size();
                if (size >= s10.b()) {
                    h0.a("MetadataImageReader", "Skip to acquire the next image because the acquired image count has reached the max images count.");
                    return;
                }
                do {
                    try {
                        interfaceC1414b0F = s10.f();
                        if (interfaceC1414b0F != null) {
                            this.f13633c--;
                            size++;
                            this.f13640j.put(interfaceC1414b0F.p0().getTimestamp(), interfaceC1414b0F);
                            j();
                        }
                    } catch (IllegalStateException e10) {
                        if (h0.e(3, "MetadataImageReader")) {
                            Log.d("MetadataImageReader", "Failed to acquire next image.", e10);
                        }
                        interfaceC1414b0F = null;
                    }
                    if (interfaceC1414b0F == null || this.f13633c <= 0) {
                        break;
                    }
                } while (size < s10.b());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j() {
        synchronized (this.f13631a) {
            try {
                for (int size = this.f13639i.size() - 1; size >= 0; size--) {
                    W wValueAt = this.f13639i.valueAt(size);
                    long timestamp = wValueAt.getTimestamp();
                    InterfaceC1414b0 interfaceC1414b0 = this.f13640j.get(timestamp);
                    if (interfaceC1414b0 != null) {
                        this.f13640j.remove(timestamp);
                        this.f13639i.removeAt(size);
                        h(new t0(interfaceC1414b0, wValueAt));
                    }
                }
                k();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k() {
        synchronized (this.f13631a) {
            try {
                if (this.f13640j.size() != 0 && this.f13639i.size() != 0) {
                    long jKeyAt = this.f13640j.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = this.f13639i.keyAt(0);
                    D0.f.b(!Long.valueOf(jKeyAt2).equals(lValueOf));
                    if (jKeyAt2 > jKeyAt) {
                        for (int size = this.f13640j.size() - 1; size >= 0; size--) {
                            if (this.f13640j.keyAt(size) < jKeyAt2) {
                                this.f13640j.valueAt(size).close();
                                this.f13640j.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.f13639i.size() - 1; size2 >= 0; size2--) {
                            if (this.f13639i.keyAt(size2) < jKeyAt) {
                                this.f13639i.removeAt(size2);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
