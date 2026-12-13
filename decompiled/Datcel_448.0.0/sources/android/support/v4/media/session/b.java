package android.support.v4.media.session;

import B2.x;
import E2.e;
import J2.N;
import J5.C0126d;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.hardware.display.DisplayManager;
import android.media.AudioDeviceInfo;
import android.media.MicrophoneInfo;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;
import android.util.Log;
import android.view.Display;
import com.google.android.gms.common.api.f;
import g0.C0730c;
import g0.C0743p;
import g0.C0744q;
import j1.C0856a;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.nio.ByteBuffer;
import java.util.AbstractList;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.k;
import m7.n;
import org.apache.tika.utils.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import p7.C1073K;
import q.C1124m;
import q2.B;
import q2.C;
import q2.C1156a;
import q2.C1159d;
import q2.E;
import q2.m;
import q2.p;
import q2.s;
import q2.z;
import u2.d;
import v0.C1340C;
import v2.C1385a;
import v2.C1386b;
import v2.C1387c;
import x7.C1496e;
import y0.AbstractC1506a;
import y7.h;
import y7.i;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static long f8546a;

    /* renamed from: b, reason: collision with root package name */
    public static Method f8547b;

    /* renamed from: c, reason: collision with root package name */
    public static Method f8548c;

    /* renamed from: d, reason: collision with root package name */
    public static Method f8549d;

    public static byte[] A(C0126d c0126d) {
        ArrayDeque arrayDeque = new ArrayDeque(20);
        int min = Math.min(8192, Math.max(128, Integer.highestOneBit(0) * 2));
        int i9 = 0;
        while (i9 < 2147483639) {
            int min2 = Math.min(min, 2147483639 - i9);
            byte[] bArr = new byte[min2];
            arrayDeque.add(bArr);
            int i10 = 0;
            while (i10 < min2) {
                int read = c0126d.read(bArr, i10, min2 - i10);
                if (read == -1) {
                    return c(arrayDeque, i9);
                }
                i10 += read;
                i9 += read;
            }
            long j9 = min * (min < 4096 ? 4 : 2);
            min = j9 > 2147483647L ? f.API_PRIORITY_OTHER : j9 < -2147483648L ? Integer.MIN_VALUE : (int) j9;
        }
        if (c0126d.read() == -1) {
            return c(arrayDeque, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    public static String B(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }

    public static Bundle C(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        bundle.setClassLoader(b.class.getClassLoader());
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    public static void a(Throwable th, Throwable exception) {
        k.f(th, "<this>");
        k.f(exception, "exception");
        if (th != exception) {
            Integer num = E7.a.f2089a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(exception);
                return;
            }
            Method method = D7.a.f1598a;
            if (method != null) {
                method.invoke(th, exception);
            }
        }
    }

    public static z b(String str, C1156a c1156a, String str2) {
        String str3;
        int i9 = 1;
        String str4 = z.f15587j;
        z v9 = C1073K.v(c1156a, String.format(Locale.US, "%s/app_indexing", Arrays.copyOf(new Object[]{str2}, 1)), null, null);
        Bundle bundle = v9.f15592d;
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("tree", str);
        Context a2 = s.a();
        try {
            str3 = a2.getPackageManager().getPackageInfo(a2.getPackageName(), 0).versionName;
            k.e(str3, "{\n      val packageInfo …ageInfo.versionName\n    }");
        } catch (PackageManager.NameNotFoundException unused) {
            str3 = StringUtils.EMPTY;
        }
        bundle.putString("app_version", str3);
        bundle.putString("platform", "android");
        bundle.putString("request_type", "app_indexing");
        bundle.putString("device_session_id", d.a());
        v9.f15592d = bundle;
        v9.j(new t2.b(i9));
        return v9;
    }

    public static byte[] c(ArrayDeque arrayDeque, int i9) {
        if (arrayDeque.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) arrayDeque.remove();
        if (bArr.length == i9) {
            return bArr;
        }
        int length = i9 - bArr.length;
        byte[] copyOf = Arrays.copyOf(bArr, i9);
        while (length > 0) {
            byte[] bArr2 = (byte[]) arrayDeque.remove();
            int min = Math.min(length, bArr2.length);
            System.arraycopy(bArr2, 0, copyOf, i9 - length, min);
            length -= min;
        }
        return copyOf;
    }

    public static ArrayList d(AbstractList requests, HttpURLConnection httpURLConnection, m mVar) {
        k.f(requests, "requests");
        ArrayList arrayList = new ArrayList(i.L(requests));
        Iterator it = requests.iterator();
        while (it.hasNext()) {
            arrayList.add(new C((z) it.next(), httpURLConnection, new p(mVar)));
        }
        return arrayList;
    }

    public static ArrayList e(MicrophoneInfo.Coordinate3F coordinate3F) {
        float f9;
        float f10;
        float f11;
        f9 = coordinate3F.x;
        Double valueOf = Double.valueOf(f9);
        f10 = coordinate3F.y;
        Double valueOf2 = Double.valueOf(f10);
        f11 = coordinate3F.z;
        return h.H(valueOf, valueOf2, Double.valueOf(f11));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0744q f(Context context) {
        ProviderInfo providerInfo;
        R.d dVar;
        ApplicationInfo applicationInfo;
        Y7.b c0730c = Build.VERSION.SDK_INT >= 28 ? new C0730c(14) : new Y7.b(14);
        PackageManager packageManager = context.getPackageManager();
        x.e(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo != null) {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] n2 = c0730c.n(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : n2) {
                    arrayList.add(signature.toByteArray());
                }
                dVar = new R.d(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList), null, null);
            } catch (PackageManager.NameNotFoundException e9) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e9);
            }
            if (dVar != null) {
                return null;
            }
            return new C0744q(new C0743p(context, dVar));
        }
        dVar = null;
        if (dVar != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00e2 A[Catch: JSONException -> 0x0119, TryCatch #0 {JSONException -> 0x0119, blocks: (B:5:0x0017, B:7:0x001d, B:9:0x0027, B:11:0x002b, B:14:0x0038, B:16:0x0043, B:18:0x004d, B:20:0x0057, B:22:0x005f, B:24:0x0065, B:26:0x006f, B:28:0x0079, B:32:0x00e2, B:67:0x008c, B:70:0x0099, B:72:0x00a2, B:76:0x00b8, B:82:0x00f8, B:84:0x0100, B:85:0x0106), top: B:4:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x019a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C g(z request, HttpURLConnection httpURLConnection, Object obj, Object obj2) {
        p pVar;
        C1156a c1156a;
        C1156a c1156a2;
        String optString;
        int optInt;
        String str;
        boolean z8;
        int optInt2;
        String str2;
        String str3;
        String str4;
        Object NULL = obj;
        if (NULL instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) NULL;
            if (jSONObject.has("code")) {
                int i9 = jSONObject.getInt("code");
                Object v9 = N.v(jSONObject, "body", "FACEBOOK_NON_JSON_RESULT");
                if (v9 != null && (v9 instanceof JSONObject)) {
                    if (((JSONObject) v9).has("error")) {
                        JSONObject jSONObject2 = (JSONObject) N.v((JSONObject) v9, "error", null);
                        optString = jSONObject2 != null ? jSONObject2.optString("type", null) : null;
                        String optString2 = jSONObject2 != null ? jSONObject2.optString("message", null) : null;
                        int optInt3 = jSONObject2 != null ? jSONObject2.optInt("code", -1) : -1;
                        int optInt4 = jSONObject2 != null ? jSONObject2.optInt("error_subcode", -1) : -1;
                        String optString3 = jSONObject2 != null ? jSONObject2.optString("error_user_msg", null) : null;
                        String optString4 = jSONObject2 != null ? jSONObject2.optString("error_user_title", null) : null;
                        r13 = jSONObject2 != null ? jSONObject2.optBoolean("is_transient", false) : false;
                        optInt = optInt3;
                        str2 = optString4;
                        str = optString2;
                        z8 = r13;
                        str3 = optString3;
                        optInt2 = optInt4;
                        r13 = true;
                    } else {
                        if (!((JSONObject) v9).has("error_code") && !((JSONObject) v9).has("error_msg") && !((JSONObject) v9).has("error_reason")) {
                            z8 = false;
                            optInt = -1;
                            optInt2 = -1;
                            str4 = null;
                            str = null;
                            str2 = null;
                            str3 = null;
                            if (r13) {
                                pVar = new p(i9, optInt, optInt2, str4, str, str2, str3, obj2, null, z8);
                                if (pVar != null) {
                                    Log.e("q2.C", pVar.toString());
                                    if (pVar.f15555b == 190 && (c1156a = request.f15589a) != null) {
                                        Date date = C1156a.f15477y;
                                        if (c1156a.equals(e.o())) {
                                            int i10 = pVar.f15556c;
                                            C1124m c1124m = C1159d.f15497f;
                                            if (i10 != 493) {
                                                c1124m.n().c(null, true);
                                            } else {
                                                C1156a o8 = e.o();
                                                if (o8 != null && !o8.a() && (c1156a2 = c1124m.n().f15501c) != null) {
                                                    c1124m.n().c(new C1156a(c1156a2.f15483e, c1156a2.f15486u, c1156a2.f15487v, c1156a2.f15480b, c1156a2.f15481c, c1156a2.f15482d, c1156a2.f15484f, new Date(), new Date(), c1156a2.f15488w, "facebook"), true);
                                                }
                                            }
                                        }
                                    }
                                    return new C(request, httpURLConnection, pVar);
                                }
                                Object v10 = N.v(jSONObject, "body", "FACEBOOK_NON_JSON_RESULT");
                                if (v10 instanceof JSONObject) {
                                    JSONObject jSONObject3 = (JSONObject) v10;
                                    return new C(request, httpURLConnection, jSONObject3.toString(), jSONObject3);
                                }
                                if (v10 instanceof JSONArray) {
                                    JSONArray jSONArray = (JSONArray) v10;
                                    String rawResponse = jSONArray.toString();
                                    k.f(request, "request");
                                    k.f(rawResponse, "rawResponse");
                                    return new C(request, httpURLConnection, null, jSONArray, null);
                                }
                                NULL = JSONObject.NULL;
                                k.e(NULL, "NULL");
                            }
                        }
                        optString = ((JSONObject) v9).optString("error_reason", null);
                        String optString5 = ((JSONObject) v9).optString("error_msg", null);
                        optInt = ((JSONObject) v9).optInt("error_code", -1);
                        str = optString5;
                        z8 = false;
                        optInt2 = ((JSONObject) v9).optInt("error_subcode", -1);
                        r13 = true;
                        str2 = null;
                        str3 = null;
                    }
                    str4 = optString;
                    if (r13) {
                    }
                }
                if (i9 > 299 || 200 > i9) {
                    if (jSONObject.has("body")) {
                    }
                    pVar = new p(i9, -1, -1, null, null, null, null, obj2, null, false);
                    if (pVar != null) {
                    }
                }
            }
            pVar = null;
            if (pVar != null) {
            }
        }
        if (NULL == JSONObject.NULL) {
            return new C(request, httpURLConnection, NULL.toString(), null);
        }
        throw new m("Got unexpected object type in response, class: ".concat(NULL.getClass().getSimpleName()));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList h(InputStream inputStream, HttpURLConnection httpURLConnection, B requests) {
        Object obj;
        k.f(requests, "requests");
        String K8 = N.K(inputStream);
        i4.e eVar = J2.B.f3472c;
        i4.e.m(E.f15451b, "Response", "Response (raw)\n  Size: %d\n  Response:\n%s\n", Integer.valueOf(K8.length()), K8);
        Object resultObject = new JSONTokener(K8).nextValue();
        k.e(resultObject, "resultObject");
        int size = requests.f15440c.size();
        ArrayList arrayList = new ArrayList(size);
        if (size == 1) {
            z zVar = (z) requests.get(0);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("body", resultObject);
                jSONObject.put("code", httpURLConnection.getResponseCode());
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObject);
                obj = jSONArray;
            } catch (IOException e9) {
                arrayList.add(new C(zVar, httpURLConnection, new p(e9)));
            } catch (JSONException e10) {
                arrayList.add(new C(zVar, httpURLConnection, new p(e10)));
            }
            if (obj instanceof JSONArray) {
                JSONArray jSONArray2 = (JSONArray) obj;
                if (jSONArray2.length() == size) {
                    int length = jSONArray2.length();
                    for (int i9 = 0; i9 < length; i9++) {
                        z zVar2 = (z) requests.get(i9);
                        try {
                            Object obj2 = ((JSONArray) obj).get(i9);
                            k.e(obj2, "obj");
                            arrayList.add(g(zVar2, httpURLConnection, obj2, resultObject));
                        } catch (JSONException e11) {
                            arrayList.add(new C(zVar2, httpURLConnection, new p(e11)));
                        } catch (m e12) {
                            arrayList.add(new C(zVar2, httpURLConnection, new p(e12)));
                        }
                    }
                    i4.e eVar2 = J2.B.f3472c;
                    i4.e.m(E.f15450a, "Response", "Response\n  Id: %s\n  Size: %d\n  Responses:\n%s\n", requests.f15439b, Integer.valueOf(K8.length()), arrayList);
                    return arrayList;
                }
            }
            throw new m("Unexpected number of results");
        }
        obj = resultObject;
        if (obj instanceof JSONArray) {
        }
        throw new m("Unexpected number of results");
    }

    public static boolean l(Context context) {
        boolean isHdr;
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display != null) {
            isHdr = display.isHdr();
            if (isHdr) {
                for (int i9 : display.getHdrCapabilities().getSupportedHdrTypes()) {
                    if (i9 == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static Map m(AudioDeviceInfo device) {
        k.f(device, "device");
        String address = Build.VERSION.SDK_INT >= 28 ? device.getAddress() : null;
        C1496e c1496e = new C1496e("id", Integer.valueOf(device.getId()));
        C1496e c1496e2 = new C1496e("productName", device.getProductName());
        C1496e c1496e3 = new C1496e("address", address);
        C1496e c1496e4 = new C1496e("isSource", Boolean.valueOf(device.isSource()));
        C1496e c1496e5 = new C1496e("isSink", Boolean.valueOf(device.isSink()));
        int[] sampleRates = device.getSampleRates();
        k.e(sampleRates, "getSampleRates(...)");
        C1496e c1496e6 = new C1496e("sampleRates", new ArrayList(y7.f.I(sampleRates)));
        int[] channelMasks = device.getChannelMasks();
        k.e(channelMasks, "getChannelMasks(...)");
        C1496e c1496e7 = new C1496e("channelMasks", new ArrayList(y7.f.I(channelMasks)));
        int[] channelIndexMasks = device.getChannelIndexMasks();
        k.e(channelIndexMasks, "getChannelIndexMasks(...)");
        C1496e c1496e8 = new C1496e("channelIndexMasks", new ArrayList(y7.f.I(channelIndexMasks)));
        int[] channelCounts = device.getChannelCounts();
        k.e(channelCounts, "getChannelCounts(...)");
        C1496e c1496e9 = new C1496e("channelCounts", new ArrayList(y7.f.I(channelCounts)));
        int[] encodings = device.getEncodings();
        k.e(encodings, "getEncodings(...)");
        return y7.s.F(c1496e, c1496e2, c1496e3, c1496e4, c1496e5, c1496e6, c1496e7, c1496e8, c1496e9, new C1496e("encodings", new ArrayList(y7.f.I(encodings))), new C1496e("type", Integer.valueOf(device.getType())));
    }

    public static C1385a o(JSONObject jSONObject) {
        int i9;
        int i10;
        String eventName = jSONObject.getString("event_name");
        String string = jSONObject.getString("method");
        k.e(string, "mapping.getString(\"method\")");
        Locale ENGLISH = Locale.ENGLISH;
        k.e(ENGLISH, "ENGLISH");
        String upperCase = string.toUpperCase(ENGLISH);
        k.e(upperCase, "this as java.lang.String).toUpperCase(locale)");
        if (upperCase == null) {
            throw new NullPointerException("Name is null");
        }
        if (upperCase.equals("MANUAL")) {
            i9 = 1;
        } else {
            if (!upperCase.equals("INFERENCE")) {
                throw new IllegalArgumentException("No enum constant com.facebook.appevents.codeless.internal.EventBinding.MappingMethod.".concat(upperCase));
            }
            i9 = 2;
        }
        String string2 = jSONObject.getString("event_type");
        k.e(string2, "mapping.getString(\"event_type\")");
        String upperCase2 = string2.toUpperCase(ENGLISH);
        k.e(upperCase2, "this as java.lang.String).toUpperCase(locale)");
        if (upperCase2 == null) {
            throw new NullPointerException("Name is null");
        }
        if (upperCase2.equals("CLICK")) {
            i10 = 1;
        } else if (upperCase2.equals("SELECTED")) {
            i10 = 2;
        } else {
            if (!upperCase2.equals("TEXT_CHANGED")) {
                throw new IllegalArgumentException("No enum constant com.facebook.appevents.codeless.internal.EventBinding.ActionType.".concat(upperCase2));
            }
            i10 = 3;
        }
        int i11 = i10;
        String appVersion = jSONObject.getString("app_version");
        JSONArray jSONArray = jSONObject.getJSONArray("path");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i12 = 0; i12 < length; i12++) {
            JSONObject jsonPath = jSONArray.getJSONObject(i12);
            k.e(jsonPath, "jsonPath");
            arrayList.add(new C1387c(jsonPath));
        }
        String pathType = jSONObject.optString("path_type", "absolute");
        JSONArray optJSONArray = jSONObject.optJSONArray("parameters");
        ArrayList arrayList2 = new ArrayList();
        if (optJSONArray != null) {
            int length2 = optJSONArray.length();
            for (int i13 = 0; i13 < length2; i13++) {
                JSONObject jsonParameter = optJSONArray.getJSONObject(i13);
                k.e(jsonParameter, "jsonParameter");
                arrayList2.add(new C1386b(jsonParameter));
            }
        }
        String componentId = jSONObject.optString("component_id");
        String activityName = jSONObject.optString("activity_name");
        k.e(eventName, "eventName");
        k.e(appVersion, "appVersion");
        k.e(componentId, "componentId");
        k.e(pathType, "pathType");
        k.e(activityName, "activityName");
        return new C1385a(eventName, i9, i11, appVersion, arrayList, arrayList2, componentId, pathType, activityName);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0011, code lost:
    
        if (r0 >= 2) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int p(n nVar) {
        int pickImagesMaxLimit;
        int extensionVersion;
        Long l = nVar.f14312c;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 33) {
            if (i9 >= 30) {
                extensionVersion = SdkExtensions.getExtensionVersion(30);
            }
            pickImagesMaxLimit = f.API_PRIORITY_OTHER;
            return (l != null || l.longValue() >= ((long) pickImagesMaxLimit)) ? pickImagesMaxLimit : Math.toIntExact(l.longValue());
        }
        pickImagesMaxLimit = MediaStore.getPickImagesMaxLimit();
        if (l != null) {
        }
    }

    public static Long q(Object obj) {
        Long l = obj instanceof Long ? (Long) obj : null;
        if (l != null) {
            return l;
        }
        if ((obj instanceof Integer ? (Integer) obj : null) != null) {
            return Long.valueOf(r2.intValue());
        }
        return null;
    }

    public static int r(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return M.b.c(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getResId", new Class[0]).invoke(obj, new Object[0])).intValue();
        } catch (IllegalAccessException e9) {
            Log.e("IconCompat", "Unable to get icon resource", e9);
            return 0;
        } catch (NoSuchMethodException e10) {
            Log.e("IconCompat", "Unable to get icon resource", e10);
            return 0;
        } catch (InvocationTargetException e11) {
            Log.e("IconCompat", "Unable to get icon resource", e11);
            return 0;
        }
    }

    public static String s(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return M.b.d(obj);
        }
        try {
            return (String) obj.getClass().getMethod("getResPackage", new Class[0]).invoke(obj, new Object[0]);
        } catch (IllegalAccessException e9) {
            Log.e("IconCompat", "Unable to get icon package", e9);
            return null;
        } catch (NoSuchMethodException e10) {
            Log.e("IconCompat", "Unable to get icon package", e10);
            return null;
        } catch (InvocationTargetException e11) {
            Log.e("IconCompat", "Unable to get icon package", e11);
            return null;
        }
    }

    public static int t(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return M.b.k(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getType", new Class[0]).invoke(obj, new Object[0])).intValue();
        } catch (IllegalAccessException e9) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e9);
            return -1;
        } catch (NoSuchMethodException e10) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e10);
            return -1;
        } catch (InvocationTargetException e11) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e11);
            return -1;
        }
    }

    public static Uri u(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return M.b.l(obj);
        }
        try {
            return (Uri) obj.getClass().getMethod("getUri", new Class[0]).invoke(obj, new Object[0]);
        } catch (IllegalAccessException e9) {
            Log.e("IconCompat", "Unable to get icon uri", e9);
            return null;
        } catch (NoSuchMethodException e10) {
            Log.e("IconCompat", "Unable to get icon uri", e10);
            return null;
        } catch (InvocationTargetException e11) {
            Log.e("IconCompat", "Unable to get icon uri", e11);
            return null;
        }
    }

    public static void v(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    public static boolean w() {
        if (Build.VERSION.SDK_INT >= 29) {
            return R1.a.c();
        }
        try {
            if (f8547b == null) {
                f8546a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f8547b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f8547b.invoke(null, Long.valueOf(f8546a))).booleanValue();
        } catch (Exception e9) {
            v("isTagEnabled", e9);
            return false;
        }
    }

    public static String z(Exception exc) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        exc.printStackTrace(printWriter);
        printWriter.flush();
        String stringWriter2 = stringWriter.toString();
        k.e(stringWriter2, "toString(...)");
        return stringWriter2;
    }

    public abstract void D(byte[] bArr, int i9, int i10);

    public C1340C i(C0856a c0856a) {
        ByteBuffer byteBuffer = c0856a.f253e;
        byteBuffer.getClass();
        AbstractC1506a.c(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return j(c0856a, byteBuffer);
    }

    public abstract C1340C j(C0856a c0856a, ByteBuffer byteBuffer);

    public abstract String k(byte[] bArr, int i9, int i10);

    public abstract int n(String str, byte[] bArr, int i9, int i10);

    public boolean x(byte[] bArr, int i9, int i10) {
        return y(bArr, i9, i10) == 0;
    }

    public abstract int y(byte[] bArr, int i9, int i10);
}
