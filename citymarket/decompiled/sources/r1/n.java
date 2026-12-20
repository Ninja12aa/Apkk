package r1;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    private final List f33270a;

    /* renamed from: b, reason: collision with root package name */
    private PointF f33271b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f33272c;

    public n() {
        this.f33270a = new ArrayList();
    }

    public List a() {
        return this.f33270a;
    }

    public PointF b() {
        return this.f33271b;
    }

    public void c(n nVar, n nVar2, float f10) {
        if (this.f33271b == null) {
            this.f33271b = new PointF();
        }
        this.f33272c = nVar.d() || nVar2.d();
        if (nVar.a().size() != nVar2.a().size()) {
            w1.f.c("Curves must have the same number of control points. Shape 1: " + nVar.a().size() + "\tShape 2: " + nVar2.a().size());
        }
        int min = Math.min(nVar.a().size(), nVar2.a().size());
        if (this.f33270a.size() < min) {
            for (int size = this.f33270a.size(); size < min; size++) {
                this.f33270a.add(new p1.a());
            }
        } else if (this.f33270a.size() > min) {
            for (int size2 = this.f33270a.size() - 1; size2 >= min; size2--) {
                List list = this.f33270a;
                list.remove(list.size() - 1);
            }
        }
        PointF b10 = nVar.b();
        PointF b11 = nVar2.b();
        f(w1.k.i(b10.x, b11.x, f10), w1.k.i(b10.y, b11.y, f10));
        for (int size3 = this.f33270a.size() - 1; size3 >= 0; size3--) {
            p1.a aVar = (p1.a) nVar.a().get(size3);
            p1.a aVar2 = (p1.a) nVar2.a().get(size3);
            PointF a10 = aVar.a();
            PointF b12 = aVar.b();
            PointF c10 = aVar.c();
            PointF a11 = aVar2.a();
            PointF b13 = aVar2.b();
            PointF c11 = aVar2.c();
            ((p1.a) this.f33270a.get(size3)).d(w1.k.i(a10.x, a11.x, f10), w1.k.i(a10.y, a11.y, f10));
            ((p1.a) this.f33270a.get(size3)).e(w1.k.i(b12.x, b13.x, f10), w1.k.i(b12.y, b13.y, f10));
            ((p1.a) this.f33270a.get(size3)).f(w1.k.i(c10.x, c11.x, f10), w1.k.i(c10.y, c11.y, f10));
        }
    }

    public boolean d() {
        return this.f33272c;
    }

    public void e(boolean z10) {
        this.f33272c = z10;
    }

    public void f(float f10, float f11) {
        if (this.f33271b == null) {
            this.f33271b = new PointF();
        }
        this.f33271b.set(f10, f11);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.f33270a.size() + "closed=" + this.f33272c + '}';
    }

    public n(PointF pointF, boolean z10, List list) {
        this.f33271b = pointF;
        this.f33272c = z10;
        this.f33270a = new ArrayList(list);
    }
}
