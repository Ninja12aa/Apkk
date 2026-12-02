package V0;

import B.AbstractC0025m0;
import B.C0036y;
import D3.b;
import G2.l;
import O3.y;
import P.n;
import R4.s;
import V4.E;
import V4.J;
import W0.h;
import X4.f;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.cardview.widget.CardView;
import c2.C0774e;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import com.google.android.libraries.barhopper.RecognitionOptions;
import d2.InterfaceC0907b;
import f5.C0960A;
import f5.C0961B;
import f5.C0968I;
import f5.C0972M;
import f5.C0985h;
import f5.C0987j;
import f5.C0989l;
import f5.EnumC0990m;
import f5.EnumC0996s;
import f5.v;
import f5.w;
import f5.x;
import f5.z;
import g5.C1013g;
import g5.C1017k;
import g5.C1025s;
import g5.InterfaceC1008b;
import g5.InterfaceC1009c;
import g5.InterfaceC1010d;
import g5.InterfaceC1012f;
import g5.InterfaceC1014h;
import g5.InterfaceC1018l;
import i2.C1046a;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.m;
import io.flutter.plugin.platform.q;
import io.flutter.plugin.platform.t;
import io.flutter.plugin.platform.u;
import io.flutter.plugins.googlemaps.C1081j;
import io.flutter.plugins.googlemaps.C1083k;
import io.flutter.view.k;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.featureflags.IFeatureFlagBuffer;
import io.sentry.internal.debugmeta.IDebugMetaLoader;
import io.sentry.protocol.FeatureFlags;
import io.sentry.protocol.g;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.vendor.gson.stream.c;
import java.io.BufferedInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.InvocationTargetException;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URI;
import java.nio.ByteBuffer;
import java.security.Key;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.spec.AlgorithmParameterSpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Properties;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.crypto.Cipher;
import javax.security.auth.x500.X500Principal;
import n.H0;
import org.json.JSONArray;
import org.json.JSONObject;
import p4.C1546a;
import q2.C1567k;
import r5.InterfaceC1637a;
import u0.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class a implements h, E, InterfaceC0907b, InterfaceC1014h, InterfaceC1009c, InterfaceC1010d, m, z, ILogger, ObjectWriter, IDebugMetaLoader, IFeatureFlagBuffer {

    /* renamed from: Q, reason: collision with root package name */
    public static a f4555Q;

    /* renamed from: X, reason: collision with root package name */
    public static n f4556X;

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f4557H;

    /* renamed from: L, reason: collision with root package name */
    public Object f4558L;

    /* renamed from: M, reason: collision with root package name */
    public Object f4559M;

    public /* synthetic */ a(int i6, Object obj) {
        this.f4557H = i6;
        this.f4559M = obj;
    }

    public static ArrayList M(a aVar, JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < jSONArray.length(); i6++) {
            int ordinal = EnumC0996s.a(jSONArray.getString(i6)).ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    arrayList.add(EnumC0996s.BOTTOM_OVERLAYS);
                }
            } else {
                arrayList.add(EnumC0996s.TOP_OVERLAYS);
            }
        }
        return arrayList;
    }

    public static H0 N(a aVar, JSONObject jSONObject) {
        Integer num;
        EnumC0990m enumC0990m;
        Boolean bool;
        Integer num2;
        EnumC0990m enumC0990m2;
        Integer num3;
        Boolean bool2 = null;
        if (!jSONObject.isNull("statusBarColor")) {
            num = Integer.valueOf(jSONObject.getInt("statusBarColor"));
        } else {
            num = null;
        }
        if (!jSONObject.isNull("statusBarIconBrightness")) {
            enumC0990m = EnumC0990m.a(jSONObject.getString("statusBarIconBrightness"));
        } else {
            enumC0990m = null;
        }
        if (!jSONObject.isNull("systemStatusBarContrastEnforced")) {
            bool = Boolean.valueOf(jSONObject.getBoolean("systemStatusBarContrastEnforced"));
        } else {
            bool = null;
        }
        if (!jSONObject.isNull("systemNavigationBarColor")) {
            num2 = Integer.valueOf(jSONObject.getInt("systemNavigationBarColor"));
        } else {
            num2 = null;
        }
        if (!jSONObject.isNull("systemNavigationBarIconBrightness")) {
            enumC0990m2 = EnumC0990m.a(jSONObject.getString("systemNavigationBarIconBrightness"));
        } else {
            enumC0990m2 = null;
        }
        if (!jSONObject.isNull("systemNavigationBarDividerColor")) {
            num3 = Integer.valueOf(jSONObject.getInt("systemNavigationBarDividerColor"));
        } else {
            num3 = null;
        }
        if (!jSONObject.isNull("systemNavigationBarContrastEnforced")) {
            bool2 = Boolean.valueOf(jSONObject.getBoolean("systemNavigationBarContrastEnforced"));
        }
        return new H0(num, enumC0990m, bool, num2, enumC0990m2, num3, bool2);
    }

    public static HashMap P(String str, int i6, int i7, int i8, int i9) {
        HashMap hashMap = new HashMap();
        hashMap.put("text", str);
        hashMap.put("selectionBase", Integer.valueOf(i6));
        hashMap.put("selectionExtent", Integer.valueOf(i7));
        hashMap.put("composingBase", Integer.valueOf(i8));
        hashMap.put("composingExtent", Integer.valueOf(i9));
        return hashMap;
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter A(Boolean bool) {
        String str;
        c cVar = (c) this.f4558L;
        if (bool == null) {
            cVar.o();
            return this;
        }
        cVar.C();
        cVar.a();
        Writer writer = cVar.f10444H;
        if (bool.booleanValue()) {
            str = "true";
        } else {
            str = "false";
        }
        writer.write(str);
        return this;
    }

    @Override // V4.E
    public void B(KeyEvent keyEvent, s sVar) {
        String str;
        int action = keyEvent.getAction();
        boolean z3 = true;
        if (action != 0 && action != 1) {
            sVar.d(false);
            return;
        }
        Character b6 = ((l) this.f4559M).b(keyEvent.getUnicodeChar());
        if (action == 0) {
            z3 = false;
        }
        Q3.c cVar = (Q3.c) this.f4558L;
        C0036y c0036y = new C0036y(20, sVar);
        y yVar = (y) cVar.f3867L;
        HashMap hashMap = new HashMap();
        if (z3) {
            str = "keyup";
        } else {
            str = "keydown";
        }
        hashMap.put("type", str);
        hashMap.put("keymap", "android");
        hashMap.put("flags", Integer.valueOf(keyEvent.getFlags()));
        hashMap.put("plainCodePoint", Integer.valueOf(keyEvent.getUnicodeChar(0)));
        hashMap.put("codePoint", Integer.valueOf(keyEvent.getUnicodeChar()));
        hashMap.put("keyCode", Integer.valueOf(keyEvent.getKeyCode()));
        hashMap.put("scanCode", Integer.valueOf(keyEvent.getScanCode()));
        hashMap.put("metaState", Integer.valueOf(keyEvent.getMetaState()));
        hashMap.put("character", b6.toString());
        hashMap.put("source", Integer.valueOf(keyEvent.getSource()));
        hashMap.put("deviceId", Integer.valueOf(keyEvent.getDeviceId()));
        hashMap.put("repeatCount", Integer.valueOf(keyEvent.getRepeatCount()));
        yVar.H(hashMap, new C0036y(22, c0036y));
    }

    @Override // io.sentry.ILogger
    public void C(SentryLevel sentryLevel, Throwable th, String str, Object... objArr) {
        ILogger iLogger = (ILogger) this.f4559M;
        if (iLogger != null && x(sentryLevel)) {
            iLogger.C(sentryLevel, th, str, objArr);
        }
    }

    @Override // io.sentry.ObjectWriter
    public String D() {
        return ((c) this.f4558L).f10447Q;
    }

    @Override // io.sentry.ILogger
    public void E(SentryLevel sentryLevel, String str, Throwable th) {
        ILogger iLogger = (ILogger) this.f4559M;
        if (iLogger != null && x(sentryLevel)) {
            iLogger.E(sentryLevel, str, th);
        }
    }

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    public void F(String str, Boolean bool) {
        if (str != null && bool != null) {
            AutoClosableReentrantLock autoClosableReentrantLock = (AutoClosableReentrantLock) this.f4559M;
            autoClosableReentrantLock.a();
            try {
                if (((LinkedHashMap) this.f4558L) == null) {
                    this.f4558L = new LinkedHashMap(10);
                }
                if (((LinkedHashMap) this.f4558L).size() < 10 || ((LinkedHashMap) this.f4558L).containsKey(str)) {
                    ((LinkedHashMap) this.f4558L).put(str, bool);
                }
                autoClosableReentrantLock.close();
            } catch (Throwable th) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @Override // f5.z
    public void G(int i6) {
        t tVar = (t) this.f4559M;
        if (tVar.s(i6) != null) {
            tVar.f7961j0.G(i6);
        } else {
            ((u) this.f4558L).f7984p0.G(i6);
        }
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter H(String str) {
        c cVar = (c) this.f4558L;
        if (str != null) {
            if (cVar.f10450Z == null) {
                if (cVar.f10446M != 0) {
                    cVar.f10450Z = str;
                    return this;
                }
                throw new IllegalStateException("JsonWriter is closed.");
            }
            throw new IllegalStateException();
        }
        cVar.getClass();
        throw new NullPointerException("name == null");
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter I(boolean z3) {
        String str;
        c cVar = (c) this.f4558L;
        cVar.C();
        cVar.a();
        Writer writer = cVar.f10444H;
        if (z3) {
            str = "true";
        } else {
            str = "false";
        }
        writer.write(str);
        return this;
    }

    @Override // f5.z
    public void J(f5.u uVar) {
        ((u) this.f4558L).f7984p0.J(uVar);
    }

    @Override // g5.InterfaceC1009c
    public void K(Object obj) {
        switch (this.f4557H) {
            case 14:
                e3.m mVar = (e3.m) this.f4559M;
                ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) mVar.f7337M;
                C0968I c0968i = (C0968I) this.f4558L;
                concurrentLinkedQueue.remove(c0968i);
                if (!((ConcurrentLinkedQueue) mVar.f7337M).isEmpty()) {
                    Log.e("SettingsChannel", "The queue becomes empty after removing config generation " + c0968i.f7511a);
                    return;
                }
                return;
            default:
                ((f) this.f4558L).a(((InterfaceC1018l) ((y) ((a) this.f4559M).f4559M).f3286M).a(obj));
                return;
        }
    }

    @Override // f5.z
    public boolean L() {
        FlutterJNI flutterJNI = ((t) this.f4559M).f7950X;
        if (flutterJNI == null) {
            return false;
        }
        return flutterJNI.IsSurfaceControlEnabled();
    }

    @Override // io.sentry.ObjectWriter
    public void O(String str) {
        c cVar = (c) this.f4558L;
        if (str != null) {
            cVar.getClass();
            if (str.length() != 0) {
                cVar.f10447Q = str;
                cVar.f10448X = ": ";
                return;
            }
        }
        cVar.f10447Q = null;
        cVar.f10448X = ":";
    }

    public String Q() {
        return ((Context) this.f4559M).getPackageName() + ".FlutterSecureStoragePluginKey";
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CctBackendFactory R(String str) {
        Bundle bundle;
        Map map;
        PackageManager packageManager;
        if (((Map) this.f4559M) == null) {
            Context context = (Context) this.f4558L;
            try {
                packageManager = context.getPackageManager();
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
            }
            if (packageManager == null) {
                Log.w("BackendRegistry", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), RecognitionOptions.ITF);
                if (serviceInfo == null) {
                    Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                    if (bundle != null) {
                        Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                        map = Collections.EMPTY_MAP;
                    } else {
                        HashMap hashMap = new HashMap();
                        for (String str2 : bundle.keySet()) {
                            Object obj = bundle.get(str2);
                            if ((obj instanceof String) && str2.startsWith("backend:")) {
                                for (String str3 : ((String) obj).split(",", -1)) {
                                    String trim = str3.trim();
                                    if (!trim.isEmpty()) {
                                        hashMap.put(trim, str2.substring(8));
                                    }
                                }
                            }
                        }
                        map = hashMap;
                    }
                    this.f4559M = map;
                }
            }
            bundle = null;
            if (bundle != null) {
            }
            this.f4559M = map;
        }
        String str4 = (String) ((Map) this.f4559M).get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e5) {
            Log.w("BackendRegistry", "Class " + str4 + " is not found.", e5);
            return null;
        } catch (IllegalAccessException e6) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e6);
            return null;
        } catch (InstantiationException e7) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e7);
            return null;
        } catch (NoSuchMethodException e8) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e8);
            return null;
        } catch (InvocationTargetException e9) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e9);
            return null;
        }
    }

    public AlgorithmParameterSpec S() {
        return null;
    }

    public byte[] T() {
        Callable callable;
        if (((byte[]) this.f4558L) == null && (callable = (Callable) this.f4559M) != null) {
            this.f4558L = (byte[]) callable.call();
        }
        byte[] bArr = (byte[]) this.f4558L;
        if (bArr != null) {
            return bArr;
        }
        return new byte[0];
    }

    public Cipher U() {
        return Cipher.getInstance("RSA/ECB/PKCS1Padding", "AndroidKeyStoreBCWorkaround");
    }

    public KeyGenParameterSpec V(Calendar calendar, Calendar calendar2) {
        String str = (String) this.f4558L;
        return new KeyGenParameterSpec.Builder(str, 3).setCertificateSubject(new X500Principal(AbstractC0025m0.C("CN=", str))).setDigests("SHA-256").setBlockModes("ECB").setEncryptionPaddings("PKCS1Padding").setCertificateSerialNumber(BigInteger.valueOf(1L)).setCertificateNotBefore(calendar.getTime()).setCertificateNotAfter(calendar2.getTime()).build();
    }

    public ObjectWriter W() {
        ((c) this.f4558L).o();
        return this;
    }

    public MotionEvent X(J j) {
        long j6 = j.f4685a;
        LongSparseArray longSparseArray = (LongSparseArray) this.f4558L;
        PriorityQueue priorityQueue = (PriorityQueue) this.f4559M;
        while (!priorityQueue.isEmpty() && ((Long) priorityQueue.peek()).longValue() < j6) {
            longSparseArray.remove(((Long) priorityQueue.poll()).longValue());
        }
        if (!priorityQueue.isEmpty() && ((Long) priorityQueue.peek()).longValue() == j6) {
            priorityQueue.poll();
        }
        MotionEvent motionEvent = (MotionEvent) longSparseArray.get(j6);
        longSparseArray.remove(j6);
        return motionEvent;
    }

    public void Y(Locale locale) {
        Locale.setDefault(locale);
        Context context = (Context) this.f4559M;
        Configuration configuration = context.getResources().getConfiguration();
        configuration.setLocale(locale);
        context.createConfigurationContext(configuration);
    }

    public void Z(int i6, int i7, int i8, int i9) {
        CardView cardView = (CardView) this.f4559M;
        cardView.f5788Q.set(i6, i7, i8, i9);
        Rect rect = cardView.f5787M;
        CardView.a(cardView, i6 + rect.left, i7 + rect.top, i8 + rect.right, i9 + rect.bottom);
    }

    @Override // f5.z
    public long a(f5.u uVar) {
        return ((u) this.f4558L).f7984p0.a(uVar);
    }

    public Key a0(byte[] bArr) {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        String str = (String) this.f4558L;
        Key key = keyStore.getKey(str, null);
        if (key != null) {
            if (key instanceof PrivateKey) {
                Cipher U6 = U();
                U6.init(4, (PrivateKey) key, S());
                return U6.unwrap(bArr, "AES", 3);
            }
            throw new Exception("Not an instance of a PrivateKey");
        }
        throw new Exception(AbstractC0025m0.C("No key found under alias: ", str));
    }

    @Override // f5.z
    public void b(boolean z3) {
        ((u) ((u) this.f4558L).f7984p0.f7943L).f7979k0 = z3;
    }

    @Override // io.flutter.plugin.platform.m
    public void c(k kVar) {
        ((u) this.f4558L).f7971b0.f7902a = kVar;
        ((t) this.f4559M).f7953a0.f7902a = kVar;
    }

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    public void clear() {
        AutoClosableReentrantLock autoClosableReentrantLock = (AutoClosableReentrantLock) this.f4559M;
        autoClosableReentrantLock.a();
        try {
            this.f4558L = null;
            autoClosableReentrantLock.close();
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    /* renamed from: clone */
    public IFeatureFlagBuffer m15clone() {
        return new a(29);
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter d() {
        c cVar = (c) this.f4558L;
        cVar.C();
        cVar.a();
        int i6 = cVar.f10446M;
        int[] iArr = cVar.f10445L;
        if (i6 == iArr.length) {
            cVar.f10445L = Arrays.copyOf(iArr, i6 * 2);
        }
        int[] iArr2 = cVar.f10445L;
        int i7 = cVar.f10446M;
        cVar.f10446M = i7 + 1;
        iArr2[i7] = 3;
        cVar.f10444H.write(123);
        return this;
    }

    @Override // io.sentry.ObjectWriter
    public void e(boolean z3) {
        ((c) this.f4558L).f10449Y = z3;
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter f() {
        ((c) this.f4558L).b(3, 5, '}');
        return this;
    }

    @Override // f5.z
    public void g(int i6, double d6, double d7) {
        if (((t) this.f4559M).s(i6) != null) {
            return;
        }
        ((u) this.f4558L).f7984p0.g(i6, d6, d7);
    }

    @Override // r5.InterfaceC1637a
    public Object get() {
        switch (this.f4557H) {
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C0774e((Context) ((d2.c) this.f4558L).f7132H, (C1567k) ((A.j) this.f4559M).get());
            default:
                F3.f fVar = new F3.f(12);
                C1546a c1546a = new C1546a(11);
                Object obj = ((InterfaceC1637a) this.f4558L).get();
                InterfaceC1637a interfaceC1637a = (InterfaceC1637a) this.f4559M;
                return new i2.h(fVar, c1546a, C1046a.f7714f, (i2.j) obj, interfaceC1637a);
        }
    }

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    public FeatureFlags getFeatureFlags() {
        AutoClosableReentrantLock autoClosableReentrantLock = (AutoClosableReentrantLock) this.f4559M;
        autoClosableReentrantLock.a();
        try {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f4558L;
            if (linkedHashMap != null && !linkedHashMap.isEmpty()) {
                ArrayList arrayList = new ArrayList(((LinkedHashMap) this.f4558L).size());
                for (Map.Entry entry : ((LinkedHashMap) this.f4558L).entrySet()) {
                    arrayList.add(new g((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue()));
                }
                FeatureFlags featureFlags = new FeatureFlags(arrayList);
                autoClosableReentrantLock.close();
                return featureFlags;
            }
            autoClosableReentrantLock.close();
            return null;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter h(long j) {
        c cVar = (c) this.f4558L;
        cVar.C();
        cVar.a();
        cVar.f10444H.write(Long.toString(j));
        return this;
    }

    @Override // f5.z
    public void i(int i6, int i7) {
        t tVar = (t) this.f4559M;
        if (tVar.s(i6) != null) {
            tVar.f7961j0.i(i6, i7);
        } else {
            ((u) this.f4558L).f7984p0.i(i6, i7);
        }
    }

    @Override // f5.z
    public void j(f5.y yVar, w wVar) {
        if (((t) this.f4559M).s(yVar.f7576a) != null) {
            return;
        }
        ((u) this.f4558L).f7984p0.j(yVar, wVar);
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter k(Number number) {
        c cVar = (c) this.f4558L;
        if (number == null) {
            cVar.o();
            return this;
        }
        cVar.C();
        String obj = number.toString();
        if (!cVar.f10449Y && (obj.equals("-Infinity") || obj.equals("Infinity") || obj.equals("NaN"))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
        }
        cVar.a();
        cVar.f10444H.append((CharSequence) obj);
        return this;
    }

    @Override // io.flutter.plugin.platform.m
    public boolean l(int i6) {
        if (((t) this.f4559M).s(i6) != null) {
            return false;
        }
        return ((u) this.f4558L).l(i6);
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter m(double d6) {
        c cVar = (c) this.f4558L;
        cVar.C();
        if (!cVar.f10449Y && (Double.isNaN(d6) || Double.isInfinite(d6))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d6);
        }
        cVar.a();
        cVar.f10444H.append((CharSequence) Double.toString(d6));
        return this;
    }

    @Override // g5.InterfaceC1014h
    public void n(Object obj, C1013g c1013g) {
        ArrayList arrayList = (ArrayList) this.f4558L;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c1013g.b((Map) it.next());
        }
        arrayList.clear();
        this.f4559M = c1013g;
    }

    @Override // io.sentry.internal.debugmeta.IDebugMetaLoader
    public List o() {
        ILogger iLogger = (ILogger) this.f4559M;
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(((Context) this.f4558L).getAssets().open("sentry-debug-meta.properties"));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                List singletonList = Collections.singletonList(properties);
                bufferedInputStream.close();
                return singletonList;
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException unused) {
            iLogger.r(SentryLevel.INFO, "%s file was not found.", "sentry-debug-meta.properties");
            return null;
        } catch (IOException e5) {
            iLogger.E(SentryLevel.ERROR, "Error getting Proguard UUIDs.", e5);
            return null;
        } catch (RuntimeException e6) {
            iLogger.C(SentryLevel.ERROR, e6, "%s file is malformed.", "sentry-debug-meta.properties");
            return null;
        }
    }

    @Override // g5.InterfaceC1014h
    public void onCancel() {
        this.f4559M = null;
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter p() {
        c cVar = (c) this.f4558L;
        cVar.C();
        cVar.a();
        cVar.f10444H.append((CharSequence) "\n");
        return this;
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter q(String str) {
        c cVar = (c) this.f4558L;
        if (str == null) {
            cVar.o();
            return this;
        }
        cVar.C();
        cVar.a();
        cVar.t(str);
        return this;
    }

    @Override // io.sentry.ILogger
    public void r(SentryLevel sentryLevel, String str, Object... objArr) {
        ILogger iLogger = (ILogger) this.f4559M;
        if (iLogger != null && x(sentryLevel)) {
            iLogger.r(sentryLevel, str, objArr);
        }
    }

    @Override // io.flutter.plugin.platform.m
    public U2.f s(int i6) {
        t tVar = (t) this.f4559M;
        if (tVar.s(i6) != null) {
            return tVar.s(i6);
        }
        return ((u) this.f4558L).s(i6);
    }

    @Override // g5.InterfaceC1010d
    public void t(ByteBuffer byteBuffer, f fVar) {
        y yVar = (y) this.f4559M;
        try {
            ((InterfaceC1008b) this.f4558L).K(((InterfaceC1018l) yVar.f3286M).b(byteBuffer), new a(this, fVar, 16, false));
        } catch (RuntimeException e5) {
            Log.e("BasicMessageChannel#" + ((String) yVar.f3284H), "Failed to handle message", e5);
            fVar.a(null);
        }
    }

    @Override // f5.z
    public void u(f5.u uVar) {
        Object obj;
        t tVar = (t) ((t) this.f4559M).f7961j0.f7943L;
        q qVar = tVar.f7946H;
        String str = uVar.f7550b;
        int i6 = uVar.f7549a;
        C1083k c1083k = (C1083k) ((HashMap) qVar.f7943L).get(str);
        if (c1083k != null) {
            ByteBuffer byteBuffer = uVar.f7557i;
            if (byteBuffer != null) {
                obj = c1083k.f8202a.b(byteBuffer);
            } else {
                obj = null;
            }
            C1081j a6 = c1083k.a(tVar.f7948M, i6, obj);
            U2.f fVar = a6.f8175X;
            if (fVar != null) {
                fVar.setLayoutDirection(uVar.f7555g);
                tVar.f7954b0.put(i6, a6);
                return;
            }
            throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
        }
        throw new IllegalStateException("Trying to create a platform view of unregistered type: " + str);
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter v(ILogger iLogger, Object obj) {
        ((b) this.f4559M).e(this, iLogger, obj);
        return this;
    }

    @Override // f5.z
    public void w(int i6) {
        t tVar = (t) this.f4559M;
        if (tVar.s(i6) != null) {
            tVar.f7961j0.w(i6);
        } else {
            ((u) this.f4558L).f7984p0.w(i6);
        }
    }

    @Override // io.sentry.ILogger
    public boolean x(SentryLevel sentryLevel) {
        SentryOptions sentryOptions = (SentryOptions) this.f4558L;
        SentryLevel diagnosticLevel = sentryOptions.getDiagnosticLevel();
        if (sentryLevel == null || !sentryOptions.isDebug() || sentryLevel.ordinal() < diagnosticLevel.ordinal()) {
            return false;
        }
        return true;
    }

    @Override // io.flutter.plugin.platform.m
    public void y() {
        ((u) this.f4558L).y();
        ((t) this.f4559M).y();
    }

    @Override // f5.z
    public void z(v vVar) {
        t tVar = (t) this.f4559M;
        if (tVar.s(vVar.f7558a) != null) {
            tVar.f7961j0.z(vVar);
        } else {
            ((u) this.f4558L).f7984p0.z(vVar);
        }
    }

    public /* synthetic */ a(int i6, boolean z3) {
        this.f4557H = i6;
    }

    /* renamed from: clone, reason: collision with other method in class */
    public Object m0clone() {
        switch (this.f4557H) {
            case 29:
                return new a(29);
            default:
                return super.clone();
        }
    }

    public /* synthetic */ a(Object obj, int i6, Object obj2) {
        this.f4557H = i6;
        this.f4558L = obj;
        this.f4559M = obj2;
    }

    public /* synthetic */ a(Object obj, Object obj2, int i6, boolean z3) {
        this.f4557H = i6;
        this.f4559M = obj;
        this.f4558L = obj2;
    }

    public a(Writer writer, int i6) {
        this.f4557H = 23;
        this.f4558L = new c(writer);
        this.f4559M = new b((char) 0, i6);
    }

    public a(i5.a aVar, C0987j c0987j) {
        this.f4557H = 19;
        this.f4558L = aVar;
        this.f4559M = c0987j;
        c0987j.f7547a = new A2.f(27, this);
    }

    public a(String str, HashMap hashMap) {
        this.f4557H = 24;
        io.sentry.util.a.s("url is required", str);
        try {
            this.f4558L = URI.create(str).toURL();
            this.f4559M = hashMap;
        } catch (MalformedURLException e5) {
            throw new IllegalArgumentException("Failed to compose the Sentry's server URL.", e5);
        }
    }

    public a(Q3.c cVar) {
        this.f4557H = 1;
        this.f4559M = new l();
        this.f4558L = cVar;
    }

    public a(Context context, ILogger iLogger) {
        this.f4557H = 27;
        Context applicationContext = context.getApplicationContext();
        this.f4558L = applicationContext != null ? applicationContext : context;
        this.f4559M = iLogger;
    }

    public a(W0.b bVar) {
        this.f4557H = 0;
        io.sentry.internal.debugmeta.b bVar2 = new io.sentry.internal.debugmeta.b(26);
        this.f4558L = bVar;
        this.f4559M = bVar2;
    }

    public a(int i6) {
        this.f4557H = i6;
        switch (i6) {
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                this.f4558L = new ArrayList();
                return;
            case 29:
                this.f4558L = null;
                this.f4559M = new Object();
                return;
            default:
                this.f4558L = new LongSparseArray();
                this.f4559M = new PriorityQueue();
                return;
        }
    }

    public a(X4.b bVar, int i6) {
        this.f4557H = i6;
        switch (i6) {
            case 10:
                C0989l c0989l = new C0989l(this);
                MethodChannel methodChannel = new MethodChannel(bVar, "flutter/platform", C1017k.f7646a, null);
                this.f4558L = methodChannel;
                methodChannel.b(c0989l);
                return;
            case 11:
                C0960A c0960a = new C0960A(this);
                MethodChannel methodChannel2 = new MethodChannel(bVar, "flutter/platform_views_2", C1025s.f7650a, null);
                this.f4558L = methodChannel2;
                methodChannel2.b(c0960a);
                return;
            case 12:
                x xVar = new x(this);
                MethodChannel methodChannel3 = new MethodChannel(bVar, "flutter/platform_views", C1025s.f7650a, null);
                this.f4558L = methodChannel3;
                methodChannel3.b(xVar);
                return;
            case 13:
            case 14:
            default:
                C0985h c0985h = new C0985h(this);
                MethodChannel methodChannel4 = new MethodChannel(bVar, "flutter/localization", C1017k.f7646a, null);
                this.f4558L = methodChannel4;
                methodChannel4.b(c0985h);
                return;
            case 15:
                C0972M c0972m = new C0972M(this);
                MethodChannel methodChannel5 = new MethodChannel(bVar, "flutter/textinput", C1017k.f7646a, null);
                this.f4558L = methodChannel5;
                methodChannel5.b(c0972m);
                return;
        }
    }

    public a(X4.b bVar, PackageManager packageManager) {
        this.f4557H = 13;
        C0961B c0961b = new C0961B(this);
        this.f4558L = packageManager;
        new MethodChannel(bVar, "flutter/processtext", C1025s.f7650a, null).b(c0961b);
    }

    public a(Context context, int i6) {
        this.f4557H = i6;
        switch (i6) {
            case 8:
                this.f4559M = context;
                String Q6 = Q();
                this.f4558L = Q6;
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                keyStore.load(null);
                if (keyStore.getKey(Q6, null) == null) {
                    Locale locale = Locale.getDefault();
                    try {
                        Y(Locale.ENGLISH);
                        Calendar calendar = Calendar.getInstance();
                        Calendar calendar2 = Calendar.getInstance();
                        calendar2.add(1, 25);
                        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                        keyPairGenerator.initialize(V(calendar, calendar2));
                        keyPairGenerator.generateKeyPair();
                        return;
                    } finally {
                        Y(locale);
                    }
                }
                return;
            default:
                this.f4559M = null;
                this.f4558L = context;
                return;
        }
    }

    public a(InterfaceC1012f interfaceC1012f, String str) {
        this.f4557H = 21;
        this.f4558L = interfaceC1012f;
        this.f4559M = str.isEmpty() ? "" : ".".concat(str);
    }
}
