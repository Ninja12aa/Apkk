package R4;

import B.A;
import B.C0016i;
import B.C0032u;
import B.C0036y;
import B.L0;
import B.M;
import B.P;
import B.T;
import B.t0;
import H.AbstractC0068c0;
import H.B;
import H.C;
import H.C0065b;
import H.C0067c;
import H.C0070d0;
import H.C0085l;
import H.C0099s0;
import H.C0101t0;
import H.E;
import H.InterfaceC0076g0;
import O2.AbstractC0379w5;
import O2.E5;
import O2.O0;
import P5.V;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Trace;
import android.util.Size;
import android.view.OrientationEventListener;
import androidx.lifecycle.InterfaceC0722u;
import c0.AbstractC0753b;
import com.google.android.libraries.barhopper.RecognitionOptions;
import d0.AbstractC0903b;
import d3.InterfaceFutureC0908a;
import f5.EnumC0992o;
import g5.InterfaceC1012f;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.sentry.SentryBaseEvent;
import j0.ExecutorC1354b;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function1;
import q2.C1567k;
import q4.C1623b;
import q4.C1624c;
import q4.InterfaceC1622a;
import t5.AbstractC1729h;
import v4.C1853a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class r implements io.flutter.plugin.common.d {

    /* renamed from: H, reason: collision with root package name */
    public final Activity f3976H;

    /* renamed from: L, reason: collision with root package name */
    public final io.sentry.internal.debugmeta.b f3977L;

    /* renamed from: M, reason: collision with root package name */
    public final s f3978M;

    /* renamed from: Q, reason: collision with root package name */
    public final V f3979Q;

    /* renamed from: X, reason: collision with root package name */
    public final n f3980X;

    /* renamed from: Y, reason: collision with root package name */
    public final n f3981Y;

    /* renamed from: Z, reason: collision with root package name */
    public io.flutter.plugin.common.a f3982Z;

    /* renamed from: a0, reason: collision with root package name */
    public MethodChannel f3983a0;

    /* renamed from: b0, reason: collision with root package name */
    public e3.m f3984b0;

    /* renamed from: c0, reason: collision with root package name */
    public m f3985c0;

    /* renamed from: d0, reason: collision with root package name */
    public final n f3986d0;

    /* renamed from: e0, reason: collision with root package name */
    public final n f3987e0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [g5.h, android.view.OrientationEventListener, R4.e] */
    public r(Activity activity, io.sentry.internal.debugmeta.b bVar, InterfaceC1012f interfaceC1012f, s sVar, V v6, io.flutter.embedding.engine.renderer.l lVar) {
        G5.i.f("binaryMessenger", interfaceC1012f);
        G5.i.f("textureRegistry", lVar);
        this.f3976H = activity;
        this.f3977L = bVar;
        this.f3978M = sVar;
        this.f3979Q = v6;
        this.f3980X = new n(this, 0);
        this.f3981Y = new n(this, 1);
        o oVar = new o(this);
        n nVar = new n(this, 2);
        this.f3986d0 = new n(this, 3);
        this.f3987e0 = new n(this, 4);
        MethodChannel methodChannel = new MethodChannel(interfaceC1012f, "dev.steenbakker.mobile_scanner/scanner/method");
        this.f3983a0 = methodChannel;
        methodChannel.b(this);
        ?? orientationEventListener = new OrientationEventListener(activity, 3);
        e3.m mVar = new e3.m(interfaceC1012f, "dev.steenbakker.mobile_scanner/scanner/deviceOrientation");
        this.f3984b0 = mVar;
        mVar.U(orientationEventListener);
        this.f3985c0 = new m(activity, lVar, oVar, nVar, orientationEventListener);
    }

    public final C1623b a(List list, boolean z3) {
        D3.b bVar;
        S4.b bVar2;
        if (list == null) {
            bVar = new D3.b(10, (byte) 0);
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                S4.b.Companion.getClass();
                if (intValue != -1) {
                    if (intValue != 0) {
                        if (intValue != 1) {
                            if (intValue != 2) {
                                switch (intValue) {
                                    case 4:
                                        bVar2 = S4.b.CODE_93;
                                        break;
                                    case 8:
                                        bVar2 = S4.b.CODABAR;
                                        break;
                                    case RecognitionOptions.DATA_MATRIX /* 16 */:
                                        bVar2 = S4.b.DATA_MATRIX;
                                        break;
                                    case RecognitionOptions.EAN_13 /* 32 */:
                                        bVar2 = S4.b.EAN_13;
                                        break;
                                    case RecognitionOptions.EAN_8 /* 64 */:
                                        bVar2 = S4.b.EAN_8;
                                        break;
                                    case RecognitionOptions.ITF /* 128 */:
                                        bVar2 = S4.b.ITF;
                                        break;
                                    case RecognitionOptions.QR_CODE /* 256 */:
                                        bVar2 = S4.b.QR_CODE;
                                        break;
                                    case RecognitionOptions.UPC_A /* 512 */:
                                        bVar2 = S4.b.UPC_A;
                                        break;
                                    case RecognitionOptions.UPC_E /* 1024 */:
                                        bVar2 = S4.b.UPC_E;
                                        break;
                                    case RecognitionOptions.PDF417 /* 2048 */:
                                        bVar2 = S4.b.PDF417;
                                        break;
                                    case RecognitionOptions.AZTEC /* 4096 */:
                                        bVar2 = S4.b.AZTEC;
                                        break;
                                    default:
                                        bVar2 = S4.b.UNKNOWN;
                                        break;
                                }
                            } else {
                                bVar2 = S4.b.CODE_39;
                            }
                        } else {
                            bVar2 = S4.b.CODE_128;
                        }
                    } else {
                        bVar2 = S4.b.ALL_FORMATS;
                    }
                } else {
                    bVar2 = S4.b.UNKNOWN;
                }
                arrayList.add(Integer.valueOf(bVar2.a()));
            }
            if (arrayList.size() == 1) {
                bVar = new D3.b(10, (byte) 0);
                bVar.f747a = ((Number) AbstractC1729h.n(arrayList)).intValue();
            } else {
                bVar = new D3.b(10, (byte) 0);
                int intValue2 = ((Number) AbstractC1729h.n(arrayList)).intValue();
                List subList = arrayList.subList(1, arrayList.size());
                G5.i.f("<this>", subList);
                int size = subList.size();
                int[] iArr = new int[size];
                Iterator it2 = subList.iterator();
                int i6 = 0;
                while (it2.hasNext()) {
                    iArr[i6] = ((Number) it2.next()).intValue();
                    i6++;
                }
                int[] copyOf = Arrays.copyOf(iArr, size);
                bVar.f747a = intValue2;
                if (copyOf != null) {
                    for (int i7 : copyOf) {
                        bVar.f747a = i7 | bVar.f747a;
                    }
                }
            }
        }
        if (z3) {
            C0036y c0036y = new C0036y(16, this);
            Object systemService = this.f3976H.getSystemService("camera");
            G5.i.d("null cannot be cast to non-null type android.hardware.camera2.CameraManager", systemService);
            CameraManager cameraManager = (CameraManager) systemService;
            float f2 = 1.0f;
            try {
                for (String str : cameraManager.getCameraIdList()) {
                    CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
                    G5.i.e("getCameraCharacteristics(...)", cameraCharacteristics);
                    Float f6 = (Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
                    if (f6 != null && f6.floatValue() > f2) {
                        f2 = f6.floatValue();
                    }
                }
            } catch (Exception e5) {
                e5.printStackTrace();
            }
            bVar.f748b = new C1624c(c0036y, f2);
        }
        return new C1623b(bVar.f747a, (C1624c) bVar.f748b);
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        V.b bVar;
        boolean z3;
        Object obj;
        boolean z4;
        boolean z6;
        final boolean z7;
        int i6;
        boolean z8;
        int i7;
        int i8;
        boolean z9;
        final Size size;
        boolean z10;
        C0032u c0032u;
        S4.c cVar;
        C c6;
        InterfaceFutureC0908a interfaceFutureC0908a;
        Executor executorC1354b;
        Float f2;
        Float f6;
        G5.i.f("call", methodCall);
        String str = methodCall.f7810a;
        int i9 = 1;
        int i10 = 0;
        switch (str.hashCode()) {
            case -1688013509:
                if (str.equals("resetScale")) {
                    try {
                        m mVar = this.f3985c0;
                        G5.i.c(mVar);
                        V.b bVar2 = mVar.f3956h;
                        if (bVar2 != null) {
                            B e5 = bVar2.e();
                            if (e5 != null) {
                                ((C0065b) e5).g(1.0f);
                            }
                            ((io.flutter.plugin.common.a) result).a(null);
                            return;
                        }
                        throw new x();
                    } catch (x unused) {
                        ((io.flutter.plugin.common.a) result).c("MOBILE_SCANNER_SET_SCALE_WHEN_STOPPED_ERROR", "The zoom scale cannot be changed when the camera is stopped.", null);
                        return;
                    }
                }
                break;
            case -655811320:
                if (str.equals("toggleTorch")) {
                    m mVar2 = this.f3985c0;
                    if (mVar2 != null && (bVar = mVar2.f3956h) != null && ((C0067c) bVar.a()).f1276b.h()) {
                        Integer num = (Integer) ((C0067c) bVar.a()).f1276b.e().d();
                        if (num != null && num.intValue() == 0) {
                            ((C0065b) bVar.e()).k(true);
                        } else if (num != null && num.intValue() == 1) {
                            ((C0065b) bVar.e()).k(false);
                        }
                    }
                    ((io.flutter.plugin.common.a) result).a(null);
                    return;
                }
                break;
            case 3540994:
                if (str.equals("stop")) {
                    Boolean bool = (Boolean) methodCall.a("force");
                    if (bool != null) {
                        z3 = bool.booleanValue();
                    } else {
                        z3 = false;
                    }
                    try {
                        m mVar3 = this.f3985c0;
                        G5.i.c(mVar3);
                        mVar3.c(z3);
                        obj = null;
                        try {
                            ((io.flutter.plugin.common.a) result).a(null);
                            return;
                        } catch (c unused2) {
                            ((io.flutter.plugin.common.a) result).a(obj);
                            return;
                        }
                    } catch (c unused3) {
                        obj = null;
                    }
                }
                break;
            case 16698223:
                if (str.equals("analyzeImage")) {
                    this.f3982Z = (io.flutter.plugin.common.a) result;
                    List list = (List) methodCall.a("formats");
                    Object a6 = methodCall.a("filePath");
                    G5.i.c(a6);
                    m mVar4 = this.f3985c0;
                    G5.i.c(mVar4);
                    Uri fromFile = Uri.fromFile(new File((String) a6));
                    G5.i.e("fromFile(...)", fromFile);
                    C1623b a7 = a(list, false);
                    n nVar = this.f3981Y;
                    n nVar2 = this.f3980X;
                    try {
                        C1853a a8 = C1853a.a(mVar4.f3949a, fromFile);
                        u4.c cVar2 = (u4.c) ((InterfaceC1622a) mVar4.f3954f.invoke(a7));
                        b3.o b6 = cVar2.b(a8);
                        C0036y c0036y = new C0036y(13, new I.g(3, nVar));
                        J.e eVar = b3.k.f6234a;
                        b6.b(eVar, c0036y);
                        b6.a(eVar, new C0036y(14, nVar2));
                        b6.h(new C0036y(15, cVar2));
                        return;
                    } catch (IOException unused4) {
                        nVar2.invoke("The provided file is not an image.");
                        return;
                    }
                }
                break;
            case 106440182:
                if (str.equals("pause")) {
                    Boolean bool2 = (Boolean) methodCall.a("force");
                    if (bool2 != null) {
                        z4 = bool2.booleanValue();
                    } else {
                        z4 = false;
                    }
                    try {
                        m mVar5 = this.f3985c0;
                        G5.i.c(mVar5);
                        if (!z4) {
                            if (!mVar5.f3968u) {
                                if (mVar5.f3956h == null && mVar5.f3957i == null) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (z6) {
                                    throw new c();
                                }
                            } else {
                                throw new a();
                            }
                        }
                        mVar5.f3953e.disable();
                        V.f fVar = mVar5.f3955g;
                        if (fVar != null) {
                            fVar.f4554a.p();
                        }
                        mVar5.f3968u = true;
                        ((io.flutter.plugin.common.a) result).a(null);
                        return;
                    } catch (Exception e6) {
                        if (!(e6 instanceof a) && !(e6 instanceof c)) {
                            throw e6;
                        }
                        ((io.flutter.plugin.common.a) result).a(null);
                        return;
                    }
                }
                break;
            case 109757538:
                if (str.equals("start")) {
                    Boolean bool3 = (Boolean) methodCall.a("torch");
                    if (bool3 != null) {
                        z7 = bool3.booleanValue();
                    } else {
                        z7 = false;
                    }
                    Integer num2 = (Integer) methodCall.a("facing");
                    if (num2 != null) {
                        i6 = num2.intValue();
                    } else {
                        i6 = 0;
                    }
                    List list2 = (List) methodCall.a("formats");
                    Boolean bool4 = (Boolean) methodCall.a("returnImage");
                    if (bool4 != null) {
                        z8 = bool4.booleanValue();
                    } else {
                        z8 = false;
                    }
                    Integer num3 = (Integer) methodCall.a("speed");
                    if (num3 != null) {
                        i7 = num3.intValue();
                    } else {
                        i7 = 1;
                    }
                    Integer num4 = (Integer) methodCall.a("timeout");
                    if (num4 != null) {
                        i8 = num4.intValue();
                    } else {
                        i8 = 250;
                    }
                    List list3 = (List) methodCall.a("cameraResolution");
                    Boolean bool5 = (Boolean) methodCall.a("autoZoom");
                    if (bool5 != null) {
                        z9 = bool5.booleanValue();
                    } else {
                        z9 = false;
                    }
                    if (list3 != null) {
                        size = new Size(((Number) list3.get(0)).intValue(), ((Number) list3.get(1)).intValue());
                    } else {
                        size = null;
                    }
                    Boolean bool6 = (Boolean) methodCall.a("invertImage");
                    if (bool6 != null) {
                        z10 = bool6.booleanValue();
                    } else {
                        z10 = false;
                    }
                    final Double d6 = (Double) methodCall.a("initialZoom");
                    C1623b a9 = a(list2, z9);
                    if (i6 == 0) {
                        c0032u = C0032u.f315b;
                    } else {
                        c0032u = C0032u.f316c;
                    }
                    final C0032u c0032u2 = c0032u;
                    G5.i.c(c0032u2);
                    if (i7 != 0) {
                        if (i7 != 1) {
                            cVar = S4.c.UNRESTRICTED;
                        } else {
                            cVar = S4.c.NORMAL;
                        }
                    } else {
                        cVar = S4.c.NO_DUPLICATES;
                    }
                    final m mVar6 = this.f3985c0;
                    G5.i.c(mVar6);
                    final n nVar3 = this.f3986d0;
                    final n nVar4 = this.f3987e0;
                    io.flutter.plugin.common.a aVar = (io.flutter.plugin.common.a) result;
                    final p pVar = new p(aVar, i10);
                    final p pVar2 = new p(aVar, i9);
                    G5.i.f("detectionSpeed", cVar);
                    mVar6.f3965r = cVar;
                    mVar6.f3966s = i8;
                    mVar6.f3967t = z8;
                    mVar6.f3964q = z10;
                    V.b bVar3 = mVar6.f3956h;
                    if (bVar3 != null) {
                        c6 = bVar3.a();
                    } else {
                        c6 = null;
                    }
                    if (c6 != null && mVar6.f3957i != null && mVar6.j != null && !mVar6.f3968u) {
                        pVar2.invoke(new b());
                        return;
                    }
                    mVar6.f3959l = null;
                    mVar6.f3958k = (InterfaceC1622a) mVar6.f3954f.invoke(a9);
                    V.f fVar2 = V.f.f4553b;
                    Activity activity = mVar6.f3949a;
                    G5.i.f("context", activity);
                    L4.a aVar2 = V.f.f4553b.f4554a;
                    synchronized (aVar2.f1918b) {
                        interfaceFutureC0908a = (K.d) aVar2.f1920d;
                        if (interfaceFutureC0908a == null) {
                            A a10 = new A(activity, (V.c) aVar2.f1919c);
                            int i11 = 19;
                            K.b g6 = K.i.g(K.d.b((InterfaceFutureC0908a) aVar2.f1921e), new C0036y(i11, new I.g(4, a10)), O0.a());
                            aVar2.f1920d = g6;
                            g6.a(new K.h(g6, 0, new C1567k(aVar2, a10, activity, i11)), O0.a());
                            interfaceFutureC0908a = K.i.d(g6);
                        }
                    }
                    final K.b g7 = K.i.g(interfaceFutureC0908a, new A.j(8, new B1.a(18, new N5.h(3))), O0.a());
                    Activity activity2 = mVar6.f3949a;
                    if (Build.VERSION.SDK_INT >= 28) {
                        executorC1354b = AbstractC0903b.a(activity2);
                    } else {
                        executorC1354b = new ExecutorC1354b(new Handler(activity2.getMainLooper()), 0);
                    }
                    G5.i.e("getMainExecutor(...)", executorC1354b);
                    g7.a(new Runnable() { // from class: R4.h
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:100:0x02f8  */
                        /* JADX WARN: Removed duplicated region for block: B:103:0x02ff  */
                        /* JADX WARN: Removed duplicated region for block: B:105:0x0306  */
                        /* JADX WARN: Removed duplicated region for block: B:108:0x0311  */
                        /* JADX WARN: Removed duplicated region for block: B:111:0x032b  */
                        /* JADX WARN: Removed duplicated region for block: B:114:0x0309  */
                        /* JADX WARN: Removed duplicated region for block: B:115:0x0302  */
                        /* JADX WARN: Type inference failed for: r11v8, types: [B.t0, B.L0] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            Integer num5;
                            Double d7;
                            V.b bVar4;
                            Size size2;
                            int i12;
                            A.j jVar;
                            int i13;
                            boolean z11;
                            Integer num6;
                            Integer num7;
                            V.b bVar5;
                            int i14;
                            e eVar2;
                            double d8;
                            double d9;
                            EnumC0992o enumC0992o;
                            C a11;
                            C0067c c0067c;
                            Integer num8;
                            C a12;
                            C a13;
                            boolean z12;
                            m mVar7 = m.this;
                            K.b bVar6 = g7;
                            p pVar3 = pVar2;
                            Size size3 = size;
                            C0032u c0032u3 = c0032u2;
                            p pVar4 = pVar;
                            boolean z13 = z7;
                            Double d10 = d6;
                            n nVar5 = nVar3;
                            n nVar6 = nVar4;
                            int i15 = 1;
                            V.f fVar3 = (V.f) bVar6.get();
                            mVar7.f3955g = fVar3;
                            if (fVar3 != null) {
                                L4.a aVar3 = fVar3.f4554a;
                                Trace.beginSection(AbstractC0379w5.d("CX:getAvailableCameraInfos"));
                                try {
                                    ArrayList arrayList = new ArrayList();
                                    A a14 = (A) aVar3.f1923g;
                                    G5.i.c(a14);
                                    Iterator it = a14.f62a.c().iterator();
                                    while (it.hasNext()) {
                                        C a15 = ((E) it.next()).a();
                                        G5.i.e("getCameraInfo(...)", a15);
                                        arrayList.add(a15);
                                    }
                                    Trace.endSection();
                                    num5 = Integer.valueOf(arrayList.size());
                                } catch (Throwable th) {
                                    Trace.endSection();
                                    throw th;
                                }
                            } else {
                                num5 = null;
                            }
                            V.f fVar4 = mVar7.f3955g;
                            if (fVar4 == null) {
                                pVar3.invoke(new d());
                                return;
                            }
                            fVar4.f4554a.p();
                            TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducer = mVar7.j;
                            if (textureRegistry$SurfaceProducer == null) {
                                io.flutter.embedding.engine.renderer.l lVar = mVar7.f3950b;
                                lVar.getClass();
                                textureRegistry$SurfaceProducer = lVar.d(io.flutter.view.t.manual);
                            }
                            mVar7.j = textureRegistry$SurfaceProducer;
                            C0036y c0036y2 = new C0036y(mVar7, 11, textureRegistry$SurfaceProducer);
                            C0101t0 c0101t0 = new C0101t0(C0099s0.c(new A.i(1).f22b));
                            InterfaceC0076g0.n(c0101t0);
                            ?? l02 = new L0(c0101t0);
                            l02.f309q = t0.f307x;
                            l02.E(c0036y2);
                            mVar7.f3957i = l02;
                            M m6 = new M(0);
                            m6.f159b.r(C0070d0.f1282L, 0);
                            m6.f159b.r(C0070d0.f1285X, 1);
                            Object systemService = mVar7.f3949a.getApplicationContext().getSystemService("display");
                            G5.i.d("null cannot be cast to non-null type android.hardware.display.DisplayManager", systemService);
                            DisplayManager displayManager = (DisplayManager) systemService;
                            if (size3 == null) {
                                size3 = new Size(1920, 1080);
                            }
                            Integer num9 = num5;
                            m6.f159b.r(InterfaceC0076g0.f1323r, new S.b(S.a.f4043a, new S.c(size3)));
                            C0070d0 c0070d0 = new C0070d0(C0099s0.c(m6.f159b));
                            InterfaceC0076g0.n(c0070d0);
                            new P(c0070d0);
                            if (mVar7.f3961n == null) {
                                l lVar2 = new l(size3, m6);
                                mVar7.f3961n = lVar2;
                                displayManager.registerDisplayListener(lVar2, null);
                            }
                            C0070d0 c0070d02 = new C0070d0(C0099s0.c(m6.f159b));
                            InterfaceC0076g0.n(c0070d02);
                            P p6 = new P(c0070d02);
                            ExecutorService executorService = mVar7.f3962o;
                            g gVar = mVar7.f3969v;
                            synchronized (p6.f162p) {
                                try {
                                    T t6 = p6.f163q;
                                    if (t6 != null) {
                                        d7 = d10;
                                        C0036y c0036y3 = new C0036y(1, gVar);
                                        synchronized (t6.f203m0) {
                                            t6.f185H = c0036y3;
                                            t6.f191Z = executorService;
                                        }
                                    } else {
                                        d7 = d10;
                                    }
                                    if (p6.f165s == null) {
                                        p6.o();
                                    }
                                    p6.f164r = executorService;
                                    p6.f165s = gVar;
                                } finally {
                                }
                            }
                            try {
                                V.f fVar5 = mVar7.f3955g;
                                if (fVar5 != null) {
                                    ComponentCallbacks2 componentCallbacks2 = mVar7.f3949a;
                                    G5.i.d("null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner", componentCallbacks2);
                                    bVar4 = fVar5.a((InterfaceC0722u) componentCallbacks2, c0032u3, mVar7.f3957i, p6);
                                } else {
                                    bVar4 = null;
                                }
                                mVar7.f3956h = bVar4;
                                if (bVar4 != null) {
                                    androidx.lifecycle.B e7 = ((C0067c) bVar4.a()).f1276b.e();
                                    ComponentCallbacks2 componentCallbacks22 = mVar7.f3949a;
                                    G5.i.d("null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner", componentCallbacks22);
                                    final I.g gVar2 = new I.g(1, nVar5);
                                    e7.e((InterfaceC0722u) componentCallbacks22, new androidx.lifecycle.E() { // from class: R4.k
                                        @Override // androidx.lifecycle.E
                                        public final /* synthetic */ void a(Object obj2) {
                                            Function1.this.invoke(obj2);
                                        }

                                        public final boolean equals(Object obj2) {
                                            if (!(obj2 instanceof androidx.lifecycle.E) || !(obj2 instanceof k)) {
                                                return false;
                                            }
                                            return G5.i.a(Function1.this, Function1.this);
                                        }

                                        public final int hashCode() {
                                            return Function1.this.hashCode();
                                        }
                                    });
                                    androidx.lifecycle.B m7 = ((C0067c) bVar4.a()).f1276b.m();
                                    InterfaceC0722u interfaceC0722u = (InterfaceC0722u) mVar7.f3949a;
                                    final I.g gVar3 = new I.g(2, nVar6);
                                    m7.e(interfaceC0722u, new androidx.lifecycle.E() { // from class: R4.k
                                        @Override // androidx.lifecycle.E
                                        public final /* synthetic */ void a(Object obj2) {
                                            Function1.this.invoke(obj2);
                                        }

                                        public final boolean equals(Object obj2) {
                                            if (!(obj2 instanceof androidx.lifecycle.E) || !(obj2 instanceof k)) {
                                                return false;
                                            }
                                            return G5.i.a(Function1.this, Function1.this);
                                        }

                                        public final int hashCode() {
                                            return Function1.this.hashCode();
                                        }
                                    });
                                    if (((C0067c) bVar4.a()).f1276b.h()) {
                                        ((C0065b) bVar4.e()).k(z13);
                                    }
                                    if (d7 != null) {
                                        try {
                                            double doubleValue = d7.doubleValue();
                                            if (doubleValue >= 0.0d && doubleValue <= 1.0d) {
                                                ((C0065b) bVar4.e()).d((float) d7.doubleValue());
                                            } else {
                                                ((C0065b) bVar4.e()).g((float) d7.doubleValue());
                                            }
                                        } catch (Exception unused5) {
                                            pVar3.invoke(new w());
                                            return;
                                        }
                                    }
                                }
                                E c7 = p6.c();
                                C0085l c0085l = p6.f151h;
                                if (c0085l != null) {
                                    size2 = c0085l.f1338a;
                                } else {
                                    size2 = null;
                                }
                                if (c7 == null || size2 == null) {
                                    i12 = 0;
                                    jVar = null;
                                } else {
                                    Rect rect = p6.j;
                                    if (rect == null) {
                                        z12 = 0;
                                        rect = new Rect(0, 0, size2.getWidth(), size2.getHeight());
                                    } else {
                                        z12 = 0;
                                    }
                                    jVar = new A.j(size2, rect, p6.h(c7, z12));
                                    i12 = z12;
                                }
                                G5.i.c(jVar);
                                Size size4 = ((C0016i) jVar.f24L).f255a;
                                double width = size4.getWidth();
                                double height = size4.getHeight();
                                V.b bVar7 = mVar7.f3956h;
                                if (bVar7 != null && (a13 = bVar7.a()) != null) {
                                    i13 = ((AbstractC0068c0) a13).b();
                                } else {
                                    i13 = i12;
                                }
                                if (i13 % 180 == 0) {
                                    z11 = true;
                                } else {
                                    z11 = i12;
                                }
                                V.b bVar8 = mVar7.f3956h;
                                if (bVar8 != null && (a12 = bVar8.a()) != null) {
                                    num6 = Integer.valueOf(((AbstractC0068c0) a12).f1278a.c());
                                } else {
                                    num6 = null;
                                }
                                if (num6 == null || num6.intValue() != 1) {
                                    if (num6 != null && num6.intValue() == 0) {
                                        num7 = 0;
                                    } else if (num6 != null && num6.intValue() == 2) {
                                        i15 = 2;
                                    } else {
                                        num7 = null;
                                    }
                                    bVar5 = mVar7.f3956h;
                                    i14 = -1;
                                    if (bVar5 != null && (a11 = bVar5.a()) != null) {
                                        c0067c = (C0067c) a11;
                                        if (c0067c.f1276b.h() && (num8 = (Integer) c0067c.f1276b.e().d()) != null) {
                                            i14 = num8.intValue();
                                        }
                                    }
                                    int i16 = i14;
                                    eVar2 = mVar7.f3953e;
                                    if (eVar2.canDetectOrientation()) {
                                        eVar2.enable();
                                    }
                                    if (!z11) {
                                        d8 = width;
                                    } else {
                                        d8 = height;
                                    }
                                    if (!z11) {
                                        d9 = height;
                                    } else {
                                        d9 = width;
                                    }
                                    enumC0992o = mVar7.f3953e.f3924L;
                                    if (enumC0992o == null) {
                                        enumC0992o = EnumC0992o.PORTRAIT_UP;
                                    }
                                    String a16 = E5.a(enumC0992o);
                                    TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducer2 = mVar7.j;
                                    G5.i.c(textureRegistry$SurfaceProducer2);
                                    boolean handlesCropAndRotation = textureRegistry$SurfaceProducer2.handlesCropAndRotation();
                                    TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducer3 = mVar7.j;
                                    G5.i.c(textureRegistry$SurfaceProducer3);
                                    long id = textureRegistry$SurfaceProducer3.id();
                                    int i17 = i12;
                                    if (num9 != null) {
                                        i17 = num9.intValue();
                                    }
                                    pVar4.invoke(new S4.d(d8, d9, a16, i13, handlesCropAndRotation, i16, id, i17, num7));
                                }
                                num7 = i15;
                                bVar5 = mVar7.f3956h;
                                i14 = -1;
                                if (bVar5 != null) {
                                    c0067c = (C0067c) a11;
                                    if (c0067c.f1276b.h()) {
                                        i14 = num8.intValue();
                                    }
                                }
                                int i162 = i14;
                                eVar2 = mVar7.f3953e;
                                if (eVar2.canDetectOrientation()) {
                                }
                                if (!z11) {
                                }
                                if (!z11) {
                                }
                                enumC0992o = mVar7.f3953e.f3924L;
                                if (enumC0992o == null) {
                                }
                                String a162 = E5.a(enumC0992o);
                                TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducer22 = mVar7.j;
                                G5.i.c(textureRegistry$SurfaceProducer22);
                                boolean handlesCropAndRotation2 = textureRegistry$SurfaceProducer22.handlesCropAndRotation();
                                TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducer32 = mVar7.j;
                                G5.i.c(textureRegistry$SurfaceProducer32);
                                long id2 = textureRegistry$SurfaceProducer32.id();
                                int i172 = i12;
                                if (num9 != null) {
                                }
                                pVar4.invoke(new S4.d(d8, d9, a162, i13, handlesCropAndRotation2, i162, id2, i172, num7));
                            } catch (Exception unused6) {
                                pVar3.invoke(new v());
                            }
                        }
                    }, executorC1354b);
                    return;
                }
                break;
            case 109757585:
                if (str.equals("state")) {
                    if (d0.c.a(this.f3976H, "android.permission.CAMERA") != 0) {
                        i9 = 2;
                    }
                    ((io.flutter.plugin.common.a) result).a(Integer.valueOf(i9));
                    return;
                }
                break;
            case 1095692943:
                if (str.equals(SentryBaseEvent.JsonKeys.REQUEST)) {
                    s sVar = this.f3978M;
                    Activity activity3 = this.f3976H;
                    V v6 = this.f3979Q;
                    q qVar = new q((io.flutter.plugin.common.a) result);
                    if (sVar.f3989a) {
                        qVar.a("MOBILE_SCANNER_CAMERA_PERMISSION_REQUEST_PENDING");
                        return;
                    }
                    if (d0.c.a(activity3, "android.permission.CAMERA") == 0) {
                        qVar.a(null);
                        return;
                    }
                    if (((t) sVar.f3990b) == null) {
                        t tVar = new t(new io.sentry.internal.debugmeta.b(sVar, 22, qVar));
                        sVar.f3990b = tVar;
                        v6.invoke(tVar);
                    }
                    sVar.f3989a = true;
                    AbstractC0753b.d(activity3, new String[]{"android.permission.CAMERA"}, 1926);
                    return;
                }
                break;
            case 1392317846:
                if (str.equals("setFocus")) {
                    Double d7 = (Double) methodCall.a("dx");
                    if (d7 != null) {
                        f2 = Float.valueOf((float) d7.doubleValue());
                    } else {
                        f2 = null;
                    }
                    Double d8 = (Double) methodCall.a("dy");
                    if (d8 != null) {
                        f6 = Float.valueOf((float) d8.doubleValue());
                    } else {
                        f6 = null;
                    }
                    if (f2 != null && f6 != null) {
                        float floatValue = f2.floatValue();
                        if (floatValue >= 0.0f && floatValue <= 1.0f) {
                            float floatValue2 = f6.floatValue();
                            if (floatValue2 >= 0.0f && floatValue2 <= 1.0f) {
                                try {
                                    m mVar7 = this.f3985c0;
                                    if (mVar7 != null) {
                                        mVar7.a(f2.floatValue(), f6.floatValue());
                                    }
                                    ((io.flutter.plugin.common.a) result).a(null);
                                    return;
                                } catch (x unused5) {
                                    ((io.flutter.plugin.common.a) result).c("MOBILE_SCANNER_GENERIC_ERROR", "Cannot set focus when camera is stopped.", null);
                                    return;
                                } catch (Exception e7) {
                                    ((io.flutter.plugin.common.a) result).c("MOBILE_SCANNER_GENERIC_ERROR", "An unknown error occurred.", e7.getLocalizedMessage());
                                    return;
                                }
                            }
                        }
                    }
                    ((io.flutter.plugin.common.a) result).c("MOBILE_SCANNER_INVALID_FOCUS_POINT", "The focus coordinates are not valid.", null);
                    return;
                }
                break;
            case 1403963912:
                if (str.equals("setScale")) {
                    try {
                        m mVar8 = this.f3985c0;
                        G5.i.c(mVar8);
                        Object obj2 = methodCall.f7811b;
                        G5.i.d("null cannot be cast to non-null type kotlin.Double", obj2);
                        mVar8.b(((Double) obj2).doubleValue());
                        ((io.flutter.plugin.common.a) result).a(null);
                        return;
                    } catch (w unused6) {
                        ((io.flutter.plugin.common.a) result).c("MOBILE_SCANNER_GENERIC_ERROR", "The zoom scale should be between 0 and 1 (both inclusive)", null);
                        return;
                    } catch (x unused7) {
                        ((io.flutter.plugin.common.a) result).c("MOBILE_SCANNER_SET_SCALE_WHEN_STOPPED_ERROR", "The zoom scale cannot be changed when the camera is stopped.", null);
                        return;
                    }
                }
                break;
            case 2023844470:
                if (str.equals("updateScanWindow")) {
                    m mVar9 = this.f3985c0;
                    if (mVar9 != null) {
                        mVar9.f3963p = (List) methodCall.a("rect");
                    }
                    ((io.flutter.plugin.common.a) result).a(null);
                    return;
                }
                break;
        }
        ((io.flutter.plugin.common.a) result).b();
    }
}
