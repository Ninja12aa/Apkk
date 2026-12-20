package O;

import android.util.Range;
import androidx.camera.core.C0;
import androidx.lifecycle.AbstractC1499w;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: O.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AdapterCameraInfo.java */
/* JADX INFO: loaded from: classes.dex */
public class C0953d extends P {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0969u f5334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l0 f5335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.camera.core.impl.g f5336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Q.n f5337e;

    public C0953d(InterfaceC0969u interfaceC0969u, androidx.camera.core.impl.g gVar) {
        super(interfaceC0969u);
        this.f5337e = null;
        this.f5334b = interfaceC0969u;
        this.f5336d = gVar;
        this.f5335c = gVar.F();
        androidx.camera.core.impl.d dVar = androidx.camera.core.impl.g.f13727h;
        Boolean bool = Boolean.FALSE;
        ((Boolean) gVar.e(dVar, bool)).getClass();
        ((Boolean) gVar.e(androidx.camera.core.impl.g.f13729j, bool)).getClass();
    }

    @Override // O.P, androidx.camera.core.InterfaceC1433u
    public final boolean A() {
        if (Q.p.a(this.f5335c, 5)) {
            return this.f5334b.A();
        }
        return false;
    }

    @Override // O.P, androidx.camera.core.InterfaceC1433u
    public final AbstractC1499w<C0> G() {
        l0 l0Var = this.f5335c;
        if (!Q.p.a(l0Var, 0)) {
            return new androidx.lifecycle.z(new S.a(1.0f, 1.0f, 1.0f, 0.0f));
        }
        InterfaceC0969u interfaceC0969u = this.f5334b;
        if (l0Var != null) {
            C0 c0D = interfaceC0969u.G().d();
            Range rangeA = l0.a();
            if (rangeA != null && (((Float) rangeA.getLower()).floatValue() != c0D.getF37143b() || ((Float) rangeA.getUpper()).floatValue() != c0D.getF37144c())) {
                if (this.f5337e == null) {
                    AbstractC1499w liveDataSource = interfaceC0969u.G();
                    B.r mapFunction = new B.r(rangeA, 3);
                    int i10 = Q.k.f6093a;
                    Intrinsics.checkNotNullParameter(liveDataSource, "source");
                    Intrinsics.checkNotNullParameter(mapFunction, "mapFunction");
                    Q.n nVar = new Q.n(mapFunction.apply(liveDataSource.d()), mapFunction);
                    Intrinsics.checkNotNullParameter(liveDataSource, "liveDataSource");
                    Object obj = nVar.f6099o;
                    nVar.f6099o = liveDataSource;
                    Q.q.c(new RunnableC0950a(2, obj, nVar, liveDataSource));
                    this.f5337e = nVar;
                }
                return this.f5337e;
            }
        }
        return interfaceC0969u.G();
    }

    @Override // O.P, O.InterfaceC0969u
    public final boolean N() {
        int[] iArrE;
        if (this.f5335c == null || (iArrE = l0.e()) == null) {
            return this.f5308a.N();
        }
        for (int i10 : iArrE) {
            if (i10 == 2) {
                return true;
            }
        }
        return false;
    }

    @Override // O.P, O.InterfaceC0969u
    public final boolean e() {
        int[] iArrE;
        if (this.f5335c == null || (iArrE = l0.e()) == null) {
            return this.f5308a.e();
        }
        for (int i10 : iArrE) {
            if (i10 == 1) {
                return true;
            }
        }
        return false;
    }

    @Override // O.P, androidx.camera.core.InterfaceC1433u
    public final AbstractC1499w<Integer> h() {
        return !Q.p.a(this.f5335c, 6) ? new androidx.lifecycle.z(0) : this.f5334b.h();
    }

    @Override // O.P, O.InterfaceC0969u
    public final InterfaceC0969u m() {
        return this.f5334b;
    }
}
