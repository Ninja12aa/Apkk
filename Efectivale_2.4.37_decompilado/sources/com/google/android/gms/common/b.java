package com.google.android.gms.common;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.onesignal.outcomes.OSOutcomeConstants;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static final int f7319a = d.f7322a;

    /* renamed from: b, reason: collision with root package name */
    private static final b f7320b = new b();

    public static b h() {
        return f7320b;
    }

    public void a(Context context) {
        d.a(context);
    }

    public int b(Context context) {
        return d.b(context);
    }

    public Intent c(int i6) {
        return d(null, i6, null);
    }

    public Intent d(Context context, int i6, String str) {
        if (i6 != 1 && i6 != 2) {
            if (i6 != 3) {
                return null;
            }
            Uri fromParts = Uri.fromParts("package", "com.google.android.gms", null);
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(fromParts);
            return intent;
        }
        if (context != null && a2.h.d(context)) {
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("gcore_");
        sb.append(f7319a);
        sb.append("-");
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        sb.append("-");
        if (context != null) {
            sb.append(context.getPackageName());
        }
        sb.append("-");
        if (context != null) {
            try {
                sb.append(c2.c.a(context).e(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String sb2 = sb.toString();
        Intent intent3 = new Intent("android.intent.action.VIEW");
        Uri.Builder appendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter(OSOutcomeConstants.OUTCOME_ID, "com.google.android.gms");
        if (!TextUtils.isEmpty(sb2)) {
            appendQueryParameter.appendQueryParameter("pcampaignid", sb2);
        }
        intent3.setData(appendQueryParameter.build());
        intent3.setPackage("com.android.vending");
        intent3.addFlags(524288);
        return intent3;
    }

    public PendingIntent e(Context context, int i6, int i7) {
        return f(context, i6, i7, null);
    }

    public PendingIntent f(Context context, int i6, int i7, String str) {
        Intent d6 = d(context, i6, str);
        if (d6 == null) {
            return null;
        }
        return PendingIntent.getActivity(context, i7, d6, h2.d.f11951a | 134217728);
    }

    public String g(int i6) {
        return d.c(i6);
    }

    public int i(Context context) {
        return j(context, f7319a);
    }

    public int j(Context context, int i6) {
        int g6 = d.g(context, i6);
        if (d.h(context, g6)) {
            return 18;
        }
        return g6;
    }

    public boolean k(Context context, int i6) {
        return d.h(context, i6);
    }

    public boolean l(Context context, String str) {
        return d.l(context, str);
    }

    public boolean m(int i6) {
        return d.j(i6);
    }
}
