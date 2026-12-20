package x2;

import android.net.Uri;
import com.genexus.android.core.externalobjects.FileBaseAPI;
import com.google.firebase.analytics.FirebaseAnalytics;
import g3.q;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    private static final Set f35990a = x3.v.g(FirebaseAnalytics.Param.CONTENT, "file", "gx.resource");

    public static q.b a(h1 h1Var, q.b bVar, String str, List list) {
        c3.g e10;
        r3.b f10 = bVar.f();
        e3.t0 i10 = ((q3.c) bVar.m().e()).i();
        s3.b s10 = i10.h0() != f3.b.Inherit ? u3.g0.f34456a.s(i10.h0()) : u3.g0.f34456a.s(h1Var.h());
        c3.a aVar = (c3.a) f10.T("IBusinessComponent");
        c3.a aVar2 = aVar;
        if (aVar == null) {
            aVar2 = s10.k(i10.getName());
        }
        if ("Load".equalsIgnoreCase(str)) {
            e10 = aVar2.b(f10, g3.v.j(list));
            if (e10.f()) {
                f10.j0("IBusinessComponent", aVar2);
            }
        } else if ("Save".equalsIgnoreCase(str)) {
            d(s10, aVar2.getName(), f10);
            e10 = aVar2.f(f10);
        } else if (FileBaseAPI.METHOD_DELETE.equalsIgnoreCase(str)) {
            e10 = aVar2.delete();
        } else if ("Insert".equalsIgnoreCase(str)) {
            d(s10, aVar2.getName(), f10);
            e10 = aVar2.c(f10);
        } else if ("InsertOrUpdate".equalsIgnoreCase(str)) {
            d(s10, aVar2.getName(), f10);
            e10 = aVar2.d(f10);
        } else {
            if (!"Update".equalsIgnoreCase(str)) {
                if ("Success".equalsIgnoreCase(str)) {
                    return q.b.t(aVar2.a());
                }
                if ("Fail".equalsIgnoreCase(str)) {
                    return q.b.t(!aVar2.a());
                }
                if ("GetMessages".equalsIgnoreCase(str)) {
                    return q.b.H(aVar2.getMessages());
                }
                throw new IllegalArgumentException(String.format("Unexpected BC method: '%s'", str));
            }
            d(s10, aVar2.getName(), f10);
            e10 = aVar2.e(f10);
        }
        return e10.f() ? q.b.f28082e : q.b.A(e10);
    }

    static x3.r b(s3.b bVar, String str, int i10, b2.h hVar, e3.h hVar2) {
        String name = hVar2.getName();
        String O0 = hVar2.O0();
        if (hVar2.d1()) {
            String k10 = hVar.k(name);
            if (x3.v.d(k10)) {
                Uri parse = Uri.parse(k10);
                if ("PhotoEditor".equalsIgnoreCase(O0)) {
                    parse = b6.b.h(parse);
                }
                Uri uri = parse;
                if (uri.getScheme() == null) {
                    return x3.r.g();
                }
                if (f35990a.contains(uri.getScheme())) {
                    x3.r i11 = b6.b.i(u3.g0.f34456a.i(), uri, name, O0, i10, bVar, hVar, str, null);
                    if (!i11.f()) {
                        return i11;
                    }
                }
            }
        } else {
            Object a10 = hVar.a(name);
            if (a10 instanceof r3.b) {
                x3.r c10 = c(bVar, str, i10, (r3.b) a10);
                if (!c10.f()) {
                    return c10;
                }
            } else if (a10 instanceof r3.f) {
                Iterator<E> it = ((r3.f) a10).iterator();
                while (it.hasNext()) {
                    x3.r c11 = c(bVar, str, i10, (r3.b) it.next());
                    if (!c11.f()) {
                        return c11;
                    }
                }
            }
        }
        return x3.r.g();
    }

    private static x3.r c(s3.b bVar, String str, int i10, r3.b bVar2) {
        for (e3.h hVar : bVar2.getLevel().f27142s) {
            x3.r b10 = b(bVar, str, i10 == 0 ? i10 : hVar.W0(), bVar2, hVar);
            if (!b10.f()) {
                return b10;
            }
        }
        return x3.r.g();
    }

    private static x3.r d(s3.b bVar, String str, r3.b bVar2) {
        return c(bVar, str, 0, bVar2);
    }
}
