package J2;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Parcel;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.Display;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import l0.AbstractActivityC0918A;
import org.apache.tika.utils.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import q2.C1156a;
import s0.C1227b;

/* loaded from: classes.dex */
public abstract class N {

    /* renamed from: a, reason: collision with root package name */
    public static int f3504a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static long f3505b = -1;

    /* renamed from: c, reason: collision with root package name */
    public static long f3506c = -1;

    /* renamed from: d, reason: collision with root package name */
    public static long f3507d = -1;

    /* renamed from: e, reason: collision with root package name */
    public static String f3508e = "";

    /* renamed from: f, reason: collision with root package name */
    public static String f3509f = "";

    /* renamed from: g, reason: collision with root package name */
    public static String f3510g = "NoCarrier";

    /* renamed from: h, reason: collision with root package name */
    public static String f3511h = "";

    /* renamed from: i, reason: collision with root package name */
    public static Locale f3512i;

    public static final boolean A() {
        if (!O2.a.b(N.class)) {
            try {
                JSONObject o8 = o();
                if (o8 != null) {
                    try {
                        JSONArray jSONArray = o8.getJSONArray("data_processing_options");
                        int length = jSONArray.length();
                        for (int i9 = 0; i9 < length; i9++) {
                            String string = jSONArray.getString(i9);
                            kotlin.jvm.internal.k.e(string, "options.getString(i)");
                            String lowerCase = string.toLowerCase();
                            kotlin.jvm.internal.k.e(lowerCase, "this as java.lang.String).toLowerCase()");
                            if (lowerCase.equals("ldu")) {
                                return true;
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                O2.a.a(th, N.class);
                return false;
            }
        }
        return false;
    }

    public static boolean B(Context context) {
        Method u6 = u("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
        if (u6 != null) {
            Object x8 = x(null, u6, context);
            if ((x8 instanceof Integer) && kotlin.jvm.internal.k.a(x8, 0)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean C(String str) {
        return str == null || str.length() == 0;
    }

    public static final boolean D(Uri uri) {
        if (uri != null) {
            return "http".equalsIgnoreCase(uri.getScheme()) || "https".equalsIgnoreCase(uri.getScheme()) || "fbstaging".equalsIgnoreCase(uri.getScheme());
        }
        return false;
    }

    public static final ArrayList E(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i9 = 0; i9 < length; i9++) {
            arrayList.add(jSONArray.getString(i9));
        }
        return arrayList;
    }

    public static final HashMap F(String str) {
        if (str.length() == 0) {
            return new HashMap();
        }
        try {
            HashMap hashMap = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String key = keys.next();
                kotlin.jvm.internal.k.e(key, "key");
                String string = jSONObject.getString(key);
                kotlin.jvm.internal.k.e(string, "jsonObject.getString(key)");
                hashMap.put(key, string);
            }
            return hashMap;
        } catch (JSONException unused) {
            return new HashMap();
        }
    }

    public static final String G(Map map) {
        kotlin.jvm.internal.k.f(map, "map");
        boolean isEmpty = map.isEmpty();
        String str = StringUtils.EMPTY;
        if (isEmpty) {
            return StringUtils.EMPTY;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), (String) entry.getValue());
            }
            str = jSONObject.toString();
        } catch (JSONException unused) {
        }
        kotlin.jvm.internal.k.e(str, "{\n      try {\n        va…\n        \"\"\n      }\n    }");
        return str;
    }

    public static final Bundle H(String str) {
        Bundle bundle = new Bundle();
        if (!C(str)) {
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            for (String str2 : (String[]) P7.h.O(str, new String[]{"&"}, 0, 6).toArray(new String[0])) {
                String[] strArr = (String[]) P7.h.O(str2, new String[]{"="}, 0, 6).toArray(new String[0]);
                try {
                    if (strArr.length == 2) {
                        bundle.putString(URLDecoder.decode(strArr[0], "UTF-8"), URLDecoder.decode(strArr[1], "UTF-8"));
                    } else if (strArr.length == 1) {
                        bundle.putString(URLDecoder.decode(strArr[0], "UTF-8"), StringUtils.EMPTY);
                    }
                } catch (UnsupportedEncodingException unused) {
                    q2.s sVar = q2.s.f15565a;
                }
            }
        }
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void I(Bundle bundle, JSONArray jSONArray) {
        kotlin.jvm.internal.k.f(bundle, "bundle");
        if (jSONArray instanceof boolean[]) {
            bundle.putBooleanArray("media", (boolean[]) jSONArray);
            return;
        }
        if (jSONArray instanceof double[]) {
            bundle.putDoubleArray("media", (double[]) jSONArray);
            return;
        }
        if (jSONArray instanceof int[]) {
            bundle.putIntArray("media", (int[]) jSONArray);
        } else if (jSONArray instanceof long[]) {
            bundle.putLongArray("media", (long[]) jSONArray);
        } else {
            bundle.putString("media", jSONArray.toString());
        }
    }

    public static final HashMap J(Parcel parcel) {
        int readInt = parcel.readInt();
        if (readInt < 0) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (int i9 = 0; i9 < readInt; i9++) {
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            if (readString != null && readString2 != null) {
                hashMap.put(readString, readString2);
            }
        }
        return hashMap;
    }

    public static final String K(InputStream inputStream) {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        InputStreamReader inputStreamReader;
        try {
            bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                inputStreamReader = new InputStreamReader(bufferedInputStream);
                try {
                    StringBuilder sb = new StringBuilder();
                    char[] cArr = new char[2048];
                    while (true) {
                        int read = inputStreamReader.read(cArr);
                        if (read == -1) {
                            String sb2 = sb.toString();
                            kotlin.jvm.internal.k.e(sb2, "{\n      bufferedInputStr…gBuilder.toString()\n    }");
                            d(bufferedInputStream);
                            d(inputStreamReader);
                            return sb2;
                        }
                        sb.append(cArr, 0, read);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    d(bufferedInputStream);
                    d(inputStreamReader);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStreamReader = null;
            }
        } catch (Throwable th4) {
            bufferedInputStream = null;
            th = th4;
            inputStreamReader = null;
        }
    }

    public static final void L(Runnable runnable) {
        try {
            q2.s.c().execute(runnable);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x018b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void M(JSONObject jSONObject, Context context) {
        Locale locale;
        int i9;
        int i10;
        Display display;
        PackageInfo packageInfo;
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("a2");
        int i11 = 0;
        if (f3505b == -1 || System.currentTimeMillis() - f3505b >= 1800000) {
            f3505b = System.currentTimeMillis();
            try {
                TimeZone timeZone = TimeZone.getDefault();
                String displayName = timeZone.getDisplayName(timeZone.inDaylightTime(new Date()), 0);
                kotlin.jvm.internal.k.e(displayName, "tz.getDisplayName(tz.inD…(Date()), TimeZone.SHORT)");
                f3508e = displayName;
                String id = timeZone.getID();
                kotlin.jvm.internal.k.e(id, "tz.id");
                f3509f = id;
            } catch (AssertionError | Exception unused) {
            }
            if (f3510g.equals("NoCarrier")) {
                try {
                    Object systemService = context.getSystemService("phone");
                    kotlin.jvm.internal.k.d(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                    String networkOperatorName = ((TelephonyManager) systemService).getNetworkOperatorName();
                    kotlin.jvm.internal.k.e(networkOperatorName, "telephonyManager.networkOperatorName");
                    f3510g = networkOperatorName;
                } catch (Exception unused2) {
                }
            }
            try {
                if ("mounted".equals(Environment.getExternalStorageState())) {
                    StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                    f3506c = statFs.getBlockCount() * statFs.getBlockSize();
                }
                f3506c = Math.round(f3506c / 1.073741824E9d);
            } catch (Exception unused3) {
            }
            try {
                if ("mounted".equals(Environment.getExternalStorageState())) {
                    StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getPath());
                    f3507d = statFs2.getAvailableBlocks() * statFs2.getBlockSize();
                }
                f3507d = Math.round(f3507d / 1.073741824E9d);
            } catch (Exception unused4) {
            }
        }
        String packageName = context.getPackageName();
        int i12 = -1;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        } catch (PackageManager.NameNotFoundException unused5) {
        }
        if (packageInfo == null) {
            return;
        }
        i12 = packageInfo.versionCode;
        f3511h = packageInfo.versionName;
        jSONArray.put(packageName);
        jSONArray.put(i12);
        jSONArray.put(f3511h);
        jSONArray.put(Build.VERSION.RELEASE);
        jSONArray.put(Build.MODEL);
        try {
            locale = context.getResources().getConfiguration().locale;
        } catch (Exception unused6) {
            locale = Locale.getDefault();
        }
        f3512i = locale;
        StringBuilder sb = new StringBuilder();
        Locale locale2 = f3512i;
        String language = locale2 != null ? locale2.getLanguage() : null;
        String str = StringUtils.EMPTY;
        if (language == null) {
            language = StringUtils.EMPTY;
        }
        sb.append(language);
        sb.append('_');
        Locale locale3 = f3512i;
        String country = locale3 != null ? locale3.getCountry() : null;
        if (country != null) {
            str = country;
        }
        sb.append(str);
        jSONArray.put(sb.toString());
        jSONArray.put(f3508e);
        jSONArray.put(f3510g);
        double d4 = 0.0d;
        try {
            Object systemService2 = context.getSystemService("display");
            DisplayManager displayManager = systemService2 instanceof DisplayManager ? (DisplayManager) systemService2 : null;
            display = displayManager != null ? displayManager.getDisplay(0) : null;
        } catch (Exception unused7) {
        }
        if (display != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            display.getMetrics(displayMetrics);
            int i13 = displayMetrics.widthPixels;
            try {
                i11 = displayMetrics.heightPixels;
                d4 = displayMetrics.density;
            } catch (Exception unused8) {
            }
            i9 = i11;
            i11 = i13;
            jSONArray.put(i11);
            jSONArray.put(i9);
            jSONArray.put(new DecimalFormat("#.##").format(d4));
            i10 = f3504a;
            if (i10 <= 0) {
                try {
                    File[] listFiles = new File("/sys/devices/system/cpu/").listFiles(new L(0));
                    if (listFiles != null) {
                        f3504a = listFiles.length;
                    }
                } catch (Exception unused9) {
                }
                if (f3504a <= 0) {
                    f3504a = Math.max(Runtime.getRuntime().availableProcessors(), 1);
                }
                i10 = f3504a;
            }
            jSONArray.put(i10);
            jSONArray.put(f3506c);
            jSONArray.put(f3507d);
            jSONArray.put(f3509f);
            jSONObject.put("extinfo", jSONArray.toString());
        }
        i9 = 0;
        jSONArray.put(i11);
        jSONArray.put(i9);
        jSONArray.put(new DecimalFormat("#.##").format(d4));
        i10 = f3504a;
        if (i10 <= 0) {
        }
        jSONArray.put(i10);
        jSONArray.put(f3506c);
        jSONArray.put(f3507d);
        jSONArray.put(f3509f);
        jSONObject.put("extinfo", jSONArray.toString());
    }

    public static final String N(String str) {
        if (str == null) {
            return null;
        }
        byte[] bytes = str.getBytes(P7.a.f5348a);
        kotlin.jvm.internal.k.e(bytes, "this as java.lang.String).getBytes(charset)");
        return w("SHA-256", bytes);
    }

    public static final void O(Parcel parcel, Map map) {
        if (map == null) {
            parcel.writeInt(-1);
            return;
        }
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            parcel.writeString(str);
            parcel.writeString(str2);
        }
    }

    public static final Uri a(String str, String str2, Bundle bundle) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("https");
        builder.authority(str);
        builder.path(str2);
        if (bundle != null) {
            for (String str3 : bundle.keySet()) {
                Object obj = bundle.get(str3);
                if (obj instanceof String) {
                    builder.appendQueryParameter(str3, (String) obj);
                }
            }
        }
        Uri build = builder.build();
        kotlin.jvm.internal.k.e(build, "builder.build()");
        return build;
    }

    public static void b(Context context, String str) {
        CookieSyncManager.createInstance(context).sync();
        CookieManager cookieManager = CookieManager.getInstance();
        String cookie = cookieManager.getCookie(str);
        if (cookie == null) {
            return;
        }
        for (String str2 : (String[]) P7.h.O(cookie, new String[]{";"}, 0, 6).toArray(new String[0])) {
            String[] strArr = (String[]) P7.h.O(str2, new String[]{"="}, 0, 6).toArray(new String[0]);
            if (strArr.length > 0) {
                StringBuilder sb = new StringBuilder();
                String str3 = strArr[0];
                int length = str3.length() - 1;
                int i9 = 0;
                boolean z8 = false;
                while (i9 <= length) {
                    boolean z9 = kotlin.jvm.internal.k.h(str3.charAt(!z8 ? i9 : length), 32) <= 0;
                    if (z8) {
                        if (!z9) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z9) {
                        i9++;
                    } else {
                        z8 = true;
                    }
                }
                sb.append(str3.subSequence(i9, length + 1).toString());
                sb.append("=;expires=Sat, 1 Jan 2000 00:00:01 UTC;");
                cookieManager.setCookie(str, sb.toString());
            }
        }
        cookieManager.removeExpiredCookie();
    }

    public static final void c(Context context) {
        try {
            b(context, "facebook.com");
            b(context, ".facebook.com");
            b(context, "https://facebook.com");
            b(context, "https://.facebook.com");
        } catch (Exception unused) {
        }
    }

    public static final void d(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static final String e(String str) {
        return C(str) ? StringUtils.EMPTY : str;
    }

    public static final HashSet f(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        HashSet hashSet = new HashSet();
        int length = jSONArray.length();
        for (int i9 = 0; i9 < length; i9++) {
            String string = jSONArray.getString(i9);
            kotlin.jvm.internal.k.e(string, "jsonArray.getString(i)");
            hashSet.add(string);
        }
        return hashSet;
    }

    public static final ArrayList g(JSONArray jSONArray) {
        try {
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i9 = 0; i9 < length; i9++) {
                String string = jSONArray.getString(i9);
                kotlin.jvm.internal.k.e(string, "jsonArray.getString(i)");
                arrayList.add(string);
            }
            return arrayList;
        } catch (JSONException unused) {
            return new ArrayList();
        }
    }

    public static final HashMap h(JSONObject jsonObject) {
        kotlin.jvm.internal.k.f(jsonObject, "jsonObject");
        HashMap hashMap = new HashMap();
        JSONArray names = jsonObject.names();
        if (names != null) {
            int length = names.length();
            for (int i9 = 0; i9 < length; i9++) {
                try {
                    String string = names.getString(i9);
                    kotlin.jvm.internal.k.e(string, "keys.getString(i)");
                    Object value = jsonObject.get(string);
                    if (value instanceof JSONObject) {
                        value = h((JSONObject) value);
                    }
                    kotlin.jvm.internal.k.e(value, "value");
                    hashMap.put(string, value);
                } catch (JSONException unused) {
                }
            }
        }
        return hashMap;
    }

    public static final HashMap i(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String key = keys.next();
            String optString = jSONObject.optString(key);
            if (optString != null) {
                kotlin.jvm.internal.k.e(key, "key");
                hashMap.put(key, optString);
            }
        }
        return hashMap;
    }

    public static final int j(InputStream inputStream, FilterOutputStream filterOutputStream) {
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            bufferedInputStream = new BufferedInputStream(inputStream);
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[8192];
            int i9 = 0;
            while (true) {
                int read = bufferedInputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                filterOutputStream.write(bArr, 0, read);
                i9 += read;
            }
            bufferedInputStream.close();
            if (inputStream != null) {
                inputStream.close();
            }
            return i9;
        } catch (Throwable th2) {
            th = th2;
            bufferedInputStream2 = bufferedInputStream;
            if (bufferedInputStream2 != null) {
                bufferedInputStream2.close();
            }
            if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
    }

    public static final void k(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    public static final String l(Context context) {
        return context == null ? "null" : context == context.getApplicationContext() ? "unknown" : context.getClass().getSimpleName();
    }

    public static final String m(Context context) {
        try {
            q2.s sVar = q2.s.f15565a;
            AbstractC0082i.k();
            String str = q2.s.f15569e;
            if (str != null) {
                return str;
            }
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i9 = applicationInfo.labelRes;
            if (i9 == 0) {
                return applicationInfo.nonLocalizedLabel.toString();
            }
            String string = context.getString(i9);
            kotlin.jvm.internal.k.e(string, "context.getString(stringId)");
            return string;
        } catch (Exception unused) {
            return StringUtils.EMPTY;
        }
    }

    public static final Date n(Bundle bundle, String str, Date date) {
        long parseLong;
        if (bundle == null) {
            return null;
        }
        Object obj = bundle.get(str);
        if (obj instanceof Long) {
            parseLong = ((Number) obj).longValue();
        } else {
            if (!(obj instanceof String)) {
                return null;
            }
            try {
                parseLong = Long.parseLong((String) obj);
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        if (parseLong == 0) {
            return new Date(Long.MAX_VALUE);
        }
        return new Date((parseLong * 1000) + date.getTime());
    }

    public static final JSONObject o() {
        if (O2.a.b(N.class)) {
            return null;
        }
        try {
            String string = q2.s.a().getSharedPreferences("com.facebook.sdk.DataProcessingOptions", 0).getString("data_processing_options", null);
            if (string != null) {
                try {
                    return new JSONObject(string);
                } catch (JSONException unused) {
                }
            }
            return null;
        } catch (Throwable th) {
            O2.a.a(th, N.class);
            return null;
        }
    }

    public static final String p() {
        return String.format("m.%s", Arrays.copyOf(new Object[]{q2.s.f15579q}, 1));
    }

    public static final void q(final M m, final String accessToken) {
        String str;
        kotlin.jvm.internal.k.f(accessToken, "accessToken");
        ConcurrentHashMap concurrentHashMap = I.f3495a;
        JSONObject jSONObject = (JSONObject) I.f3495a.get(accessToken);
        if (jSONObject != null) {
            m.g(jSONObject);
            return;
        }
        q2.w wVar = new q2.w() { // from class: J2.K
            @Override // q2.w
            public final void a(q2.C c3) {
                M m2 = M.this;
                String accessToken2 = accessToken;
                kotlin.jvm.internal.k.f(accessToken2, "$accessToken");
                q2.p pVar = c3.f15445c;
                if (pVar != null) {
                    m2.f(pVar.f15562v);
                    return;
                }
                JSONObject jSONObject2 = c3.f15446d;
                if (jSONObject2 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                I.f3495a.put(accessToken2, jSONObject2);
                m2.g(jSONObject2);
            }
        };
        q2.D d4 = q2.D.f15447a;
        Bundle bundle = new Bundle();
        Date date = C1156a.f15477y;
        C1156a o8 = E2.e.o();
        if (o8 == null || (str = o8.f15489x) == null) {
            str = "facebook";
        }
        bundle.putString("fields", str.equals("instagram") ? "id,name,profile_picture" : "id,name,first_name,middle_name,last_name");
        bundle.putString("access_token", accessToken);
        q2.z zVar = new q2.z(null, "me", null, null, new L2.a(null, 3));
        zVar.f15592d = bundle;
        zVar.f15596h = d4;
        zVar.j(wVar);
        zVar.d();
    }

    public static final String r() {
        return String.format("m.%s", Arrays.copyOf(new Object[]{q2.s.f15578p}, 1));
    }

    public static void s(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        if (C0077d.a() != null) {
            C0077d.a();
            return;
        }
        C0077d c0077d = new C0077d(context);
        if (!O2.a.b(C0077d.class)) {
            try {
                if (!O2.a.b(c0077d)) {
                    try {
                        C1227b a2 = C1227b.a((Context) c0077d.f3552b);
                        kotlin.jvm.internal.k.e(a2, "getInstance(applicationContext)");
                        a2.b(c0077d, new IntentFilter("com.parse.bolts.measurement_event"));
                    } catch (Throwable th) {
                        O2.a.a(th, c0077d);
                    }
                }
            } catch (Throwable th2) {
                O2.a.a(th2, C0077d.class);
            }
        }
        if (!O2.a.b(C0077d.class)) {
            try {
                C0077d.f3550c = c0077d;
            } catch (Throwable th3) {
                O2.a.a(th3, C0077d.class);
            }
        }
        C0077d.a();
    }

    public static final Method t(Class cls, String str, Class... parameterTypes) {
        kotlin.jvm.internal.k.f(parameterTypes, "parameterTypes");
        try {
            return cls.getMethod(str, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public static final Method u(String str, String str2, Class... clsArr) {
        try {
            return t(Class.forName(str), str2, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static final Object v(JSONObject jSONObject, String str, String str2) {
        Object opt = jSONObject.opt(str);
        if (opt != null && (opt instanceof String)) {
            opt = new JSONTokener((String) opt).nextValue();
        }
        if (opt == null || (opt instanceof JSONObject) || (opt instanceof JSONArray)) {
            return opt;
        }
        if (str2 == null) {
            throw new q2.m("Got an unexpected non-JSON object.");
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt(str2, opt);
        return jSONObject2;
    }

    public static String w(String str, byte[] bArr) {
        try {
            MessageDigest hash = MessageDigest.getInstance(str);
            kotlin.jvm.internal.k.e(hash, "hash");
            hash.update(bArr);
            byte[] digest = hash.digest();
            StringBuilder sb = new StringBuilder();
            kotlin.jvm.internal.k.e(digest, "digest");
            for (byte b9 : digest) {
                sb.append(Integer.toHexString((b9 >> 4) & 15));
                sb.append(Integer.toHexString(b9 & 15));
            }
            String sb2 = sb.toString();
            kotlin.jvm.internal.k.e(sb2, "builder.toString()");
            return sb2;
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static final Object x(Object obj, Method method, Object... objArr) {
        try {
            return method.invoke(obj, Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static final boolean y() {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(String.format("fb%s://applinks", Arrays.copyOf(new Object[]{q2.s.b()}, 1))));
            Context a2 = q2.s.a();
            PackageManager packageManager = a2.getPackageManager();
            String packageName = a2.getPackageName();
            List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            kotlin.jvm.internal.k.e(queryIntentActivities, "packageManager.queryInte…nager.MATCH_DEFAULT_ONLY)");
            Iterator<ResolveInfo> it = queryIntentActivities.iterator();
            while (it.hasNext()) {
                if (kotlin.jvm.internal.k.a(packageName, it.next().activityInfo.packageName)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final boolean z(AbstractActivityC0918A context) {
        kotlin.jvm.internal.k.f(context, "context");
        if (Build.VERSION.SDK_INT >= 27) {
            return context.getPackageManager().hasSystemFeature("android.hardware.type.pc");
        }
        String str = Build.DEVICE;
        if (str == null) {
            return false;
        }
        Pattern compile = Pattern.compile(".+_cheets|cheets_.+");
        kotlin.jvm.internal.k.e(compile, "compile(...)");
        return compile.matcher(str).matches();
    }
}
