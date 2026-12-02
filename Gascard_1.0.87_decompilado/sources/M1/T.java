package M1;

import O2.K7;
import android.content.Context;
import android.content.Intent;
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
import android.view.autofill.AutofillManager;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.google.android.libraries.barhopper.RecognitionOptions;
import j$.util.concurrent.ConcurrentHashMap;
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
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import t1.C1693A;
import t1.C1696b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class T {

    /* renamed from: a, reason: collision with root package name */
    public static int f2023a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static long f2024b = -1;

    /* renamed from: c, reason: collision with root package name */
    public static long f2025c = -1;

    /* renamed from: d, reason: collision with root package name */
    public static long f2026d = -1;

    /* renamed from: e, reason: collision with root package name */
    public static String f2027e = "";

    /* renamed from: f, reason: collision with root package name */
    public static String f2028f = "";

    /* renamed from: g, reason: collision with root package name */
    public static String f2029g = "NoCarrier";

    /* renamed from: h, reason: collision with root package name */
    public static String f2030h = "";

    /* renamed from: i, reason: collision with root package name */
    public static Locale f2031i;

    public static final ArrayList A(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i6 = 0; i6 < length; i6++) {
            arrayList.add(jSONArray.getString(i6));
        }
        return arrayList;
    }

    public static final HashMap B(String str) {
        if (str.length() == 0) {
            return new HashMap();
        }
        try {
            HashMap hashMap = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                G5.i.e("key", next);
                String string = jSONObject.getString(next);
                G5.i.e("jsonObject.getString(key)", string);
                hashMap.put(next, string);
            }
            return hashMap;
        } catch (JSONException unused) {
            return new HashMap();
        }
    }

    public static final String C(Map map) {
        G5.i.f("map", map);
        String str = "";
        if (map.isEmpty()) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), (String) entry.getValue());
            }
            str = jSONObject.toString();
        } catch (JSONException unused) {
        }
        G5.i.e("{\n      try {\n        va…\n        \"\"\n      }\n    }", str);
        return str;
    }

    public static final boolean D(Context context) {
        AutofillManager f2;
        if (Build.VERSION.SDK_INT >= 26 && (f2 = B1.a.f(context.getSystemService(B1.a.g()))) != null && f2.isAutofillSupported() && f2.isEnabled()) {
            return true;
        }
        return false;
    }

    public static final Bundle E(String str) {
        Bundle bundle = new Bundle();
        if (!y(str)) {
            if (str != null) {
                for (String str2 : (String[]) O5.h.q(str, new String[]{"&"}, 0, 6).toArray(new String[0])) {
                    String[] strArr = (String[]) O5.h.q(str2, new String[]{"="}, 0, 6).toArray(new String[0]);
                    try {
                        if (strArr.length == 2) {
                            bundle.putString(URLDecoder.decode(strArr[0], "UTF-8"), URLDecoder.decode(strArr[1], "UTF-8"));
                        } else if (strArr.length == 1) {
                            bundle.putString(URLDecoder.decode(strArr[0], "UTF-8"), "");
                        }
                    } catch (UnsupportedEncodingException unused) {
                        t1.s sVar = t1.s.f12996a;
                    }
                }
            } else {
                throw new IllegalStateException("Required value was null.");
            }
        }
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void F(Bundle bundle, JSONArray jSONArray) {
        G5.i.f("bundle", bundle);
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

    public static final HashMap G(Parcel parcel) {
        int readInt = parcel.readInt();
        if (readInt < 0) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (int i6 = 0; i6 < readInt; i6++) {
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            if (readString != null && readString2 != null) {
                hashMap.put(readString, readString2);
            }
        }
        return hashMap;
    }

    public static final String H(InputStream inputStream) {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        InputStreamReader inputStreamReader;
        try {
            bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                inputStreamReader = new InputStreamReader(bufferedInputStream);
                try {
                    StringBuilder sb = new StringBuilder();
                    char[] cArr = new char[RecognitionOptions.PDF417];
                    while (true) {
                        int read = inputStreamReader.read(cArr);
                        if (read != -1) {
                            sb.append(cArr, 0, read);
                        } else {
                            String sb2 = sb.toString();
                            G5.i.e("{\n      bufferedInputStr…gBuilder.toString()\n    }", sb2);
                            d(bufferedInputStream);
                            d(inputStreamReader);
                            return sb2;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:43:0x018b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void I(JSONObject jSONObject, Context context) {
        Locale locale;
        String str;
        String str2;
        int i6;
        int i7;
        DisplayManager displayManager;
        PackageInfo packageInfo;
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("a2");
        int i8 = 0;
        if (f2024b == -1 || System.currentTimeMillis() - f2024b >= 1800000) {
            f2024b = System.currentTimeMillis();
            try {
                TimeZone timeZone = TimeZone.getDefault();
                String displayName = timeZone.getDisplayName(timeZone.inDaylightTime(new Date()), 0);
                G5.i.e("tz.getDisplayName(tz.inD…(Date()), TimeZone.SHORT)", displayName);
                f2027e = displayName;
                String id = timeZone.getID();
                G5.i.e("tz.id", id);
                f2028f = id;
            } catch (AssertionError | Exception unused) {
            }
            if (f2029g.equals("NoCarrier")) {
                try {
                    Object systemService = context.getSystemService("phone");
                    G5.i.d("null cannot be cast to non-null type android.telephony.TelephonyManager", systemService);
                    String networkOperatorName = ((TelephonyManager) systemService).getNetworkOperatorName();
                    G5.i.e("telephonyManager.networkOperatorName", networkOperatorName);
                    f2029g = networkOperatorName;
                } catch (Exception unused2) {
                }
            }
            try {
                if ("mounted".equals(Environment.getExternalStorageState())) {
                    StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                    f2025c = statFs.getBlockCount() * statFs.getBlockSize();
                }
                f2025c = Math.round(f2025c / 1.073741824E9d);
            } catch (Exception unused3) {
            }
            try {
                if ("mounted".equals(Environment.getExternalStorageState())) {
                    StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getPath());
                    f2026d = statFs2.getAvailableBlocks() * statFs2.getBlockSize();
                }
                f2026d = Math.round(f2026d / 1.073741824E9d);
            } catch (Exception unused4) {
            }
        }
        String packageName = context.getPackageName();
        int i9 = -1;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        } catch (PackageManager.NameNotFoundException unused5) {
        }
        if (packageInfo == null) {
            return;
        }
        i9 = packageInfo.versionCode;
        f2030h = packageInfo.versionName;
        jSONArray.put(packageName);
        jSONArray.put(i9);
        jSONArray.put(f2030h);
        jSONArray.put(Build.VERSION.RELEASE);
        jSONArray.put(Build.MODEL);
        try {
            locale = context.getResources().getConfiguration().locale;
        } catch (Exception unused6) {
            locale = Locale.getDefault();
        }
        f2031i = locale;
        StringBuilder sb = new StringBuilder();
        Locale locale2 = f2031i;
        Display display = null;
        if (locale2 != null) {
            str = locale2.getLanguage();
        } else {
            str = null;
        }
        String str3 = "";
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append('_');
        Locale locale3 = f2031i;
        if (locale3 != null) {
            str2 = locale3.getCountry();
        } else {
            str2 = null;
        }
        if (str2 != null) {
            str3 = str2;
        }
        sb.append(str3);
        jSONArray.put(sb.toString());
        jSONArray.put(f2027e);
        jSONArray.put(f2029g);
        double d6 = 0.0d;
        try {
            Object systemService2 = context.getSystemService("display");
            if (systemService2 instanceof DisplayManager) {
                displayManager = (DisplayManager) systemService2;
            } else {
                displayManager = null;
            }
            if (displayManager != null) {
                display = displayManager.getDisplay(0);
            }
        } catch (Exception unused7) {
        }
        if (display != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            display.getMetrics(displayMetrics);
            int i10 = displayMetrics.widthPixels;
            try {
                i8 = displayMetrics.heightPixels;
                d6 = displayMetrics.density;
            } catch (Exception unused8) {
            }
            i6 = i8;
            i8 = i10;
            jSONArray.put(i8);
            jSONArray.put(i6);
            jSONArray.put(new DecimalFormat("#.##").format(d6));
            i7 = f2023a;
            if (i7 <= 0) {
                try {
                    File[] listFiles = new File("/sys/devices/system/cpu/").listFiles(new Q(0));
                    if (listFiles != null) {
                        f2023a = listFiles.length;
                    }
                } catch (Exception unused9) {
                }
                if (f2023a <= 0) {
                    f2023a = Math.max(Runtime.getRuntime().availableProcessors(), 1);
                }
                i7 = f2023a;
            }
            jSONArray.put(i7);
            jSONArray.put(f2025c);
            jSONArray.put(f2026d);
            jSONArray.put(f2028f);
            jSONObject.put("extinfo", jSONArray.toString());
        }
        i6 = 0;
        jSONArray.put(i8);
        jSONArray.put(i6);
        jSONArray.put(new DecimalFormat("#.##").format(d6));
        i7 = f2023a;
        if (i7 <= 0) {
        }
        jSONArray.put(i7);
        jSONArray.put(f2025c);
        jSONArray.put(f2026d);
        jSONArray.put(f2028f);
        jSONObject.put("extinfo", jSONArray.toString());
    }

    public static final String J(String str) {
        if (str == null) {
            return null;
        }
        byte[] bytes = str.getBytes(O5.a.f3301a);
        G5.i.e("this as java.lang.String).getBytes(charset)", bytes);
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            G5.i.e("hash", messageDigest);
            messageDigest.update(bytes);
            byte[] digest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            G5.i.e("digest", digest);
            for (byte b6 : digest) {
                sb.append(Integer.toHexString((b6 >> 4) & 15));
                sb.append(Integer.toHexString(b6 & 15));
            }
            String sb2 = sb.toString();
            G5.i.e("builder.toString()", sb2);
            return sb2;
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static final void K(Parcel parcel, Map map) {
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
        G5.i.e("builder.build()", build);
        return build;
    }

    public static void b(Context context, String str) {
        int i6;
        boolean z3;
        CookieSyncManager.createInstance(context).sync();
        CookieManager cookieManager = CookieManager.getInstance();
        String cookie = cookieManager.getCookie(str);
        if (cookie == null) {
            return;
        }
        for (String str2 : (String[]) O5.h.q(cookie, new String[]{";"}, 0, 6).toArray(new String[0])) {
            String[] strArr = (String[]) O5.h.q(str2, new String[]{"="}, 0, 6).toArray(new String[0]);
            if (strArr.length > 0) {
                StringBuilder sb = new StringBuilder();
                String str3 = strArr[0];
                int length = str3.length() - 1;
                int i7 = 0;
                boolean z4 = false;
                while (i7 <= length) {
                    if (!z4) {
                        i6 = i7;
                    } else {
                        i6 = length;
                    }
                    if (G5.i.g(str3.charAt(i6), 32) <= 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z4) {
                        if (!z3) {
                            z4 = true;
                        } else {
                            i7++;
                        }
                    } else if (!z3) {
                        break;
                    } else {
                        length--;
                    }
                }
                sb.append(str3.subSequence(i7, length + 1).toString());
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
        if (y(str)) {
            return "";
        }
        return str;
    }

    public static final HashSet f(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() != 0) {
            HashSet hashSet = new HashSet();
            int length = jSONArray.length();
            for (int i6 = 0; i6 < length; i6++) {
                String string = jSONArray.getString(i6);
                G5.i.e("jsonArray.getString(i)", string);
                hashSet.add(string);
            }
            return hashSet;
        }
        return null;
    }

    public static final ArrayList g(JSONArray jSONArray) {
        try {
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i6 = 0; i6 < length; i6++) {
                String string = jSONArray.getString(i6);
                G5.i.e("jsonArray.getString(i)", string);
                arrayList.add(string);
            }
            return arrayList;
        } catch (JSONException unused) {
            return new ArrayList();
        }
    }

    public static final HashMap h(JSONObject jSONObject) {
        G5.i.f("jsonObject", jSONObject);
        HashMap hashMap = new HashMap();
        JSONArray names = jSONObject.names();
        if (names != null) {
            int length = names.length();
            for (int i6 = 0; i6 < length; i6++) {
                try {
                    String string = names.getString(i6);
                    G5.i.e("keys.getString(i)", string);
                    Object obj = jSONObject.get(string);
                    if (obj instanceof JSONObject) {
                        obj = h((JSONObject) obj);
                    }
                    G5.i.e("value", obj);
                    hashMap.put(string, obj);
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
            String next = keys.next();
            String optString = jSONObject.optString(next);
            if (optString != null) {
                G5.i.e("key", next);
                hashMap.put(next, optString);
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
            int i6 = 0;
            while (true) {
                int read = bufferedInputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                filterOutputStream.write(bArr, 0, read);
                i6 += read;
            }
            bufferedInputStream.close();
            if (inputStream != null) {
                inputStream.close();
            }
            return i6;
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
        if (context == null) {
            return "null";
        }
        if (context == context.getApplicationContext()) {
            return "unknown";
        }
        return context.getClass().getSimpleName();
    }

    public static final String m(Context context) {
        try {
            t1.s sVar = t1.s.f12996a;
            AbstractC0138j.m();
            String str = t1.s.f13000e;
            if (str != null) {
                return str;
            }
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i6 = applicationInfo.labelRes;
            if (i6 == 0) {
                return applicationInfo.nonLocalizedLabel.toString();
            }
            String string = context.getString(i6);
            G5.i.e("context.getString(stringId)", string);
            return string;
        } catch (Exception unused) {
            return "";
        }
    }

    public static final Date n(Bundle bundle, String str, Date date) {
        long parseLong;
        if (bundle != null) {
            Object obj = bundle.get(str);
            if (obj instanceof Long) {
                parseLong = ((Number) obj).longValue();
            } else if (obj instanceof String) {
                try {
                    parseLong = Long.parseLong((String) obj);
                } catch (NumberFormatException unused) {
                    return null;
                }
            } else {
                return null;
            }
            if (parseLong == 0) {
                return new Date(Long.MAX_VALUE);
            }
            return new Date((parseLong * 1000) + date.getTime());
        }
        return null;
    }

    public static final JSONObject o() {
        if (R1.a.b(T.class)) {
            return null;
        }
        try {
            String string = t1.s.a().getSharedPreferences("com.facebook.sdk.DataProcessingOptions", 0).getString("data_processing_options", null);
            if (string != null) {
                try {
                    return new JSONObject(string);
                } catch (JSONException unused) {
                }
            }
            return null;
        } catch (Throwable th) {
            R1.a.a(th, T.class);
            return null;
        }
    }

    public static final void p(final S s6, final String str) {
        String str2;
        String str3;
        G5.i.f("accessToken", str);
        ConcurrentHashMap concurrentHashMap = M.f2019a;
        JSONObject jSONObject = (JSONObject) M.f2019a.get(str);
        if (jSONObject != null) {
            s6.e(jSONObject);
            return;
        }
        t1.w wVar = new t1.w() { // from class: M1.P
            @Override // t1.w
            public final void a(t1.D d6) {
                String str4 = str;
                G5.i.f("$accessToken", str4);
                JSONObject jSONObject2 = d6.f12896d;
                t1.r rVar = d6.f12895c;
                S s7 = S.this;
                if (rVar != null) {
                    s7.a(rVar.f12995b0);
                } else {
                    if (jSONObject2 != null) {
                        M.f2019a.put(str4, jSONObject2);
                        s7.e(jSONObject2);
                        return;
                    }
                    throw new IllegalStateException("Required value was null.");
                }
            }
        };
        Bundle bundle = new Bundle();
        Date date = C1696b.f12919e0;
        C1696b b6 = K7.b();
        if (b6 == null || (str2 = b6.f12932d0) == null) {
            str2 = "facebook";
        }
        if (str2.equals("instagram")) {
            str3 = "id,name,profile_picture";
        } else {
            str3 = "id,name,first_name,middle_name,last_name";
        }
        bundle.putString("fields", str3);
        bundle.putString("access_token", str);
        C1693A c1693a = new C1693A(null, "me", null, null, new O1.a(3, null));
        c1693a.f12879d = bundle;
        c1693a.k(t1.E.GET);
        c1693a.j(wVar);
        c1693a.d();
    }

    public static final Method q(Class cls, String str, Class... clsArr) {
        G5.i.f("parameterTypes", clsArr);
        try {
            return cls.getMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public static final Method r(String str, String str2, Class... clsArr) {
        try {
            return q(Class.forName(str), str2, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static final Object s(JSONObject jSONObject, String str, String str2) {
        Object opt = jSONObject.opt(str);
        if (opt != null && (opt instanceof String)) {
            opt = new JSONTokener((String) opt).nextValue();
        }
        if (opt != null && !(opt instanceof JSONObject) && !(opt instanceof JSONArray)) {
            if (str2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt(str2, opt);
                return jSONObject2;
            }
            throw new t1.n("Got an unexpected non-JSON object.");
        }
        return opt;
    }

    public static final Object t(Object obj, Method method, Object... objArr) {
        try {
            return method.invoke(obj, Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static final boolean u() {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(String.format("fb%s://applinks", Arrays.copyOf(new Object[]{t1.s.b()}, 1))));
            Context a6 = t1.s.a();
            PackageManager packageManager = a6.getPackageManager();
            String packageName = a6.getPackageName();
            List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            G5.i.e("packageManager.queryInte…nager.MATCH_DEFAULT_ONLY)", queryIntentActivities);
            Iterator<ResolveInfo> it = queryIntentActivities.iterator();
            while (it.hasNext()) {
                if (G5.i.a(packageName, it.next().activityInfo.packageName)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final boolean v(Context context) {
        G5.i.f("context", context);
        if (Build.VERSION.SDK_INT >= 27) {
            return context.getPackageManager().hasSystemFeature("android.hardware.type.pc");
        }
        String str = Build.DEVICE;
        if (str != null) {
            G5.i.e("DEVICE", str);
            Pattern compile = Pattern.compile(".+_cheets|cheets_.+");
            G5.i.e("compile(...)", compile);
            if (compile.matcher(str).matches()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean w() {
        if (!R1.a.b(T.class)) {
            try {
                JSONObject o6 = o();
                if (o6 != null) {
                    try {
                        JSONArray jSONArray = o6.getJSONArray("data_processing_options");
                        int length = jSONArray.length();
                        for (int i6 = 0; i6 < length; i6++) {
                            String string = jSONArray.getString(i6);
                            G5.i.e("options.getString(i)", string);
                            String lowerCase = string.toLowerCase();
                            G5.i.e("this as java.lang.String).toLowerCase()", lowerCase);
                            if (lowerCase.equals("ldu")) {
                                return true;
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, T.class);
                return false;
            }
        }
        return false;
    }

    public static boolean x(Context context) {
        Method r6 = r("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
        if (r6 != null) {
            Object t6 = t(null, r6, context);
            if ((t6 instanceof Integer) && t6.equals(0)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean y(String str) {
        if (str != null && str.length() != 0) {
            return false;
        }
        return true;
    }

    public static final boolean z(Uri uri) {
        if (uri != null) {
            if ("http".equalsIgnoreCase(uri.getScheme()) || "https".equalsIgnoreCase(uri.getScheme()) || "fbstaging".equalsIgnoreCase(uri.getScheme())) {
                return true;
            }
            return false;
        }
        return false;
    }
}
