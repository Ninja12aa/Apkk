package t2;

import J2.B;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.k;
import q2.E;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final HashSet f16215a = c.q(200, 202);

    /* renamed from: b, reason: collision with root package name */
    public static final HashSet f16216b = c.q(503, 504, 429);

    /* renamed from: c, reason: collision with root package name */
    public static g f16217c;

    /* renamed from: d, reason: collision with root package name */
    public static List f16218d;

    /* renamed from: e, reason: collision with root package name */
    public static int f16219e;

    public static final void a(String str, String url, String str2) {
        k.f(url, "url");
        i4.e eVar = B.f3472c;
        i4.e.m(E.f15452c, "CAPITransformerWebRequests", " \n\nCloudbridge Configured: \n================\ndatasetID: %s\nurl: %s\naccessKey: %s\n\n", str, url, str2);
        f16217c = new g(str, url, str2);
        f16218d = new ArrayList();
    }

    public static List b() {
        List list = f16218d;
        if (list != null) {
            return list;
        }
        k.k("transformedEvents");
        throw null;
    }
}
