package T8;

import android.annotation.SuppressLint;
import android.content.Context;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile f f7965a;

    private e() {
    }

    @SuppressLint({"NewApi"})
    public static f a(Context context) {
        InputStream inputStreamOpen;
        System.currentTimeMillis();
        if (context == null) {
            throw new NullPointerException("context is null");
        }
        if (V8.b.f8551a == null) {
            V8.b.f8551a = context.getApplicationContext();
        }
        if (f7965a == null) {
            synchronized (e.class) {
                if (f7965a == null) {
                    try {
                        inputStreamOpen = V8.a.k(context);
                    } catch (RuntimeException unused) {
                        V8.e.b("SecureX509SingleInstance", "get files bks error");
                        inputStreamOpen = null;
                    }
                    if (inputStreamOpen == null) {
                        V8.e.c("SecureX509SingleInstance", "get assets bks");
                        inputStreamOpen = context.getAssets().open("hmsrootcas.bks");
                    } else {
                        V8.e.c("SecureX509SingleInstance", "get files bks");
                    }
                    f7965a = new f(inputStreamOpen, "");
                }
            }
        }
        System.currentTimeMillis();
        return f7965a;
    }
}
