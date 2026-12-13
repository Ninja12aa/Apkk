package r2;

import C0.C0030x;
import J5.B;
import N1.AbstractC0161w;
import N1.I;
import N1.U;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebView;
import com.google.android.gms.common.api.Status;
import d5.C0655b;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import o5.w;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.utils.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r2.AbstractC1198l;
import u7.AbstractC1330t;
import u7.C1323m;

/* renamed from: r2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1195i {
    public static o5.s a(Object obj, o5.s sVar) {
        HashMap hashMap;
        try {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (map.containsKey(".priority")) {
                    sVar = AbstractC1198l.u(null, map.get(".priority"));
                }
                if (map.containsKey(".value")) {
                    obj = map.get(".value");
                }
            }
            if (obj == null) {
                return o5.k.f14683e;
            }
            if (obj instanceof String) {
                return new w((String) obj, sVar);
            }
            if (obj instanceof Long) {
                return new o5.p((Long) obj, sVar);
            }
            if (obj instanceof Integer) {
                return new o5.p(Long.valueOf(((Integer) obj).intValue()), sVar);
            }
            if (obj instanceof Double) {
                return new o5.j((Double) obj, sVar);
            }
            if (obj instanceof Boolean) {
                return new o5.a((Boolean) obj, sVar);
            }
            if (!(obj instanceof Map) && !(obj instanceof List)) {
                throw new b5.d("Failed to parse node with class " + obj.getClass().toString());
            }
            if (obj instanceof Map) {
                Map map2 = (Map) obj;
                if (map2.containsKey(".sv")) {
                    return new o5.i(map2, sVar);
                }
                hashMap = new HashMap(map2.size());
                for (String str : map2.keySet()) {
                    if (!str.startsWith(".")) {
                        o5.s a2 = a(map2.get(str), o5.k.f14683e);
                        if (!a2.isEmpty()) {
                            hashMap.put(o5.c.b(str), a2);
                        }
                    }
                }
            } else {
                List list = (List) obj;
                hashMap = new HashMap(list.size());
                for (int i9 = 0; i9 < list.size(); i9++) {
                    String str2 = StringUtils.EMPTY + i9;
                    o5.s a4 = a(list.get(i9), o5.k.f14683e);
                    if (!a4.isEmpty()) {
                        hashMap.put(o5.c.b(str2), a4);
                    }
                }
            }
            if (hashMap.isEmpty()) {
                return o5.k.f14683e;
            }
            B.g gVar = o5.f.f14668d;
            return new o5.f(hashMap.size() < 25 ? C0655b.C(new ArrayList(hashMap.keySet()), hashMap, gVar) : B.k(new ArrayList(hashMap.keySet()), hashMap, gVar), sVar);
        } catch (ClassCastException e9) {
            throw new b5.d("Failed to parse node", e9);
        }
    }

    public static final ArrayList b(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            v4.l lVar = (v4.l) it.next();
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", lVar.f17132a);
            bundle.putLong("event_timestamp", lVar.f17133b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        if (r9.bottom <= r11.top) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
    
        if (r8 == 17) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
    
        if (r8 != 66) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
    
        r10 = m(r8, r9, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r8 == 17) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
    
        if (r8 == 33) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004f, code lost:
    
        if (r8 == 66) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (r8 != 130) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        r8 = r11.bottom;
        r9 = r9.bottom;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0072, code lost:
    
        if (r10 >= java.lang.Math.max(1, r8 - r9)) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        throw new java.lang.IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005f, code lost:
    
        r8 = r11.right;
        r9 = r9.right;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0064, code lost:
    
        r8 = r9.top;
        r9 = r11.top;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0069, code lost:
    
        r8 = r9.left;
        r9 = r11.left;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0032, code lost:
    
        if (r9.right <= r11.left) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0039, code lost:
    
        if (r9.top >= r11.bottom) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0040, code lost:
    
        if (r9.left >= r11.right) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c(int i9, Rect rect, Rect rect2, Rect rect3) {
        boolean d4 = d(i9, rect, rect2);
        if (d(i9, rect, rect3) || !d4) {
            return false;
        }
        if (i9 != 17) {
            if (i9 != 33) {
                if (i9 != 66) {
                    if (i9 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
        }
        return true;
    }

    public static boolean d(int i9, Rect rect, Rect rect2) {
        if (i9 != 17) {
            if (i9 != 33) {
                if (i9 != 66) {
                    if (i9 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    public static E2.c e(JSONObject jSONObject) {
        float[] fArr;
        float[] fArr2;
        if (jSONObject == null) {
            return null;
        }
        try {
            String useCase = jSONObject.getString("use_case");
            String assetUri = jSONObject.getString("asset_uri");
            String optString = jSONObject.optString("rules_uri", null);
            int i9 = jSONObject.getInt("version_id");
            E2.d dVar = E2.d.f2045a;
            JSONArray jSONArray = jSONObject.getJSONArray("thresholds");
            if (!O2.a.b(E2.d.class)) {
                try {
                } catch (Throwable th) {
                    O2.a.a(th, E2.d.class);
                }
                if (!O2.a.b(dVar) && jSONArray != null) {
                    try {
                        fArr = new float[jSONArray.length()];
                        int length = jSONArray.length();
                        for (int i10 = 0; i10 < length; i10++) {
                            try {
                                String string = jSONArray.getString(i10);
                                kotlin.jvm.internal.k.e(string, "jsonArray.getString(i)");
                                fArr[i10] = Float.parseFloat(string);
                            } catch (JSONException unused) {
                            }
                        }
                    } catch (Throwable th2) {
                        O2.a.a(th2, dVar);
                    }
                    fArr2 = fArr;
                    kotlin.jvm.internal.k.e(useCase, "useCase");
                    kotlin.jvm.internal.k.e(assetUri, "assetUri");
                    return new E2.c(useCase, assetUri, optString, i9, fArr2);
                }
                fArr = null;
                fArr2 = fArr;
                kotlin.jvm.internal.k.e(useCase, "useCase");
                kotlin.jvm.internal.k.e(assetUri, "assetUri");
                return new E2.c(useCase, assetUri, optString, i9, fArr2);
            }
            fArr2 = null;
            kotlin.jvm.internal.k.e(useCase, "useCase");
            kotlin.jvm.internal.k.e(assetUri, "assetUri");
            return new E2.c(useCase, assetUri, optString, i9, fArr2);
        } catch (Exception unused2) {
            return null;
        }
    }

    public static int f(U u6, AbstractC0161w abstractC0161w, View view, View view2, I i9, boolean z8) {
        if (i9.v() == 0 || u6.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z8) {
            return Math.abs(I.F(view) - I.F(view2)) + 1;
        }
        return Math.min(abstractC0161w.l(), abstractC0161w.b(view2) - abstractC0161w.e(view));
    }

    public static int g(U u6, AbstractC0161w abstractC0161w, View view, View view2, I i9, boolean z8, boolean z9) {
        if (i9.v() == 0 || u6.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int max = z9 ? Math.max(0, (u6.b() - Math.max(I.F(view), I.F(view2))) - 1) : Math.max(0, Math.min(I.F(view), I.F(view2)));
        if (z8) {
            return Math.round((max * (Math.abs(abstractC0161w.b(view2) - abstractC0161w.e(view)) / (Math.abs(I.F(view) - I.F(view2)) + 1))) + (abstractC0161w.k() - abstractC0161w.e(view)));
        }
        return max;
    }

    public static int h(U u6, AbstractC0161w abstractC0161w, View view, View view2, I i9, boolean z8) {
        if (i9.v() == 0 || u6.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z8) {
            return u6.b();
        }
        return (int) (((abstractC0161w.b(view2) - abstractC0161w.e(view)) / (Math.abs(I.F(view) - I.F(view2)) + 1)) * u6.b());
    }

    public static byte[] i(byte[] bArr) {
        if (bArr.length != 16) {
            throw new IllegalArgumentException("value must be a block.");
        }
        byte[] bArr2 = new byte[16];
        for (int i9 = 0; i9 < 16; i9++) {
            byte b9 = (byte) ((bArr[i9] << 1) & 254);
            bArr2[i9] = b9;
            if (i9 < 15) {
                bArr2[i9] = (byte) (((byte) ((bArr[i9 + 1] >> 7) & 1)) | b9);
            }
        }
        bArr2[15] = (byte) (((byte) ((bArr[0] >> 7) & 135)) ^ bArr2[15]);
        return bArr2;
    }

    public static void j(E2.c cVar, ArrayList arrayList) {
        File[] listFiles;
        File b9 = E2.f.b();
        int i9 = cVar.f2040d;
        String str = cVar.f2037a;
        if (b9 != null && (listFiles = b9.listFiles()) != null && listFiles.length != 0) {
            String str2 = str + '_' + i9;
            for (File file : listFiles) {
                String name = file.getName();
                kotlin.jvm.internal.k.e(name, "name");
                if (P7.p.D(name, str) && !P7.p.D(name, str2)) {
                    file.delete();
                }
            }
        }
        String str3 = str + '_' + i9;
        C0030x c0030x = new C0030x(arrayList, 11);
        String str4 = cVar.f2038b;
        File file2 = new File(E2.f.b(), str3);
        if (file2.exists()) {
            c0030x.d(file2);
        } else {
            new D2.m(str4, file2, c0030x).execute(new String[0]);
        }
    }

    public static void k(boolean z8, String str, Object... objArr) {
        if (!z8) {
            throw new AssertionError("hardAssert failed: ".concat(String.format(str, objArr)));
        }
    }

    public static boolean l(int i9, Rect rect, Rect rect2) {
        if (i9 == 17) {
            int i10 = rect.right;
            int i11 = rect2.right;
            return (i10 > i11 || rect.left >= i11) && rect.left > rect2.left;
        }
        if (i9 == 33) {
            int i12 = rect.bottom;
            int i13 = rect2.bottom;
            return (i12 > i13 || rect.top >= i13) && rect.top > rect2.top;
        }
        if (i9 == 66) {
            int i14 = rect.left;
            int i15 = rect2.left;
            return (i14 < i15 || rect.right <= i15) && rect.right < rect2.right;
        }
        if (i9 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i16 = rect.top;
        int i17 = rect2.top;
        return (i16 < i17 || rect.bottom <= i17) && rect.bottom < rect2.bottom;
    }

    public static int m(int i9, Rect rect, Rect rect2) {
        int i10;
        int i11;
        if (i9 == 17) {
            i10 = rect.left;
            i11 = rect2.right;
        } else if (i9 == 33) {
            i10 = rect.top;
            i11 = rect2.bottom;
        } else if (i9 == 66) {
            i10 = rect2.left;
            i11 = rect.right;
        } else {
            if (i9 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i10 = rect2.top;
            i11 = rect.bottom;
        }
        return Math.max(0, i10 - i11);
    }

    public static int n(int i9, Rect rect, Rect rect2) {
        if (i9 != 17) {
            if (i9 != 33) {
                if (i9 != 66) {
                    if (i9 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs(((rect.width() / 2) + rect.left) - ((rect2.width() / 2) + rect2.left));
        }
        return Math.abs(((rect.height() / 2) + rect.top) - ((rect2.height() / 2) + rect2.top));
    }

    public static String o(List list) {
        if (list.isEmpty()) {
            return "/";
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        boolean z8 = true;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!z8) {
                sb.append("/");
            }
            sb.append(str);
            z8 = false;
        }
        return sb.toString();
    }

    public static final synchronized void p(P6.c eventsToPersist) {
        synchronized (AbstractC1195i.class) {
            if (O2.a.b(AbstractC1195i.class)) {
                return;
            }
            try {
                kotlin.jvm.internal.k.f(eventsToPersist, "eventsToPersist");
                C1203q o8 = AbstractC1192f.o();
                for (C1188b c1188b : eventsToPersist.f()) {
                    C1204r b9 = eventsToPersist.b(c1188b);
                    if (b9 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    o8.a(c1188b, b9.b());
                }
                AbstractC1192f.p(o8);
            } catch (Throwable th) {
                O2.a.a(th, AbstractC1195i.class);
            }
        }
    }

    public static final synchronized void q(C1188b c1188b, C1204r c1204r) {
        synchronized (AbstractC1195i.class) {
            if (O2.a.b(AbstractC1195i.class)) {
                return;
            }
            try {
                C1203q o8 = AbstractC1192f.o();
                o8.a(c1188b, c1204r.b());
                AbstractC1192f.p(o8);
            } catch (Throwable th) {
                O2.a.a(th, AbstractC1195i.class);
            }
        }
    }

    public static Uri r(Uri uri) {
        if (uri.getQueryParameter("CMCD") == null) {
            return uri;
        }
        Uri.Builder buildUpon = uri.buildUpon();
        buildUpon.clearQuery();
        for (String str : uri.getQueryParameterNames()) {
            if (!str.equals("CMCD")) {
                Iterator<String> it = uri.getQueryParameters(str).iterator();
                while (it.hasNext()) {
                    buildUpon.appendQueryParameter(str, it.next());
                }
            }
        }
        return buildUpon.build();
    }

    public static void s(Z6.f binaryMessenger, final C1323m c1323m) {
        C4.k kVar;
        kotlin.jvm.internal.k.f(binaryMessenger, "binaryMessenger");
        Z6.n fVar = (c1323m == null || (kVar = c1323m.f16684a) == null) ? new defpackage.f(2) : kVar.n();
        Object obj = null;
        B b9 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.CookieManager.instance", (Object) fVar, obj, 16);
        if (c1323m != null) {
            final int i9 = 0;
            b9.F(new Z6.b() { // from class: u7.x
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    switch (i9) {
                        case 0:
                            C1323m c1323m2 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1323m2.f16684a.f1097b).a(CookieManager.getInstance(), ((Long) obj3).longValue());
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1323m c1323m3 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager = (CookieManager) obj4;
                            Object obj5 = list.get(1);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            Object obj6 = list.get(2);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c1323m3.getClass();
                                cookieManager.setCookie(str, str2);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.CookieManager");
                            C1335y c1335y = new C1335y(c3, 0);
                            c1323m.getClass();
                            ((CookieManager) obj7).removeAllCookies(new C1322l(c1335y, 0));
                            break;
                        default:
                            C1323m c1323m4 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj8 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager2 = (CookieManager) obj8;
                            Object obj9 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj9;
                            Object obj10 = list2.get(2);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                c1323m4.getClass();
                                cookieManager2.setAcceptThirdPartyCookies(webView, booleanValue);
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                    }
                }
            });
        } else {
            b9.F(null);
        }
        B b10 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.CookieManager.setCookie", (Object) fVar, obj, 16);
        if (c1323m != null) {
            final int i10 = 1;
            b10.F(new Z6.b() { // from class: u7.x
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    switch (i10) {
                        case 0:
                            C1323m c1323m2 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1323m2.f16684a.f1097b).a(CookieManager.getInstance(), ((Long) obj3).longValue());
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1323m c1323m3 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager = (CookieManager) obj4;
                            Object obj5 = list.get(1);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            Object obj6 = list.get(2);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c1323m3.getClass();
                                cookieManager.setCookie(str, str2);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.CookieManager");
                            C1335y c1335y = new C1335y(c3, 0);
                            c1323m.getClass();
                            ((CookieManager) obj7).removeAllCookies(new C1322l(c1335y, 0));
                            break;
                        default:
                            C1323m c1323m4 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj8 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager2 = (CookieManager) obj8;
                            Object obj9 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj9;
                            Object obj10 = list2.get(2);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                c1323m4.getClass();
                                cookieManager2.setAcceptThirdPartyCookies(webView, booleanValue);
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                    }
                }
            });
        } else {
            b10.F(null);
        }
        B b11 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.CookieManager.removeAllCookies", (Object) fVar, obj, 16);
        if (c1323m != null) {
            final int i11 = 2;
            b11.F(new Z6.b() { // from class: u7.x
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    switch (i11) {
                        case 0:
                            C1323m c1323m2 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1323m2.f16684a.f1097b).a(CookieManager.getInstance(), ((Long) obj3).longValue());
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1323m c1323m3 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager = (CookieManager) obj4;
                            Object obj5 = list.get(1);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            Object obj6 = list.get(2);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c1323m3.getClass();
                                cookieManager.setCookie(str, str2);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.CookieManager");
                            C1335y c1335y = new C1335y(c3, 0);
                            c1323m.getClass();
                            ((CookieManager) obj7).removeAllCookies(new C1322l(c1335y, 0));
                            break;
                        default:
                            C1323m c1323m4 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj8 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager2 = (CookieManager) obj8;
                            Object obj9 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj9;
                            Object obj10 = list2.get(2);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                c1323m4.getClass();
                                cookieManager2.setAcceptThirdPartyCookies(webView, booleanValue);
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                    }
                }
            });
        } else {
            b11.F(null);
        }
        B b12 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.CookieManager.setAcceptThirdPartyCookies", (Object) fVar, obj, 16);
        if (c1323m == null) {
            b12.F(null);
        } else {
            final int i12 = 3;
            b12.F(new Z6.b() { // from class: u7.x
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    switch (i12) {
                        case 0:
                            C1323m c1323m2 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1313c) c1323m2.f16684a.f1097b).a(CookieManager.getInstance(), ((Long) obj3).longValue());
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1323m c1323m3 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager = (CookieManager) obj4;
                            Object obj5 = list.get(1);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            Object obj6 = list.get(2);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c1323m3.getClass();
                                cookieManager.setCookie(str, str2);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.CookieManager");
                            C1335y c1335y = new C1335y(c3, 0);
                            c1323m.getClass();
                            ((CookieManager) obj7).removeAllCookies(new C1322l(c1335y, 0));
                            break;
                        default:
                            C1323m c1323m4 = c1323m;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj8 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager2 = (CookieManager) obj8;
                            Object obj9 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj9;
                            Object obj10 = list2.get(2);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                c1323m4.getClass();
                                cookieManager2.setAcceptThirdPartyCookies(webView, booleanValue);
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                    }
                }
            });
        }
    }

    public static ArrayList t(String str) {
        ArrayList arrayList = new ArrayList();
        String[] split = str.split("/", -1);
        for (int i9 = 0; i9 < split.length; i9++) {
            if (!split[i9].isEmpty()) {
                arrayList.add(split[i9]);
            }
        }
        return arrayList;
    }

    public static final boolean u(String str, I7.a aVar) {
        try {
            boolean booleanValue = ((Boolean) aVar.invoke()).booleanValue();
            if (!booleanValue && str != null) {
                Log.e("ReflectionGuard", str);
            }
            return booleanValue;
        } catch (ClassNotFoundException unused) {
            if (str == null) {
                str = StringUtils.EMPTY;
            }
            Log.e("ReflectionGuard", "ClassNotFound: ".concat(str));
            return false;
        } catch (NoSuchMethodException unused2) {
            if (str == null) {
                str = StringUtils.EMPTY;
            }
            Log.e("ReflectionGuard", "NoSuchMethod: ".concat(str));
            return false;
        }
    }

    public static ArrayList v(Throwable th) {
        ArrayList arrayList = new ArrayList(3);
        if (th instanceof j7.f) {
            j7.f fVar = (j7.f) th;
            arrayList.add(fVar.f13437a);
            arrayList.add(fVar.getMessage());
            arrayList.add(null);
            return arrayList;
        }
        arrayList.add(th.toString());
        arrayList.add(th.getClass().getSimpleName());
        arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        return arrayList;
    }

    public static Status w(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return new Status(17499, null, null, null);
        }
        String[] split = str.split(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER, 2);
        split[0] = split[0].trim();
        if (split.length > 1 && (str2 = split[1]) != null) {
            split[1] = str2.trim();
        }
        List asList = Arrays.asList(split);
        return asList.size() > 1 ? x((String) asList.get(0), (String) asList.get(1)) : x((String) asList.get(0), null);
    }

    public static Status x(String str, String str2) {
        int i9;
        str.getClass();
        switch (str) {
            case "USER_CANCELLED":
                i9 = 18001;
                break;
            case "INVALID_RECIPIENT_EMAIL":
                i9 = 17033;
                break;
            case "WEB_CONTEXT_ALREADY_PRESENTED":
                i9 = 17057;
                break;
            case "INTERNAL_SUCCESS_SIGN_OUT":
                i9 = 17091;
                break;
            case "INVALID_IDP_RESPONSE":
            case "INVALID_LOGIN_CREDENTIALS":
            case "INVALID_PENDING_TOKEN":
                i9 = 17004;
                break;
            case "DYNAMIC_LINK_NOT_ACTIVATED":
                i9 = 17068;
                break;
            case "QUOTA_EXCEEDED":
                i9 = 17052;
                break;
            case "WEB_NETWORK_REQUEST_FAILED":
                i9 = 17061;
                break;
            case "INVALID_RECAPTCHA_VERSION":
                i9 = 17206;
                break;
            case "RECAPTCHA_NOT_ENABLED":
                i9 = 17200;
                break;
            case "EXPIRED_OOB_CODE":
                i9 = 17029;
                break;
            case "UNAUTHORIZED_DOMAIN":
                i9 = 17038;
                break;
            case "INVALID_OOB_CODE":
                i9 = 17030;
                break;
            case "MISSING_EMAIL":
                i9 = 17034;
                break;
            case "INVALID_CODE":
                i9 = 17044;
                break;
            case "INVALID_HOSTING_LINK_DOMAIN":
                i9 = 17214;
                break;
            case "TOKEN_EXPIRED":
                i9 = 17021;
                break;
            case "INVALID_TENANT_ID":
                i9 = 17079;
                break;
            case "ALTERNATE_CLIENT_IDENTIFIER_REQUIRED":
                i9 = 18002;
                break;
            case "INVALID_SESSION_INFO":
                i9 = 17046;
                break;
            case "SECOND_FACTOR_EXISTS":
                i9 = 17087;
                break;
            case "INVALID_EMAIL":
            case "INVALID_IDENTIFIER":
                i9 = 17008;
                break;
            case "ADMIN_ONLY_OPERATION":
                i9 = 17085;
                break;
            case "MISSING_OR_INVALID_NONCE":
                i9 = 17094;
                break;
            case "INVALID_CERT_HASH":
                i9 = 17064;
                break;
            case "NO_SUCH_PROVIDER":
                i9 = 17016;
                break;
            case "MFA_ENROLLMENT_NOT_FOUND":
                i9 = 17084;
                break;
            case "MISSING_PASSWORD":
                i9 = 17035;
                break;
            case "CREDENTIAL_TOO_OLD_LOGIN_AGAIN":
                i9 = 17014;
                break;
            case "TIMEOUT":
            case "<<Network Error>>":
                i9 = 17020;
                break;
            case "INVALID_REQ_TYPE":
                i9 = 17207;
                break;
            case "INVALID_RECAPTCHA_ACTION":
                i9 = 17203;
                break;
            case "OPERATION_NOT_ALLOWED":
            case "PASSWORD_LOGIN_DISABLED":
                i9 = 17006;
                break;
            case "WEB_INTERNAL_ERROR":
                i9 = 17062;
                break;
            case "SECOND_FACTOR_LIMIT_EXCEEDED":
                i9 = 17088;
                break;
            case "MISSING_MFA_ENROLLMENT_ID":
                i9 = 17082;
                break;
            case "USER_NOT_FOUND":
            case "EMAIL_NOT_FOUND":
                i9 = 17011;
                break;
            case "CAPTCHA_CHECK_FAILED":
                i9 = 17056;
                break;
            case "WEAK_PASSWORD":
                i9 = 17026;
                break;
            case "UNSUPPORTED_FIRST_FACTOR":
                i9 = 17089;
                break;
            case "INVALID_SENDER":
                i9 = 17032;
                break;
            case "MISSING_PHONE_NUMBER":
                i9 = 17041;
                break;
            case "INVALID_DYNAMIC_LINK_DOMAIN":
                i9 = 17074;
                break;
            case "MISSING_MFA_PENDING_CREDENTIAL":
                i9 = 17081;
                break;
            case "UNSUPPORTED_PASSTHROUGH_OPERATION":
                i9 = 17095;
                break;
            case "EMAIL_EXISTS":
                i9 = 17007;
                break;
            case "INVALID_ID_TOKEN":
                i9 = 17017;
                break;
            case "WEB_STORAGE_UNSUPPORTED":
                i9 = 17065;
                break;
            case "MISSING_CLIENT_TYPE":
                i9 = 17204;
                break;
            case "MISSING_RECAPTCHA_VERSION":
                i9 = 17205;
                break;
            case "UNVERIFIED_EMAIL":
                i9 = 17086;
                break;
            case "REJECTED_CREDENTIAL":
                i9 = 17075;
                break;
            case "INVALID_MFA_PENDING_CREDENTIAL":
                i9 = 17083;
                break;
            case "INVALID_VERIFICATION_PROOF":
                i9 = 17049;
                break;
            case "INVALID_PROVIDER_ID":
                i9 = 17071;
                break;
            case "CREDENTIAL_MISMATCH":
                i9 = 17002;
                break;
            case "WEB_CONTEXT_CANCELED":
                i9 = 17058;
                break;
            case "REQUIRES_SECOND_FACTOR_AUTH":
                i9 = 17078;
                break;
            case "MISSING_CLIENT_IDENTIFIER":
                i9 = 17093;
                break;
            case "INVALID_MESSAGE_PAYLOAD":
                i9 = 17031;
                break;
            case "RESET_PASSWORD_EXCEED_LIMIT":
            case "TOO_MANY_ATTEMPTS_TRY_LATER":
                i9 = 17010;
                break;
            case "INVALID_CUSTOM_TOKEN":
                i9 = 17000;
                break;
            case "INVALID_PASSWORD":
                i9 = 17009;
                break;
            case "INVALID_RECAPTCHA_TOKEN":
                i9 = 17202;
                break;
            case "SESSION_EXPIRED":
                i9 = 17051;
                break;
            case "MISSING_CODE":
                i9 = 17043;
                break;
            case "FEDERATED_USER_ID_ALREADY_LINKED":
                i9 = 17025;
                break;
            case "MISSING_RECAPTCHA_TOKEN":
                i9 = 17201;
                break;
            case "USER_DISABLED":
                i9 = 17005;
                break;
            case "INVALID_PHONE_NUMBER":
                i9 = 17042;
                break;
            case "INVALID_APP_CREDENTIAL":
                i9 = 17028;
                break;
            case "MISSING_CONTINUE_URI":
                i9 = 17040;
                break;
            case "MISSING_SESSION_INFO":
                i9 = 17045;
                break;
            case "EMAIL_CHANGE_NEEDS_VERIFICATION":
                i9 = 17090;
                break;
            case "UNSUPPORTED_TENANT_OPERATION":
                i9 = 17073;
                break;
            default:
                i9 = 17499;
                break;
        }
        return i9 == 17499 ? str2 != null ? new Status(i9, AbstractC1330t.d(str, TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER, str2), null, null) : new Status(i9, str, null, null) : new Status(i9, str2, null, null);
    }
}
