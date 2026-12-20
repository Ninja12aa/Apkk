package V8;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static SharedPreferences f8553a;

    public static synchronized SharedPreferences a(Context context) {
        try {
            if (f8553a == null) {
                f8553a = context.createDeviceProtectedStorageContext().getSharedPreferences("aegis", 0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f8553a;
    }
}
