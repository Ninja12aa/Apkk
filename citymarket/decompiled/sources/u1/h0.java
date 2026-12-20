package u1;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import v1.c;

/* loaded from: classes.dex */
public class h0 implements n0 {

    /* renamed from: a, reason: collision with root package name */
    public static final h0 f34392a = new h0();

    /* renamed from: b, reason: collision with root package name */
    private static final c.a f34393b = c.a.a("c", "v", "i", "o");

    private h0() {
    }

    @Override // u1.n0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public r1.n a(v1.c cVar, float f10) {
        if (cVar.p() == c.b.BEGIN_ARRAY) {
            cVar.b();
        }
        cVar.c();
        List list = null;
        List list2 = null;
        List list3 = null;
        boolean z10 = false;
        while (cVar.f()) {
            int u10 = cVar.u(f34393b);
            if (u10 == 0) {
                z10 = cVar.g();
            } else if (u10 == 1) {
                list = s.f(cVar, f10);
            } else if (u10 == 2) {
                list2 = s.f(cVar, f10);
            } else if (u10 != 3) {
                cVar.v();
                cVar.w();
            } else {
                list3 = s.f(cVar, f10);
            }
        }
        cVar.e();
        if (cVar.p() == c.b.END_ARRAY) {
            cVar.d();
        }
        if (list == null || list2 == null || list3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (list.isEmpty()) {
            return new r1.n(new PointF(), false, Collections.emptyList());
        }
        int size = list.size();
        PointF pointF = (PointF) list.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 1; i10 < size; i10++) {
            PointF pointF2 = (PointF) list.get(i10);
            int i11 = i10 - 1;
            arrayList.add(new p1.a(w1.k.a((PointF) list.get(i11), (PointF) list3.get(i11)), w1.k.a(pointF2, (PointF) list2.get(i10)), pointF2));
        }
        if (z10) {
            PointF pointF3 = (PointF) list.get(0);
            int i12 = size - 1;
            arrayList.add(new p1.a(w1.k.a((PointF) list.get(i12), (PointF) list3.get(i12)), w1.k.a(pointF3, (PointF) list2.get(0)), pointF3));
        }
        return new r1.n(pointF, z10, arrayList);
    }
}
