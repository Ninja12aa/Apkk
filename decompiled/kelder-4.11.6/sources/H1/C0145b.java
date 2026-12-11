package H1;

import android.app.Application;
import android.content.SharedPreferences;

/* renamed from: H1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0145b {

    /* renamed from: a, reason: collision with root package name */
    public final SharedPreferences f1906a;

    public C0145b(Application application) {
        this.f1906a = application.getApplicationContext().getSharedPreferences("com.tiktok.sdk.keystore", 0);
    }

    public C0145b(int i5) {
        switch (i5) {
            case 1:
                SharedPreferences sharedPreferences = w.a().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
                kotlin.jvm.internal.l.e(sharedPreferences, "getApplicationContext()\n…ME, Context.MODE_PRIVATE)");
                this.f1906a = sharedPreferences;
                break;
            default:
                SharedPreferences sharedPreferences2 = w.a().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
                kotlin.jvm.internal.l.e(sharedPreferences2, "getApplicationContext()\n…ME, Context.MODE_PRIVATE)");
                this.f1906a = sharedPreferences2;
                break;
        }
    }
}
