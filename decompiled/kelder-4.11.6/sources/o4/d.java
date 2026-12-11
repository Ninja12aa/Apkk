package o4;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Looper;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;
import java.util.UUID;
import l4.C1561c;
import m4.l;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final c4.a f11440a = new c4.a(d.class.getName(), C1561c.f10729h, 4);

    public static void a(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            l.a(2, str, new IllegalStateException("Current method should be called in a non-main thread"));
        }
    }

    public static JSONObject b(Throwable th, Long l6, int i5) {
        JSONObject c6 = c(l6);
        if (th == null) {
            c6.put(FirebaseAnalytics.Param.SUCCESS, true);
            return c6;
        }
        while (th.getCause() != null && th.getCause() != th) {
            th = th.getCause();
        }
        c6.put("ex_class", th.getStackTrace()[0].getClassName());
        c6.put("ex_method", th.getStackTrace()[0].getMethodName());
        c6.put("ex_args", th.getStackTrace()[0].getFileName() + " " + th.getStackTrace()[0].getLineNumber());
        c6.put("ex_msg", th.getMessage());
        c6.put("ex_type", i5);
        String[] strArr = new String[15];
        for (int i6 = 0; i6 < 15; i6++) {
            if (th.getStackTrace()[i6] != null) {
                strArr[i6] = th.getStackTrace()[i6].toString();
            }
        }
        c6.put("ex_stack", Arrays.toString(strArr));
        c6.put(FirebaseAnalytics.Param.SUCCESS, false);
        return c6;
    }

    public static JSONObject c(Long l6) {
        if (l6 == null) {
            l6 = Long.valueOf(System.currentTimeMillis());
        }
        try {
            return new JSONObject().put("ts", l6);
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    public static String d(Application application) {
        SharedPreferences sharedPreferences = application.getApplicationContext().getSharedPreferences("com.tiktok.sdk.keystore", 0);
        String string = sharedPreferences.getString("com.tiktok.sdk.anonymousId", null);
        if (string != null) {
            return string;
        }
        String uuid = UUID.randomUUID().toString();
        sharedPreferences.edit().putString("com.tiktok.sdk.anonymousId", uuid.toString()).apply();
        f11440a.d("AnonymousId reset to ".concat(uuid), new Object[0]);
        return uuid;
    }
}
