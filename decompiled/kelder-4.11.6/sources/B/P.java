package B;

import D.C0078e0;
import D.C0091l;
import D.C0100p0;
import D.C0111v0;
import D.M0;
import D.N0;
import D.Z0;
import D.a1;
import D.d1;
import X2.AbstractC0294o;
import X2.AbstractC0329u;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.internal.compat.quirk.OnePixelShiftQuirk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Executor;
import t.C1737a;

/* loaded from: classes.dex */
public final class P extends G0 {

    /* renamed from: u, reason: collision with root package name */
    public static final N f124u = new N();

    /* renamed from: o, reason: collision with root package name */
    public final T f125o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f126p;

    /* renamed from: q, reason: collision with root package name */
    public k2.b f127q;

    /* renamed from: r, reason: collision with root package name */
    public M0 f128r;

    /* renamed from: s, reason: collision with root package name */
    public A0 f129s;

    /* renamed from: t, reason: collision with root package name */
    public N0 f130t;

    public P(C0078e0 c0078e0) {
        super(c0078e0);
        this.f126p = new Object();
        if (((Integer) ((C0078e0) this.f103f).g(C0078e0.f1083T, 0)).intValue() == 1) {
            this.f125o = new U();
        } else {
            this.f125o = new X((Executor) c0078e0.g(I.m.f2103G, AbstractC0329u.b()));
        }
        this.f125o.f149V = F();
        this.f125o.f150W = ((Boolean) ((C0078e0) this.f103f).g(C0078e0.f1088Y, Boolean.FALSE)).booleanValue();
    }

    @Override // B.G0
    public final void B(Rect rect) {
        this.f106i = rect;
        T t3 = this.f125o;
        synchronized (t3.f163j0) {
            t3.f155b0 = rect;
            t3.f156c0 = new Rect(t3.f155b0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final D.M0 E(D.C0078e0 r14, D.C0091l r15) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B.P.E(D.e0, D.l):D.M0");
    }

    public final int F() {
        return ((Integer) ((C0078e0) this.f103f).g(C0078e0.f1086W, 1)).intValue();
    }

    @Override // B.G0
    public final a1 g(boolean z2, d1 d1Var) {
        f124u.getClass();
        C0078e0 c0078e0 = N.f123a;
        D.S a3 = d1Var.a(c0078e0.i(), 1);
        if (z2) {
            a3 = D.S.o(a3, c0078e0);
        }
        if (a3 == null) {
            return null;
        }
        return new C0078e0(C0111v0.q(((M) l(a3)).f122b));
    }

    @Override // B.G0
    public final Z0 l(D.S s6) {
        return new M(C0100p0.v(s6), 0);
    }

    @Override // B.G0
    public final void r() {
        this.f125o.f164k0 = true;
    }

    @Override // B.G0
    public final a1 t(D.D d4, Z0 z02) {
        Boolean bool = (Boolean) ((C0078e0) this.f103f).g(C0078e0.f1087X, null);
        boolean b2 = d4.j().b(OnePixelShiftQuirk.class);
        T t3 = this.f125o;
        if (bool != null) {
            b2 = bool.booleanValue();
        }
        t3.f151X = b2;
        synchronized (this.f126p) {
        }
        return z02.b();
    }

    public final String toString() {
        return "ImageAnalysis:".concat(h());
    }

    @Override // B.G0
    public final C0091l w(C1737a c1737a) {
        this.f128r.b(c1737a);
        Object[] objArr = {this.f128r.d()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        D(Collections.unmodifiableList(arrayList));
        C.l a3 = this.f104g.a();
        a3.f429S = c1737a;
        return a3.c();
    }

    @Override // B.G0
    public final C0091l x(C0091l c0091l, C0091l c0091l2) {
        C0078e0 c0078e0 = (C0078e0) this.f103f;
        f();
        M0 E5 = E(c0078e0, c0091l);
        this.f128r = E5;
        Object[] objArr = {E5.d()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        D(Collections.unmodifiableList(arrayList));
        return c0091l;
    }

    @Override // B.G0
    public final void y() {
        AbstractC0294o.a();
        N0 n02 = this.f130t;
        if (n02 != null) {
            n02.b();
            this.f130t = null;
        }
        A0 a02 = this.f129s;
        if (a02 != null) {
            a02.a();
            this.f129s = null;
        }
        T t3 = this.f125o;
        t3.f164k0 = false;
        t3.d();
    }

    @Override // B.G0
    public final void z(Matrix matrix) {
        super.z(matrix);
        T t3 = this.f125o;
        synchronized (t3.f163j0) {
            t3.f157d0 = matrix;
            t3.f158e0 = new Matrix(t3.f157d0);
        }
    }
}
