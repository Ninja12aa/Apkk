package N1;

import H1.C0144a;
import a5.AbstractC0617a;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.webkit.CookieManager;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.BufferedInputStream;
import java.io.FilterOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* loaded from: classes.dex */
public abstract class K {

    /* renamed from: a, reason: collision with root package name */
    public static volatile int f2592a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static volatile long f2593b = -1;

    /* renamed from: c, reason: collision with root package name */
    public static volatile long f2594c = -1;

    /* renamed from: d, reason: collision with root package name */
    public static volatile long f2595d = -1;

    /* renamed from: e, reason: collision with root package name */
    public static volatile String f2596e = "";

    /* renamed from: f, reason: collision with root package name */
    public static volatile String f2597f = "";

    /* renamed from: g, reason: collision with root package name */
    public static volatile String f2598g = "NoCarrier";

    /* renamed from: h, reason: collision with root package name */
    public static volatile String f2599h = "";

    /* renamed from: i, reason: collision with root package name */
    public static volatile Locale f2600i;

    public static final ArrayList A(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i5 = 0; i5 < length; i5++) {
            arrayList.add(jSONArray.getString(i5));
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
                String key = keys.next();
                kotlin.jvm.internal.l.e(key, "key");
                String string = jSONObject.getString(key);
                kotlin.jvm.internal.l.e(string, "jsonObject.getString(key)");
                hashMap.put(key, string);
            }
            return hashMap;
        } catch (JSONException unused) {
            return new HashMap();
        }
    }

    public static final String C(Map map) {
        kotlin.jvm.internal.l.f(map, "map");
        boolean isEmpty = map.isEmpty();
        String str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        if (isEmpty) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), (String) entry.getValue());
            }
            str = jSONObject.toString();
        } catch (JSONException unused) {
        }
        kotlin.jvm.internal.l.e(str, "{\n      try {\n        va…\n        \"\"\n      }\n    }");
        return str;
    }

    public static final Bundle D(String str) {
        Bundle bundle = new Bundle();
        if (!y(str)) {
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            for (String str2 : (String[]) a5.o.m(str, new String[]{"&"}, 0, 6).toArray(new String[0])) {
                String[] strArr = (String[]) a5.o.m(str2, new String[]{"="}, 0, 6).toArray(new String[0]);
                try {
                    if (strArr.length == 2) {
                        bundle.putString(URLDecoder.decode(strArr[0], "UTF-8"), URLDecoder.decode(strArr[1], "UTF-8"));
                    } else if (strArr.length == 1) {
                        bundle.putString(URLDecoder.decode(strArr[0], "UTF-8"), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                    }
                } catch (UnsupportedEncodingException unused) {
                    H1.w wVar = H1.w.f1987a;
                }
            }
        }
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void E(Bundle bundle, JSONArray jSONArray) {
        kotlin.jvm.internal.l.f(bundle, "bundle");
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

    public static final HashMap F(Parcel parcel) {
        int readInt = parcel.readInt();
        if (readInt < 0) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (int i5 = 0; i5 < readInt; i5++) {
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            if (readString != null && readString2 != null) {
                hashMap.put(readString, readString2);
            }
        }
        return hashMap;
    }

    public static final String G(InputStream inputStream) {
        InputStreamReader inputStreamReader = new InputStreamReader(new BufferedInputStream(inputStream));
        try {
            StringBuilder sb = new StringBuilder();
            char[] cArr = new char[2048];
            while (true) {
                int read = inputStreamReader.read(cArr);
                if (read == -1) {
                    String sb2 = sb.toString();
                    inputStreamReader.close();
                    kotlin.jvm.internal.l.e(sb2, "InputStreamReader(buffer…gBuilder.toString()\n    }");
                    return sb2;
                }
                sb.append(cArr, 0, read);
            }
        } finally {
        }
    }

    public static final void H(Runnable runnable) {
        try {
            H1.w.c().execute(runnable);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x019a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void I(org.json.JSONObject r10, android.content.Context r11) {
        /*
            Method dump skipped, instructions count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: N1.K.I(org.json.JSONObject, android.content.Context):void");
    }

    public static final String J(String str) {
        if (str == null) {
            return null;
        }
        byte[] bytes = str.getBytes(AbstractC0617a.f5265a);
        kotlin.jvm.internal.l.e(bytes, "this as java.lang.String).getBytes(charset)");
        return s("SHA-256", bytes);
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
        kotlin.jvm.internal.l.e(build, "builder.build()");
        return build;
    }

    public static void b(String str) {
        CookieManager cookieManager = CookieManager.getInstance();
        String cookie = cookieManager.getCookie(str);
        if (cookie == null) {
            return;
        }
        for (String str2 : (String[]) a5.o.m(cookie, new String[]{";"}, 0, 6).toArray(new String[0])) {
            String[] strArr = (String[]) a5.o.m(str2, new String[]{"="}, 0, 6).toArray(new String[0]);
            if (strArr.length > 0) {
                StringBuilder sb = new StringBuilder();
                String str3 = strArr[0];
                int length = str3.length() - 1;
                int i5 = 0;
                boolean z2 = false;
                while (i5 <= length) {
                    boolean z6 = kotlin.jvm.internal.l.h(str3.charAt(!z2 ? i5 : length), 32) <= 0;
                    if (z2) {
                        if (!z6) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z6) {
                        i5++;
                    } else {
                        z2 = true;
                    }
                }
                sb.append(str3.subSequence(i5, length + 1).toString());
                sb.append("=;expires=Sat, 1 Jan 2000 00:00:01 UTC;");
                cookieManager.setCookie(str, sb.toString());
            }
        }
        cookieManager.flush();
    }

    public static final void c(Context context) {
        try {
            b("facebook.com");
            b(".facebook.com");
            b("https://facebook.com");
            b("https://.facebook.com");
        } catch (Exception unused) {
        }
    }

    public static final String d(String str) {
        return y(str) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : str;
    }

    public static final HashSet e(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        HashSet hashSet = new HashSet();
        int length = jSONArray.length();
        for (int i5 = 0; i5 < length; i5++) {
            String string = jSONArray.getString(i5);
            kotlin.jvm.internal.l.e(string, "jsonArray.getString(i)");
            hashSet.add(string);
        }
        return hashSet;
    }

    public static final ArrayList f(JSONArray jSONArray) {
        try {
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i5 = 0; i5 < length; i5++) {
                String string = jSONArray.getString(i5);
                kotlin.jvm.internal.l.e(string, "jsonArray.getString(i)");
                arrayList.add(string);
            }
            return arrayList;
        } catch (JSONException unused) {
            return new ArrayList();
        }
    }

    public static final HashMap g(JSONObject jsonObject) {
        kotlin.jvm.internal.l.f(jsonObject, "jsonObject");
        HashMap hashMap = new HashMap();
        JSONArray names = jsonObject.names();
        if (names != null) {
            int length = names.length();
            for (int i5 = 0; i5 < length; i5++) {
                try {
                    String string = names.getString(i5);
                    kotlin.jvm.internal.l.e(string, "keys.getString(i)");
                    Object value = jsonObject.get(string);
                    if (value instanceof JSONObject) {
                        value = g((JSONObject) value);
                    }
                    kotlin.jvm.internal.l.e(value, "value");
                    hashMap.put(string, value);
                } catch (JSONException unused) {
                    H1.w wVar = H1.w.f1987a;
                }
            }
        }
        return hashMap;
    }

    public static final HashMap h(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String key = keys.next();
            String optString = jSONObject.optString(key);
            if (optString != null) {
                kotlin.jvm.internal.l.e(key, "key");
                hashMap.put(key, optString);
            }
        }
        return hashMap;
    }

    public static final int i(InputStream inputStream, FilterOutputStream filterOutputStream) {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            byte[] bArr = new byte[UserMetadata.MAX_INTERNAL_KEY_SIZE];
            int i5 = 0;
            while (true) {
                int read = bufferedInputStream.read(bArr);
                if (read == -1) {
                    bufferedInputStream.close();
                    return i5;
                }
                filterOutputStream.write(bArr, 0, read);
                i5 += read;
            }
        } finally {
        }
    }

    public static final void j(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    public static final String k(Context context) {
        return context == null ? "null" : context == context.getApplicationContext() ? "unknown" : context.getClass().getSimpleName();
    }

    public static final String l(Context context) {
        try {
            H1.w wVar = H1.w.f1987a;
            AbstractC0166g.o();
            String str = H1.w.f1991e;
            if (str != null) {
                return str;
            }
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i5 = applicationInfo.labelRes;
            if (i5 == 0) {
                return applicationInfo.nonLocalizedLabel.toString();
            }
            String string = context.getString(i5);
            kotlin.jvm.internal.l.e(string, "context.getString(stringId)");
            return string;
        } catch (Exception unused) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
    }

    public static final Date m(Bundle bundle, String str, Date date) {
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

    public static final JSONObject n() {
        if (S1.a.b(K.class)) {
            return null;
        }
        try {
            String string = H1.w.a().getSharedPreferences("com.facebook.sdk.DataProcessingOptions", 0).getString("data_processing_options", null);
            if (string != null) {
                try {
                    return new JSONObject(string);
                } catch (JSONException unused) {
                    H1.w wVar = H1.w.f1987a;
                }
            }
            return null;
        } catch (Throwable th) {
            S1.a.a(K.class, th);
            return null;
        }
    }

    public static final void o(final J j, final String accessToken) {
        String str;
        kotlin.jvm.internal.l.f(accessToken, "accessToken");
        ConcurrentHashMap concurrentHashMap = F.f2583a;
        JSONObject jSONObject = (JSONObject) F.f2583a.get(accessToken);
        if (jSONObject != null) {
            j.c(jSONObject);
            return;
        }
        H1.A a3 = new H1.A() { // from class: N1.I
            @Override // H1.A
            public final void a(H1.I i5) {
                J j6 = J.this;
                String accessToken2 = accessToken;
                kotlin.jvm.internal.l.f(accessToken2, "$accessToken");
                H1.t tVar = i5.f1856c;
                if (tVar != null) {
                    j6.d(tVar.f1984a0);
                    return;
                }
                JSONObject jSONObject2 = i5.f1857d;
                if (jSONObject2 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                F.f2583a.put(accessToken2, jSONObject2);
                j6.c(jSONObject2);
            }
        };
        H1.J j6 = H1.J.f1858S;
        Bundle bundle = new Bundle();
        Date date = C0144a.f1892d0;
        C0144a b2 = X2.H.b();
        if (b2 == null || (str = b2.f1905c0) == null) {
            str = "facebook";
        }
        bundle.putString("fields", str.equals("instagram") ? "id,name,profile_picture" : "id,name,first_name,middle_name,last_name");
        bundle.putString("access_token", accessToken);
        H1.F f6 = new H1.F(null, "me", null, null, new H1.B(0));
        f6.f1840d = bundle;
        f6.f1844h = j6;
        f6.j(a3);
        f6.d();
    }

    public static final Method p(Class cls, String str, Class... parameterTypes) {
        kotlin.jvm.internal.l.f(parameterTypes, "parameterTypes");
        try {
            return cls.getMethod(str, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public static final Method q(String str, String str2, Class... clsArr) {
        try {
            return p(Class.forName(str), str2, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static final Object r(String str, String str2, JSONObject jSONObject) {
        Object opt = jSONObject.opt(str);
        if (opt != null && (opt instanceof String)) {
            opt = new JSONTokener((String) opt).nextValue();
        }
        if (opt == null || (opt instanceof JSONObject) || (opt instanceof JSONArray)) {
            return opt;
        }
        if (str2 == null) {
            throw new H1.q("Got an unexpected non-JSON object.");
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt(str2, opt);
        return jSONObject2;
    }

    public static String s(String str, byte[] bArr) {
        try {
            MessageDigest hash = MessageDigest.getInstance(str);
            kotlin.jvm.internal.l.e(hash, "hash");
            hash.update(bArr);
            byte[] digest = hash.digest();
            StringBuilder sb = new StringBuilder();
            kotlin.jvm.internal.l.e(digest, "digest");
            for (byte b2 : digest) {
                sb.append(Integer.toHexString((b2 >> 4) & 15));
                sb.append(Integer.toHexString(b2 & 15));
            }
            String sb2 = sb.toString();
            kotlin.jvm.internal.l.e(sb2, "builder.toString()");
            return sb2;
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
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
            intent.setData(Uri.parse(String.format("fb%s://applinks", Arrays.copyOf(new Object[]{H1.w.b()}, 1))));
            Context a3 = H1.w.a();
            PackageManager packageManager = a3.getPackageManager();
            String packageName = a3.getPackageName();
            List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            kotlin.jvm.internal.l.e(queryIntentActivities, "packageManager.queryInte…nager.MATCH_DEFAULT_ONLY)");
            Iterator<ResolveInfo> it = queryIntentActivities.iterator();
            while (it.hasNext()) {
                if (kotlin.jvm.internal.l.a(packageName, it.next().activityInfo.packageName)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final boolean v(androidx.fragment.app.M context) {
        kotlin.jvm.internal.l.f(context, "context");
        if (Build.VERSION.SDK_INT >= 27) {
            return context.getPackageManager().hasSystemFeature("android.hardware.type.pc");
        }
        String str = Build.DEVICE;
        if (str == null) {
            return false;
        }
        Pattern compile = Pattern.compile(".+_cheets|cheets_.+");
        kotlin.jvm.internal.l.e(compile, "compile(...)");
        return compile.matcher(str).matches();
    }

    public static final boolean w() {
        if (!S1.a.b(K.class)) {
            try {
                JSONObject n4 = n();
                if (n4 != null) {
                    try {
                        JSONArray jSONArray = n4.getJSONArray("data_processing_options");
                        int length = jSONArray.length();
                        for (int i5 = 0; i5 < length; i5++) {
                            String string = jSONArray.getString(i5);
                            kotlin.jvm.internal.l.e(string, "options.getString(i)");
                            String lowerCase = string.toLowerCase();
                            kotlin.jvm.internal.l.e(lowerCase, "this as java.lang.String).toLowerCase()");
                            if (lowerCase.equals("ldu")) {
                                return true;
                            }
                        }
                    } catch (Exception unused) {
                        H1.w wVar = H1.w.f1987a;
                    }
                }
            } catch (Throwable th) {
                S1.a.a(K.class, th);
                return false;
            }
        }
        return false;
    }

    public static boolean x(Context context) {
        Method q2 = q("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
        if (q2 != null) {
            Object t3 = t(null, q2, context);
            if ((t3 instanceof Integer) && kotlin.jvm.internal.l.a(t3, 0)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean y(String str) {
        return str == null || str.length() == 0;
    }

    public static final boolean z(Uri uri) {
        if (uri != null) {
            return "http".equalsIgnoreCase(uri.getScheme()) || "https".equalsIgnoreCase(uri.getScheme()) || "fbstaging".equalsIgnoreCase(uri.getScheme());
        }
        return false;
    }
}
