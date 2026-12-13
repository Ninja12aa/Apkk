package r2;

import B2.v;
import J5.B;
import U.Z;
import U.a0;
import U.b0;
import U.c0;
import U.d0;
import U.q0;
import X4.AbstractC0304d;
import X4.C;
import X4.C0310j;
import X4.C0312l;
import X4.C0313m;
import X4.C0314n;
import X4.z;
import Y4.C0332j;
import a7.C0363a;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.webkit.WebView;
import b2.C0435n;
import b2.InterfaceC0434m;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.internal.p002firebaseauthapi.zzahq;
import com.google.android.gms.internal.p002firebaseauthapi.zzair;
import com.google.firebase.auth.FirebaseAuth;
import e7.C0700l;
import e7.C0707t;
import e7.I;
import f2.C0720a;
import g5.C0759b;
import g5.C0764g;
import g5.E;
import g5.K;
import j5.InterfaceC0863a;
import java.io.IOException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Pattern;
import o5.w;
import org.apache.tika.fork.ForkServer;
import r2.AbstractC1198l;
import u7.C1319i;
import v7.InterfaceC1398b;
import v7.InterfaceC1399c;
import y0.AbstractC1527v;

/* renamed from: r2.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1198l {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f15697a = true;

    public static void A(ViewGroup viewGroup, boolean z8) {
        if (Build.VERSION.SDK_INT >= 29) {
            viewGroup.suppressLayout(z8);
        } else if (f15697a) {
            try {
                viewGroup.suppressLayout(z8);
            } catch (NoSuchMethodError unused) {
                f15697a = false;
            }
        }
    }

    public static void B(byte[] bArr, long j9, int i9) {
        int i10 = 0;
        while (i10 < 4) {
            bArr[i9 + i10] = (byte) (255 & j9);
            i10++;
            j9 >>= 8;
        }
    }

    public static boolean C(View view, InterfaceC1399c interfaceC1399c) {
        if (view != null) {
            if (interfaceC1399c.a(view)) {
                return true;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                    if (C(viewGroup.getChildAt(i9), interfaceC1399c)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void E(String identifier) {
        boolean contains;
        kotlin.jvm.internal.k.f(identifier, "identifier");
        if (identifier.length() == 0 || identifier.length() > 40) {
            throw new q2.m(String.format(Locale.ROOT, "Identifier '%s' must be less than %d characters", Arrays.copyOf(new Object[]{identifier, 40}, 2)));
        }
        HashSet hashSet = C1191e.f15679f;
        synchronized (hashSet) {
            contains = hashSet.contains(identifier);
        }
        if (contains) {
            return;
        }
        Pattern compile = Pattern.compile("^[0-9a-zA-Z_]+[0-9a-zA-Z _-]*$");
        kotlin.jvm.internal.k.e(compile, "compile(...)");
        if (!compile.matcher(identifier).matches()) {
            throw new q2.m(String.format("Skipping event named '%s' due to illegal name - must be under 40 chars and alphanumeric, _, - or space, and not start with a space or hyphen.", Arrays.copyOf(new Object[]{identifier}, 1)));
        }
        synchronized (hashSet) {
            hashSet.add(identifier);
        }
    }

    public static X4.t F(zzahq zzahqVar) {
        if (zzahqVar == null) {
            return null;
        }
        if (!TextUtils.isEmpty(zzahqVar.zze())) {
            String zzd = zzahqVar.zzd();
            String zzc = zzahqVar.zzc();
            long zza = zzahqVar.zza();
            String zze = zzahqVar.zze();
            D.d(zze);
            return new z(zzd, zzc, zza, zze);
        }
        if (zzahqVar.zzb() == null) {
            return null;
        }
        String zzd2 = zzahqVar.zzd();
        String zzc2 = zzahqVar.zzc();
        long zza2 = zzahqVar.zza();
        zzair zzb = zzahqVar.zzb();
        D.h(zzb, "totpInfo cannot be null.");
        return new C(zzd2, zzc2, zza2, zzb);
    }

    public static ArrayList G(List list) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            X4.t F5 = F((zzahq) it.next());
            if (F5 != null) {
                arrayList.add(F5);
            }
        }
        return arrayList;
    }

    public static void a(Context context, InterfaceC1398b interfaceC1398b) {
        Rect rect;
        q0 _windowInsetsCompat;
        WindowMetrics maximumWindowMetrics;
        Activity g2 = g(context);
        if (g2 != null) {
            InterfaceC0434m.f9391a.getClass();
            int i9 = C0435n.f9392b;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                maximumWindowMetrics = ((WindowManager) g2.getSystemService(WindowManager.class)).getMaximumWindowMetrics();
                rect = maximumWindowMetrics.getBounds();
                kotlin.jvm.internal.k.e(rect, "wm.maximumWindowMetrics.bounds");
            } else {
                Object systemService = g2.getSystemService("window");
                kotlin.jvm.internal.k.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                Display display = ((WindowManager) systemService).getDefaultDisplay();
                kotlin.jvm.internal.k.e(display, "display");
                Point point = new Point();
                display.getRealSize(point);
                rect = new Rect(0, 0, point.x, point.y);
            }
            if (i10 < 30) {
                _windowInsetsCompat = (i10 >= 34 ? new d0() : i10 >= 31 ? new c0() : i10 >= 30 ? new b0() : i10 >= 29 ? new a0() : new Z()).b();
                kotlin.jvm.internal.k.e(_windowInsetsCompat, "{\n            WindowInse…ilder().build()\n        }");
            } else {
                if (i10 < 30) {
                    throw new Exception("Incompatible SDK version");
                }
                _windowInsetsCompat = C0720a.f11942a.a(g2);
            }
            int i11 = rect.left;
            int i12 = rect.top;
            int i13 = rect.right;
            int i14 = rect.bottom;
            if (i11 > i13) {
                throw new IllegalArgumentException(U4.e.f("Left must be less than or equal to right, left: ", i11, i13, ", right: ").toString());
            }
            if (i12 > i14) {
                throw new IllegalArgumentException(U4.e.f("top must be less than or equal to bottom, top: ", i12, i14, ", bottom: ").toString());
            }
            kotlin.jvm.internal.k.f(_windowInsetsCompat, "_windowInsetsCompat");
            ((P6.b) interfaceC1398b).f5319a.updateDisplayMetrics(0, new Rect(i11, i12, i13, i14).width(), new Rect(i11, i12, i13, i14).height(), context.getResources().getDisplayMetrics().density);
        }
    }

    public static byte[] d(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("The key length in bytes must be 32.");
        }
        long n2 = n(bArr, 0) & 67108863;
        int i9 = 3;
        long n5 = (n(bArr, 3) >> 2) & 67108611;
        long n9 = (n(bArr, 6) >> 4) & 67092735;
        long n10 = (n(bArr, 9) >> 6) & 66076671;
        long n11 = (n(bArr, 12) >> 8) & 1048575;
        long j9 = n5 * 5;
        long j10 = n9 * 5;
        long j11 = n10 * 5;
        long j12 = n11 * 5;
        byte[] bArr3 = new byte[17];
        long j13 = 0;
        long j14 = 0;
        long j15 = 0;
        long j16 = 0;
        long j17 = 0;
        int i10 = 0;
        while (i10 < bArr2.length) {
            int min = Math.min(16, bArr2.length - i10);
            System.arraycopy(bArr2, i10, bArr3, 0, min);
            bArr3[min] = 1;
            if (min != 16) {
                Arrays.fill(bArr3, min + 1, 17, (byte) 0);
            }
            long n12 = j17 + (n(bArr3, 0) & 67108863);
            long n13 = j13 + ((n(bArr3, i9) >> 2) & 67108863);
            long n14 = j14 + ((n(bArr3, 6) >> 4) & 67108863);
            long n15 = j15 + ((n(bArr3, 9) >> 6) & 67108863);
            long j18 = n5;
            long n16 = j16 + (((n(bArr3, 12) >> 8) & 67108863) | (bArr3[16] << 24));
            long j19 = (n16 * j9) + (n15 * j10) + (n14 * j11) + (n13 * j12) + (n12 * n2);
            long j20 = (n16 * j10) + (n15 * j11) + (n14 * j12) + (n13 * n2) + (n12 * j18);
            long j21 = (n16 * j11) + (n15 * j12) + (n14 * n2) + (n13 * j18) + (n12 * n9);
            long j22 = (n16 * j12) + (n15 * n2) + (n14 * j18) + (n13 * n9) + (n12 * n10);
            long j23 = n15 * j18;
            long j24 = n16 * n2;
            long j25 = j20 + (j19 >> 26);
            long j26 = j21 + (j25 >> 26);
            long j27 = j22 + (j26 >> 26);
            long j28 = j24 + j23 + (n14 * n9) + (n13 * n10) + (n12 * n11) + (j27 >> 26);
            long j29 = j28 >> 26;
            j16 = j28 & 67108863;
            long j30 = (j29 * 5) + (j19 & 67108863);
            i10 += 16;
            j14 = j26 & 67108863;
            j15 = j27 & 67108863;
            j17 = j30 & 67108863;
            j13 = (j25 & 67108863) + (j30 >> 26);
            n5 = j18;
            i9 = 3;
        }
        long j31 = j14 + (j13 >> 26);
        long j32 = j31 & 67108863;
        long j33 = j15 + (j31 >> 26);
        long j34 = j33 & 67108863;
        long j35 = j16 + (j33 >> 26);
        long j36 = j35 & 67108863;
        long j37 = ((j35 >> 26) * 5) + j17;
        long j38 = j37 >> 26;
        long j39 = j37 & 67108863;
        long j40 = (j13 & 67108863) + j38;
        long j41 = j39 + 5;
        long j42 = j41 & 67108863;
        long j43 = j40 + (j41 >> 26);
        long j44 = j32 + (j43 >> 26);
        long j45 = j34 + (j44 >> 26);
        long j46 = j45 & 67108863;
        long j47 = (j36 + (j45 >> 26)) - 67108864;
        long j48 = j47 >> 63;
        long j49 = j39 & j48;
        long j50 = j40 & j48;
        long j51 = j32 & j48;
        long j52 = j34 & j48;
        long j53 = j36 & j48;
        long j54 = ~j48;
        long j55 = j50 | (j43 & 67108863 & j54);
        long j56 = j51 | (j44 & 67108863 & j54);
        long j57 = j52 | (j46 & j54);
        long j58 = (j49 | (j42 & j54) | (j55 << 26)) & 4294967295L;
        long j59 = ((j55 >> 6) | (j56 << 20)) & 4294967295L;
        long j60 = ((j56 >> 12) | (j57 << 14)) & 4294967295L;
        long j61 = ((j57 >> 18) | ((j53 | (j47 & j54)) << 8)) & 4294967295L;
        long n17 = n(bArr, 16) + j58;
        long j62 = n17 & 4294967295L;
        long n18 = n(bArr, 20) + j59 + (n17 >> 32);
        long n19 = n(bArr, 24) + j60 + (n18 >> 32);
        long n20 = (n(bArr, 28) + j61 + (n19 >> 32)) & 4294967295L;
        byte[] bArr4 = new byte[16];
        B(bArr4, j62, 0);
        B(bArr4, n18 & 4294967295L, 4);
        B(bArr4, n19 & 4294967295L, 8);
        B(bArr4, n20, 12);
        return bArr4;
    }

    public static InvocationHandler e() {
        ClassLoader classLoader;
        if (Build.VERSION.SDK_INT >= 28) {
            classLoader = WebView.getWebViewClassLoader();
        } else {
            try {
                Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", new Class[0]);
                declaredMethod.setAccessible(true);
                classLoader = declaredMethod.invoke(null, new Object[0]).getClass().getClassLoader();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e9) {
                throw new RuntimeException(e9);
            }
        }
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, classLoader).getDeclaredMethod("createWebViewProviderFactory", new Class[0]).invoke(null, new Object[0]);
    }

    public static HashMap f(InterfaceC0863a interfaceC0863a) {
        HashMap hashMap = new HashMap();
        hashMap.put("timestamp", Long.valueOf(interfaceC0863a.c()));
        return hashMap;
    }

    public static Activity g(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return g(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static A0.k h(int i9) {
        String str = AbstractC1527v.f17731a;
        Locale locale = Locale.US;
        return new A0.k(Uri.parse("rtp://0.0.0.0:" + i9), 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 0);
    }

    public static C0707t k() {
        return new C0707t("INVALID_CREDENTIAL", "The supplied auth credential is malformed, has expired or is not currently supported.", null);
    }

    public static boolean l(o5.s sVar) {
        if (sVar.g().isEmpty()) {
            return sVar.isEmpty() || (sVar instanceof o5.j) || (sVar instanceof w) || (sVar instanceof o5.i);
        }
        return false;
    }

    public static List m(Object obj) {
        List singletonList = Collections.singletonList(obj);
        kotlin.jvm.internal.k.e(singletonList, "singletonList(...)");
        return singletonList;
    }

    public static long n(byte[] bArr, int i9) {
        return (((bArr[i9 + 3] & ForkServer.ERROR) << 24) | (bArr[i9] & ForkServer.ERROR) | ((bArr[i9 + 1] & ForkServer.ERROR) << 8) | ((bArr[i9 + 2] & ForkServer.ERROR) << 16)) & 4294967295L;
    }

    public static final int o(M7.f fVar) {
        K7.d dVar = K7.e.f4116a;
        if (fVar.isEmpty()) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + fVar);
        }
        int i9 = fVar.f4411a;
        int i10 = fVar.f4412b;
        if (i10 < Integer.MAX_VALUE) {
            return K7.e.f4117b.c(i9, i10 + 1);
        }
        if (i9 <= Integer.MIN_VALUE) {
            return K7.e.f4117b.b();
        }
        return K7.e.f4117b.c(i9 - 1, i10) + 1;
    }

    public static C0707t p() {
        return new C0707t("NO_CURRENT_USER", "No user currently signed in.", null);
    }

    public static o5.s u(C0764g c0764g, Object obj) {
        String str;
        o5.k kVar = o5.k.f14683e;
        o5.s a2 = AbstractC1195i.a(obj, kVar);
        if (a2 instanceof o5.p) {
            a2 = new o5.j(Double.valueOf(((o5.p) a2).f14691c), kVar);
        }
        if (l(a2)) {
            return a2;
        }
        StringBuilder sb = new StringBuilder();
        if (c0764g != null) {
            str = "Path '" + c0764g + "'";
        } else {
            str = "Node";
        }
        throw new b5.d(v.n(sb, str, " contains invalid priority: Must be a string, double, ServerValue, or null"));
    }

    public static C0707t v(Exception exc) {
        if (exc == null) {
            return new C0707t("UNKNOWN", null, null);
        }
        String message = exc.getMessage();
        HashMap hashMap = new HashMap();
        if (exc instanceof C0312l) {
            C0312l c0312l = (C0312l) exc;
            HashMap hashMap2 = new HashMap();
            C0332j c0332j = c0312l.f7559b;
            ArrayList h9 = c0332j.h();
            String uuid = UUID.randomUUID().toString();
            C0700l.f11802b.put(uuid, c0332j.f7982b);
            String uuid2 = UUID.randomUUID().toString();
            C0700l.f11803c.put(uuid2, c0332j);
            ArrayList arrayList = new ArrayList();
            Iterator it = t2.c.t(h9).iterator();
            while (it.hasNext()) {
                arrayList.add(((I) it.next()).b());
            }
            Q4.i iVar = FirebaseAuth.getInstance(Q4.i.g(c0332j.f7983c)).f10922a;
            iVar.b();
            hashMap2.put("appName", iVar.f5449b);
            hashMap2.put("multiFactorHints", arrayList);
            hashMap2.put("multiFactorSessionId", uuid);
            hashMap2.put("multiFactorResolverId", uuid2);
            return new C0707t(c0312l.f7558a, c0312l.getLocalizedMessage(), hashMap2);
        }
        if ((exc instanceof Q4.k) || (exc.getCause() != null && (exc.getCause() instanceof Q4.k))) {
            return new C0707t("network-request-failed", "A network error (such as timeout, interrupted connection or unreachable host) has occurred.", null);
        }
        if ((exc instanceof Q4.c) || (exc.getCause() != null && (exc.getCause() instanceof Q4.c))) {
            return new C0707t("api-not-available", "The requested API is not available.", null);
        }
        if ((exc instanceof Q4.m) || (exc.getCause() != null && (exc.getCause() instanceof Q4.m))) {
            return new C0707t("too-many-requests", "We have blocked all requests from this device due to unusual activity. Try again later.", null);
        }
        if (exc.getMessage() != null && exc.getMessage().startsWith("Cannot create PhoneAuthCredential without either verificationProof")) {
            return new C0707t("invalid-verification-code", "The verification ID used to create the phone auth credential is invalid.", null);
        }
        if (message != null && message.contains("User has already been linked to the given provider.")) {
            return new C0707t("PROVIDER_ALREADY_LINKED", "User has already been linked to the given provider.", null);
        }
        String str = exc instanceof C0310j ? ((C0310j) exc).f7558a : "UNKNOWN";
        if (exc instanceof C0314n) {
            message = ((C0314n) exc).f7562b;
        }
        if (exc instanceof C0313m) {
            C0313m c0313m = (C0313m) exc;
            String str2 = c0313m.f7561c;
            if (str2 != null) {
                hashMap.put("email", str2);
            }
            AbstractC0304d abstractC0304d = c0313m.f7560b;
            if (abstractC0304d != null) {
                hashMap.put("authCredential", t2.c.u(abstractC0304d));
            }
        }
        return new C0707t(str, message, hashMap);
    }

    public static Object w(Object obj, s8.k kVar, HashMap hashMap) {
        if (!(obj instanceof Map)) {
            return obj;
        }
        Map map = (Map) obj;
        if (map.containsKey(".sv")) {
            Object obj2 = map.get(".sv");
            Object obj3 = null;
            obj3 = null;
            obj3 = null;
            obj3 = null;
            obj3 = null;
            if (obj2 instanceof String) {
                String str = (String) obj2;
                if ("timestamp".equals(str) && hashMap.containsKey(str)) {
                    obj3 = hashMap.get(str);
                }
            } else if (obj2 instanceof Map) {
                Map map2 = (Map) obj2;
                if (map2.containsKey("increment")) {
                    Object obj4 = map2.get("increment");
                    if (obj4 instanceof Number) {
                        Number number = (Number) obj4;
                        o5.s q4 = kVar.q();
                        obj3 = number;
                        if (q4.o()) {
                            obj3 = number;
                            if (q4.getValue() instanceof Number) {
                                Number number2 = (Number) q4.getValue();
                                if (!(number instanceof Double) && !(number instanceof Float) && !(number2 instanceof Double) && !(number2 instanceof Float)) {
                                    long longValue = number.longValue();
                                    long longValue2 = number2.longValue();
                                    long j9 = longValue + longValue2;
                                    if (((longValue ^ j9) & (longValue2 ^ j9)) >= 0) {
                                        obj3 = Long.valueOf(j9);
                                    }
                                }
                                obj3 = Double.valueOf(number2.doubleValue() + number.doubleValue());
                            }
                        }
                    }
                }
            }
            if (obj3 != null) {
                return obj3;
            }
        }
        return obj;
    }

    public static C0759b x(C0759b c0759b, E e9, C0764g c0764g, HashMap hashMap) {
        C0759b c0759b2 = C0759b.f12169b;
        Iterator it = c0759b.f12170a.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            c0759b2 = c0759b2.i((C0764g) entry.getKey(), y((o5.s) entry.getValue(), new K(e9, c0764g.k((C0764g) entry.getKey())), hashMap));
        }
        return c0759b2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x003d, code lost:
    
        if (r4 == false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static o5.s y(o5.s sVar, s8.k kVar, HashMap hashMap) {
        Object value = sVar.g().getValue();
        Object w9 = w(value, kVar.j(o5.c.b(".priority")), hashMap);
        boolean z8 = false;
        if (sVar.o()) {
            Object w10 = w(sVar.getValue(), kVar, hashMap);
            if (w10.equals(sVar.getValue())) {
                if (w9 == value) {
                    z8 = true;
                } else if (w9 != null && value != null) {
                    z8 = w9.equals(value);
                }
            }
            return AbstractC1195i.a(w10, u(null, w9));
        }
        if (!sVar.isEmpty()) {
            o5.f fVar = (o5.f) sVar;
            C0363a c0363a = new C0363a(fVar, 11);
            fVar.k(new g5.q(kVar, hashMap, c0363a), false);
            return !((o5.s) c0363a.f8461b).g().equals(w9) ? ((o5.s) c0363a.f8461b).j(u(null, w9)) : (o5.s) c0363a.f8461b;
        }
        return sVar;
    }

    public static void z(Z6.f binaryMessenger, final C1319i c1319i) {
        C4.k kVar;
        kotlin.jvm.internal.k.f(binaryMessenger, "binaryMessenger");
        Z6.n fVar = (c1319i == null || (kVar = c1319i.f16671a) == null) ? new defpackage.f(2) : kVar.n();
        Object obj = null;
        B b9 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.instance", (Object) fVar, obj, 16);
        if (c1319i != null) {
            final int i9 = 0;
            b9.F(new Z6.b() { // from class: u7.A
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    switch (i9) {
                        case 0:
                            C1319i c1319i2 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            try {
                                C4.k kVar2 = c1319i2.f16671a;
                                ((C1313c) kVar2.f1097b).a((C1328r) kVar2.f1100e, longValue);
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
                            return;
                        case 1:
                            C1319i c1319i3 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C1328r c1328r = (C1328r) obj4;
                            Object obj5 = list.get(1);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            try {
                                c1319i3.getClass();
                                try {
                                    String[] list2 = c1328r.f16700a.list(str);
                                    K9 = AbstractC1198l.m(list2 == null ? new ArrayList() : Arrays.asList(list2));
                                } catch (IOException e9) {
                                    throw new RuntimeException(e9.getMessage());
                                }
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            return;
                        default:
                            C1319i c1319i4 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj6 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C1328r c1328r2 = (C1328r) obj6;
                            Object obj7 = list3.get(1);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj7;
                            try {
                                c1319i4.getClass();
                                K10 = AbstractC1198l.m(((T6.e) c1328r2.f16701b.f4340a).b(str2));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            return;
                    }
                }
            });
        } else {
            b9.F(null);
        }
        B b10 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.list", (Object) fVar, obj, 16);
        if (c1319i != null) {
            final int i10 = 1;
            b10.F(new Z6.b() { // from class: u7.A
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    switch (i10) {
                        case 0:
                            C1319i c1319i2 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            try {
                                C4.k kVar2 = c1319i2.f16671a;
                                ((C1313c) kVar2.f1097b).a((C1328r) kVar2.f1100e, longValue);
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
                            return;
                        case 1:
                            C1319i c1319i3 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C1328r c1328r = (C1328r) obj4;
                            Object obj5 = list.get(1);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            try {
                                c1319i3.getClass();
                                try {
                                    String[] list2 = c1328r.f16700a.list(str);
                                    K9 = AbstractC1198l.m(list2 == null ? new ArrayList() : Arrays.asList(list2));
                                } catch (IOException e9) {
                                    throw new RuntimeException(e9.getMessage());
                                }
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            return;
                        default:
                            C1319i c1319i4 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj6 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C1328r c1328r2 = (C1328r) obj6;
                            Object obj7 = list3.get(1);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj7;
                            try {
                                c1319i4.getClass();
                                K10 = AbstractC1198l.m(((T6.e) c1328r2.f16701b.f4340a).b(str2));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            return;
                    }
                }
            });
        } else {
            b10.F(null);
        }
        B b11 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.getAssetFilePathByName", (Object) fVar, obj, 16);
        if (c1319i == null) {
            b11.F(null);
        } else {
            final int i11 = 2;
            b11.F(new Z6.b() { // from class: u7.A
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    switch (i11) {
                        case 0:
                            C1319i c1319i2 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            try {
                                C4.k kVar2 = c1319i2.f16671a;
                                ((C1313c) kVar2.f1097b).a((C1328r) kVar2.f1100e, longValue);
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
                            return;
                        case 1:
                            C1319i c1319i3 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C1328r c1328r = (C1328r) obj4;
                            Object obj5 = list.get(1);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            try {
                                c1319i3.getClass();
                                try {
                                    String[] list2 = c1328r.f16700a.list(str);
                                    K9 = AbstractC1198l.m(list2 == null ? new ArrayList() : Arrays.asList(list2));
                                } catch (IOException e9) {
                                    throw new RuntimeException(e9.getMessage());
                                }
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            return;
                        default:
                            C1319i c1319i4 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj6 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C1328r c1328r2 = (C1328r) obj6;
                            Object obj7 = list3.get(1);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj7;
                            try {
                                c1319i4.getClass();
                                K10 = AbstractC1198l.m(((T6.e) c1328r2.f16701b.f4340a).b(str2));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            return;
                    }
                }
            });
        }
    }

    public abstract boolean D(View view, int i9);

    public abstract int b(View view, int i9);

    public abstract int c(View view, int i9);

    public int i(View view) {
        return 0;
    }

    public int j() {
        return 0;
    }

    public abstract void r(int i9);

    public abstract void s(View view, int i9, int i10);

    public abstract void t(View view, float f9, float f10);

    public void q(View view, int i9) {
    }
}
