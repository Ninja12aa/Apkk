package B;

import B0.RunnableC0042e;
import H.C0063a;
import H.C0072e0;
import H.C0085l;
import H.InterfaceC0074f0;
import H.W0;
import O2.AbstractC0161a6;
import O2.O0;
import V4.AbstractActivityC0630d;
import V4.C0634h;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import androidx.lifecycle.C0724w;
import c5.InterfaceC0783a;
import com.google.android.libraries.barhopper.RecognitionOptions;
import d3.InterfaceFutureC0908a;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import q5.AbstractC1625a;
import s5.C1677e;
import t5.AbstractC1724c;
import t5.AbstractC1729h;
import t5.AbstractC1730i;
import t5.AbstractC1731j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f272a;

    /* renamed from: b, reason: collision with root package name */
    public Object f273b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f274c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f275d;

    /* renamed from: e, reason: collision with root package name */
    public Object f276e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f277f;

    /* renamed from: g, reason: collision with root package name */
    public Object f278g;

    /* renamed from: h, reason: collision with root package name */
    public Object f279h;

    public n0(List list, v.p pVar, Executor executor) {
        G5.i.f("initialCameraIds", list);
        G5.i.f("systemCallbackExecutor", executor);
        this.f274c = new Object();
        this.f275d = new CopyOnWriteArrayList();
        this.f276e = null;
        this.f272a = false;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            G5.i.f("primaryCameraId", str);
            arrayList.add(new C0031t(AbstractC1730i.e(str), null));
        }
        this.f273b = arrayList;
        this.f277f = pVar;
        this.f278g = executor;
    }

    public void a(InterfaceC0783a interfaceC0783a) {
        HashMap hashMap = (HashMap) this.f273b;
        AbstractC1625a.b("FlutterEngineConnectionRegistry#add ".concat(interfaceC0783a.getClass().getSimpleName()));
        try {
            if (hashMap.containsKey(interfaceC0783a.getClass())) {
                Log.w("FlutterEngineCxnRegstry", "Attempted to register plugin (" + interfaceC0783a + ") but it was already registered with this FlutterEngine (" + ((W4.c) this.f274c) + ").");
                Trace.endSection();
                return;
            }
            interfaceC0783a.toString();
            hashMap.put(interfaceC0783a.getClass(), interfaceC0783a);
            interfaceC0783a.onAttachedToEngine((FlutterPlugin$FlutterPluginBinding) this.f276e);
            if (interfaceC0783a instanceof d5.a) {
                d5.a aVar = (d5.a) interfaceC0783a;
                ((HashMap) this.f277f).put(interfaceC0783a.getClass(), aVar);
                if (g()) {
                    aVar.onAttachedToActivity((W4.d) this.f279h);
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void b(AbstractActivityC0630d abstractActivityC0630d, C0724w c0724w) {
        boolean z3;
        this.f279h = new W4.d(abstractActivityC0630d, c0724w);
        Intent intent = abstractActivityC0630d.getIntent();
        if (intent != null) {
            z3 = intent.getBooleanExtra("enable-software-rendering", false);
        } else {
            z3 = false;
        }
        if (z3) {
            String str = W4.f.f4967h.f4958b;
        } else {
            z3 = ((a5.d) this.f275d).f5511a;
        }
        W4.c cVar = (W4.c) this.f274c;
        cVar.f4944s.f7983o0 = z3;
        V0.a aVar = cVar.f4946u;
        io.flutter.embedding.engine.renderer.l lVar = cVar.f4928b;
        X4.b bVar = cVar.f4929c;
        io.flutter.plugin.platform.u uVar = (io.flutter.plugin.platform.u) aVar.f4558L;
        if (uVar.f7965M == null) {
            uVar.f7965M = abstractActivityC0630d;
            uVar.f7968Y = lVar;
            uVar.f7970a0 = new V0.a(bVar, 12);
            io.flutter.plugin.platform.t tVar = (io.flutter.plugin.platform.t) aVar.f4559M;
            if (tVar.f7948M == null) {
                tVar.f7948M = abstractActivityC0630d;
                V0.a aVar2 = new V0.a(bVar, 11);
                tVar.f7952Z = aVar2;
                aVar2.f4559M = tVar.f7961j0;
                uVar.f7970a0.f4559M = aVar;
                for (d5.a aVar3 : ((HashMap) this.f277f).values()) {
                    if (this.f272a) {
                        aVar3.onReattachedToActivityForConfigChanges((W4.d) this.f279h);
                    } else {
                        aVar3.onAttachedToActivity((W4.d) this.f279h);
                    }
                }
                this.f272a = false;
                return;
            }
            throw new AssertionError("A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached.");
        }
        throw new AssertionError("A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached.");
    }

    public void c() {
        if (g()) {
            AbstractC1625a.b("FlutterEngineConnectionRegistry#detachFromActivity");
            try {
                Iterator it = ((HashMap) this.f277f).values().iterator();
                while (it.hasNext()) {
                    ((d5.a) it.next()).onDetachedFromActivity();
                }
                d();
                Trace.endSection();
                return;
            } catch (Throwable th) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        Log.e("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
    }

    public void d() {
        W4.c cVar = (W4.c) this.f274c;
        io.flutter.plugin.platform.u uVar = cVar.f4944s;
        V0.a aVar = uVar.f7970a0;
        if (aVar != null) {
            aVar.f4559M = null;
        }
        uVar.d();
        uVar.f7970a0 = null;
        uVar.f7965M = null;
        uVar.f7968Y = null;
        io.flutter.plugin.platform.t tVar = cVar.f4945t;
        V0.a aVar2 = tVar.f7952Z;
        if (aVar2 != null) {
            aVar2.f4559M = null;
        }
        Surface surface = tVar.f7959g0;
        if (surface != null) {
            surface.release();
            tVar.f7959g0 = null;
            tVar.h0 = null;
        }
        tVar.f7952Z = null;
        tVar.f7948M = null;
        this.f278g = null;
        this.f279h = null;
    }

    public void e() {
        if (g()) {
            c();
        }
    }

    public InterfaceFutureC0908a f() {
        return AbstractC0161a6.a(new io.sentry.android.core.Z(25, this));
    }

    public boolean g() {
        if (((C0634h) this.f278g) != null) {
            return true;
        }
        return false;
    }

    public FileInputStream h(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e5) {
            String message = e5.getMessage();
            if (message != null && message.contains("compressed")) {
                ((J0.e) this.f274c).g();
                return null;
            }
            return null;
        }
    }

    public void i(int i6, Serializable serializable) {
        ((Executor) this.f273b).execute(new J0.a(this, i6, serializable, 0));
    }

    public void j() {
        if (((u.G) this.f279h) != null) {
            Log.w("Camera2PresenceSrc", "Monitoring already started. Unregistering existing callback.");
            k();
        }
        Log.i("Camera2PresenceSrc", "Starting system availability monitoring.");
        u.G g6 = new u.G(this);
        this.f279h = g6;
        v.p pVar = (v.p) this.f277f;
        pVar.f13676a.x((Executor) this.f278g, g6);
        AbstractC0161a6.a(new K.g(f(), 1));
    }

    public void k() {
        Log.i("Camera2PresenceSrc", "Stopping system availability monitoring.");
        u.G g6 = (u.G) this.f279h;
        if (g6 != null) {
            try {
                ((v.p) this.f277f).f13676a.A(g6);
            } catch (Exception e5) {
                Log.w("Camera2PresenceSrc", "Failed to unregister system availability callback.", e5);
            } finally {
                this.f279h = null;
            }
        }
    }

    public void l(ArrayList arrayList, C0034w c0034w) {
        boolean z3;
        boolean z4;
        boolean z6;
        List unmodifiableList;
        Throwable th;
        synchronized (this.f274c) {
            z3 = true;
            try {
                if (c0034w != null) {
                    if (((Throwable) this.f276e) != null && ((List) this.f273b).isEmpty()) {
                        z6 = false;
                        this.f276e = c0034w;
                        this.f273b = Collections.EMPTY_LIST;
                    }
                    z6 = true;
                    this.f276e = c0034w;
                    this.f273b = Collections.EMPTY_LIST;
                } else {
                    arrayList.getClass();
                    if (((Throwable) this.f276e) == null && ((List) this.f273b).equals(arrayList)) {
                        z4 = false;
                        this.f276e = null;
                        this.f273b = arrayList;
                        z6 = z4;
                    }
                    z4 = true;
                    this.f276e = null;
                    this.f273b = arrayList;
                    z6 = z4;
                }
                unmodifiableList = Collections.unmodifiableList((List) this.f273b);
                th = (Throwable) this.f276e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z6) {
            StringBuilder sb = new StringBuilder("Data changed. Notifying ");
            sb.append(((CopyOnWriteArrayList) this.f275d).size());
            sb.append(" observers. Error: ");
            if (th == null) {
                z3 = false;
            }
            sb.append(z3);
            Log.d("CameraPresenceSrc", sb.toString());
            Iterator it = ((CopyOnWriteArrayList) this.f275d).iterator();
            while (it.hasNext()) {
                C0063a c0063a = (C0063a) it.next();
                c0063a.f1270a.execute(new RunnableC0042e(th, c0063a, unmodifiableList, 4));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r13v47, types: [java.lang.Object, H.z0] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, H.z0] */
    public n0(ArrayList arrayList, List list) {
        String str;
        boolean z3;
        Object obj;
        String str2;
        String str3;
        String str4;
        boolean d6;
        G5.i.f("effects", list);
        Object obj2 = C0085l.f1337h;
        G5.i.f("frameRateRange", obj2);
        this.f273b = list;
        this.f276e = obj2;
        this.f277f = t5.r.f13080H;
        this.f274c = t5.p.f13078H;
        List x6 = AbstractC1729h.x(AbstractC1729h.z(arrayList));
        this.f275d = x6;
        this.f278g = new x0(0);
        J.c d7 = O0.d();
        G5.i.e("mainThreadExecutor(...)", d7);
        this.f279h = d7;
        if (!obj2.equals(obj2)) {
            Iterator it = x6.iterator();
            while (it.hasNext()) {
                if (((L0) it.next()).f148e.d(W0.f1251z)) {
                    throw new IllegalArgumentException("Can't set target frame rate on a UseCase (by Preview.Builder.setTargetFrameRate() or VideoCapture.Builder.setTargetFrameRate()) if the frame rate range has already been set in the SessionConfig.");
                }
            }
        }
        List list2 = (List) this.f274c;
        Set set = (Set) this.f277f;
        if (!set.isEmpty() || !list2.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(AbstractC1731j.f(set));
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((C.c) it2.next()).a());
            }
            for (E.b bVar : AbstractC1729h.x(AbstractC1729h.z(arrayList2))) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : set) {
                    if (((C.c) obj3).a() == bVar) {
                        arrayList3.add(obj3);
                    }
                }
                if (arrayList3.size() > 1) {
                    throw new IllegalArgumentException(("requiredFeatures has conflicting feature values: " + arrayList3).toString());
                }
            }
            G5.i.f("<this>", list2);
            if (AbstractC1729h.x(AbstractC1729h.z(list2)).size() == list2.size()) {
                Set z4 = AbstractC1729h.z(set);
                z4.retainAll(list2);
                if (z4.isEmpty()) {
                    for (L0 l02 : (List) this.f275d) {
                        D.g.Companion.getClass();
                        if (D.e.a(l02) != D.g.UNDEFINED) {
                            if (l02 instanceof t0) {
                                str = "Preview";
                            } else if (l02 instanceof C0003b0) {
                                str = "ImageCapture";
                            } else if (l02 instanceof P) {
                                str = "ImageAnalysis";
                            } else {
                                str = L.g.z(l02) ? "VideoCapture" : "UseCase";
                            }
                            ?? r22 = l02.f148e;
                            AbstractC1724c abstractC1724c = (AbstractC1724c) E.b.a();
                            abstractC1724c.getClass();
                            G5.a aVar = new G5.a(abstractC1724c);
                            while (true) {
                                z3 = false;
                                if (!aVar.hasNext()) {
                                    obj = null;
                                    break;
                                }
                                obj = aVar.next();
                                D.g.Companion.getClass();
                                int i6 = D.d.f736b[((E.b) obj).ordinal()];
                                if (i6 == 1) {
                                    d6 = r22.d(InterfaceC0074f0.f1312i);
                                } else if (i6 == 2) {
                                    d6 = r22.d(W0.f1251z);
                                } else if (i6 == 3) {
                                    d6 = r22.d(W0.f1241E) || r22.d(W0.f1242F);
                                } else if (i6 == 4) {
                                    d6 = r22.d(C0072e0.f1301X);
                                } else {
                                    throw new C1677e();
                                }
                                if (d6) {
                                    break;
                                }
                            }
                            E.b bVar2 = (E.b) obj;
                            if (bVar2 == null) {
                                z3 = true;
                            }
                            if (!z3) {
                                StringBuilder sb = new StringBuilder("A ");
                                G5.i.c(bVar2);
                                sb.append(bVar2.name());
                                sb.append(" value is set to ");
                                sb.append(str);
                                sb.append(" despite using feature groups. Do not use APIs like ");
                                sb.append(str);
                                sb.append(".Builder.");
                                int[] iArr = y0.f342a;
                                int i7 = iArr[bVar2.ordinal()];
                                if (i7 == 1) {
                                    str2 = "setDynamicRange";
                                } else if (i7 == 2) {
                                    str2 = "setTargetFrameRateRange";
                                } else if (i7 != 3) {
                                    if (i7 == 4) {
                                        str2 = "setOutputFormat";
                                    } else {
                                        throw new C1677e();
                                    }
                                } else if (L.g.z(l02)) {
                                    str2 = "setVideoStabilizationEnabled";
                                } else {
                                    str2 = "setPreviewStabilizationEnabled";
                                }
                                sb.append(str2);
                                sb.append(" while using feature groups. If ");
                                int i8 = iArr[bVar2.ordinal()];
                                if (i8 == 1) {
                                    str3 = "HDR";
                                } else if (i8 == 2) {
                                    str3 = "60 FPS";
                                } else if (i8 == 3) {
                                    str3 = "stabilization";
                                } else if (i8 == 4) {
                                    str3 = "JPEG_R output format";
                                } else {
                                    throw new C1677e();
                                }
                                sb.append(str3);
                                sb.append(" is required, instead set ");
                                int i9 = iArr[bVar2.ordinal()];
                                if (i9 == 1) {
                                    str4 = "GroupableFeature.HDR_HLG10";
                                } else if (i9 == 2) {
                                    str4 = "GroupableFeature.FPS_60";
                                } else if (i9 != 3) {
                                    if (i9 != 4) {
                                        throw new C1677e();
                                    }
                                    str4 = "GroupableFeature.IMAGE_ULTRA_HDR";
                                } else {
                                    str4 = "GroupableFeature.PREVIEW_STABILIZATION";
                                }
                                throw new IllegalArgumentException(AbstractC0025m0.o(sb, str4, " as either a required or preferred feature.").toString());
                            }
                        } else {
                            throw new IllegalArgumentException((l02 + " is not supported with feature group").toString());
                        }
                    }
                    if (!((List) this.f273b).isEmpty()) {
                        throw new IllegalArgumentException("Effects aren't supported with feature group yet");
                    }
                } else {
                    throw new IllegalArgumentException(("requiredFeatures and preferredFeatures have duplicate values: " + z4).toString());
                }
            } else {
                throw new IllegalArgumentException(("Duplicate values in preferredFeatures(" + list2 + ')').toString());
            }
        }
        this.f272a = true;
    }

    public n0(Context context, W4.c cVar, a5.d dVar) {
        this.f273b = new HashMap();
        this.f277f = new HashMap();
        this.f272a = false;
        new HashMap();
        new HashMap();
        new HashMap();
        this.f274c = cVar;
        this.f275d = dVar;
        this.f276e = new FlutterPlugin$FlutterPluginBinding(context, cVar.f4929c, cVar.f4928b, cVar.f4944s.f7963H);
    }

    public n0(AssetManager assetManager, Executor executor, J0.e eVar, String str, File file) {
        this.f272a = false;
        this.f273b = executor;
        this.f274c = eVar;
        this.f277f = str;
        this.f276e = file;
        int i6 = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i6 <= 34) {
            switch (i6) {
                case 24:
                case 25:
                    bArr = J0.f.f1546h;
                    break;
                case 26:
                    bArr = J0.f.f1545g;
                    break;
                case 27:
                    bArr = J0.f.f1544f;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = J0.f.f1543e;
                    break;
                case 31:
                case RecognitionOptions.EAN_13 /* 32 */:
                case 33:
                case 34:
                    bArr = J0.f.f1542d;
                    break;
            }
        }
        this.f275d = bArr;
    }
}
