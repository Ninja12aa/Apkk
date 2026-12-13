package p8;

import B2.v;
import D1.g;
import D2.e;
import J2.N;
import P7.h;
import U4.c;
import W1.d;
import W4.b;
import X4.C0316p;
import Y4.InterfaceC0323a;
import android.animation.TimeInterpolator;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Path;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import j5.AbstractC0876n;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.k;
import o4.AbstractC1032b;
import o5.f;
import o5.j;
import o5.o;
import o5.p;
import o5.q;
import o5.s;
import o5.w;
import org.apache.tika.utils.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;
import q2.C1156a;
import q2.C1161f;
import q2.EnumC1160e;
import q2.m;
import r2.AbstractC1192f;
import x7.C1497f;

/* loaded from: classes.dex */
public abstract class a {
    public static void A(Object obj, JSONStringer jSONStringer) {
        if (obj instanceof Map) {
            jSONStringer.object();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                jSONStringer.key((String) entry.getKey());
                A(entry.getValue(), jSONStringer);
            }
            jSONStringer.endObject();
            return;
        }
        if (!(obj instanceof Collection)) {
            jSONStringer.value(obj);
            return;
        }
        jSONStringer.array();
        Iterator it = ((Collection) obj).iterator();
        while (it.hasNext()) {
            A(it.next(), jSONStringer);
        }
        jSONStringer.endArray();
    }

    public static final void B(Object obj) {
        if (obj instanceof C1497f) {
            throw ((C1497f) obj).f17660a;
        }
    }

    public static Object C(Object obj) {
        if (obj instanceof JSONObject) {
            return D((JSONObject) obj);
        }
        if (!(obj instanceof JSONArray)) {
            if (obj.equals(JSONObject.NULL)) {
                return null;
            }
            return obj;
        }
        JSONArray jSONArray = (JSONArray) obj;
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            arrayList.add(C(jSONArray.get(i9)));
        }
        return arrayList;
    }

    public static HashMap D(JSONObject jSONObject) {
        HashMap hashMap = new HashMap(jSONObject.length());
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            hashMap.put(next, C(jSONObject.get(next)));
        }
        return hashMap;
    }

    public static void E(Parcel parcel, int i9, Bundle bundle, boolean z8) {
        if (bundle == null) {
            if (z8) {
                Q(parcel, i9, 0);
            }
        } else {
            int R8 = R(i9, parcel);
            parcel.writeBundle(bundle);
            S(R8, parcel);
        }
    }

    public static void F(Parcel parcel, int i9, byte[] bArr, boolean z8) {
        if (bArr == null) {
            if (z8) {
                Q(parcel, i9, 0);
            }
        } else {
            int R8 = R(i9, parcel);
            parcel.writeByteArray(bArr);
            S(R8, parcel);
        }
    }

    public static void G(Parcel parcel, int i9, Double d4) {
        if (d4 == null) {
            return;
        }
        Q(parcel, i9, 8);
        parcel.writeDouble(d4.doubleValue());
    }

    public static void H(Parcel parcel, int i9, int[] iArr, boolean z8) {
        if (iArr == null) {
            if (z8) {
                Q(parcel, i9, 0);
            }
        } else {
            int R8 = R(i9, parcel);
            parcel.writeIntArray(iArr);
            S(R8, parcel);
        }
    }

    public static void I(Parcel parcel, int i9, Integer num) {
        if (num == null) {
            return;
        }
        Q(parcel, i9, 4);
        parcel.writeInt(num.intValue());
    }

    public static void J(Parcel parcel, int i9, Long l) {
        if (l == null) {
            return;
        }
        Q(parcel, i9, 8);
        parcel.writeLong(l.longValue());
    }

    public static void K(Parcel parcel, int i9, Parcelable parcelable, int i10, boolean z8) {
        if (parcelable == null) {
            if (z8) {
                Q(parcel, i9, 0);
            }
        } else {
            int R8 = R(i9, parcel);
            parcelable.writeToParcel(parcel, i10);
            S(R8, parcel);
        }
    }

    public static void L(Parcel parcel, int i9, String str, boolean z8) {
        if (str == null) {
            if (z8) {
                Q(parcel, i9, 0);
            }
        } else {
            int R8 = R(i9, parcel);
            parcel.writeString(str);
            S(R8, parcel);
        }
    }

    public static void M(Parcel parcel, int i9, List list) {
        if (list == null) {
            return;
        }
        int R8 = R(i9, parcel);
        parcel.writeStringList(list);
        S(R8, parcel);
    }

    public static void N(Parcel parcel, int i9, Parcelable[] parcelableArr, int i10) {
        if (parcelableArr == null) {
            return;
        }
        int R8 = R(i9, parcel);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int dataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int dataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i10);
                int dataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(dataPosition);
                parcel.writeInt(dataPosition3 - dataPosition2);
                parcel.setDataPosition(dataPosition3);
            }
        }
        S(R8, parcel);
    }

    public static void O(Parcel parcel, int i9, List list, boolean z8) {
        if (list == null) {
            if (z8) {
                Q(parcel, i9, 0);
                return;
            }
            return;
        }
        int R8 = R(i9, parcel);
        int size = list.size();
        parcel.writeInt(size);
        for (int i10 = 0; i10 < size; i10++) {
            Parcelable parcelable = (Parcelable) list.get(i10);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int dataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int dataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int dataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(dataPosition);
                parcel.writeInt(dataPosition3 - dataPosition2);
                parcel.setDataPosition(dataPosition3);
            }
        }
        S(R8, parcel);
    }

    public static ArrayList P(DisplayManager displayManager) {
        if (Build.VERSION.SDK_INT >= 28) {
            return new ArrayList();
        }
        try {
            Field declaredField = DisplayManager.class.getDeclaredField("mGlobal");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(displayManager);
            Field declaredField2 = obj.getClass().getDeclaredField("mDisplayListeners");
            declaredField2.setAccessible(true);
            ArrayList arrayList = (ArrayList) declaredField2.get(obj);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            Field field = null;
            while (it.hasNext()) {
                Object next = it.next();
                if (field == null) {
                    field = next.getClass().getField("mListener");
                    field.setAccessible(true);
                }
                arrayList2.add((DisplayManager.DisplayListener) field.get(next));
            }
            return arrayList2;
        } catch (IllegalAccessException | NoSuchFieldException e9) {
            Log.w("DisplayListenerProxy", "Could not extract WebView's display listeners. " + e9);
            return new ArrayList();
        }
    }

    public static void Q(Parcel parcel, int i9, int i10) {
        parcel.writeInt(i9 | (i10 << 16));
    }

    public static int R(int i9, Parcel parcel) {
        parcel.writeInt(i9 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void S(int i9, Parcel parcel) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i9 - 4);
        parcel.writeInt(dataPosition - i9);
        parcel.setDataPosition(dataPosition);
    }

    public static Object a(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(a.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    public static C1156a b(String applicationId, Bundle bundle) {
        String string;
        EnumC1160e enumC1160e = EnumC1160e.FACEBOOK_APPLICATION_SERVICE;
        k.f(bundle, "bundle");
        k.f(applicationId, "applicationId");
        Date n2 = N.n(bundle, "com.facebook.platform.extra.EXPIRES_SECONDS_SINCE_EPOCH", new Date(0L));
        ArrayList<String> stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
        String string2 = bundle.getString("com.facebook.platform.extra.ACCESS_TOKEN");
        Date n5 = N.n(bundle, "com.facebook.platform.extra.EXTRA_DATA_ACCESS_EXPIRATION_TIME", new Date(0L));
        if (string2 == null || string2.length() == 0 || (string = bundle.getString("com.facebook.platform.extra.USER_ID")) == null || string.length() == 0) {
            return null;
        }
        return new C1156a(string2, applicationId, string, stringArrayList, null, null, enumC1160e, n2, new Date(), n5, bundle.getString("graph_domain"));
    }

    public static C1156a c(Collection collection, Bundle bundle, EnumC1160e enumC1160e, String applicationId) {
        ArrayList arrayList;
        ArrayList arrayList2;
        k.f(bundle, "bundle");
        k.f(applicationId, "applicationId");
        Date n2 = N.n(bundle, "expires_in", new Date());
        String string = bundle.getString("access_token");
        if (string != null) {
            Date n5 = N.n(bundle, "data_access_expiration_time", new Date(0L));
            String string2 = bundle.getString("granted_scopes");
            if (string2 != null && string2.length() > 0) {
                String[] strArr = (String[]) h.O(string2, new String[]{","}, 0, 6).toArray(new String[0]);
                collection = y7.h.H(Arrays.copyOf(strArr, strArr.length));
            }
            String string3 = bundle.getString("denied_scopes");
            if (string3 == null || string3.length() <= 0) {
                arrayList = null;
            } else {
                String[] strArr2 = (String[]) h.O(string3, new String[]{","}, 0, 6).toArray(new String[0]);
                arrayList = y7.h.H(Arrays.copyOf(strArr2, strArr2.length));
            }
            String string4 = bundle.getString("expired_scopes");
            if (string4 == null || string4.length() <= 0) {
                arrayList2 = null;
            } else {
                String[] strArr3 = (String[]) h.O(string4, new String[]{","}, 0, 6).toArray(new String[0]);
                arrayList2 = y7.h.H(Arrays.copyOf(strArr3, strArr3.length));
            }
            if (!N.C(string)) {
                return new C1156a(string, applicationId, l(bundle.getString("signed_request")), collection, arrayList, arrayList2, enumC1160e, n2, new Date(), n5, bundle.getString("graph_domain"));
            }
        }
        return null;
    }

    public static C1161f d(String str, Bundle bundle) {
        k.f(bundle, "bundle");
        String string = bundle.getString("id_token");
        if (string == null || string.length() == 0 || str == null || str.length() == 0) {
            return null;
        }
        try {
            return new C1161f(string, str);
        } catch (Exception e9) {
            throw new m(e9.getMessage(), e9);
        }
    }

    public static final C1497f e(Throwable exception) {
        k.f(exception, "exception");
        return new C1497f(exception);
    }

    public static long f(o oVar) {
        long j9 = 8;
        if (!(oVar instanceof j) && !(oVar instanceof p)) {
            if (oVar instanceof o5.a) {
                j9 = 4;
            } else {
                if (!(oVar instanceof w)) {
                    throw new IllegalArgumentException("Unknown leaf node type: " + oVar.getClass());
                }
                j9 = ((w) oVar).f14702c.length() + 2;
            }
        }
        if (oVar.f14689a.isEmpty()) {
            return j9;
        }
        return f((o) oVar.f14689a) + j9 + 24;
    }

    public static long g(s sVar) {
        if (sVar.isEmpty()) {
            return 4L;
        }
        if (sVar.o()) {
            return f((o) sVar);
        }
        AbstractC0876n.b("Unexpected node type: " + sVar.getClass(), sVar instanceof f);
        Iterator it = sVar.iterator();
        long j9 = 1;
        while (it.hasNext()) {
            j9 = j9 + r5.f14694a.f14664a.length() + 4 + g(((q) it.next()).f14695b);
        }
        if (sVar.g().isEmpty()) {
            return j9;
        }
        return f((o) sVar.g()) + j9 + 12;
    }

    public static String h(b bVar) {
        if (bVar == null) {
            return null;
        }
        try {
            U4.a aVar = (U4.a) Tasks.await(((c) bVar).b(false), 30000L, TimeUnit.MILLISECONDS);
            if (aVar.f6788b != null) {
                Log.w("StorageUtil", "Error getting App Check token; using placeholder token instead. Error: " + aVar.f6788b);
            }
            return aVar.f6787a;
        } catch (InterruptedException e9) {
            e = e9;
            Log.e("StorageUtil", "Unexpected error getting App Check token: " + e);
            return null;
        } catch (ExecutionException e10) {
            e = e10;
            Log.e("StorageUtil", "Unexpected error getting App Check token: " + e);
            return null;
        } catch (TimeoutException e11) {
            e = e11;
            Log.e("StorageUtil", "Unexpected error getting App Check token: " + e);
            return null;
        }
    }

    public static String i(InterfaceC0323a interfaceC0323a) {
        String str;
        if (interfaceC0323a != null) {
            try {
                FirebaseAuth firebaseAuth = (FirebaseAuth) interfaceC0323a;
                str = ((C0316p) Tasks.await(firebaseAuth.i(firebaseAuth.f10927f, false), 30000L, TimeUnit.MILLISECONDS)).f7563a;
            } catch (InterruptedException e9) {
                e = e9;
                Log.e("StorageUtil", "error getting token " + e);
                return null;
            } catch (ExecutionException e10) {
                e = e10;
                Log.e("StorageUtil", "error getting token " + e);
                return null;
            } catch (TimeoutException e11) {
                e = e11;
                Log.e("StorageUtil", "error getting token " + e);
                return null;
            }
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        Log.w("StorageUtil", "no auth token for request");
        return null;
    }

    public static Set j() {
        try {
            Object invoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", new Class[0]).invoke(null, new Object[0]);
            if (invoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) invoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    public static float k(int i9, String[] strArr) {
        float parseFloat = Float.parseFloat(strArr[i9]);
        if (parseFloat >= 0.0f && parseFloat <= 1.0f) {
            return parseFloat;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + parseFloat);
    }

    public static String l(String str) {
        if (str == null || str.length() == 0) {
            throw new m("Authorization response does not contain the signed_request");
        }
        try {
            String[] strArr = (String[]) h.O(str, new String[]{"."}, 0, 6).toArray(new String[0]);
            if (strArr.length == 2) {
                byte[] data = Base64.decode(strArr[1], 0);
                k.e(data, "data");
                String string = new JSONObject(new String(data, P7.a.f5348a)).getString("user_id");
                k.e(string, "jsonObject.getString(\"user_id\")");
                return string;
            }
        } catch (UnsupportedEncodingException | JSONException unused) {
        }
        throw new m("Failed to retrieve user_id from signed_request");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m(final Context context) {
        final boolean z8;
        Context applicationContext;
        PackageManager packageManager;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        if (AbstractC1192f.h(context).getBoolean("proxy_notification_initialized", false)) {
            return;
        }
        try {
            applicationContext = context.getApplicationContext();
            packageManager = applicationContext.getPackageManager();
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(applicationContext.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_messaging_notification_delegation_enabled")) {
            z8 = applicationInfo.metaData.getBoolean("firebase_messaging_notification_delegation_enabled");
            if (Build.VERSION.SDK_INT >= 29) {
                Tasks.forResult(null);
                return;
            }
            final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            new Runnable() { // from class: J5.x
                @Override // java.lang.Runnable
                public final void run() {
                    String notificationDelegate;
                    Context context2 = context;
                    TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                    try {
                        if (!(Binder.getCallingUid() == context2.getApplicationInfo().uid)) {
                            Log.e("FirebaseMessaging", "error configuring notification delegate for package " + context2.getPackageName());
                            return;
                        }
                        SharedPreferences.Editor edit = AbstractC1192f.h(context2).edit();
                        edit.putBoolean("proxy_notification_initialized", true);
                        edit.apply();
                        NotificationManager notificationManager = (NotificationManager) context2.getSystemService(NotificationManager.class);
                        if (z8) {
                            notificationManager.setNotificationDelegate("com.google.android.gms");
                        } else {
                            notificationDelegate = notificationManager.getNotificationDelegate();
                            if ("com.google.android.gms".equals(notificationDelegate)) {
                                notificationManager.setNotificationDelegate(null);
                            }
                        }
                    } finally {
                        taskCompletionSource2.trySetResult(null);
                    }
                }
            }.run();
            taskCompletionSource.getTask();
            return;
        }
        z8 = true;
        if (Build.VERSION.SDK_INT >= 29) {
        }
    }

    public static boolean n(String str) {
        W1.b bVar = W1.j.f7251a;
        Set<d> unmodifiableSet = Collections.unmodifiableSet(W1.c.f7244c);
        HashSet hashSet = new HashSet();
        for (d dVar : unmodifiableSet) {
            if (((W1.c) dVar).f7245a.equals(str)) {
                hashSet.add(dVar);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException("Unknown feature ".concat(str));
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            W1.c cVar = (W1.c) ((d) it.next());
            if (cVar.a() || cVar.b()) {
                return true;
            }
        }
        return false;
    }

    public static boolean o(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    public static boolean p(byte b9) {
        return b9 > -65;
    }

    public static int q(s sVar) {
        int i9 = 0;
        if (sVar.isEmpty()) {
            return 0;
        }
        if (sVar.o()) {
            return 1;
        }
        AbstractC0876n.b("Unexpected node type: " + sVar.getClass(), sVar instanceof f);
        Iterator it = sVar.iterator();
        while (it.hasNext()) {
            i9 += q(((q) it.next()).f14695b);
        }
        return i9;
    }

    public static Uri r(String str) {
        String substring;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Uri uri = N5.c.f4751k;
        boolean startsWith = str.toLowerCase().startsWith("gs://");
        String str2 = StringUtils.EMPTY;
        if (startsWith) {
            String H8 = AbstractC1032b.H(str.substring(5));
            if (!TextUtils.isEmpty(H8)) {
                String encode = Uri.encode(H8);
                D.g(encode);
                str2 = encode.replace("%2F", "/");
            }
            return Uri.parse("gs://" + str2);
        }
        Uri parse = Uri.parse(str);
        String scheme = parse.getScheme();
        if (scheme == null || !(D.j(scheme.toLowerCase(), "http") || D.j(scheme.toLowerCase(), "https"))) {
            Log.w("StorageUtil", "FirebaseStorage is unable to support the scheme:" + scheme);
            throw new IllegalArgumentException("Uri scheme");
        }
        int indexOf = parse.getAuthority().toLowerCase().indexOf(uri.getAuthority());
        String encodedPath = parse.getEncodedPath();
        D.g(encodedPath);
        String replace = encodedPath.replace("%2F", "/");
        if (indexOf == 0 && replace.startsWith("/")) {
            int indexOf2 = replace.indexOf("/b/", 0);
            int i9 = indexOf2 + 3;
            int indexOf3 = replace.indexOf("/", i9);
            int indexOf4 = replace.indexOf("/o/", 0);
            if (indexOf2 == -1 || indexOf3 == -1) {
                Log.w("StorageUtil", "Firebase Storage URLs must point to an object in your Storage Bucket. Please obtain a URL using the Firebase Console or getDownloadUrl().");
                throw new IllegalArgumentException("Firebase Storage URLs must point to an object in your Storage Bucket. Please obtain a URL using the Firebase Console or getDownloadUrl().");
            }
            substring = replace.substring(i9, indexOf3);
            if (indexOf4 != -1) {
                str2 = replace.substring(indexOf4 + 3);
            }
            replace = str2;
        } else {
            if (indexOf <= 1) {
                Log.w("StorageUtil", "Firebase Storage URLs must point to an object in your Storage Bucket. Please obtain a URL using the Firebase Console or getDownloadUrl().");
                throw new IllegalArgumentException("Firebase Storage URLs must point to an object in your Storage Bucket. Please obtain a URL using the Firebase Console or getDownloadUrl().");
            }
            substring = parse.getAuthority().substring(0, indexOf - 1);
        }
        D.e(substring, "No bucket specified");
        return new Uri.Builder().scheme("gs").authority(substring).encodedPath(replace).build();
    }

    public static Y1.h s(String str) {
        String group;
        if (str == null || h.J(str)) {
            return null;
        }
        Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(str);
        if (!matcher.matches() || (group = matcher.group(1)) == null) {
            return null;
        }
        int parseInt = Integer.parseInt(group);
        String group2 = matcher.group(2);
        if (group2 == null) {
            return null;
        }
        int parseInt2 = Integer.parseInt(group2);
        String group3 = matcher.group(3);
        if (group3 == null) {
            return null;
        }
        int parseInt3 = Integer.parseInt(group3);
        String description = matcher.group(4) != null ? matcher.group(4) : StringUtils.EMPTY;
        k.e(description, "description");
        return new Y1.h(parseInt, parseInt2, parseInt3, description);
    }

    public static long t(String str) {
        if (str == null) {
            return 0L;
        }
        String replaceAll = str.replaceAll("Z$", "-0000");
        try {
            return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.getDefault()).parse(replaceAll).getTime();
        } catch (ParseException e9) {
            Log.w("StorageUtil", "unable to parse datetime:" + replaceAll, e9);
            return 0L;
        }
    }

    public static HashMap u(String str) {
        try {
            return D(new JSONObject(str));
        } catch (JSONException e9) {
            throw new IOException(e9);
        }
    }

    public static Long v(Object obj) {
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).longValue());
        }
        if (obj instanceof Long) {
            return (Long) obj;
        }
        return null;
    }

    public static g w(g gVar, String[] strArr, Map map) {
        int i9 = 0;
        if (gVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (g) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                g gVar2 = new g();
                int length = strArr.length;
                while (i9 < length) {
                    gVar2.a((g) map.get(strArr[i9]));
                    i9++;
                }
                return gVar2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                gVar.a((g) map.get(strArr[0]));
                return gVar;
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i9 < length2) {
                    gVar.a((g) map.get(strArr[i9]));
                    i9++;
                }
            }
        }
        return gVar;
    }

    public static int x(int i9, int i10, Context context) {
        TypedValue x8 = e.x(context, i9);
        return (x8 == null || x8.type != 16) ? i10 : x8.data;
    }

    public static TimeInterpolator y(Context context, int i9, Interpolator interpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i9, typedValue, true)) {
            return interpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String valueOf = String.valueOf(typedValue.string);
        if (!o(valueOf, "cubic-bezier") && !o(valueOf, "path")) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (o(valueOf, "cubic-bezier")) {
            String[] split = valueOf.substring(13, valueOf.length() - 1).split(",");
            if (split.length == 4) {
                return new PathInterpolator(k(0, split), k(1, split), k(2, split), k(3, split));
            }
            throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + split.length);
        }
        if (!o(valueOf, "path")) {
            throw new IllegalArgumentException("Invalid motion easing type: ".concat(valueOf));
        }
        String j9 = v.j(1, 5, valueOf);
        Path path = new Path();
        try {
            L.e.b(s8.k.e(j9), path);
            return new PathInterpolator(path);
        } catch (RuntimeException e9) {
            throw new RuntimeException("Error in parsing ".concat(j9), e9);
        }
    }

    public static String z(Object obj) {
        if (obj == null) {
            return "null";
        }
        if (obj instanceof String) {
            return JSONObject.quote((String) obj);
        }
        if (obj instanceof Number) {
            try {
                return JSONObject.numberToString((Number) obj);
            } catch (JSONException e9) {
                throw new IOException("Could not serialize number", e9);
            }
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue() ? "true" : "false";
        }
        try {
            JSONStringer jSONStringer = new JSONStringer();
            A(obj, jSONStringer);
            return jSONStringer.toString();
        } catch (JSONException e10) {
            throw new IOException("Failed to serialize JSON", e10);
        }
    }
}
