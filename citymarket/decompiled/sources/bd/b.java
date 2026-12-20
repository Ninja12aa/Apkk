package bd;

import java.security.Permission;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
class b implements yc.a {

    /* renamed from: e, reason: collision with root package name */
    private static Permission f5332e = new yc.b("BC", "threadLocalEcImplicitlyCa");

    /* renamed from: f, reason: collision with root package name */
    private static Permission f5333f = new yc.b("BC", "ecImplicitlyCa");

    /* renamed from: g, reason: collision with root package name */
    private static Permission f5334g = new yc.b("BC", "threadLocalDhDefaultParams");

    /* renamed from: h, reason: collision with root package name */
    private static Permission f5335h = new yc.b("BC", "DhDefaultParams");

    /* renamed from: i, reason: collision with root package name */
    private static Permission f5336i = new yc.b("BC", "acceptableEcCurves");

    /* renamed from: j, reason: collision with root package name */
    private static Permission f5337j = new yc.b("BC", "additionalEcParameters");

    /* renamed from: a, reason: collision with root package name */
    private ThreadLocal f5338a = new ThreadLocal();

    /* renamed from: b, reason: collision with root package name */
    private ThreadLocal f5339b = new ThreadLocal();

    /* renamed from: c, reason: collision with root package name */
    private volatile Set f5340c = new HashSet();

    /* renamed from: d, reason: collision with root package name */
    private volatile Map f5341d = new HashMap();

    b() {
    }
}
