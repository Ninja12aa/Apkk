package t1;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import java.util.Locale;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    private static final k.g f14683a = new k.g();

    /* renamed from: b, reason: collision with root package name */
    private static Locale f14684b;

    public static String a(Context context) {
        String packageName = context.getPackageName();
        try {
            return c2.c.a(context).d(packageName).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            if (TextUtils.isEmpty(str)) {
                return packageName;
            }
            return str;
        }
    }

    public static String b(Context context) {
        return context.getResources().getString(o1.b.f14008g);
    }

    public static String c(Context context, int i6) {
        Resources resources = context.getResources();
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return resources.getString(R.string.ok);
                }
                return resources.getString(o1.b.f14002a);
            }
            return resources.getString(o1.b.f14011j);
        }
        return resources.getString(o1.b.f14005d);
    }

    public static String d(Context context, int i6) {
        Resources resources = context.getResources();
        String a7 = a(context);
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 5) {
                        if (i6 != 7) {
                            if (i6 != 9) {
                                if (i6 != 20) {
                                    switch (i6) {
                                        case 16:
                                            return h(context, "common_google_play_services_api_unavailable_text", a7);
                                        case 17:
                                            return h(context, "common_google_play_services_sign_in_failed_text", a7);
                                        case 18:
                                            return resources.getString(o1.b.f14014m, a7);
                                        default:
                                            return resources.getString(p1.e.f14331a, a7);
                                    }
                                }
                                return h(context, "common_google_play_services_restricted_profile_text", a7);
                            }
                            return resources.getString(o1.b.f14010i, a7);
                        }
                        return h(context, "common_google_play_services_network_error_text", a7);
                    }
                    return h(context, "common_google_play_services_invalid_account_text", a7);
                }
                return resources.getString(o1.b.f14003b, a7);
            }
            if (a2.h.d(context)) {
                return resources.getString(o1.b.f14015n);
            }
            return resources.getString(o1.b.f14012k, a7);
        }
        return resources.getString(o1.b.f14006e, a7);
    }

    public static String e(Context context, int i6) {
        if (i6 != 6 && i6 != 19) {
            return d(context, i6);
        }
        return h(context, "common_google_play_services_resolution_required_text", a(context));
    }

    public static String f(Context context, int i6) {
        String g6;
        if (i6 == 6) {
            g6 = i(context, "common_google_play_services_resolution_required_title");
        } else {
            g6 = g(context, i6);
        }
        if (g6 == null) {
            return context.getResources().getString(o1.b.f14009h);
        }
        return g6;
    }

    public static String g(Context context, int i6) {
        Resources resources = context.getResources();
        switch (i6) {
            case 1:
                return resources.getString(o1.b.f14007f);
            case 2:
                return resources.getString(o1.b.f14013l);
            case 3:
                return resources.getString(o1.b.f14004c);
            case 4:
            case 6:
            case 18:
                return null;
            case 5:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return i(context, "common_google_play_services_invalid_account_title");
            case 7:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return i(context, "common_google_play_services_network_error_title");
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
            case 16:
                Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case 17:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return i(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return i(context, "common_google_play_services_restricted_profile_title");
        }
    }

    private static String h(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String i6 = i(context, str);
        if (i6 == null) {
            i6 = resources.getString(p1.e.f14331a);
        }
        return String.format(resources.getConfiguration().locale, i6, str2);
    }

    private static String i(Context context, String str) {
        k.g gVar = f14683a;
        synchronized (gVar) {
            try {
                Locale d6 = androidx.core.os.d.a(context.getResources().getConfiguration()).d(0);
                if (!d6.equals(f14684b)) {
                    gVar.clear();
                    f14684b = d6;
                }
                String str2 = (String) gVar.get(str);
                if (str2 != null) {
                    return str2;
                }
                Resources e6 = com.google.android.gms.common.c.e(context);
                if (e6 == null) {
                    return null;
                }
                int identifier = e6.getIdentifier(str, "string", "com.google.android.gms");
                if (identifier == 0) {
                    Log.w("GoogleApiAvailability", "Missing resource: " + str);
                    return null;
                }
                String string = e6.getString(identifier);
                if (TextUtils.isEmpty(string)) {
                    Log.w("GoogleApiAvailability", "Got empty resource: " + str);
                    return null;
                }
                gVar.put(str, string);
                return string;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
