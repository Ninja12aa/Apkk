package com.onesignal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.google.android.gms.location.LocationListener;
import com.google.android.gms.wallet.WalletConstants;
import com.google.api.client.http.HttpStatusCodes;
import com.google.firebase.messaging.FirebaseMessaging;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.location.LocationCallback;
import com.onesignal.w3;
import java.util.Collections;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class OSUtils {

    /* renamed from: a, reason: collision with root package name */
    public static int f24881a = 3;

    /* renamed from: b, reason: collision with root package name */
    static final int[] f24882b = {HttpStatusCodes.STATUS_CODE_UNAUTHORIZED, WalletConstants.ERROR_CODE_SERVICE_UNAVAILABLE, 403, 404, WalletConstants.ERROR_CODE_INVALID_TRANSACTION};

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24883a;

        static {
            int[] iArr = new int[b.values().length];
            f24883a = iArr;
            try {
                iArr[b.DATA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24883a[b.HTTPS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24883a[b.HTTP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum b {
        DATA("data"),
        HTTPS("https"),
        HTTP("http");


        /* renamed from: a, reason: collision with root package name */
        private final String f24888a;

        b(String str) {
            this.f24888a = str;
        }

        public static b a(String str) {
            for (b bVar : values()) {
                if (bVar.f24888a.equalsIgnoreCase(str)) {
                    return bVar;
                }
            }
            return null;
        }
    }

    OSUtils() {
    }

    static boolean B() {
        return new OSUtils().e() == 1;
    }

    static boolean C() {
        return new OSUtils().e() == 2;
    }

    static boolean D() {
        return P("com.google.android.gms");
    }

    private static boolean E() {
        return HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(w3.f25638b) == 0;
    }

    private static boolean F() {
        return P("com.huawei.hwid");
    }

    static boolean G() {
        return new OSUtils().e() == 13;
    }

    static boolean H() {
        return Thread.currentThread().equals(Looper.getMainLooper().getThread());
    }

    static boolean I(String str) {
        return !TextUtils.isEmpty(str);
    }

    static boolean J(String str) {
        return (str == null || str.matches("^[0-9]")) ? false : true;
    }

    static Set K() {
        return Collections.newSetFromMap(new ConcurrentHashMap());
    }

    static Set L(JSONArray jSONArray) {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            hashSet.add(jSONArray.getString(i10));
        }
        return hashSet;
    }

    private static void M(Uri uri) {
        w3.f25638b.startActivity(O(uri));
    }

    static void N(String str) {
        M(Uri.parse(str.trim()));
    }

    static Intent O(Uri uri) {
        Intent makeMainSelectorActivity;
        b a10 = uri.getScheme() != null ? b.a(uri.getScheme()) : null;
        if (a10 == null) {
            a10 = b.HTTP;
            if (!uri.toString().contains("://")) {
                uri = Uri.parse("http://" + uri.toString());
            }
        }
        if (a.f24883a[a10.ordinal()] != 1) {
            makeMainSelectorActivity = new Intent("android.intent.action.VIEW", uri);
        } else {
            makeMainSelectorActivity = Intent.makeMainSelectorActivity("android.intent.action.MAIN", "android.intent.category.APP_BROWSER");
            makeMainSelectorActivity.setData(uri);
        }
        makeMainSelectorActivity.addFlags(268435456);
        return makeMainSelectorActivity;
    }

    private static boolean P(String str) {
        try {
            return w3.f25638b.getPackageManager().getPackageInfo(str, 128).applicationInfo.enabled;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    static long[] Q(JSONObject jSONObject) {
        try {
            Object opt = jSONObject.opt("vib_pt");
            JSONArray jSONArray = opt instanceof String ? new JSONArray((String) opt) : (JSONArray) opt;
            long[] jArr = new long[jSONArray.length()];
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                jArr[i10] = jSONArray.optLong(i10);
            }
            return jArr;
        } catch (JSONException unused) {
            return null;
        }
    }

    static void R(Runnable runnable, int i10) {
        new Handler(Looper.getMainLooper()).postDelayed(runnable, i10);
    }

    static void S(Runnable runnable) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            runnable.run();
        } else {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    static boolean T(String str) {
        if (str != null) {
            return false;
        }
        w3.a(w3.w.INFO, "OneSignal was not initialized, ensure to always initialize OneSignal from the onCreate of your Application class.");
        return true;
    }

    public static boolean U(int i10) {
        for (int i11 : f24882b) {
            if (i10 == i11) {
                return false;
            }
        }
        return true;
    }

    static void V(int i10) {
        try {
            Thread.sleep(i10);
        } catch (InterruptedException e10) {
            e10.printStackTrace();
        }
    }

    private boolean W() {
        try {
            Class.forName("com.amazon.device.messaging.ADM");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private boolean X() {
        if (r()) {
            return D();
        }
        return false;
    }

    private boolean Y() {
        if (u() && p()) {
            return E();
        }
        return false;
    }

    static boolean a(Context context) {
        try {
            return androidx.core.app.u0.f(w3.f25638b).a();
        } catch (Throwable unused) {
            return true;
        }
    }

    private Integer b(Context context) {
        boolean z10 = z();
        boolean y10 = y();
        if (!z10 && !y10) {
            w3.a(w3.w.FATAL, "Could not find the Android Support Library. Please make sure it has been correctly added to your project.");
            return -3;
        }
        if (!z10 || !y10) {
            w3.a(w3.w.FATAL, "The included Android Support Library is to old or incomplete. Please update to the 26.0.0 revision or newer.");
            return -5;
        }
        if (Build.VERSION.SDK_INT < 26 || o(context) < 26 || x()) {
            return null;
        }
        w3.a(w3.w.FATAL, "The included Android Support Library is to old or incomplete. Please update to the 26.0.0 revision or newer.");
        return -5;
    }

    static String f(Context context, String str) {
        Bundle h10 = h(context);
        if (h10 != null) {
            return h10.getString(str);
        }
        return null;
    }

    static boolean g(Context context, String str) {
        Bundle h10 = h(context);
        if (h10 != null) {
            return h10.getBoolean(str);
        }
        return false;
    }

    static Bundle h(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException e10) {
            w3.b(w3.w.ERROR, "Manifest application info not found", e10);
            return null;
        }
    }

    static int j(int i10, int i11) {
        return new Random().nextInt((i11 + 1) - i10) + i10;
    }

    static String k(Context context, String str, String str2) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier(str, "string", context.getPackageName());
        return identifier != 0 ? resources.getString(identifier) : str2;
    }

    static String l(Throwable th) {
        return m(th).getMessage();
    }

    static Throwable m(Throwable th) {
        while (th.getCause() != null && th.getCause() != th) {
            th = th.getCause();
        }
        return th;
    }

    static Uri n(Context context, String str) {
        int identifier;
        StringBuilder sb2;
        Resources resources = context.getResources();
        String packageName = context.getPackageName();
        if (!J(str) || (identifier = resources.getIdentifier(str, "raw", packageName)) == 0) {
            identifier = resources.getIdentifier("onesignal_default_sound", "raw", packageName);
            if (identifier == 0) {
                return null;
            }
            sb2 = new StringBuilder();
        } else {
            sb2 = new StringBuilder();
        }
        sb2.append("android.resource://");
        sb2.append(packageName);
        sb2.append(com.medallia.digital.mobilesdk.o2.f23978c);
        sb2.append(identifier);
        return Uri.parse(sb2.toString());
    }

    static int o(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).targetSdkVersion;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return 15;
        }
    }

    @Keep
    private static boolean opaqueHasClass(Class<?> cls) {
        return true;
    }

    static boolean p() {
        return t() && w();
    }

    static boolean q(Activity activity, int i10) {
        try {
            return (activity.getPackageManager().getActivityInfo(activity.getComponentName(), 0).configChanges & i10) != 0;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    static boolean r() {
        try {
            return opaqueHasClass(FirebaseMessaging.class);
        } catch (NoClassDefFoundError unused) {
            return false;
        }
    }

    static boolean s() {
        try {
            return opaqueHasClass(LocationListener.class);
        } catch (NoClassDefFoundError unused) {
            return false;
        }
    }

    private static boolean t() {
        try {
            return opaqueHasClass(AGConnectServicesConfig.class);
        } catch (NoClassDefFoundError unused) {
            return false;
        }
    }

    private static boolean u() {
        try {
            return opaqueHasClass(HuaweiApiAvailability.class);
        } catch (NoClassDefFoundError unused) {
            return false;
        }
    }

    static boolean v() {
        try {
            return opaqueHasClass(LocationCallback.class);
        } catch (NoClassDefFoundError unused) {
            return false;
        }
    }

    private static boolean w() {
        try {
            return opaqueHasClass(HmsInstanceId.class);
        } catch (NoClassDefFoundError unused) {
            return false;
        }
    }

    private static boolean x() {
        return true;
    }

    private static boolean y() {
        return true;
    }

    private static boolean z() {
        return true;
    }

    int A(Context context, String str) {
        Integer c10;
        int e10 = e();
        try {
            UUID.fromString(str);
            if ("b2f7f966-d8cc-11e4-bed1-df8f05be55ba".equals(str) || "5eb5a37e-b458-11e3-ac11-000c2940e62c".equals(str)) {
                w3.a(w3.w.ERROR, "OneSignal Example AppID detected, please update to your app's id found on OneSignal.com");
            }
            int i10 = 1;
            if (e10 == 1 && (c10 = c()) != null) {
                i10 = c10.intValue();
            }
            Integer b10 = b(context);
            return b10 != null ? b10.intValue() : i10;
        } catch (Throwable th) {
            w3.b(w3.w.FATAL, "OneSignal AppId format is invalid.\nExample: 'b2f7f966-d8cc-11e4-bed1-df8f05be55ba'\n", th);
            return -999;
        }
    }

    Integer c() {
        if (r()) {
            return null;
        }
        w3.a(w3.w.FATAL, "The Firebase FCM library is missing! Please make sure to include it in your project.");
        return -4;
    }

    String d() {
        try {
            String networkOperatorName = ((TelephonyManager) w3.f25638b.getSystemService("phone")).getNetworkOperatorName();
            if ("".equals(networkOperatorName)) {
                return null;
            }
            return networkOperatorName;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    int e() {
        if (W()) {
            return 2;
        }
        if (X()) {
            return 1;
        }
        if (Y()) {
            return 13;
        }
        return (!D() && F()) ? 13 : 1;
    }

    Integer i() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) w3.f25638b.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return null;
        }
        int type = activeNetworkInfo.getType();
        return (type == 1 || type == 9) ? 0 : 1;
    }
}
