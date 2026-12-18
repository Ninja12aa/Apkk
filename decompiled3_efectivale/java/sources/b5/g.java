package b5;

import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.google.firebase.messaging.FirebaseMessaging;
import company.codeman.efectivale.R;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class g {
    public static void a(Activity activity) {
        String packageName = activity.getPackageName();
        try {
            activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + packageName)));
        } catch (ActivityNotFoundException unused) {
            activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + packageName)));
        }
    }

    public static boolean b(Intent intent) {
        if (intent == null || !"actualizar".equals(intent.getStringExtra("accion"))) {
            return false;
        }
        String stringExtra = intent.getStringExtra("version_minima");
        if (stringExtra != null && !stringExtra.trim().isEmpty()) {
            try {
                if (20438 >= Integer.parseInt(stringExtra.trim())) {
                    return false;
                }
                return true;
            } catch (NumberFormatException unused) {
            }
        }
        return true;
    }

    public static void c(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            f.a();
            NotificationChannel a7 = p1.c.a("avisos", context.getString(R.string.canal_avisos), 4);
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(a7);
            }
        }
        FirebaseMessaging.f().y("todos");
        FirebaseMessaging.f().y("android");
    }
}
