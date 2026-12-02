package u;

import B.E0;
import H.A0;
import H.B0;
import H.C0075g;
import H.C0086l0;
import H.C0090n0;
import H.C0094p0;
import H.C0099s0;
import H.C0111y0;
import H.G0;
import H.InterfaceC0104v;
import H.R0;
import H.T0;
import H.W0;
import O2.AbstractC0161a6;
import O2.M0;
import O2.O0;
import P2.AbstractC0504n;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.ArrayMap;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.UseTorchAsFlashQuirk;
import d3.InterfaceFutureC0908a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p2.C1540b;
import s0.C1643a;
import t.C1688a;
import y.C1908a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1752l implements H.B {

    /* renamed from: b, reason: collision with root package name */
    public final C1750j f13289b;

    /* renamed from: c, reason: collision with root package name */
    public final J.i f13290c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f13291d = new Object();

    /* renamed from: e, reason: collision with root package name */
    public final v.i f13292e;

    /* renamed from: f, reason: collision with root package name */
    public final io.flutter.plugins.googlemaps.r f13293f;

    /* renamed from: g, reason: collision with root package name */
    public final B0 f13294g;

    /* renamed from: h, reason: collision with root package name */
    public final Z f13295h;

    /* renamed from: i, reason: collision with root package name */
    public final x0 f13296i;
    public final s0 j;

    /* renamed from: k, reason: collision with root package name */
    public final R4.s f13297k;

    /* renamed from: l, reason: collision with root package name */
    public final R4.s f13298l;

    /* renamed from: m, reason: collision with root package name */
    public final C1540b f13299m;

    /* renamed from: n, reason: collision with root package name */
    public final A.e f13300n;

    /* renamed from: o, reason: collision with root package name */
    public final io.sentry.util.g f13301o;

    /* renamed from: p, reason: collision with root package name */
    public final C1643a f13302p;

    /* renamed from: q, reason: collision with root package name */
    public int f13303q;

    /* renamed from: r, reason: collision with root package name */
    public volatile int f13304r;

    /* renamed from: s, reason: collision with root package name */
    public volatile int f13305s;

    /* renamed from: t, reason: collision with root package name */
    public volatile int f13306t;

    /* renamed from: u, reason: collision with root package name */
    public final C1908a f13307u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f13308v;

    /* renamed from: w, reason: collision with root package name */
    public final AtomicLong f13309w;

    /* renamed from: x, reason: collision with root package name */
    public int f13310x;

    /* renamed from: y, reason: collision with root package name */
    public long f13311y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [H.A0, H.B0] */
    /* JADX WARN: Type inference failed for: r0v6, types: [u.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [u.i, H.n, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4, types: [R4.s, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v8, types: [io.sentry.util.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v5, types: [R4.s, java.lang.Object] */
    public C1752l(v.i iVar, J.c cVar, J.i iVar2, io.flutter.plugins.googlemaps.r rVar, C0111y0 c0111y0) {
        ?? a02 = new A0();
        this.f13294g = a02;
        this.f13303q = 0;
        this.f13304r = 0;
        this.f13306t = 2;
        this.f13308v = true;
        this.f13309w = new AtomicLong(0L);
        this.f13310x = 1;
        this.f13311y = 0L;
        ?? obj = new Object();
        obj.f13255a = new HashSet();
        obj.f13256b = new ArrayMap();
        this.f13292e = iVar;
        this.f13293f = rVar;
        this.f13290c = iVar2;
        this.f13302p = new C1643a(iVar2);
        C1750j c1750j = new C1750j(iVar2);
        this.f13289b = c1750j;
        a02.f1134b.f325H = this.f13310x;
        a02.f1134b.b(new O(c1750j));
        a02.f1134b.b(obj);
        ?? obj2 = new Object();
        obj2.f3989a = false;
        obj2.f3990b = new C0086l0();
        this.f13298l = obj2;
        this.f13295h = new Z(this, cVar, iVar2, c0111y0);
        this.f13296i = new x0(this, iVar, iVar2);
        this.j = new s0(this, iVar, iVar2);
        this.f13305s = iVar.b();
        ?? obj3 = new Object();
        new AtomicInteger(-1);
        obj3.f3990b = new Object();
        boolean a6 = R4.s.a(iVar);
        new androidx.lifecycle.B(-1);
        ?? obj4 = new Object();
        if (a6) {
            l(obj4);
        }
        this.f13297k = obj3;
        this.f13299m = new C1540b(iVar, iVar2);
        this.f13307u = new C1908a(c0111y0, 0);
        this.f13300n = new A.e(this, iVar2);
        ?? obj5 = new Object();
        Integer num = (Integer) iVar.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        if (num != null) {
            num.intValue();
        }
        c0111y0.a(UseTorchAsFlashQuirk.class);
        AbstractC0504n.a(new io.sentry.android.core.Z(24, iVar));
        this.f13301o = obj5;
    }

    public static int p(v.i iVar, int i6) {
        int[] iArr = (int[]) iVar.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (s(iArr, i6)) {
            return i6;
        }
        if (!s(iArr, 1)) {
            return 0;
        }
        return 1;
    }

    public static boolean s(int[] iArr, int i6) {
        for (int i7 : iArr) {
            if (i6 == i7) {
                return true;
            }
        }
        return false;
    }

    public static boolean t(TotalCaptureResult totalCaptureResult, long j) {
        Long l4;
        if (totalCaptureResult.getRequest() != null) {
            Object tag = totalCaptureResult.getRequest().getTag();
            if ((tag instanceof R0) && (l4 = (Long) ((R0) tag).f1216a.get("CameraControlSessionUpdateId")) != null && l4.longValue() >= j) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // H.B
    public final H.U b() {
        A.j jVar;
        A.e eVar = this.f13300n;
        synchronized (eVar.f14e) {
            B.M m6 = eVar.f15f;
            m6.getClass();
            jVar = new A.j(0, C0099s0.c(m6.f159b));
        }
        return jVar;
    }

    @Override // H.B
    public final void c(H.U u6) {
        A.e eVar = this.f13300n;
        A.j c6 = A.i.d(u6).c();
        synchronized (eVar.f14e) {
            B.M m6 = eVar.f15f;
            m6.getClass();
            H.T t6 = H.T.OPTIONAL;
            for (C0075g c0075g : c6.e()) {
                m6.f159b.q(c0075g, t6, c6.b(c0075g));
            }
        }
        K.i.d(AbstractC0161a6.a(new A.a(eVar, 0))).a(new E1.c(13), O0.a());
    }

    @Override // H.B
    public final InterfaceFutureC0908a d(float f2) {
        InterfaceFutureC0908a kVar;
        L.a e5;
        if (!r()) {
            return new K.k(1, new Exception("Camera is not active."));
        }
        x0 x0Var = this.f13296i;
        synchronized (x0Var.f13408c) {
            try {
                x0Var.f13408c.e(f2);
                e5 = L.a.e(x0Var.f13408c);
            } catch (IllegalArgumentException e6) {
                kVar = new K.k(1, e6);
            }
        }
        x0Var.c(e5);
        kVar = AbstractC0161a6.a(new u0(x0Var, e5, 1));
        return K.i.d(kVar);
    }

    @Override // H.B
    public final void e() {
        A.e eVar = this.f13300n;
        synchronized (eVar.f14e) {
            eVar.f15f = new B.M(3);
        }
        K.i.d(AbstractC0161a6.a(new A.a(eVar, 1))).a(new E1.c(13), O0.a());
    }

    @Override // H.B
    public final InterfaceFutureC0908a f(B.G g6) {
        if (!r()) {
            return new K.k(1, new Exception("Camera is not active."));
        }
        try {
            if (!((Boolean) AbstractC0161a6.a(new C1746f(this, 1)).f5390L.get()).booleanValue()) {
                return new K.k(1, new Exception("Repeating request is not available possibly because it's disable for the ImageCapture."));
            }
            Z z3 = this.f13295h;
            z3.getClass();
            return K.i.d(AbstractC0161a6.a(new A.h(z3, 29, g6)));
        } catch (InterruptedException | ExecutionException e5) {
            throw new RuntimeException("Unable to check if repeating request is available.", e5);
        }
    }

    @Override // H.B
    public final InterfaceFutureC0908a g(float f2) {
        InterfaceFutureC0908a kVar;
        L.a e5;
        if (!r()) {
            return new K.k(1, new Exception("Camera is not active."));
        }
        x0 x0Var = this.f13296i;
        synchronized (x0Var.f13408c) {
            try {
                x0Var.f13408c.f(f2);
                e5 = L.a.e(x0Var.f13408c);
            } catch (IllegalArgumentException e6) {
                kVar = new K.k(1, e6);
            }
        }
        x0Var.c(e5);
        kVar = AbstractC0161a6.a(new u0(x0Var, e5, 0));
        return K.i.d(kVar);
    }

    @Override // H.B
    public final void h(B0 b02) {
        StreamConfigurationMap streamConfigurationMap;
        int i6;
        HashMap hashMap;
        StreamConfigurationMap streamConfigurationMap2;
        int[] validOutputFormatsForInput;
        B.w0 w0Var = b02.f1134b;
        C1540b c1540b = this.f13299m;
        J.i iVar = (J.i) c1540b.f12354e;
        v.i iVar2 = (v.i) c1540b.f12353d;
        c1540b.b();
        if (c1540b.f12350a) {
            w0Var.f325H = 1;
            return;
        }
        if (c1540b.f12352c) {
            w0Var.f325H = 1;
            return;
        }
        try {
            streamConfigurationMap = (StreamConfigurationMap) iVar2.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        } catch (AssertionError e5) {
            E1.x.c("ZslControlImpl", "Failed to retrieve StreamConfigurationMap, error = " + e5.getMessage());
            streamConfigurationMap = null;
        }
        if (streamConfigurationMap == null || streamConfigurationMap.getInputFormats() == null) {
            i6 = 0;
            hashMap = new HashMap();
        } else {
            hashMap = new HashMap();
            for (int i7 : streamConfigurationMap.getInputFormats()) {
                Size[] inputSizes = streamConfigurationMap.getInputSizes(i7);
                if (inputSizes != null) {
                    Arrays.sort(inputSizes, new I.c(true));
                    hashMap.put(Integer.valueOf(i7), inputSizes[0]);
                }
            }
            i6 = 0;
        }
        if (c1540b.f12351b && !hashMap.isEmpty() && hashMap.containsKey(34) && (streamConfigurationMap2 = (StreamConfigurationMap) iVar2.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)) != null && (validOutputFormatsForInput = streamConfigurationMap2.getValidOutputFormatsForInput(34)) != null) {
            int length = validOutputFormatsForInput.length;
            for (int i8 = i6; i8 < length; i8++) {
                if (validOutputFormatsForInput[i8] == 256) {
                    Size size = (Size) hashMap.get(34);
                    B.p0 p0Var = new B.p0(size.getWidth(), size.getHeight(), 34, 9);
                    B.w0 w0Var2 = new B.w0(p0Var);
                    Surface surface = w0Var2.getSurface();
                    Objects.requireNonNull(surface);
                    E0 e02 = new E0(surface, new Size(w0Var2.getWidth(), w0Var2.getHeight()), 34);
                    io.sentry.util.q qVar = new io.sentry.util.q(iVar);
                    c1540b.f12356g = w0Var2;
                    c1540b.f12357h = e02;
                    c1540b.f12358i = qVar;
                    w0Var2.s(new io.sentry.android.core.Z(26, c1540b), O0.c());
                    K.i.d(e02.f1260e).a(new RunnableC1758s(w0Var2, 2, qVar), iVar);
                    b02.b(e02, B.E.f107d, -1);
                    B.o0 o0Var = p0Var.f283L;
                    w0Var.b(o0Var);
                    ArrayList arrayList = b02.f1137e;
                    if (!arrayList.contains(o0Var)) {
                        arrayList.add(o0Var);
                    }
                    J j = new J(2, qVar);
                    ArrayList arrayList2 = b02.f1136d;
                    if (!arrayList2.contains(j)) {
                        arrayList2.add(j);
                    }
                    b02.f1139g = new InputConfiguration(w0Var2.getWidth(), w0Var2.getHeight(), w0Var2.w());
                    return;
                }
            }
        }
        w0Var.f325H = 1;
    }

    @Override // H.B
    public final void i(int i6) {
        if (!r()) {
            E1.x.m("Camera2CameraControlImp", "Camera is not active.");
            return;
        }
        this.f13306t = i6;
        E1.x.a("Camera2CameraControlImp", "setFlashMode: mFlashMode = " + this.f13306t);
        C1540b c1540b = this.f13299m;
        if (this.f13306t != 1) {
            int i7 = this.f13306t;
        }
        c1540b.getClass();
        K.i.d(AbstractC0161a6.a(new C1746f(this, 0)));
    }

    @Override // H.B
    public final void j() {
        this.f13299m.b();
    }

    @Override // H.B
    public final InterfaceFutureC0908a k(final boolean z3) {
        InterfaceFutureC0908a a6;
        if (!r()) {
            return new K.k(1, new Exception("Camera is not active."));
        }
        final s0 s0Var = this.j;
        if (!s0Var.f13381d) {
            E1.x.a("TorchControl", "Unable to enableTorch due to there is no flash unit.");
            a6 = new K.k(1, new IllegalStateException("No flash unit"));
        } else {
            s0Var.a(z3 ? 1 : 0);
            final int i6 = z3 ? 1 : 0;
            a6 = AbstractC0161a6.a(new a0.k() { // from class: u.q0
                @Override // a0.k
                public final Object d(a0.i iVar) {
                    s0 s0Var2 = s0.this;
                    s0Var2.f13382e.execute(new J0.a(s0Var2, iVar, i6, 5));
                    return "enableTorch: " + z3;
                }
            });
        }
        return K.i.d(a6);
    }

    public final void l(InterfaceC1751k interfaceC1751k) {
        ((HashSet) this.f13289b.f13258b).add(interfaceC1751k);
    }

    public final void m() {
        synchronized (this.f13291d) {
            try {
                int i6 = this.f13303q;
                if (i6 != 0) {
                    this.f13303q = i6 - 1;
                } else {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n(int i6) {
        this.f13304r = i6;
        if (i6 == 0) {
            B.w0 w0Var = new B.w0();
            w0Var.f325H = this.f13310x;
            w0Var.f326L = true;
            C0090n0 k6 = C0090n0.k();
            CaptureRequest.Key key = CaptureRequest.CONTROL_AE_MODE;
            k6.r(C1688a.Y(key), Integer.valueOf(p(this.f13292e, 1)));
            k6.r(C1688a.Y(CaptureRequest.FLASH_MODE), 0);
            w0Var.c(new A.j(0, C0099s0.c(k6)));
            w(Collections.singletonList(w0Var.d()));
        }
        x();
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00a9, code lost:
    
        if (r4 != 2) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final G0 o() {
        int i6;
        int i7;
        int[] iArr;
        R4.s sVar;
        CaptureRequest.Key key;
        CaptureRequest.Key key2;
        B0 b02 = this.f13294g;
        b02.f1134b.f325H = this.f13310x;
        B.M m6 = new B.M(3);
        CaptureRequest.Key key3 = CaptureRequest.CONTROL_MODE;
        int i8 = 1;
        H.T t6 = H.T.REQUIRED;
        m6.c(key3, 1, t6);
        Z z3 = this.f13295h;
        int i9 = 3;
        if (z3.f13189g) {
            i6 = 1;
        } else if (z3.f13194m != 3) {
            i6 = 4;
        } else {
            i6 = 3;
        }
        m6.c(CaptureRequest.CONTROL_AF_MODE, Integer.valueOf(z3.f13183a.q(i6)), t6);
        MeteringRectangle[] meteringRectangleArr = z3.f13196o;
        if (meteringRectangleArr.length != 0) {
            m6.c(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr, t6);
        }
        MeteringRectangle[] meteringRectangleArr2 = z3.f13197p;
        if (meteringRectangleArr2.length != 0) {
            m6.c(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr2, t6);
        }
        MeteringRectangle[] meteringRectangleArr3 = z3.f13198q;
        if (meteringRectangleArr3.length != 0) {
            m6.c(CaptureRequest.CONTROL_AWB_REGIONS, meteringRectangleArr3, t6);
        }
        this.f13296i.f13410e.h(m6);
        if (this.f13295h.f13200s) {
            i7 = 5;
        } else {
            i7 = 1;
        }
        if (this.f13304r != 0) {
            m6.c(CaptureRequest.FLASH_MODE, 2, t6);
            if (Build.VERSION.SDK_INT >= 35) {
                if (this.f13304r == 1) {
                    key2 = CaptureRequest.FLASH_STRENGTH_LEVEL;
                    m6.c(key2, Integer.valueOf(this.f13305s), t6);
                } else if (this.f13304r == 2) {
                    key = CaptureRequest.FLASH_STRENGTH_LEVEL;
                    m6.c(key, Integer.valueOf(this.f13292e.b()), t6);
                }
            }
        } else {
            int i10 = this.f13306t;
            if (i10 != 0) {
                if (i10 != 1) {
                }
            } else {
                C1908a c1908a = this.f13307u;
                if (!c1908a.f14087a && !c1908a.f14088b) {
                    i9 = 2;
                }
                i9 = 1;
            }
            m6.c(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(p(this.f13292e, i9)), t6);
            CaptureRequest.Key key4 = CaptureRequest.CONTROL_AWB_MODE;
            iArr = (int[]) this.f13292e.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
            if (iArr != null || (!s(iArr, 1) && !s(iArr, 1))) {
                i8 = 0;
            }
            m6.c(key4, Integer.valueOf(i8), t6);
            sVar = this.f13298l;
            sVar.getClass();
            CaptureRequest.Key key5 = CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION;
            synchronized (((C0086l0) sVar.f3990b).f1346b) {
            }
            m6.c(key5, 0, t6);
            A.e eVar = this.f13300n;
            synchronized (eVar.f14e) {
                C0090n0 c0090n0 = eVar.f15f.f159b;
                H.T t7 = H.T.ALWAYS_OVERRIDE;
                for (C0075g c0075g : c0090n0.e()) {
                    m6.f159b.q(c0075g, t7, c0090n0.b(c0075g));
                }
            }
            A.j jVar = new A.j(0, C0099s0.c(m6.f159b));
            B.w0 w0Var = b02.f1134b;
            w0Var.getClass();
            w0Var.f328Q = C0090n0.p(jVar);
            ((C0094p0) this.f13294g.f1134b.f330Y).f1216a.put("CameraControlSessionUpdateId", Long.valueOf(this.f13311y));
            return this.f13294g.c();
        }
        i9 = i7;
        m6.c(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(p(this.f13292e, i9)), t6);
        CaptureRequest.Key key42 = CaptureRequest.CONTROL_AWB_MODE;
        iArr = (int[]) this.f13292e.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
        if (iArr != null) {
        }
        i8 = 0;
        m6.c(key42, Integer.valueOf(i8), t6);
        sVar = this.f13298l;
        sVar.getClass();
        CaptureRequest.Key key52 = CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION;
        synchronized (((C0086l0) sVar.f3990b).f1346b) {
        }
    }

    public final int q(int i6) {
        int[] iArr = (int[]) this.f13292e.a(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (s(iArr, i6)) {
            return i6;
        }
        if (s(iArr, 4)) {
            return 4;
        }
        if (!s(iArr, 1)) {
            return 0;
        }
        return 1;
    }

    public final boolean r() {
        int i6;
        synchronized (this.f13291d) {
            i6 = this.f13303q;
        }
        if (i6 > 0) {
            return true;
        }
        return false;
    }

    public final void u(boolean z3) {
        L.a e5;
        E1.x.a("Camera2CameraControlImp", "setActive: isActive = " + z3);
        Z z4 = this.f13295h;
        if (z3 != z4.f13186d) {
            z4.f13186d = z3;
            if (!z4.f13186d) {
                z4.a();
            }
        }
        x0 x0Var = this.f13296i;
        if (x0Var.f13411f != z3) {
            x0Var.f13411f = z3;
            if (!z3) {
                synchronized (x0Var.f13408c) {
                    x0Var.f13408c.f(1.0f);
                    e5 = L.a.e(x0Var.f13408c);
                }
                x0Var.c(e5);
                x0Var.f13410e.i();
                x0Var.f13406a.x();
            }
        }
        R4.s sVar = this.f13297k;
        if (sVar.f3989a != z3) {
            sVar.f3989a = z3;
        }
        s0 s0Var = this.j;
        int i6 = s0Var.f13384g;
        if (s0Var.f13383f != z3) {
            s0Var.f13383f = z3;
            if (!z3) {
                if (s0Var.f13386i) {
                    s0Var.f13386i = false;
                    s0Var.f13378a.n(0);
                    s0Var.a(0);
                    androidx.lifecycle.D d6 = s0Var.f13380c;
                    Integer valueOf = Integer.valueOf(i6);
                    if (M0.b()) {
                        d6.l(valueOf);
                    } else {
                        d6.i(valueOf);
                    }
                }
                a0.i iVar = s0Var.f13385h;
                if (iVar != null) {
                    iVar.b(new Exception("Camera is not active."));
                    s0Var.f13385h = null;
                }
            }
        }
        R4.s sVar2 = this.f13298l;
        if (z3 != sVar2.f3989a) {
            sVar2.f3989a = z3;
            if (!z3) {
                synchronized (((C0086l0) sVar2.f3990b).f1346b) {
                }
            }
        }
        A.e eVar = this.f13300n;
        eVar.f13d.execute(new A.b(eVar, z3, 0));
        if (!z3) {
            this.f13302p.f12667a.set(0);
            E1.x.a("VideoUsageControl", "resetDirectly: mVideoUsage reset!");
        }
    }

    public final void v(boolean z3) {
        synchronized (this.f13297k.f3990b) {
            try {
                if (!z3) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void w(List list) {
        InterfaceC0104v interfaceC0104v;
        int c6;
        int b6;
        InterfaceC0104v interfaceC0104v2;
        C1737A c1737a = (C1737A) this.f13293f.f8262H;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            H.S s6 = (H.S) it.next();
            HashSet hashSet = new HashSet();
            C0090n0.k();
            ArrayList arrayList2 = new ArrayList();
            C0094p0.a();
            hashSet.addAll(s6.f1219a);
            C0090n0 p6 = C0090n0.p(s6.f1220b);
            int i6 = s6.f1221c;
            arrayList2.addAll(s6.f1222d);
            boolean z3 = s6.f1223e;
            R0 r02 = s6.f1224f;
            ArrayMap arrayMap = new ArrayMap();
            for (String str : r02.f1216a.keySet()) {
                arrayMap.put(str, r02.f1216a.get(str));
            }
            R0 r03 = new R0(arrayMap);
            if (s6.f1221c == 5 && (interfaceC0104v2 = s6.f1225g) != null) {
                interfaceC0104v = interfaceC0104v2;
            } else {
                interfaceC0104v = null;
            }
            if (Collections.unmodifiableList(s6.f1219a).isEmpty() && s6.f1223e) {
                if (!hashSet.isEmpty()) {
                    E1.x.m("Camera2CameraImpl", "The capture config builder already has surface inside.");
                } else {
                    io.sentry.internal.debugmeta.b bVar = c1737a.f13089H;
                    bVar.getClass();
                    ArrayList arrayList3 = new ArrayList();
                    for (Map.Entry entry : ((LinkedHashMap) bVar.f9934M).entrySet()) {
                        T0 t0 = (T0) entry.getValue();
                        if (t0.f1233f && t0.f1232e) {
                            arrayList3.add(((T0) entry.getValue()).f1228a);
                        }
                    }
                    Iterator it2 = Collections.unmodifiableCollection(arrayList3).iterator();
                    while (it2.hasNext()) {
                        H.S s7 = ((G0) it2.next()).f1167g;
                        List unmodifiableList = Collections.unmodifiableList(s7.f1219a);
                        if (!unmodifiableList.isEmpty()) {
                            if (s7.b() != 0 && (b6 = s7.b()) != 0) {
                                p6.r(W0.f1241E, Integer.valueOf(b6));
                            }
                            if (s7.c() != 0 && (c6 = s7.c()) != 0) {
                                p6.r(W0.f1242F, Integer.valueOf(c6));
                            }
                            Iterator it3 = unmodifiableList.iterator();
                            while (it3.hasNext()) {
                                hashSet.add((H.Y) it3.next());
                            }
                        }
                    }
                    if (hashSet.isEmpty()) {
                        E1.x.m("Camera2CameraImpl", "Unable to find a repeating surface to attach to CaptureConfig");
                    }
                }
            }
            ArrayList arrayList4 = new ArrayList(hashSet);
            C0099s0 c7 = C0099s0.c(p6);
            ArrayList arrayList5 = new ArrayList(arrayList2);
            R0 r04 = R0.f1215b;
            ArrayMap arrayMap2 = new ArrayMap();
            ArrayMap arrayMap3 = r03.f1216a;
            for (String str2 : arrayMap3.keySet()) {
                arrayMap2.put(str2, arrayMap3.get(str2));
            }
            arrayList.add(new H.S(arrayList4, c7, i6, arrayList5, z3, new R0(arrayMap2), interfaceC0104v));
        }
        c1737a.u("Issue capture request", null);
        c1737a.f13101f0.k(arrayList);
    }

    public final long x() {
        this.f13311y = this.f13309w.getAndIncrement();
        ((C1737A) this.f13293f.f8262H).K();
        return this.f13311y;
    }

    @Override // H.B
    public final void a(L.i iVar) {
    }
}
