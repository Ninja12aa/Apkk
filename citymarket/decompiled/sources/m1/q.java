package m1;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
import n1.a;

/* loaded from: classes.dex */
public class q implements s, a.b {

    /* renamed from: a, reason: collision with root package name */
    private final com.airbnb.lottie.o f30947a;

    /* renamed from: b, reason: collision with root package name */
    private final String f30948b;

    /* renamed from: c, reason: collision with root package name */
    private final n1.a f30949c;

    /* renamed from: d, reason: collision with root package name */
    private r1.n f30950d;

    public q(com.airbnb.lottie.o oVar, s1.b bVar, r1.m mVar) {
        this.f30947a = oVar;
        this.f30948b = mVar.c();
        n1.a a10 = mVar.b().a();
        this.f30949c = a10;
        bVar.i(a10);
        a10.a(this);
    }

    private static int d(int i10, int i11) {
        int i12 = i10 / i11;
        return ((i10 ^ i11) >= 0 || i11 * i12 == i10) ? i12 : i12 - 1;
    }

    private static int e(int i10, int i11) {
        return i10 - (d(i10, i11) * i11);
    }

    private r1.n i(r1.n nVar) {
        List a10 = nVar.a();
        boolean d10 = nVar.d();
        int size = a10.size() - 1;
        int i10 = 0;
        while (size >= 0) {
            p1.a aVar = (p1.a) a10.get(size);
            p1.a aVar2 = (p1.a) a10.get(e(size - 1, a10.size()));
            PointF c10 = (size != 0 || d10) ? aVar2.c() : nVar.b();
            i10 = (((size != 0 || d10) ? aVar2.b() : c10).equals(c10) && aVar.a().equals(c10) && !(!nVar.d() && size == 0 && size == a10.size() - 1)) ? i10 + 2 : i10 + 1;
            size--;
        }
        r1.n nVar2 = this.f30950d;
        if (nVar2 == null || nVar2.a().size() != i10) {
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(new p1.a());
            }
            this.f30950d = new r1.n(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.f30950d.e(d10);
        return this.f30950d;
    }

    @Override // n1.a.b
    public void a() {
        this.f30947a.invalidateSelf();
    }

    @Override // m1.c
    public void b(List list, List list2) {
    }

    public n1.a g() {
        return this.f30949c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x009c, code lost:
    
        if (r7 == (r0.size() - 1)) goto L27;
     */
    @Override // m1.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r1.n h(r1.n nVar) {
        List list;
        List a10 = nVar.a();
        if (a10.size() <= 2) {
            return nVar;
        }
        float floatValue = ((Float) this.f30949c.h()).floatValue();
        if (floatValue == 0.0f) {
            return nVar;
        }
        r1.n i10 = i(nVar);
        i10.f(nVar.b().x, nVar.b().y);
        List a11 = i10.a();
        boolean d10 = nVar.d();
        int i11 = 0;
        int i12 = 0;
        while (i11 < a10.size()) {
            p1.a aVar = (p1.a) a10.get(i11);
            p1.a aVar2 = (p1.a) a10.get(e(i11 - 1, a10.size()));
            p1.a aVar3 = (p1.a) a10.get(e(i11 - 2, a10.size()));
            PointF c10 = (i11 != 0 || d10) ? aVar2.c() : nVar.b();
            PointF b10 = (i11 != 0 || d10) ? aVar2.b() : c10;
            PointF a12 = aVar.a();
            PointF c11 = aVar3.c();
            PointF c12 = aVar.c();
            boolean z10 = !nVar.d() && i11 == 0;
            if (b10.equals(c10) && a12.equals(c10) && !z10) {
                float f10 = c10.x;
                float f11 = f10 - c11.x;
                float f12 = c10.y;
                float f13 = f12 - c11.y;
                float f14 = c12.x - f10;
                float f15 = c12.y - f12;
                list = a10;
                float hypot = (float) Math.hypot(f11, f13);
                float hypot2 = (float) Math.hypot(f14, f15);
                float min = Math.min(floatValue / hypot, 0.5f);
                float min2 = Math.min(floatValue / hypot2, 0.5f);
                float f16 = c10.x;
                float f17 = ((c11.x - f16) * min) + f16;
                float f18 = c10.y;
                float f19 = ((c11.y - f18) * min) + f18;
                float f20 = ((c12.x - f16) * min2) + f16;
                float f21 = ((c12.y - f18) * min2) + f18;
                float f22 = f17 - ((f17 - f16) * 0.5519f);
                float f23 = f19 - ((f19 - f18) * 0.5519f);
                float f24 = f20 - ((f20 - f16) * 0.5519f);
                float f25 = f21 - ((f21 - f18) * 0.5519f);
                p1.a aVar4 = (p1.a) a11.get(e(i12 - 1, a11.size()));
                p1.a aVar5 = (p1.a) a11.get(i12);
                aVar4.e(f17, f19);
                aVar4.f(f17, f19);
                if (i11 == 0) {
                    i10.f(f17, f19);
                }
                aVar5.d(f22, f23);
                p1.a aVar6 = (p1.a) a11.get(i12 + 1);
                aVar5.e(f24, f25);
                aVar5.f(f20, f21);
                aVar6.d(f20, f21);
                i12 += 2;
            } else {
                list = a10;
                p1.a aVar7 = (p1.a) a11.get(e(i12 - 1, a11.size()));
                p1.a aVar8 = (p1.a) a11.get(i12);
                aVar7.e(aVar2.b().x, aVar2.b().y);
                aVar7.f(aVar2.c().x, aVar2.c().y);
                aVar8.d(aVar.a().x, aVar.a().y);
                i12++;
            }
            i11++;
            a10 = list;
        }
        return i10;
    }
}
