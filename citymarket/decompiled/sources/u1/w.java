package u1;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import s1.e;
import v1.c;

/* loaded from: classes.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    private static final c.a f34436a = c.a.a("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");

    /* renamed from: b, reason: collision with root package name */
    static c.a f34437b = c.a.a("id", "layers", "w", "h", "p", "u");

    /* renamed from: c, reason: collision with root package name */
    private static final c.a f34438c = c.a.a("list");

    /* renamed from: d, reason: collision with root package name */
    private static final c.a f34439d = c.a.a("cm", "tm", "dr");

    public static k1.i a(v1.c cVar) {
        HashMap hashMap;
        ArrayList arrayList;
        v1.c cVar2 = cVar;
        float e10 = w1.l.e();
        androidx.collection.d dVar = new androidx.collection.d();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        androidx.collection.h hVar = new androidx.collection.h();
        k1.i iVar = new k1.i();
        cVar.c();
        int i10 = 0;
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        int i11 = 0;
        while (cVar.f()) {
            switch (cVar2.u(f34436a)) {
                case 0:
                    i10 = cVar.i();
                    continue;
                case 1:
                    i11 = cVar.i();
                    continue;
                case 2:
                    f10 = (float) cVar.h();
                    continue;
                case 3:
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    f11 = ((float) cVar.h()) - 0.01f;
                    break;
                case 4:
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    f12 = (float) cVar.h();
                    break;
                case 5:
                    String[] split = cVar.k().split("\\.");
                    if (w1.l.j(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]), 4, 4, 0)) {
                        break;
                    } else {
                        iVar.a("Lottie only supports bodymovin >= 4.4.0");
                        continue;
                    }
                case 6:
                    e(cVar2, iVar, arrayList2, dVar);
                    continue;
                case 7:
                    b(cVar2, iVar, hashMap2, hashMap3);
                    continue;
                case 8:
                    d(cVar2, hashMap4);
                    continue;
                case 9:
                    c(cVar2, iVar, hVar);
                    continue;
                case 10:
                    f(cVar2, arrayList3);
                    continue;
                default:
                    cVar.v();
                    cVar.w();
                    continue;
            }
            hashMap4 = hashMap;
            arrayList3 = arrayList;
            cVar2 = cVar;
        }
        iVar.s(new Rect(0, 0, (int) (i10 * e10), (int) (i11 * e10)), f10, f11, f12, arrayList2, dVar, hashMap2, hashMap3, hVar, hashMap4, arrayList3);
        return iVar;
    }

    private static void b(v1.c cVar, k1.i iVar, Map map, Map map2) {
        cVar.b();
        while (cVar.f()) {
            ArrayList arrayList = new ArrayList();
            androidx.collection.d dVar = new androidx.collection.d();
            cVar.c();
            String str = null;
            String str2 = null;
            String str3 = null;
            int i10 = 0;
            int i11 = 0;
            while (cVar.f()) {
                int u10 = cVar.u(f34437b);
                if (u10 == 0) {
                    str = cVar.k();
                } else if (u10 == 1) {
                    cVar.b();
                    while (cVar.f()) {
                        s1.e b10 = v.b(cVar, iVar);
                        dVar.j(b10.d(), b10);
                        arrayList.add(b10);
                    }
                    cVar.d();
                } else if (u10 == 2) {
                    i10 = cVar.i();
                } else if (u10 == 3) {
                    i11 = cVar.i();
                } else if (u10 == 4) {
                    str2 = cVar.k();
                } else if (u10 != 5) {
                    cVar.v();
                    cVar.w();
                } else {
                    str3 = cVar.k();
                }
            }
            cVar.e();
            if (str2 != null) {
                k1.u uVar = new k1.u(i10, i11, str, str2, str3);
                map2.put(uVar.d(), uVar);
            } else {
                map.put(str, arrayList);
            }
        }
        cVar.d();
    }

    private static void c(v1.c cVar, k1.i iVar, androidx.collection.h hVar) {
        cVar.b();
        while (cVar.f()) {
            p1.d a10 = m.a(cVar, iVar);
            hVar.i(a10.hashCode(), a10);
        }
        cVar.d();
    }

    private static void d(v1.c cVar, Map map) {
        cVar.c();
        while (cVar.f()) {
            if (cVar.u(f34438c) != 0) {
                cVar.v();
                cVar.w();
            } else {
                cVar.b();
                while (cVar.f()) {
                    p1.c a10 = n.a(cVar);
                    map.put(a10.b(), a10);
                }
                cVar.d();
            }
        }
        cVar.e();
    }

    private static void e(v1.c cVar, k1.i iVar, List list, androidx.collection.d dVar) {
        cVar.b();
        int i10 = 0;
        while (cVar.f()) {
            s1.e b10 = v.b(cVar, iVar);
            if (b10.f() == e.a.IMAGE) {
                i10++;
            }
            list.add(b10);
            dVar.j(b10.d(), b10);
            if (i10 > 4) {
                w1.f.c("You have " + i10 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        cVar.d();
    }

    private static void f(v1.c cVar, List list) {
        cVar.b();
        while (cVar.f()) {
            cVar.c();
            float f10 = 0.0f;
            String str = null;
            float f11 = 0.0f;
            while (cVar.f()) {
                int u10 = cVar.u(f34439d);
                if (u10 == 0) {
                    str = cVar.k();
                } else if (u10 == 1) {
                    f10 = (float) cVar.h();
                } else if (u10 != 2) {
                    cVar.v();
                    cVar.w();
                } else {
                    f11 = (float) cVar.h();
                }
            }
            cVar.e();
            list.add(new p1.h(str, f10, f11));
        }
        cVar.d();
    }
}
