package p7;

import Q7.A0;
import a1.C0355g;
import android.content.Context;
import android.util.Base64;
import b2.C0430i;
import c0.C0468N;
import c0.C0472S;
import c0.C0486d;
import e0.C0664a;
import e0.C0665b;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import r2.AbstractC1198l;

/* renamed from: p7.J, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1072J {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ N7.g[] f15009a;

    /* renamed from: b, reason: collision with root package name */
    public static final C0665b f15010b;

    static {
        kotlin.jvm.internal.n nVar = new kotlin.jvm.internal.n(kotlin.jvm.internal.c.NO_RECEIVER, AbstractC1072J.class, "sharedPreferencesDataStore", "getSharedPreferencesDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;");
        kotlin.jvm.internal.s.f13731a.getClass();
        f15009a = new N7.g[]{nVar};
        C0664a c0664a = C0664a.f11504a;
        X7.d dVar = Q7.M.f5530b;
        A0 a02 = new A0();
        dVar.getClass();
        f15010b = new C0665b(c0664a, Q7.E.b(E2.e.C(dVar, a02)));
    }

    public static final androidx.lifecycle.G a(Context context) {
        androidx.lifecycle.G g2;
        kotlin.jvm.internal.k.f(context, "<this>");
        C0665b c0665b = f15010b;
        N7.g property = f15009a[0];
        c0665b.getClass();
        kotlin.jvm.internal.k.f(property, "property");
        androidx.lifecycle.G g9 = c0665b.f11508d;
        if (g9 != null) {
            return g9;
        }
        synchronized (c0665b.f11507c) {
            try {
                if (c0665b.f11508d == null) {
                    Context applicationContext = context.getApplicationContext();
                    I7.l lVar = c0665b.f11505a;
                    kotlin.jvm.internal.k.e(applicationContext, "applicationContext");
                    List migrations = (List) lVar.invoke(applicationContext);
                    Q7.C c3 = c0665b.f11506b;
                    C0430i c0430i = new C0430i(1, applicationContext, c0665b);
                    kotlin.jvm.internal.k.f(migrations, "migrations");
                    c0665b.f11508d = new androidx.lifecycle.G(new androidx.lifecycle.G(new C0468N(new C0472S(new Y1.g(c0430i, 3)), AbstractC1198l.m(new C0486d(migrations, null)), new C0355g(12), c3), 9), 9);
                }
                g2 = c0665b.f11508d;
                kotlin.jvm.internal.k.c(g2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return g2;
    }

    public static final boolean b(String key, Object obj, Set set) {
        kotlin.jvm.internal.k.f(key, "key");
        return set == null ? (obj instanceof Boolean) || (obj instanceof Long) || (obj instanceof String) || (obj instanceof Double) : set.contains(key);
    }

    public static final Object c(Object obj, C0355g c0355g) {
        if (!(obj instanceof String)) {
            return obj;
        }
        String str = (String) obj;
        if (!P7.p.D(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu")) {
            if (!P7.p.D(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu")) {
                return obj;
            }
            String substring = str.substring(40);
            kotlin.jvm.internal.k.e(substring, "substring(...)");
            return Double.valueOf(Double.parseDouble(substring));
        }
        if (P7.p.D(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!")) {
            return obj;
        }
        String listString = str.substring(40);
        kotlin.jvm.internal.k.e(listString, "substring(...)");
        c0355g.getClass();
        kotlin.jvm.internal.k.f(listString, "listString");
        Object readObject = new C1075M(new ByteArrayInputStream(Base64.decode(listString, 0)), 0).readObject();
        kotlin.jvm.internal.k.d(readObject, "null cannot be cast to non-null type kotlin.collections.List<*>");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (List) readObject) {
            if (obj2 instanceof String) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
