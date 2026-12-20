package bb;

import com.google.api.client.http.HttpMethods;
import com.google.firebase.analytics.FirebaseAnalytics;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f5280a = new f();

    private f() {
    }

    public static final boolean b(String str) {
        aa.k.f(str, FirebaseAnalytics.Param.METHOD);
        return (aa.k.a(str, HttpMethods.GET) || aa.k.a(str, HttpMethods.HEAD)) ? false : true;
    }

    public static final boolean e(String str) {
        aa.k.f(str, FirebaseAnalytics.Param.METHOD);
        return aa.k.a(str, HttpMethods.POST) || aa.k.a(str, HttpMethods.PUT) || aa.k.a(str, HttpMethods.PATCH) || aa.k.a(str, "PROPPATCH") || aa.k.a(str, "REPORT");
    }

    public final boolean a(String str) {
        aa.k.f(str, FirebaseAnalytics.Param.METHOD);
        return aa.k.a(str, HttpMethods.POST) || aa.k.a(str, HttpMethods.PATCH) || aa.k.a(str, HttpMethods.PUT) || aa.k.a(str, HttpMethods.DELETE) || aa.k.a(str, "MOVE");
    }

    public final boolean c(String str) {
        aa.k.f(str, FirebaseAnalytics.Param.METHOD);
        return !aa.k.a(str, "PROPFIND");
    }

    public final boolean d(String str) {
        aa.k.f(str, FirebaseAnalytics.Param.METHOD);
        return aa.k.a(str, "PROPFIND");
    }
}
