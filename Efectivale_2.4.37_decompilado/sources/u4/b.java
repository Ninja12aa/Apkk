package u4;

import a6.a0;
import android.content.Context;
import android.os.Build;
import okhttp3.Interceptor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b implements Interceptor {

    /* renamed from: b, reason: collision with root package name */
    private static final String f15288b = a();

    /* renamed from: a, reason: collision with root package name */
    private final Context f15289a;

    public b(Context context) {
        this.f15289a = context;
    }

    private static String a() {
        return ("EfectivaleAndroid/2.4.37 (Android " + Build.VERSION.RELEASE + "; " + Build.MODEL + ")").replaceAll("[^\\x20-\\x7E]", "?");
    }

    @Override // okhttp3.Interceptor
    public a0 intercept(Interceptor.Chain chain) {
        return chain.proceed(chain.request().j().k("User-Agent", f15288b).a());
    }
}
