package com.onesignal;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Build;
import com.onesignal.w3;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
abstract class a1 {
    private static void a(JSONArray jSONArray, String str, d4 d4Var) {
        Cursor c10 = d4Var.c("notification", new String[]{"full_data"}, "group_id = ? AND dismissed = 0 AND opened = 0 AND is_summary = 0", new String[]{str}, null, null, null);
        if (c10.getCount() > 1) {
            c10.moveToFirst();
            do {
                try {
                    jSONArray.put(new JSONObject(c10.getString(c10.getColumnIndex("full_data"))));
                } catch (JSONException unused) {
                    w3.a(w3.w.ERROR, "Could not parse JSON of sub notification in group: " + str);
                }
            } while (c10.moveToNext());
        }
        c10.close();
    }

    private static void b(Context context, d4 d4Var, String str) {
        if (str != null) {
            e1.a(context, d4Var, str);
        } else {
            if (Build.VERSION.SDK_INT < 23 || g4.e(context).intValue() >= 1) {
                return;
            }
            g4.i(context).cancel(g4.f());
        }
    }

    private static void c(Context context, Intent intent) {
        if (intent.getBooleanExtra("action_button", false)) {
            androidx.core.app.u0.f(context).b(intent.getIntExtra("androidNotificationId", 0));
            if (Build.VERSION.SDK_INT < 31) {
                context.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
            }
        }
    }

    private static boolean d(Intent intent) {
        return intent.hasExtra("onesignalData") || intent.hasExtra("summary") || intent.hasExtra("androidNotificationId");
    }

    private static void e(Context context, Intent intent, d4 d4Var, boolean z10) {
        String str;
        String stringExtra = intent.getStringExtra("summary");
        String[] strArr = null;
        if (stringExtra != null) {
            boolean equals = stringExtra.equals(g4.g());
            if (equals) {
                str = "group_id IS NULL";
            } else {
                strArr = new String[]{stringExtra};
                str = "group_id = ?";
            }
            if (!z10 && !w3.Q()) {
                String valueOf = String.valueOf(g4.h(d4Var, stringExtra, equals));
                str = str + " AND android_notification_id = ?";
                strArr = equals ? new String[]{valueOf} : new String[]{stringExtra, valueOf};
            }
        } else {
            str = "android_notification_id = " + intent.getIntExtra("androidNotificationId", 0);
        }
        b(context, d4Var, stringExtra);
        d4Var.a("notification", f(intent), str, strArr);
        j.c(d4Var, context);
    }

    private static ContentValues f(Intent intent) {
        ContentValues contentValues = new ContentValues();
        if (intent.getBooleanExtra("dismissed", false)) {
            contentValues.put("dismissed", (Integer) 1);
        } else {
            contentValues.put("opened", (Integer) 1);
        }
        return contentValues;
    }

    static void g(Context context, Intent intent) {
        if (d(intent)) {
            if (context != null) {
                w3.O0(context.getApplicationContext());
            }
            c(context, intent);
            h(context, intent);
        }
    }

    static void h(Context context, Intent intent) {
        l2 l2Var;
        String stringExtra;
        d4 g10 = d4.g(context);
        String stringExtra2 = intent.getStringExtra("summary");
        boolean booleanExtra = intent.getBooleanExtra("dismissed", false);
        if (booleanExtra) {
            l2Var = null;
        } else {
            l2Var = i(context, intent, g10, stringExtra2);
            if (l2Var == null) {
                return;
            }
        }
        e(context, intent, g10, booleanExtra);
        if (stringExtra2 == null && (stringExtra = intent.getStringExtra("grp")) != null) {
            e1.f(context, g10, stringExtra, booleanExtra);
        }
        w3.w wVar = w3.w.DEBUG;
        w3.g1(wVar, "processIntent from context: " + context + " and intent: " + intent);
        if (intent.getExtras() != null) {
            w3.g1(wVar, "processIntent intent extras: " + intent.getExtras().toString());
        }
        if (booleanExtra) {
            return;
        }
        if (context instanceof Activity) {
            w3.H0((Activity) context, l2Var.a(), j2.b(l2Var.b()));
            return;
        }
        w3.g1(w3.w.ERROR, "NotificationOpenedProcessor processIntent from an non Activity context: " + context);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static l2 i(Context context, Intent intent, d4 d4Var, String str) {
        JSONObject jSONObject;
        JSONArray jSONArray = null;
        try {
            jSONObject = new JSONObject(intent.getStringExtra("onesignalData"));
        } catch (JSONException e10) {
            e = e10;
            jSONObject = null;
        }
        try {
            if (!(context instanceof Activity)) {
                w3.g1(w3.w.ERROR, "NotificationOpenedProcessor processIntent from an non Activity context: " + context);
            } else if (w1.b((Activity) context, jSONObject)) {
                return null;
            }
            jSONObject.put("androidNotificationId", intent.getIntExtra("androidNotificationId", 0));
            intent.putExtra("onesignalData", jSONObject.toString());
            jSONArray = j0.g(new JSONObject(intent.getStringExtra("onesignalData")));
        } catch (JSONException e11) {
            e = e11;
            e.printStackTrace();
            if (str != null) {
            }
            return new l2(jSONArray, jSONObject);
        }
        if (str != null) {
            a(jSONArray, str, d4Var);
        }
        return new l2(jSONArray, jSONObject);
    }
}
