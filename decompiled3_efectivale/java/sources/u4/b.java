package u4;

import a6.a0;
import android.content.Context;
import android.os.Build;
import okhttp3.Interceptor;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class b implements Interceptor {

    /* renamed from: b, reason: collision with root package name */
    private static final String f15276b = a();

    /* renamed from: a, reason: collision with root package name */
    private final Context f15277a;

    public b(Context context) {
        this.f15277a = context;
    }

    private static String a() {
        return ("EfectivaleAndroid/2.4.38 (Android " + Build.VERSION.RELEASE + "; " + Build.MODEL + ")").replaceAll("[^\\x20-\\x7E]", "?");
    }

    @Override // okhttp3.Interceptor
    public a0 intercept(Interceptor.Chain chain) {
        return chain.proceed(chain.request().j().k("User-Agent", f15276b).a());
    }
}
