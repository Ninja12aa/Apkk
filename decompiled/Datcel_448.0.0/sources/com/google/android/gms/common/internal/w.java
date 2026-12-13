package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.linn.datcel.R;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.XMLReaderUtils;
import x.C1432j;

/* loaded from: classes.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    public static final C1432j f10203a = new C1432j(0);

    /* renamed from: b, reason: collision with root package name */
    public static Locale f10204b;

    public static String a(Context context, int i9) {
        Resources resources = context.getResources();
        switch (i9) {
            case 1:
                return resources.getString(R.string.common_google_play_services_install_title);
            case 2:
                return resources.getString(R.string.common_google_play_services_update_title);
            case 3:
                return resources.getString(R.string.common_google_play_services_enable_title);
            case 4:
            case 6:
            case 18:
                return null;
            case 5:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return e(context, "common_google_play_services_invalid_account_title");
            case 7:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return e(context, "common_google_play_services_network_error_title");
            case 8:
                Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                return null;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                return null;
            case 10:
                Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                return null;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
                return null;
            case 12:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                StringBuilder sb = new StringBuilder(String.valueOf(i9).length() + 22);
                sb.append("Unexpected error code ");
                sb.append(i9);
                Log.e("GoogleApiAvailability", sb.toString());
                return null;
            case 16:
                Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return e(context, "common_google_play_services_sign_in_failed_title");
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return e(context, "common_google_play_services_restricted_profile_title");
        }
    }

    public static String b(Context context, int i9) {
        Resources resources = context.getResources();
        String c3 = c(context);
        if (i9 == 1) {
            return resources.getString(R.string.common_google_play_services_install_text, c3);
        }
        if (i9 == 2) {
            return B3.b.e(context) ? resources.getString(R.string.common_google_play_services_wear_update_text) : resources.getString(R.string.common_google_play_services_update_text, c3);
        }
        if (i9 == 3) {
            return resources.getString(R.string.common_google_play_services_enable_text, c3);
        }
        if (i9 == 5) {
            return d(context, "common_google_play_services_invalid_account_text", c3);
        }
        if (i9 == 7) {
            return d(context, "common_google_play_services_network_error_text", c3);
        }
        if (i9 == 9) {
            return resources.getString(R.string.common_google_play_services_unsupported_text, c3);
        }
        if (i9 == 20) {
            return d(context, "common_google_play_services_restricted_profile_text", c3);
        }
        switch (i9) {
            case 16:
                return d(context, "common_google_play_services_api_unavailable_text", c3);
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                return d(context, "common_google_play_services_sign_in_failed_text", c3);
            case 18:
                return resources.getString(R.string.common_google_play_services_updating_text, c3);
            default:
                return resources.getString(R.string.common_google_play_services_unknown_issue, c3);
        }
    }

    public static String c(Context context) {
        String packageName = context.getPackageName();
        try {
            Context context2 = D3.d.a(context).f16552a;
            return context2.getPackageManager().getApplicationLabel(context2.getPackageManager().getApplicationInfo(packageName, 0)).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    public static String d(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String e9 = e(context, str);
        if (e9 == null) {
            e9 = resources.getString(R.string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, e9, str2);
    }

    public static String e(Context context, String str) {
        Resources resources;
        C1432j c1432j = f10203a;
        synchronized (c1432j) {
            try {
                Locale locale = context.getResources().getConfiguration().getLocales().get(0);
                if (!locale.equals(f10204b)) {
                    c1432j.clear();
                    f10204b = locale;
                }
                String str2 = (String) c1432j.get(str);
                if (str2 != null) {
                    return str2;
                }
                AtomicBoolean atomicBoolean = u3.j.f16546a;
                try {
                    resources = context.getPackageManager().getResourcesForApplication("com.google.android.gms");
                } catch (PackageManager.NameNotFoundException unused) {
                    resources = null;
                }
                if (resources != null) {
                    int identifier = resources.getIdentifier(str, "string", "com.google.android.gms");
                    if (identifier == 0) {
                        StringBuilder sb = new StringBuilder(str.length() + 18);
                        sb.append("Missing resource: ");
                        sb.append(str);
                        Log.w("GoogleApiAvailability", sb.toString());
                    } else {
                        String string = resources.getString(identifier);
                        if (!TextUtils.isEmpty(string)) {
                            c1432j.put(str, string);
                            return string;
                        }
                        StringBuilder sb2 = new StringBuilder(str.length() + 20);
                        sb2.append("Got empty resource: ");
                        sb2.append(str);
                        Log.w("GoogleApiAvailability", sb2.toString());
                    }
                }
                return null;
            } finally {
            }
        }
    }
}
