package m1;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import k1.x;
import n1.a;

/* loaded from: classes.dex */
public class p implements e, m, j, a.b, k {

    /* renamed from: a, reason: collision with root package name */
    private final Matrix f30937a = new Matrix();

    /* renamed from: b, reason: collision with root package name */
    private final Path f30938b = new Path();

    /* renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.o f30939c;

    /* renamed from: d, reason: collision with root package name */
    private final s1.b f30940d;

    /* renamed from: e, reason: collision with root package name */
    private final String f30941e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f30942f;

    /* renamed from: g, reason: collision with root package name */
    private final n1.a f30943g;

    /* renamed from: h, reason: collision with root package name */
    private final n1.a f30944h;

    /* renamed from: i, reason: collision with root package name */
    private final n1.p f30945i;

    /* renamed from: j, reason: collision with root package name */
    private d f30946j;

    public p(com.airbnb.lottie.o oVar, s1.b bVar, r1.l lVar) {
        this.f30939c = oVar;
        this.f30940d = bVar;
        this.f30941e = lVar.c();
        this.f30942f = lVar.f();
        n1.a a10 = lVar.b().a();
        this.f30943g = a10;
        bVar.i(a10);
        a10.a(this);
        n1.a a11 = lVar.d().a();
        this.f30944h = a11;
        bVar.i(a11);
        a11.a(this);
        n1.p b10 = lVar.e().b();
        this.f30945i = b10;
        b10.a(bVar);
        b10.b(this);
    }

    @Override // n1.a.b
    public void a() {
        this.f30939c.invalidateSelf();
    }

    @Override // m1.c
    public void b(List list, List list2) {
        this.f30946j.b(list, list2);
    }

    @Override // m1.e
    public void c(RectF rectF, Matrix matrix, boolean z10) {
        this.f30946j.c(rectF, matrix, z10);
    }

    @Override // m1.j
    public void d(ListIterator listIterator) {
        if (this.f30946j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add((c) listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f30946j = new d(this.f30939c, this.f30940d, "Repeater", this.f30942f, arrayList, null);
    }

    @Override // p1.f
    public void e(p1.e eVar, int i10, List list, p1.e eVar2) {
        w1.k.k(eVar, i10, list, eVar2, this);
        for (int i11 = 0; i11 < this.f30946j.j().size(); i11++) {
            c cVar = (c) this.f30946j.j().get(i11);
            if (cVar instanceof k) {
                w1.k.k(eVar, i10, list, eVar2, (k) cVar);
            }
        }
    }

    @Override // m1.e
    public void f(Canvas canvas, Matrix matrix, int i10) {
        float floatValue = ((Float) this.f30943g.h()).floatValue();
        float floatValue2 = ((Float) this.f30944h.h()).floatValue();
        float floatValue3 = ((Float) this.f30945i.i().h()).floatValue() / 100.0f;
        float floatValue4 = ((Float) this.f30945i.e().h()).floatValue() / 100.0f;
        for (int i11 = ((int) floatValue) - 1; i11 >= 0; i11--) {
            this.f30937a.set(matrix);
            float f10 = i11;
            this.f30937a.preConcat(this.f30945i.g(f10 + floatValue2));
            this.f30946j.f(canvas, this.f30937a, (int) (i10 * w1.k.i(floatValue3, floatValue4, f10 / floatValue)));
        }
    }

    @Override // p1.f
    public void g(Object obj, x1.c cVar) {
        n1.a aVar;
        if (this.f30945i.c(obj, cVar)) {
            return;
        }
        if (obj == x.f30025u) {
            aVar = this.f30943g;
        } else if (obj != x.f30026v) {
            return;
        } else {
            aVar = this.f30944h;
        }
        aVar.n(cVar);
    }

    @Override // m1.c
    public String getName() {
        return this.f30941e;
    }

    @Override // m1.m
    public Path getPath() {
        Path path = this.f30946j.getPath();
        this.f30938b.reset();
        float floatValue = ((Float) this.f30943g.h()).floatValue();
        float floatValue2 = ((Float) this.f30944h.h()).floatValue();
        for (int i10 = ((int) floatValue) - 1; i10 >= 0; i10--) {
            this.f30937a.set(this.f30945i.g(i10 + floatValue2));
            this.f30938b.addPath(path, this.f30937a);
        }
        return this.f30938b;
    }
}
