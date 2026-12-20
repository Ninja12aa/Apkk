package u1;

import android.graphics.Color;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collections;
import s1.e;
import v1.c;

/* loaded from: classes.dex */
public abstract class v {

    /* renamed from: a, reason: collision with root package name */
    private static final c.a f34432a = c.a.a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd");

    /* renamed from: b, reason: collision with root package name */
    private static final c.a f34433b = c.a.a("d", "a");

    /* renamed from: c, reason: collision with root package name */
    private static final c.a f34434c = c.a.a("ty", "nm");

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f34435a;

        static {
            int[] iArr = new int[e.b.values().length];
            f34435a = iArr;
            try {
                iArr[e.b.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34435a[e.b.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static s1.e a(k1.i iVar) {
        Rect b10 = iVar.b();
        return new s1.e(Collections.emptyList(), iVar, "__container", -1L, e.a.PRE_COMP, -1L, null, Collections.emptyList(), new q1.l(), 0, 0, 0, 0.0f, 0.0f, b10.width(), b10.height(), null, null, Collections.emptyList(), e.b.NONE, null, false, null, null);
    }

    public static s1.e b(v1.c cVar, k1.i iVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        StringBuilder sb2;
        String str;
        e.b bVar = e.b.NONE;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        cVar.c();
        Float valueOf = Float.valueOf(0.0f);
        Float valueOf2 = Float.valueOf(1.0f);
        e.b bVar2 = bVar;
        e.a aVar = null;
        String str2 = null;
        q1.l lVar = null;
        q1.j jVar = null;
        q1.k kVar = null;
        q1.b bVar3 = null;
        r1.a aVar2 = null;
        j jVar2 = null;
        long j10 = 0;
        long j11 = -1;
        float f10 = 0.0f;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        float f11 = 1.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        boolean z10 = false;
        float f15 = 0.0f;
        String str3 = "UNSET";
        String str4 = null;
        while (cVar.f()) {
            switch (cVar.u(f34432a)) {
                case 0:
                    str3 = cVar.k();
                    break;
                case 1:
                    j10 = cVar.i();
                    break;
                case 2:
                    str2 = cVar.k();
                    break;
                case 3:
                    int i13 = cVar.i();
                    aVar = e.a.UNKNOWN;
                    if (i13 >= aVar.ordinal()) {
                        break;
                    } else {
                        aVar = e.a.values()[i13];
                        break;
                    }
                case 4:
                    j11 = cVar.i();
                    break;
                case 5:
                    i10 = (int) (cVar.i() * w1.l.e());
                    break;
                case 6:
                    i11 = (int) (cVar.i() * w1.l.e());
                    break;
                case 7:
                    i12 = Color.parseColor(cVar.k());
                    break;
                case 8:
                    lVar = c.g(cVar, iVar);
                    break;
                case 9:
                    int i14 = cVar.i();
                    if (i14 >= e.b.values().length) {
                        sb2 = new StringBuilder();
                        sb2.append("Unsupported matte type: ");
                        sb2.append(i14);
                        iVar.a(sb2.toString());
                        break;
                    } else {
                        bVar2 = e.b.values()[i14];
                        int i15 = a.f34435a[bVar2.ordinal()];
                        if (i15 != 1) {
                            str = i15 == 2 ? "Unsupported matte type: Luma Inverted" : "Unsupported matte type: Luma";
                            iVar.r(1);
                            break;
                        }
                        iVar.a(str);
                        iVar.r(1);
                    }
                case 10:
                    cVar.b();
                    while (cVar.f()) {
                        arrayList3.add(x.a(cVar, iVar));
                    }
                    iVar.r(arrayList3.size());
                    cVar.d();
                    break;
                case 11:
                    cVar.b();
                    while (cVar.f()) {
                        r1.c a10 = h.a(cVar, iVar);
                        if (a10 != null) {
                            arrayList4.add(a10);
                        }
                    }
                    cVar.d();
                    break;
                case 12:
                    cVar.c();
                    while (cVar.f()) {
                        int u10 = cVar.u(f34433b);
                        if (u10 == 0) {
                            jVar = d.d(cVar, iVar);
                        } else if (u10 != 1) {
                            cVar.v();
                            cVar.w();
                        } else {
                            cVar.b();
                            if (cVar.f()) {
                                kVar = b.a(cVar, iVar);
                            }
                            while (cVar.f()) {
                                cVar.w();
                            }
                            cVar.d();
                        }
                    }
                    cVar.e();
                    break;
                case 13:
                    cVar.b();
                    ArrayList arrayList5 = new ArrayList();
                    while (cVar.f()) {
                        cVar.c();
                        while (cVar.f()) {
                            int u11 = cVar.u(f34434c);
                            if (u11 == 0) {
                                int i16 = cVar.i();
                                if (i16 == 29) {
                                    aVar2 = e.b(cVar, iVar);
                                } else if (i16 == 25) {
                                    jVar2 = new k().b(cVar, iVar);
                                }
                            } else if (u11 != 1) {
                                cVar.v();
                                cVar.w();
                            } else {
                                arrayList5.add(cVar.k());
                            }
                        }
                        cVar.e();
                    }
                    cVar.d();
                    sb2 = new StringBuilder();
                    sb2.append("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: ");
                    sb2.append(arrayList5);
                    iVar.a(sb2.toString());
                    break;
                case 14:
                    f11 = (float) cVar.h();
                    break;
                case 15:
                    f12 = (float) cVar.h();
                    break;
                case 16:
                    f13 = (float) (cVar.h() * w1.l.e());
                    break;
                case 17:
                    f14 = (float) (cVar.h() * w1.l.e());
                    break;
                case 18:
                    f10 = (float) cVar.h();
                    break;
                case 19:
                    f15 = (float) cVar.h();
                    break;
                case 20:
                    bVar3 = d.f(cVar, iVar, false);
                    break;
                case 21:
                    str4 = cVar.k();
                    break;
                case 22:
                    z10 = cVar.g();
                    break;
                default:
                    cVar.v();
                    cVar.w();
                    break;
            }
        }
        cVar.e();
        ArrayList arrayList6 = new ArrayList();
        if (f10 > 0.0f) {
            arrayList = arrayList3;
            arrayList2 = arrayList6;
            arrayList2.add(new x1.a(iVar, valueOf, valueOf, null, 0.0f, Float.valueOf(f10)));
        } else {
            arrayList = arrayList3;
            arrayList2 = arrayList6;
        }
        if (f15 <= 0.0f) {
            f15 = iVar.f();
        }
        arrayList2.add(new x1.a(iVar, valueOf2, valueOf2, null, f10, Float.valueOf(f15)));
        arrayList2.add(new x1.a(iVar, valueOf, valueOf, null, f15, Float.valueOf(Float.MAX_VALUE)));
        if (str3.endsWith(".ai") || "ai".equals(str4)) {
            iVar.a("Convert your Illustrator layers to shape layers.");
        }
        return new s1.e(arrayList4, iVar, str3, j10, aVar, j11, str2, arrayList, lVar, i10, i11, i12, f11, f12, f13, f14, jVar, kVar, arrayList2, bVar2, bVar3, z10, aVar2, jVar2);
    }
}
