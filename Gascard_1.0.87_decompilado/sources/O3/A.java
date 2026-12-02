package O3;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class A {

    /* renamed from: a, reason: collision with root package name */
    public final SharedPreferences f3153a;

    public A(int i6) {
        switch (i6) {
            case 2:
                SharedPreferences sharedPreferences = t1.s.a().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
                G5.i.e("getApplicationContext()\n…ME, Context.MODE_PRIVATE)", sharedPreferences);
                this.f3153a = sharedPreferences;
                return;
            default:
                SharedPreferences sharedPreferences2 = t1.s.a().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
                G5.i.e("getApplicationContext()\n…ME, Context.MODE_PRIVATE)", sharedPreferences2);
                this.f3153a = sharedPreferences2;
                return;
        }
    }

    public static String a(String str, String str2) {
        return str + "|T|" + str2 + "|*";
    }

    public A(Context context) {
        boolean isEmpty;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.f3153a = sharedPreferences;
        File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (file.createNewFile()) {
                synchronized (this) {
                    isEmpty = sharedPreferences.getAll().isEmpty();
                }
                if (isEmpty) {
                    return;
                }
                Log.i("FirebaseMessaging", "App restored, clearing state");
                synchronized (this) {
                    sharedPreferences.edit().clear().commit();
                }
            }
        } catch (IOException e5) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e5.getMessage());
            }
        }
    }
}
