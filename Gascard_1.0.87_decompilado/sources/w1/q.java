package w1;

import M1.H;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import o4.C1501b;
import t1.F;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    public static final HashSet f13939a = t5.v.a(200, 202);

    /* renamed from: b, reason: collision with root package name */
    public static final HashSet f13940b = t5.v.a(503, 504, 429);

    /* renamed from: c, reason: collision with root package name */
    public static o f13941c;

    /* renamed from: d, reason: collision with root package name */
    public static List f13942d;

    /* renamed from: e, reason: collision with root package name */
    public static int f13943e;

    public static final void a(String str, String str2, String str3) {
        G5.i.f("url", str2);
        C1501b c1501b = H.f1999d;
        C1501b.t(F.APP_EVENTS, "CAPITransformerWebRequests", " \n\nCloudbridge Configured: \n================\ndatasetID: %s\nurl: %s\naccessKey: %s\n\n", str, str2, str3);
        f13941c = new o(str, str2, str3);
        f13942d = new ArrayList();
    }

    public static List b() {
        List list = f13942d;
        if (list != null) {
            return list;
        }
        G5.i.i("transformedEvents");
        throw null;
    }
}
