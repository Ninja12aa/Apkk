package b8;

import aa.j;
import aa.k;
import aa.l;
import aa.v;
import android.hardware.Camera;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import m8.h;
import o9.p;
import o9.w;
import p8.e;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: b8.a$a, reason: collision with other inner class name */
    static final class C0097a extends l implements z9.l {

        /* renamed from: b, reason: collision with root package name */
        public static final C0097a f5269b = new C0097a();

        C0097a() {
            super(1);
        }

        @Override // z9.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m8.b j(String str) {
            k.g(str, "it");
            return p8.b.b(str);
        }
    }

    static final class b extends l implements z9.l {

        /* renamed from: b, reason: collision with root package name */
        public static final b f5270b = new b();

        b() {
            super(1);
        }

        @Override // z9.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m8.c j(String str) {
            k.g(str, "it");
            return p8.c.b(str);
        }
    }

    static final class c extends j implements z9.l {

        /* renamed from: j, reason: collision with root package name */
        public static final c f5271j = new c();

        c() {
            super(1);
        }

        @Override // aa.c
        public final fa.c f() {
            return v.d(p8.a.class, "fotoapparat_release");
        }

        @Override // aa.c
        public final String getName() {
            return "toAntiBandingMode";
        }

        @Override // aa.c
        public final String i() {
            return "toAntiBandingMode(Ljava/lang/String;)Lio/fotoapparat/parameter/AntiBandingMode;";
        }

        @Override // z9.l
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public final m8.a j(String str) {
            k.g(str, "p1");
            return p8.a.a(str);
        }
    }

    static final class d extends l implements z9.l {

        /* renamed from: b, reason: collision with root package name */
        public static final d f5272b = new d();

        d() {
            super(1);
        }

        @Override // z9.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m8.d j(int[] iArr) {
            k.g(iArr, "it");
            return p8.d.a(iArr);
        }
    }

    private static final Set a(List list, z9.l lVar) {
        Set X;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Object j10 = lVar.j(it.next());
            if (j10 != null) {
                arrayList.add(j10);
            }
        }
        X = w.X(arrayList);
        return X;
    }

    public static final a8.a b(Camera camera) {
        k.g(camera, "receiver$0");
        Camera.Parameters parameters = camera.getParameters();
        k.b(parameters, "parameters");
        return c(new h(parameters));
    }

    private static final a8.a c(h hVar) {
        Set X;
        m8.j n10 = hVar.n();
        Set a10 = a(hVar.c(), C0097a.f5269b);
        Set a11 = a(hVar.d(), b.f5270b);
        int f10 = hVar.f();
        boolean m10 = hVar.m();
        int g10 = hVar.g();
        ea.d e10 = hVar.e();
        ea.d b10 = hVar.b();
        Set a12 = a(hVar.k(), c.f5271j);
        X = w.X(hVar.j());
        return new a8.a(n10, a10, a11, m10, f10, g10, e10, b10, a(hVar.l(), d.f5272b), a12, d(hVar.h()), d(hVar.i()), X);
    }

    private static final Set d(Collection collection) {
        Set X;
        Collection collection2 = collection;
        ArrayList arrayList = new ArrayList(p.p(collection2, 10));
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(e.a((Camera.Size) it.next()));
        }
        X = w.X(arrayList);
        return X;
    }
}
