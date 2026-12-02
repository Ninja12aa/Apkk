package B;

import H.AbstractC0089n;
import H.C0075g;
import H.C0085l;
import H.C0090n0;
import H.C0094p0;
import H.C0099s0;
import H.InterfaceC0078h0;
import H.InterfaceC0080i0;
import H.InterfaceC0104v;
import H.R0;
import android.util.ArrayMap;
import android.util.Range;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class w0 implements InterfaceC0080i0 {

    /* renamed from: H, reason: collision with root package name */
    public int f325H;

    /* renamed from: L, reason: collision with root package name */
    public boolean f326L;

    /* renamed from: M, reason: collision with root package name */
    public final Object f327M;

    /* renamed from: Q, reason: collision with root package name */
    public Object f328Q;

    /* renamed from: X, reason: collision with root package name */
    public final Object f329X;

    /* renamed from: Y, reason: collision with root package name */
    public Object f330Y;

    /* renamed from: Z, reason: collision with root package name */
    public Object f331Z;

    public w0(InterfaceC0080i0 interfaceC0080i0) {
        this.f327M = new Object();
        this.f325H = 0;
        this.f326L = false;
        this.f331Z = new V(1, this);
        this.f328Q = interfaceC0080i0;
        this.f329X = interfaceC0080i0.getSurface();
    }

    @Override // H.InterfaceC0080i0
    public void E() {
        synchronized (this.f327M) {
            ((InterfaceC0080i0) this.f328Q).E();
        }
    }

    @Override // H.InterfaceC0080i0
    public int L() {
        int L3;
        synchronized (this.f327M) {
            L3 = ((InterfaceC0080i0) this.f328Q).L();
        }
        return L3;
    }

    @Override // H.InterfaceC0080i0
    public InterfaceC0019j0 O() {
        W w6;
        synchronized (this.f327M) {
            InterfaceC0019j0 O6 = ((InterfaceC0080i0) this.f328Q).O();
            if (O6 != null) {
                this.f325H++;
                w6 = new W(O6);
                w6.a((V) this.f331Z);
            } else {
                w6 = null;
            }
        }
        return w6;
    }

    public void a(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            b((AbstractC0089n) it.next());
        }
    }

    @Override // H.InterfaceC0080i0
    public InterfaceC0019j0 acquireLatestImage() {
        W w6;
        synchronized (this.f327M) {
            InterfaceC0019j0 acquireLatestImage = ((InterfaceC0080i0) this.f328Q).acquireLatestImage();
            if (acquireLatestImage != null) {
                this.f325H++;
                w6 = new W(acquireLatestImage);
                w6.a((V) this.f331Z);
            } else {
                w6 = null;
            }
        }
        return w6;
    }

    public void b(AbstractC0089n abstractC0089n) {
        ArrayList arrayList = (ArrayList) this.f329X;
        if (arrayList.contains(abstractC0089n)) {
            return;
        }
        arrayList.add(abstractC0089n);
    }

    public void c(H.U u6) {
        for (C0075g c0075g : u6.e()) {
            ((C0090n0) this.f328Q).h(c0075g, null);
            ((C0090n0) this.f328Q).q(c0075g, u6.i(c0075g), u6.b(c0075g));
        }
    }

    @Override // H.InterfaceC0080i0
    public void close() {
        synchronized (this.f327M) {
            try {
                Surface surface = (Surface) this.f329X;
                if (surface != null) {
                    surface.release();
                }
                ((InterfaceC0080i0) this.f328Q).close();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public H.S d() {
        ArrayList arrayList = new ArrayList((HashSet) this.f327M);
        C0099s0 c6 = C0099s0.c((C0090n0) this.f328Q);
        int i6 = this.f325H;
        ArrayList arrayList2 = new ArrayList((ArrayList) this.f329X);
        boolean z3 = this.f326L;
        C0094p0 c0094p0 = (C0094p0) this.f330Y;
        R0 r02 = R0.f1215b;
        ArrayMap arrayMap = new ArrayMap();
        for (String str : c0094p0.f1216a.keySet()) {
            arrayMap.put(str, c0094p0.f1216a.get(str));
        }
        return new H.S(arrayList, c6, i6, arrayList2, z3, new R0(arrayMap), (InterfaceC0104v) this.f331Z);
    }

    public Range e() {
        return (Range) ((C0090n0) this.f328Q).h(H.S.j, C0085l.f1337h);
    }

    public void f() {
        synchronized (this.f327M) {
            try {
                this.f326L = true;
                ((InterfaceC0080i0) this.f328Q).E();
                if (this.f325H == 0) {
                    close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // H.InterfaceC0080i0
    public int getHeight() {
        int height;
        synchronized (this.f327M) {
            height = ((InterfaceC0080i0) this.f328Q).getHeight();
        }
        return height;
    }

    @Override // H.InterfaceC0080i0
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f327M) {
            surface = ((InterfaceC0080i0) this.f328Q).getSurface();
        }
        return surface;
    }

    @Override // H.InterfaceC0080i0
    public int getWidth() {
        int width;
        synchronized (this.f327M) {
            width = ((InterfaceC0080i0) this.f328Q).getWidth();
        }
        return width;
    }

    @Override // H.InterfaceC0080i0
    public void s(InterfaceC0078h0 interfaceC0078h0, Executor executor) {
        synchronized (this.f327M) {
            ((InterfaceC0080i0) this.f328Q).s(new A.h(this, 2, interfaceC0078h0), executor);
        }
    }

    @Override // H.InterfaceC0080i0
    public int w() {
        int w6;
        synchronized (this.f327M) {
            w6 = ((InterfaceC0080i0) this.f328Q).w();
        }
        return w6;
    }

    public w0() {
        this.f327M = new HashSet();
        this.f328Q = C0090n0.k();
        this.f325H = -1;
        this.f329X = new ArrayList();
        this.f326L = false;
        this.f330Y = C0094p0.a();
    }

    public w0(H.S s6) {
        HashSet hashSet = new HashSet();
        this.f327M = hashSet;
        this.f328Q = C0090n0.k();
        this.f325H = -1;
        ArrayList arrayList = new ArrayList();
        this.f329X = arrayList;
        this.f326L = false;
        this.f330Y = C0094p0.a();
        hashSet.addAll(s6.f1219a);
        this.f328Q = C0090n0.p(s6.f1220b);
        this.f325H = s6.f1221c;
        arrayList.addAll(s6.f1222d);
        this.f326L = s6.f1223e;
        R0 r02 = s6.f1224f;
        ArrayMap arrayMap = new ArrayMap();
        for (String str : r02.f1216a.keySet()) {
            arrayMap.put(str, r02.f1216a.get(str));
        }
        this.f330Y = new R0(arrayMap);
    }
}
