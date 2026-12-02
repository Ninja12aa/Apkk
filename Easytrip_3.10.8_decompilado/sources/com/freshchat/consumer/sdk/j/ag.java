package com.freshchat.consumer.sdk.j;

import android.content.Intent;
import android.os.Bundle;
import java.util.Set;

/* loaded from: classes3.dex */
public class ag {
    public static final String TAG = "com.freshchat.consumer.sdk.j.ag";

    public static void a(String str, Intent intent) {
        if (intent == null || intent.getExtras() == null) {
            return;
        }
        if (as.isEmpty(str)) {
            str = TAG;
        }
        Bundle extras = intent.getExtras();
        Set<String> keySet = extras.keySet();
        ai.d(str, "************* Printing Intent (has " + keySet.size() + "extras) **********");
        ai.d(str, "Action : " + intent.getAction());
        StringBuilder sb = new StringBuilder();
        for (String str2 : keySet) {
            Object obj = extras.get(str2);
            sb.setLength(0);
            sb.append("Name: ");
            sb.append(str2);
            sb.append(", Value: ");
            String str3 = null;
            sb.append(obj != null ? obj.toString() : null);
            sb.append(" (Type: ");
            if (obj != null) {
                str3 = obj.getClass().getSimpleName();
            }
            sb.append(str3);
            sb.append(" )");
            ai.d(str, sb.toString());
        }
        ai.d(str, "************* Done with intent **************");
    }

    public static String b(Intent intent, String str) {
        return intent.getStringExtra(str);
    }

    public static boolean c(Intent intent, String str) {
        return intent.getBooleanExtra(str, false);
    }

    public static long d(Intent intent, String str) {
        if (intent == null || as.isEmpty(str)) {
            return 0L;
        }
        try {
            String stringExtra = intent.getStringExtra(str);
            if (as.isEmpty(stringExtra)) {
                return 0L;
            }
            return Long.valueOf(stringExtra).longValue();
        } catch (Exception e) {
            ai.e("FRESHCHAT", "Found invalid value for " + str, e);
            return 0L;
        }
    }

    public static int e(Intent intent, String str) {
        if (intent == null || as.isEmpty(str)) {
            return 0;
        }
        try {
            String stringExtra = intent.getStringExtra(str);
            if (as.isEmpty(stringExtra)) {
                return 0;
            }
            return Integer.valueOf(stringExtra).intValue();
        } catch (Exception e) {
            ai.e("FRESHCHAT", "Found invalid value for " + str, e);
            return 0;
        }
    }
}
