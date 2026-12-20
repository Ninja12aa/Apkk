package c7;

import aa.k;
import android.util.Log;
import b7.d;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f5788a = new a();

    private a() {
    }

    public static final void a(String str, int i10, d dVar) {
        k.f(str, "strMess");
        k.f(dVar, "stateListener");
        b("InstallReferrerClient", str);
        dVar.onGetAppsReferrerSetupFinished(i10);
    }

    public static final void b(String str, String str2) {
        k.f(str, "tag");
        k.f(str2, "strMess");
        if (Log.isLoggable(str, 2)) {
            Log.v(str, str2);
        }
    }

    public static final void c(String str, int i10, d dVar) {
        k.f(str, "strMess");
        k.f(dVar, "stateListener");
        d("InstallReferrerClient", str);
        dVar.onGetAppsReferrerSetupFinished(i10);
    }

    public static final void d(String str, String str2) {
        k.f(str, "tag");
        k.f(str2, "strMess");
        if (Log.isLoggable(str, 5)) {
            Log.w(str, str2);
        }
    }
}
