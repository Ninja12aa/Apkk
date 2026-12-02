package A;

import B.C0006d;
import B.C0016i;
import B.InterfaceC0017i0;
import B.InterfaceC0019j0;
import B.W;
import B.n0;
import B.z0;
import B0.G;
import B0.U;
import B0.Y;
import E1.x;
import H.C;
import H.InterfaceC0078h0;
import H.InterfaceC0080i0;
import H.InterfaceC0113z0;
import H.R0;
import L0.N;
import L0.s;
import L0.t;
import M1.AbstractC0138j;
import M1.E;
import M1.T;
import N2.u;
import O2.J7;
import O3.y;
import V4.M;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.location.Location;
import android.media.Image;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.util.Size;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationResult;
import com.google.android.libraries.barhopper.RecognitionOptions;
import d2.C0906a;
import d2.InterfaceC0907b;
import d3.InterfaceFutureC0908a;
import e3.m;
import g.C0997a;
import g.InterfaceC0998b;
import g5.C1016j;
import g5.C1017k;
import g5.InterfaceC1008b;
import io.flutter.embedding.engine.renderer.l;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.view.k;
import j$.util.concurrent.ConcurrentHashMap;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function2;
import m1.EnumC1396b;
import m1.InterfaceC1395a;
import n.H0;
import p4.C1546a;
import q.InterfaceC1555a;
import q2.C1567k;
import r5.InterfaceC1637a;
import s5.C1686n;
import t2.o;
import t5.AbstractC1729h;
import t5.AbstractC1735n;
import u2.C1811j;
import u2.InterfaceC1812k;
import v2.v;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class j implements InterfaceC0113z0, InterfaceC0017i0, K.c, InterfaceC0998b, InterfaceC0080i0, K.a, N, InterfaceC1812k, b3.e, S5.d, M, b3.f, b3.c, InterfaceC0907b, InterfaceC1008b {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f23H;

    /* renamed from: L, reason: collision with root package name */
    public Object f24L;

    public /* synthetic */ j(int i6, Object obj) {
        this.f23H = i6;
        this.f24L = obj;
    }

    public static z0 R(InterfaceC0019j0 interfaceC0019j0) {
        if (interfaceC0019j0 == null) {
            return null;
        }
        return new z0(interfaceC0019j0, new Size(interfaceC0019j0.getWidth(), interfaceC0019j0.getHeight()), new L.c(new T.i(null, R0.f1215b, interfaceC0019j0.k().d())));
    }

    public static j S(Intent intent) {
        ArrayList arrayList = new ArrayList();
        if (intent.getBooleanExtra("trace-startup", false)) {
            arrayList.add("--trace-startup");
        }
        if (intent.getBooleanExtra("start-paused", false)) {
            arrayList.add("--start-paused");
        }
        int intExtra = intent.getIntExtra("vm-service-port", 0);
        if (intExtra > 0) {
            arrayList.add("--vm-service-port=" + intExtra);
        }
        if (intent.getBooleanExtra("disable-service-auth-codes", false)) {
            arrayList.add("--disable-service-auth-codes");
        }
        if (intent.getBooleanExtra("endless-trace-buffer", false)) {
            arrayList.add("--endless-trace-buffer");
        }
        if (intent.getBooleanExtra("use-test-fonts", false)) {
            arrayList.add("--use-test-fonts");
        }
        if (intent.getBooleanExtra("enable-dart-profiling", false)) {
            arrayList.add("--enable-dart-profiling");
        }
        if (intent.getBooleanExtra("profile-startup", false)) {
            arrayList.add("--profile-startup");
        }
        if (intent.getBooleanExtra("enable-software-rendering", false)) {
            arrayList.add("--enable-software-rendering");
        }
        if (intent.getBooleanExtra("skia-deterministic-rendering", false)) {
            arrayList.add("--skia-deterministic-rendering");
        }
        if (intent.getBooleanExtra("trace-skia", false)) {
            arrayList.add("--trace-skia");
        }
        String stringExtra = intent.getStringExtra("trace-skia-allowlist");
        if (stringExtra != null) {
            arrayList.add("--trace-skia-allowlist=".concat(stringExtra));
        }
        if (intent.getBooleanExtra("trace-systrace", false)) {
            arrayList.add("--trace-systrace");
        }
        if (intent.hasExtra("trace-to-file")) {
            arrayList.add("--trace-to-file=" + intent.getStringExtra("trace-to-file"));
        }
        if (intent.hasExtra("profile-microtasks")) {
            arrayList.add("--profile-microtasks");
        }
        if (intent.hasExtra("enable-impeller")) {
            if (intent.getBooleanExtra("enable-impeller", false)) {
                arrayList.add("--enable-impeller=true");
            } else {
                arrayList.add("--enable-impeller=false");
            }
        }
        if (intent.getBooleanExtra("enable-vulkan-validation", false)) {
            arrayList.add("--enable-vulkan-validation");
        }
        if (intent.hasExtra("enable-hcpp-and-surface-control")) {
            if (intent.getBooleanExtra("enable-hcpp-and-surface-control", false)) {
                arrayList.add("--enable-hcpp-and-surface-control=true");
            } else {
                arrayList.add("--enable-hcpp-and-surface-control=false");
            }
        }
        if (intent.getBooleanExtra("dump-skp-on-shader-compilation", false)) {
            arrayList.add("--dump-skp-on-shader-compilation");
        }
        if (intent.getBooleanExtra("cache-sksl", false)) {
            arrayList.add("--cache-sksl");
        }
        if (intent.getBooleanExtra("purge-persistent-cache", false)) {
            arrayList.add("--purge-persistent-cache");
        }
        if (intent.getBooleanExtra("verbose-logging", false)) {
            arrayList.add("--verbose-logging");
        }
        if (intent.hasExtra("dart-flags")) {
            arrayList.add("--dart-flags=" + intent.getStringExtra("dart-flags"));
        }
        j jVar = new j(21, false);
        jVar.f24L = new HashSet(arrayList);
        return jVar;
    }

    public static ArrayList T(NetworkCapabilities networkCapabilities) {
        ArrayList arrayList = new ArrayList();
        if (networkCapabilities != null && networkCapabilities.hasCapability(12)) {
            if (networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(5)) {
                arrayList.add("wifi");
            }
            if (networkCapabilities.hasTransport(3)) {
                arrayList.add("ethernet");
            }
            if (networkCapabilities.hasTransport(4)) {
                arrayList.add("vpn");
            }
            if (networkCapabilities.hasTransport(0)) {
                arrayList.add("mobile");
            }
            if (networkCapabilities.hasTransport(2)) {
                arrayList.add("bluetooth");
            }
            if (arrayList.isEmpty() && networkCapabilities.hasCapability(12)) {
                arrayList.add("other");
            }
            if (arrayList.isEmpty()) {
                arrayList.add("none");
            }
            return arrayList;
        }
        arrayList.add("none");
        return arrayList;
    }

    public static int V(int i6, int i7) {
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < i6; i10++) {
            i8++;
            if (i8 == i7) {
                i9++;
                i8 = 0;
            } else if (i8 > i7) {
                i9++;
                i8 = 1;
            }
        }
        if (i8 + 1 > i7) {
            return i9 + 1;
        }
        return i9;
    }

    @Override // b3.c
    public void B() {
        ((CountDownLatch) this.f24L).countDown();
    }

    @Override // K.c
    public void C(Throwable th) {
        ((W) this.f24L).close();
    }

    @Override // H.InterfaceC0080i0
    public void E() {
        ((C0006d) this.f24L).E();
    }

    @Override // u2.InterfaceC1812k
    public void G(Object obj) {
        Location location;
        n1.c cVar = (n1.c) obj;
        LocationResult locationResult = (LocationResult) this.f24L;
        synchronized (cVar) {
            if (cVar.f12113c.f12122h == null) {
                Log.e("FlutterGeolocator", "LocationCallback was called with empty locationResult or no positionChangedCallback was registered.");
                n1.e eVar = cVar.f12113c;
                L2.a aVar = eVar.f12117c;
                n1.c cVar2 = eVar.f12116b;
                aVar.getClass();
                String simpleName = n1.c.class.getSimpleName();
                v.h("Listener must not be null", cVar2);
                v.e(simpleName, "Listener type must not be empty");
                aVar.b(new C1811j(simpleName, cVar2), 2418).k(J.a.f1506M, u.f2245L);
                InterfaceC1395a interfaceC1395a = cVar.f12113c.f12121g;
                if (interfaceC1395a != null) {
                    interfaceC1395a.b(EnumC1396b.errorWhileAcquiringPosition);
                }
                return;
            }
            List list = locationResult.f6937H;
            int size = list.size();
            if (size == 0) {
                location = null;
            } else {
                location = (Location) list.get(size - 1);
            }
            if (location == null) {
                return;
            }
            if (location.getExtras() == null) {
                location.setExtras(Bundle.EMPTY);
            }
            if (cVar.f12111a != null) {
                location.getExtras().putBoolean("geolocator_use_mslAltitude", cVar.f12111a.f12140d);
            }
            cVar.f12113c.f12118d.a(location);
            cVar.f12113c.f12122h.a(location);
        }
    }

    @Override // V4.M
    public void H() {
        V4.N n6 = (V4.N) this.f24L;
        l lVar = n6.f4689b;
        if (lVar != null) {
            lVar.a(n6.f4691d);
        }
    }

    @Override // L0.N
    public View I(int i6) {
        return ((s) this.f24L).o(i6);
    }

    @Override // L0.N
    public int J() {
        return ((s) this.f24L).u();
    }

    @Override // g5.InterfaceC1008b
    public void K(Object obj, V0.a aVar) {
        m mVar = (m) this.f24L;
        if (((io.flutter.plugin.editing.a) mVar.f7336L) == null) {
            aVar.K(null);
            return;
        }
        HashMap hashMap = (HashMap) obj;
        String str = (String) hashMap.get("type");
        HashMap hashMap2 = (HashMap) hashMap.get("data");
        str.getClass();
        char c6 = 65535;
        switch (str.hashCode()) {
            case -1140076541:
                if (str.equals("tooltip")) {
                    c6 = 0;
                    break;
                }
                break;
            case -649620375:
                if (str.equals("announce")) {
                    c6 = 1;
                    break;
                }
                break;
            case 114595:
                if (str.equals("tap")) {
                    c6 = 2;
                    break;
                }
                break;
            case 97604824:
                if (str.equals("focus")) {
                    c6 = 3;
                    break;
                }
                break;
            case 114203431:
                if (str.equals("longPress")) {
                    c6 = 4;
                    break;
                }
                break;
        }
        switch (c6) {
            case 0:
                String str2 = (String) hashMap2.get("message");
                if (str2 != null) {
                    k kVar = (k) ((io.flutter.plugin.editing.a) mVar.f7336L).f7823L;
                    if (Build.VERSION.SDK_INT < 28) {
                        AccessibilityEvent e5 = kVar.e(0, 32);
                        e5.getText().add(str2);
                        kVar.i(e5);
                        break;
                    }
                }
                break;
            case 1:
                String str3 = (String) hashMap2.get("message");
                if (str3 != null) {
                    io.flutter.plugin.editing.a aVar2 = (io.flutter.plugin.editing.a) mVar.f7336L;
                    if (Build.VERSION.SDK_INT >= 36) {
                        aVar2.getClass();
                        Log.w("AccessibilityBridge", "Using AnnounceSemanticsEvent for accessibility is deprecated on Android. Migrate to using semantic properties for a more robust and accessible user experience.\nFlutter: If you are unsure why you are seeing this bug, it might be because you are using a widget that calls this method. See https://github.com/flutter/flutter/issues/165510 for more details.\nAndroid documentation: https://developer.android.com/reference/android/view/View#announceForAccessibility(java.lang.CharSequence)");
                    }
                    ((k) aVar2.f7823L).f8428a.announceForAccessibility(str3);
                    break;
                }
                break;
            case 2:
                Integer num = (Integer) hashMap.get("nodeId");
                if (num != null) {
                    ((k) ((io.flutter.plugin.editing.a) mVar.f7336L).f7823L).h(num.intValue(), 1);
                    break;
                }
                break;
            case 3:
                Integer num2 = (Integer) hashMap.get("nodeId");
                if (num2 != null) {
                    ((k) ((io.flutter.plugin.editing.a) mVar.f7336L).f7823L).h(num2.intValue(), 8);
                    break;
                }
                break;
            case 4:
                Integer num3 = (Integer) hashMap.get("nodeId");
                if (num3 != null) {
                    ((k) ((io.flutter.plugin.editing.a) mVar.f7336L).f7823L).h(num3.intValue(), 2);
                    break;
                }
                break;
        }
        aVar.K(null);
    }

    @Override // H.InterfaceC0080i0
    public int L() {
        return ((C0006d) this.f24L).L();
    }

    @Override // L0.N
    public int M(View view) {
        return view.getBottom() + ((t) view.getLayoutParams()).f1857a.bottom + ((ViewGroup.MarginLayoutParams) ((t) view.getLayoutParams())).bottomMargin;
    }

    @Override // V4.M
    public void N(l lVar) {
        V4.N n6 = (V4.N) this.f24L;
        l lVar2 = n6.f4689b;
        if (lVar2 != null) {
            lVar2.g(n6.f4691d);
        }
        n6.f4689b = lVar;
    }

    @Override // H.InterfaceC0080i0
    public InterfaceC0019j0 O() {
        return R(((C0006d) this.f24L).O());
    }

    @Override // b3.e
    public void P(Exception exc) {
        switch (this.f23H) {
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                Q2.i iVar = (Q2.i) this.f24L;
                if (exc instanceof o) {
                    iVar.h(new Status(1, null, null, null));
                    return;
                } else {
                    iVar.h(new Status(3, null, null, null));
                    return;
                }
            default:
                ((CountDownLatch) this.f24L).countDown();
                return;
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [H.i, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [b2.j, java.lang.Object] */
    public b2.j Q() {
        Context context = (Context) this.f24L;
        if (context != null) {
            ?? obj = new Object();
            obj.f6209H = C0906a.a(b2.m.f6217a);
            d2.c cVar = new d2.c(context);
            obj.f6210L = cVar;
            obj.f6211M = C0906a.a(new V0.a(cVar, 6, new j(25, cVar)));
            d2.c cVar2 = obj.f6210L;
            obj.f6212Q = new Q3.c(28, cVar2);
            InterfaceC1637a a6 = C0906a.a(new V0.a(obj.f6212Q, 18, C0906a.a(new j(29, cVar2))));
            obj.f6213X = a6;
            Object obj2 = new Object();
            d2.c cVar3 = obj.f6210L;
            m mVar = new m(cVar3, a6, obj2, 7);
            InterfaceC1637a interfaceC1637a = obj.f6209H;
            InterfaceC1637a interfaceC1637a2 = obj.f6211M;
            ?? obj3 = new Object();
            obj3.f1326H = interfaceC1637a;
            obj3.f1327L = interfaceC1637a2;
            obj3.f1328M = mVar;
            obj3.f1329Q = a6;
            obj3.f1330X = a6;
            obj.f6214Y = C0906a.a(new C1567k((Object) obj3, new H0(cVar3, interfaceC1637a2, a6, mVar, interfaceC1637a, a6, a6), new y(interfaceC1637a, a6, mVar, a6), 26));
            return obj;
        }
        throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
    }

    public F.e U(n0 n0Var, ArrayList arrayList, int i6, List list) {
        if (i6 >= arrayList.size()) {
            Set set = (Set) n0Var.f277f;
            G5.i.f("<this>", set);
            G5.i.f("elements", list);
            LinkedHashSet linkedHashSet = new LinkedHashSet(t5.s.c(set.size() + list.size()));
            linkedHashSet.addAll(set);
            AbstractC1735n.h(list, linkedHashSet);
            x.a("DefaultFeatureGroupResolver", "getFeatureListResolvedByPriority: features = " + linkedHashSet + ", useCases = " + ((List) n0Var.f275d));
            C c6 = (C) this.f24L;
            D.c cVar = new D.c(linkedHashSet);
            Iterator it = linkedHashSet.iterator();
            while (true) {
                if (it.hasNext()) {
                    C.c cVar2 = (C.c) it.next();
                    if (!cVar2.b(n0Var, c6)) {
                        x.a("CameraInfoInternal", cVar2 + " is not supported.");
                        break;
                    }
                } else {
                    try {
                        O2.H0.a(c6, n0Var, cVar);
                        return new F.a(new D.c(linkedHashSet));
                    } catch (L.e | IllegalArgumentException e5) {
                        x.b("CameraInfoInternal", "CameraInfoInternal.isResolvedFeatureGroupSupported failed", e5);
                        return F.b.f929a;
                    }
                }
            }
        } else {
            int i7 = i6 + 1;
            F.e U6 = U(n0Var, arrayList, i7, AbstractC1729h.u(list, arrayList.get(i6)));
            if (U6 instanceof F.a) {
                return U6;
            }
            return U(n0Var, arrayList, i7, list);
        }
    }

    public void W() {
        ((G) this.f24L).f402Y.Q();
    }

    public String[] X() {
        HashSet hashSet = (HashSet) this.f24L;
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    @Override // H.InterfaceC0080i0
    public InterfaceC0019j0 acquireLatestImage() {
        return R(((C0006d) this.f24L).acquireLatestImage());
    }

    @Override // K.a
    public InterfaceFutureC0908a apply(Object obj) {
        return K.i.c(((InterfaceC1555a) this.f24L).apply(obj));
    }

    @Override // K.c, b3.f
    public void c(Object obj) {
        switch (this.f23H) {
            case 2:
                return;
            default:
                ((CountDownLatch) this.f24L).countDown();
                return;
        }
    }

    @Override // H.InterfaceC0080i0
    public void close() {
        ((C0006d) this.f24L).close();
    }

    public boolean equals(Object obj) {
        switch (this.f23H) {
            case 3:
                return ((C0016i) this.f24L).equals(obj);
            default:
                return super.equals(obj);
        }
    }

    @Override // r5.InterfaceC1637a
    public Object get() {
        switch (this.f23H) {
            case 25:
                return new C1567k((Context) ((d2.c) this.f24L).f7132H, new F3.f(12), new C1546a(11), 27);
            default:
                String packageName = ((Context) ((InterfaceC1637a) this.f24L).get()).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
        }
    }

    @Override // H.InterfaceC0080i0
    public int getHeight() {
        return ((C0006d) this.f24L).getHeight();
    }

    @Override // H.InterfaceC0080i0
    public Surface getSurface() {
        return ((C0006d) this.f24L).getSurface();
    }

    @Override // H.InterfaceC0080i0
    public int getWidth() {
        return ((C0006d) this.f24L).getWidth();
    }

    public int hashCode() {
        switch (this.f23H) {
            case 3:
                return ((C0016i) this.f24L).hashCode();
            default:
                return super.hashCode();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r7v4, types: [x5.g, kotlin.jvm.functions.Function2] */
    @Override // S5.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object k(S5.e eVar, v5.e eVar2) {
        S5.a aVar;
        int i6;
        Throwable th;
        T5.k kVar;
        if (eVar2 instanceof S5.a) {
            aVar = (S5.a) eVar2;
            int i7 = aVar.f4083Z;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                aVar.f4083Z = i7 - Integer.MIN_VALUE;
                Object obj = aVar.f4081X;
                EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                i6 = aVar.f4083Z;
                C1686n c1686n = C1686n.f12852a;
                if (i6 == 0) {
                    if (i6 == 1) {
                        kVar = aVar.f4080Q;
                        try {
                            J7.b(obj);
                        } catch (Throwable th2) {
                            th = th2;
                            kVar.j();
                            throw th;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    J7.b(obj);
                    v5.j jVar = aVar.f14082L;
                    G5.i.c(jVar);
                    T5.k kVar2 = new T5.k(eVar, jVar);
                    try {
                        aVar.f4080Q = kVar2;
                        aVar.f4083Z = 1;
                        Object invoke = ((AbstractC1907g) this.f24L).invoke(kVar2, aVar);
                        if (invoke != enumC1877a) {
                            invoke = c1686n;
                        }
                        if (invoke == enumC1877a) {
                            return enumC1877a;
                        }
                        kVar = kVar2;
                    } catch (Throwable th3) {
                        th = th3;
                        kVar = kVar2;
                        kVar.j();
                        throw th;
                    }
                }
                kVar.j();
                return c1686n;
            }
        }
        aVar = new S5.a(this, eVar2);
        Object obj2 = aVar.f4081X;
        EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
        i6 = aVar.f4083Z;
        C1686n c1686n2 = C1686n.f12852a;
        if (i6 == 0) {
        }
        kVar.j();
        return c1686n2;
    }

    @Override // g.InterfaceC0998b
    public void p(Object obj) {
        C0997a c0997a = (C0997a) obj;
        Y y2 = (Y) this.f24L;
        U u6 = (U) y2.f444E.pollFirst();
        if (u6 == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = u6.f435H;
        int i6 = u6.f436L;
        B0.C r6 = y2.f457c.r(str);
        if (r6 == null) {
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
            return;
        }
        r6.x(i6, c0997a.f7579H, c0997a.f7580L);
    }

    @Override // B.InterfaceC0017i0
    public int q() {
        return ((Image.Plane) this.f24L).getRowStride();
    }

    @Override // L0.N
    public int r() {
        s sVar = (s) this.f24L;
        return sVar.f1856g - sVar.r();
    }

    @Override // H.InterfaceC0080i0
    public void s(InterfaceC0078h0 interfaceC0078h0, Executor executor) {
        ((C0006d) this.f24L).s(new h(this, 4, interfaceC0078h0), executor);
    }

    @Override // B.InterfaceC0017i0
    public int t() {
        return ((Image.Plane) this.f24L).getPixelStride();
    }

    public String toString() {
        switch (this.f23H) {
            case 3:
                return ((C0016i) this.f24L).toString();
            default:
                return super.toString();
        }
    }

    @Override // V4.M
    public void v() {
        V4.N n6 = (V4.N) this.f24L;
        n6.f4688a.setAlpha(0.0f);
        l lVar = n6.f4689b;
        if (lVar != null) {
            lVar.g(n6.f4691d);
        }
        n6.f4689b = null;
    }

    @Override // H.InterfaceC0080i0
    public int w() {
        return ((C0006d) this.f24L).w();
    }

    @Override // H.InterfaceC0113z0
    public H.U x() {
        return (H.U) this.f24L;
    }

    @Override // L0.N
    public int y(View view) {
        return (view.getTop() - ((t) view.getLayoutParams()).f1857a.top) - ((ViewGroup.MarginLayoutParams) ((t) view.getLayoutParams())).topMargin;
    }

    @Override // B.InterfaceC0017i0
    public ByteBuffer z() {
        return ((Image.Plane) this.f24L).getBuffer();
    }

    public /* synthetic */ j(int i6, boolean z3) {
        this.f23H = i6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [io.flutter.plugin.common.d, java.lang.Object] */
    public j(X4.b bVar, int i6) {
        this.f23H = i6;
        switch (i6) {
            case 28:
                this.f24L = new y((Object) bVar, "flutter/system", (Object) C1016j.f7645a, (Object) null);
                return;
            default:
                ?? obj = new Object();
                MethodChannel methodChannel = new MethodChannel(bVar, "flutter/navigation", C1017k.f7646a, null);
                this.f24L = methodChannel;
                methodChannel.b(obj);
                return;
        }
    }

    public j(String str, Bundle bundle) {
        Uri a6;
        this.f23H = 12;
        bundle = bundle == null ? new Bundle() : bundle;
        E[] values = E.values();
        ArrayList arrayList = new ArrayList(values.length);
        for (E e5 : values) {
            arrayList.add(e5.a());
        }
        if (arrayList.contains(str)) {
            t1.s sVar = t1.s.f12996a;
            a6 = T.a(String.format("%s", Arrays.copyOf(new Object[]{"fb.gg"}, 1)), "/dialog/".concat(str), bundle);
        } else {
            a6 = T.a(AbstractC0138j.d(), t1.s.d() + "/dialog/" + str, bundle);
        }
        this.f24L = a6;
    }

    public j(Size size, Rect rect, int i6) {
        this.f23H = 3;
        this.f24L = new C0016i(size, rect, i6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j(Function2 function2) {
        this.f23H = 17;
        this.f24L = (AbstractC1907g) function2;
    }

    public j(int i6) {
        this.f23H = i6;
        switch (i6) {
            case 13:
                this.f24L = new ConcurrentHashMap();
                return;
            case 22:
                this.f24L = new LinkedHashMap(0, 0.75f, true);
                return;
            case 24:
                this.f24L = new CountDownLatch(1);
                return;
            default:
                this.f24L = new SparseIntArray();
                return;
        }
    }
}
