package m1;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import n1.a;
import r1.s;

/* loaded from: classes.dex */
public class r implements m, a.b {

    /* renamed from: b, reason: collision with root package name */
    private final String f30952b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f30953c;

    /* renamed from: d, reason: collision with root package name */
    private final com.airbnb.lottie.o f30954d;

    /* renamed from: e, reason: collision with root package name */
    private final n1.m f30955e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f30956f;

    /* renamed from: a, reason: collision with root package name */
    private final Path f30951a = new Path();

    /* renamed from: g, reason: collision with root package name */
    private final b f30957g = new b();

    public r(com.airbnb.lottie.o oVar, s1.b bVar, r1.q qVar) {
        this.f30952b = qVar.b();
        this.f30953c = qVar.d();
        this.f30954d = oVar;
        n1.m a10 = qVar.c().a();
        this.f30955e = a10;
        bVar.i(a10);
        a10.a(this);
    }

    private void d() {
        this.f30956f = false;
        this.f30954d.invalidateSelf();
    }

    @Override // n1.a.b
    public void a() {
        d();
    }

    @Override // m1.c
    public void b(List list, List list2) {
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVar = (c) list.get(i10);
            if (cVar instanceof u) {
                u uVar = (u) cVar;
                if (uVar.j() == s.a.SIMULTANEOUSLY) {
                    this.f30957g.a(uVar);
                    uVar.d(this);
                }
            }
            if (cVar instanceof s) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((s) cVar);
            }
        }
        this.f30955e.q(arrayList);
    }

    @Override // m1.m
    public Path getPath() {
        if (this.f30956f) {
            return this.f30951a;
        }
        this.f30951a.reset();
        if (!this.f30953c) {
            Path path = (Path) this.f30955e.h();
            if (path == null) {
                return this.f30951a;
            }
            this.f30951a.set(path);
            this.f30951a.setFillType(Path.FillType.EVEN_ODD);
            this.f30957g.b(this.f30951a);
        }
        this.f30956f = true;
        return this.f30951a;
    }
}
