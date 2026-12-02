package v2;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    public static final Y.k f13805a = new Y.k(0);

    /* renamed from: b, reason: collision with root package name */
    public static Locale f13806b;

    public static String a(Context context) {
        String packageName = context.getPackageName();
        try {
            Context context2 = E2.c.a(context).f899a;
            return context2.getPackageManager().getApplicationLabel(context2.getPackageManager().getApplicationInfo(packageName, 0)).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            if (TextUtils.isEmpty(str)) {
                return packageName;
            }
            return str;
        }
    }

    public static String b(Context context, int i6) {
        Resources resources = context.getResources();
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return resources.getString(R.string.ok);
                }
                return resources.getString(com.github.dart_lang.jni.R.string.common_google_play_services_enable_button);
            }
            return resources.getString(com.github.dart_lang.jni.R.string.common_google_play_services_update_button);
        }
        return resources.getString(com.github.dart_lang.jni.R.string.common_google_play_services_install_button);
    }

    public static String c(Context context, int i6) {
        Resources resources = context.getResources();
        String a6 = a(context);
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 5) {
                        if (i6 != 7) {
                            if (i6 != 9) {
                                if (i6 != 20) {
                                    switch (i6) {
                                        case RecognitionOptions.DATA_MATRIX /* 16 */:
                                            return e(context, "common_google_play_services_api_unavailable_text", a6);
                                        case 17:
                                            return e(context, "common_google_play_services_sign_in_failed_text", a6);
                                        case 18:
                                            return resources.getString(com.github.dart_lang.jni.R.string.common_google_play_services_updating_text, a6);
                                        default:
                                            return resources.getString(com.github.dart_lang.jni.R.string.common_google_play_services_unknown_issue, a6);
                                    }
                                }
                                return e(context, "common_google_play_services_restricted_profile_text", a6);
                            }
                            return resources.getString(com.github.dart_lang.jni.R.string.common_google_play_services_unsupported_text, a6);
                        }
                        return e(context, "common_google_play_services_network_error_text", a6);
                    }
                    return e(context, "common_google_play_services_invalid_account_text", a6);
                }
                return resources.getString(com.github.dart_lang.jni.R.string.common_google_play_services_enable_text, a6);
            }
            if (C2.b.b(context)) {
                return resources.getString(com.github.dart_lang.jni.R.string.common_google_play_services_wear_update_text);
            }
            return resources.getString(com.github.dart_lang.jni.R.string.common_google_play_services_update_text, a6);
        }
        return resources.getString(com.github.dart_lang.jni.R.string.common_google_play_services_install_text, a6);
    }

    public static String d(Context context, int i6) {
        Resources resources = context.getResources();
        switch (i6) {
            case 1:
                return resources.getString(com.github.dart_lang.jni.R.string.common_google_play_services_install_title);
            case 2:
                return resources.getString(com.github.dart_lang.jni.R.string.common_google_play_services_update_title);
            case 3:
                return resources.getString(com.github.dart_lang.jni.R.string.common_google_play_services_enable_title);
            case 4:
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
            case 18:
                return null;
            case 5:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return f(context, "common_google_play_services_invalid_account_title");
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return f(context, "common_google_play_services_network_error_title");
            case 8:
                Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                return null;
            case 9:
                Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                return null;
            case 10:
                Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                return null;
            case 11:
                Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
                return null;
            case 12:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                Log.e("GoogleApiAvailability", "Unexpected error code " + i6);
                return null;
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case 17:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return f(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return f(context, "common_google_play_services_restricted_profile_title");
        }
    }

    public static String e(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String f2 = f(context, str);
        if (f2 == null) {
            f2 = resources.getString(com.github.dart_lang.jni.R.string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, f2, str2);
    }

    public static String f(Context context, String str) {
        Resources resources;
        Y.k kVar = f13805a;
        synchronized (kVar) {
            try {
                Locale locale = context.getResources().getConfiguration().getLocales().get(0);
                if (!locale.equals(f13806b)) {
                    kVar.clear();
                    f13806b = locale;
                }
                String str2 = (String) kVar.get(str);
                if (str2 != null) {
                    return str2;
                }
                AtomicBoolean atomicBoolean = s2.i.f12781a;
                try {
                    resources = context.getPackageManager().getResourcesForApplication("com.google.android.gms");
                } catch (PackageManager.NameNotFoundException unused) {
                    resources = null;
                }
                if (resources != null) {
                    int identifier = resources.getIdentifier(str, "string", "com.google.android.gms");
                    if (identifier == 0) {
                        Log.w("GoogleApiAvailability", "Missing resource: ".concat(str));
                    } else {
                        String string = resources.getString(identifier);
                        if (TextUtils.isEmpty(string)) {
                            Log.w("GoogleApiAvailability", "Got empty resource: ".concat(str));
                        } else {
                            f13805a.put(str, string);
                            return string;
                        }
                    }
                }
                return null;
            } finally {
            }
        }
    }
}
