package m1;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.medallia.digital.mobilesdk.j3;
import java.util.ArrayList;
import java.util.List;
import n1.a;

/* loaded from: classes.dex */
public class d implements e, m, a.b, p1.f {

    /* renamed from: a, reason: collision with root package name */
    private final Paint f30841a;

    /* renamed from: b, reason: collision with root package name */
    private final RectF f30842b;

    /* renamed from: c, reason: collision with root package name */
    private final Matrix f30843c;

    /* renamed from: d, reason: collision with root package name */
    private final Path f30844d;

    /* renamed from: e, reason: collision with root package name */
    private final RectF f30845e;

    /* renamed from: f, reason: collision with root package name */
    private final String f30846f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f30847g;

    /* renamed from: h, reason: collision with root package name */
    private final List f30848h;

    /* renamed from: i, reason: collision with root package name */
    private final com.airbnb.lottie.o f30849i;

    /* renamed from: j, reason: collision with root package name */
    private List f30850j;

    /* renamed from: k, reason: collision with root package name */
    private n1.p f30851k;

    d(com.airbnb.lottie.o oVar, s1.b bVar, String str, boolean z10, List list, q1.l lVar) {
        this.f30841a = new l1.a();
        this.f30842b = new RectF();
        this.f30843c = new Matrix();
        this.f30844d = new Path();
        this.f30845e = new RectF();
        this.f30846f = str;
        this.f30849i = oVar;
        this.f30847g = z10;
        this.f30848h = list;
        if (lVar != null) {
            n1.p b10 = lVar.b();
            this.f30851k = b10;
            b10.a(bVar);
            this.f30851k.b(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            c cVar = (c) list.get(size);
            if (cVar instanceof j) {
                arrayList.add((j) cVar);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((j) arrayList.get(size2)).d(list.listIterator(list.size()));
        }
    }

    private static List d(com.airbnb.lottie.o oVar, k1.i iVar, s1.b bVar, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            c a10 = ((r1.c) list.get(i10)).a(oVar, iVar, bVar);
            if (a10 != null) {
                arrayList.add(a10);
            }
        }
        return arrayList;
    }

    static q1.l i(List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            r1.c cVar = (r1.c) list.get(i10);
            if (cVar instanceof q1.l) {
                return (q1.l) cVar;
            }
        }
        return null;
    }

    private boolean m() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f30848h.size(); i11++) {
            if ((this.f30848h.get(i11) instanceof e) && (i10 = i10 + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    @Override // n1.a.b
    public void a() {
        this.f30849i.invalidateSelf();
    }

    @Override // m1.c
    public void b(List list, List list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.f30848h.size());
        arrayList.addAll(list);
        for (int size = this.f30848h.size() - 1; size >= 0; size--) {
            c cVar = (c) this.f30848h.get(size);
            cVar.b(arrayList, this.f30848h.subList(0, size));
            arrayList.add(cVar);
        }
    }

    @Override // m1.e
    public void c(RectF rectF, Matrix matrix, boolean z10) {
        this.f30843c.set(matrix);
        n1.p pVar = this.f30851k;
        if (pVar != null) {
            this.f30843c.preConcat(pVar.f());
        }
        this.f30845e.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.f30848h.size() - 1; size >= 0; size--) {
            c cVar = (c) this.f30848h.get(size);
            if (cVar instanceof e) {
                ((e) cVar).c(this.f30845e, this.f30843c, z10);
                rectF.union(this.f30845e);
            }
        }
    }

    @Override // p1.f
    public void e(p1.e eVar, int i10, List list, p1.e eVar2) {
        if (eVar.g(getName(), i10) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                eVar2 = eVar2.a(getName());
                if (eVar.c(getName(), i10)) {
                    list.add(eVar2.i(this));
                }
            }
            if (eVar.h(getName(), i10)) {
                int e10 = i10 + eVar.e(getName(), i10);
                for (int i11 = 0; i11 < this.f30848h.size(); i11++) {
                    c cVar = (c) this.f30848h.get(i11);
                    if (cVar instanceof p1.f) {
                        ((p1.f) cVar).e(eVar, e10, list, eVar2);
                    }
                }
            }
        }
    }

    @Override // m1.e
    public void f(Canvas canvas, Matrix matrix, int i10) {
        if (this.f30847g) {
            return;
        }
        this.f30843c.set(matrix);
        n1.p pVar = this.f30851k;
        if (pVar != null) {
            this.f30843c.preConcat(pVar.f());
            i10 = (int) (((((this.f30851k.h() == null ? 100 : ((Integer) this.f30851k.h().h()).intValue()) / 100.0f) * i10) / 255.0f) * 255.0f);
        }
        boolean z10 = this.f30849i.c0() && m() && i10 != 255;
        if (z10) {
            this.f30842b.set(0.0f, 0.0f, 0.0f, 0.0f);
            c(this.f30842b, this.f30843c, true);
            this.f30841a.setAlpha(i10);
            w1.l.m(canvas, this.f30842b, this.f30841a);
        }
        if (z10) {
            i10 = j3.f23711c;
        }
        for (int size = this.f30848h.size() - 1; size >= 0; size--) {
            Object obj = this.f30848h.get(size);
            if (obj instanceof e) {
                ((e) obj).f(canvas, this.f30843c, i10);
            }
        }
        if (z10) {
            canvas.restore();
        }
    }

    @Override // p1.f
    public void g(Object obj, x1.c cVar) {
        n1.p pVar = this.f30851k;
        if (pVar != null) {
            pVar.c(obj, cVar);
        }
    }

    @Override // m1.c
    public String getName() {
        return this.f30846f;
    }

    @Override // m1.m
    public Path getPath() {
        this.f30843c.reset();
        n1.p pVar = this.f30851k;
        if (pVar != null) {
            this.f30843c.set(pVar.f());
        }
        this.f30844d.reset();
        if (this.f30847g) {
            return this.f30844d;
        }
        for (int size = this.f30848h.size() - 1; size >= 0; size--) {
            c cVar = (c) this.f30848h.get(size);
            if (cVar instanceof m) {
                this.f30844d.addPath(((m) cVar).getPath(), this.f30843c);
            }
        }
        return this.f30844d;
    }

    public List j() {
        return this.f30848h;
    }

    List k() {
        if (this.f30850j == null) {
            this.f30850j = new ArrayList();
            for (int i10 = 0; i10 < this.f30848h.size(); i10++) {
                c cVar = (c) this.f30848h.get(i10);
                if (cVar instanceof m) {
                    this.f30850j.add((m) cVar);
                }
            }
        }
        return this.f30850j;
    }

    Matrix l() {
        n1.p pVar = this.f30851k;
        if (pVar != null) {
            return pVar.f();
        }
        this.f30843c.reset();
        return this.f30843c;
    }

    public d(com.airbnb.lottie.o oVar, s1.b bVar, r1.p pVar, k1.i iVar) {
        this(oVar, bVar, pVar.c(), pVar.d(), d(oVar, iVar, bVar, pVar.b()), i(pVar.b()));
    }
}
