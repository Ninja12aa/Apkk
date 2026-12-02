package o5;

import O2.U7;
import P5.AbstractC0603x;
import P5.InterfaceC0599t;
import P5.U;
import android.content.Context;
import android.util.Base64;
import io.sentry.C1174q;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p4.C1546a;
import s0.InterfaceC1650h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o5.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1507D {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ M5.d[] f12236a;

    /* renamed from: b, reason: collision with root package name */
    public static final u0.a f12237b;

    static {
        v5.d dVar;
        G5.n nVar = new G5.n(G5.b.f1114H, AbstractC1507D.class, "sharedPreferencesDataStore", "getSharedPreferencesDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1);
        G5.q.f1132a.getClass();
        f12236a = new M5.d[]{nVar};
        N5.h hVar = new N5.h(6);
        W5.f fVar = P5.E.f3751a;
        v5.j jVar = W5.e.f5007M;
        U u6 = new U();
        jVar.getClass();
        v5.k kVar = v5.k.f13850H;
        if (u6 != kVar) {
            v5.j t6 = jVar.t(u6.getKey());
            if (t6 == kVar) {
                jVar = u6;
            } else {
                v5.f fVar2 = v5.f.f13849H;
                v5.g gVar = (v5.g) t6.c(fVar2);
                if (gVar == null) {
                    dVar = new v5.d(t6, u6);
                } else {
                    v5.j t7 = t6.t(fVar2);
                    if (t7 == kVar) {
                        jVar = new v5.d(u6, gVar);
                    } else {
                        dVar = new v5.d(new v5.d(t7, u6), gVar);
                    }
                }
                jVar = dVar;
            }
        }
        f12237b = new u0.a(hVar, AbstractC0603x.a(jVar));
    }

    public static final InterfaceC1650h a(Context context) {
        C1174q c1174q;
        G5.i.f("<this>", context);
        u0.a aVar = f12237b;
        M5.d dVar = f12236a[0];
        aVar.getClass();
        G5.i.f("property", dVar);
        C1174q c1174q2 = aVar.f13428d;
        if (c1174q2 == null) {
            synchronized (aVar.f13427c) {
                try {
                    if (aVar.f13428d == null) {
                        Context applicationContext = context.getApplicationContext();
                        Function1 function1 = aVar.f13425a;
                        G5.i.c(applicationContext);
                        List list = (List) function1.invoke(applicationContext);
                        InterfaceC0599t interfaceC0599t = aVar.f13426b;
                        C.a aVar2 = new C.a(applicationContext, aVar);
                        G5.i.f("migrations", list);
                        aVar.f13428d = new C1174q(new C1174q(new s0.D(new s0.G(new C.a(6, aVar2)), U7.a(new T5.d(list, (v5.e) null, 4)), new C1546a(15), interfaceC0599t)));
                    }
                    c1174q = aVar.f13428d;
                    G5.i.c(c1174q);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c1174q;
        }
        return c1174q2;
    }

    public static final boolean b(String str, Object obj, Set set) {
        G5.i.f("key", str);
        if (set == null) {
            if (!(obj instanceof Boolean) && !(obj instanceof Long) && !(obj instanceof String) && !(obj instanceof Double)) {
                return false;
            }
            return true;
        }
        return set.contains(str);
    }

    public static final Object c(Object obj, N2.u uVar) {
        if (obj instanceof String) {
            String str = (String) obj;
            if (O5.p.g(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu")) {
                if (O5.p.g(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!")) {
                    return obj;
                }
                String substring = str.substring(40);
                G5.i.e("substring(...)", substring);
                uVar.getClass();
                G5.i.f("listString", substring);
                Object readObject = new C1510G(new ByteArrayInputStream(Base64.decode(substring, 0)), 0).readObject();
                G5.i.d("null cannot be cast to non-null type kotlin.collections.List<*>", readObject);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : (List) readObject) {
                    if (obj2 instanceof String) {
                        arrayList.add(obj2);
                    }
                }
                return arrayList;
            }
            if (O5.p.g(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu")) {
                String substring2 = str.substring(40);
                G5.i.e("substring(...)", substring2);
                return Double.valueOf(Double.parseDouble(substring2));
            }
            return obj;
        }
        return obj;
    }
}
