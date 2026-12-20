package u1;

import android.graphics.PointF;
import p1.b;
import v1.c;

/* loaded from: classes.dex */
public class i implements n0 {

    /* renamed from: a, reason: collision with root package name */
    public static final i f34394a = new i();

    /* renamed from: b, reason: collision with root package name */
    private static final c.a f34395b = c.a.a("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    private i() {
    }

    @Override // u1.n0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public p1.b a(v1.c cVar, float f10) {
        b.a aVar = b.a.CENTER;
        cVar.c();
        b.a aVar2 = aVar;
        String str = null;
        String str2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        float f11 = 0.0f;
        int i10 = 0;
        float f12 = 0.0f;
        float f13 = 0.0f;
        int i11 = 0;
        int i12 = 0;
        float f14 = 0.0f;
        boolean z10 = true;
        while (cVar.f()) {
            switch (cVar.u(f34395b)) {
                case 0:
                    str = cVar.k();
                    break;
                case 1:
                    str2 = cVar.k();
                    break;
                case 2:
                    f11 = (float) cVar.h();
                    break;
                case 3:
                    int i13 = cVar.i();
                    aVar2 = b.a.CENTER;
                    if (i13 <= aVar2.ordinal() && i13 >= 0) {
                        aVar2 = b.a.values()[i13];
                        break;
                    }
                    break;
                case 4:
                    i10 = cVar.i();
                    break;
                case 5:
                    f12 = (float) cVar.h();
                    break;
                case 6:
                    f13 = (float) cVar.h();
                    break;
                case 7:
                    i11 = s.d(cVar);
                    break;
                case 8:
                    i12 = s.d(cVar);
                    break;
                case 9:
                    f14 = (float) cVar.h();
                    break;
                case 10:
                    z10 = cVar.g();
                    break;
                case 11:
                    cVar.b();
                    PointF pointF3 = new PointF(((float) cVar.h()) * f10, ((float) cVar.h()) * f10);
                    cVar.d();
                    pointF = pointF3;
                    break;
                case 12:
                    cVar.b();
                    PointF pointF4 = new PointF(((float) cVar.h()) * f10, ((float) cVar.h()) * f10);
                    cVar.d();
                    pointF2 = pointF4;
                    break;
                default:
                    cVar.v();
                    cVar.w();
                    break;
            }
        }
        cVar.e();
        return new p1.b(str, str2, f11, aVar2, i10, f12, f13, i11, i12, f14, z10, pointF, pointF2);
    }
}
