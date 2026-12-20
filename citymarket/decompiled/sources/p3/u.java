package p3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import o9.w;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    private Object f32626a;

    /* renamed from: b, reason: collision with root package name */
    private final l f32627b;

    /* renamed from: c, reason: collision with root package name */
    private final int f32628c;

    public u(Object obj, l lVar, int i10) {
        aa.k.f(obj, "value");
        aa.k.f(lVar, "theme");
        this.f32626a = obj;
        this.f32627b = lVar;
        this.f32628c = i10;
    }

    private final int d(l lVar) {
        Integer e10 = e(new aa.s(), this.f32627b, lVar);
        if (e10 != null) {
            return e10.intValue();
        }
        throw new IllegalArgumentException(lVar.j() + " doesn't contain " + this.f32627b.j());
    }

    private static final Integer e(aa.s sVar, l lVar, l lVar2) {
        List M;
        Object D;
        if (aa.k.a(lVar, lVar2)) {
            return Integer.valueOf(sVar.f545a);
        }
        sVar.f545a++;
        M = w.M(lVar2.h());
        ArrayList arrayList = new ArrayList();
        Iterator it = M.iterator();
        while (it.hasNext()) {
            Integer e10 = e(sVar, lVar, (l) it.next());
            if (e10 != null) {
                arrayList.add(e10);
            }
        }
        D = w.D(arrayList);
        return (Integer) D;
    }

    public final Object a() {
        return this.f32626a;
    }

    public final boolean b(l lVar, u uVar) {
        aa.k.f(lVar, "rootTheme");
        aa.k.f(uVar, "other");
        return aa.k.a(this.f32627b, uVar.f32627b) ? this.f32628c > uVar.f32628c : d(lVar) < uVar.d(lVar);
    }

    public final void c(Object obj) {
        aa.k.f(obj, "<set-?>");
        this.f32626a = obj;
    }
}
