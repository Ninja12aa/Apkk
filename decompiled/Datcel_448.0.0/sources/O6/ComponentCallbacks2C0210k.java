package O6;

import C0.C0019l;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Trace;
import android.provider.Settings;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.textservice.TextServicesManager;
import androidx.lifecycle.C0410v;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import l0.AbstractActivityC0918A;
import l0.AbstractComponentCallbacksC0965x;
import org.apache.tika.utils.StringUtils;
import q.f1;
import v7.AbstractC1397a;

/* renamed from: O6.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class ComponentCallbacks2C0210k extends AbstractComponentCallbacksC0965x implements InterfaceC0205f, InterfaceC0204e, ComponentCallbacks2 {

    /* renamed from: o0, reason: collision with root package name */
    public static final int f5111o0 = View.generateViewId();

    /* renamed from: l0, reason: collision with root package name */
    public C0203d f5113l0;

    /* renamed from: k0, reason: collision with root package name */
    public final ViewTreeObserverOnWindowFocusChangeListenerC0206g f5112k0 = new ViewTreeObserverOnWindowFocusChangeListenerC0206g(this);

    /* renamed from: m0, reason: collision with root package name */
    public final ComponentCallbacks2C0210k f5114m0 = this;

    /* renamed from: n0, reason: collision with root package name */
    public final C0207h f5115n0 = new C0207h(this);

    public ComponentCallbacks2C0210k() {
        X(new Bundle());
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void B(int i9, int i10, Intent intent) {
        if (d0("onActivityResult")) {
            C0203d c0203d = this.f5113l0;
            c0203d.c();
            if (c0203d.f5076b == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onActivityResult() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            Objects.toString(intent);
            E0.s sVar = c0203d.f5076b.f5322d;
            if (!sVar.f()) {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onActivityResult, but no Activity was attached.");
                return;
            }
            AbstractC1397a.b("FlutterEngineConnectionRegistry#onActivityResult");
            try {
                f1 f1Var = (f1) sVar.f1991g;
                f1Var.getClass();
                Iterator it = new HashSet((HashSet) f1Var.f15291d).iterator();
                while (true) {
                    boolean z8 = false;
                    while (it.hasNext()) {
                        if (((Z6.t) it.next()).onActivityResult(i9, i10, intent) || z8) {
                            z8 = true;
                        }
                    }
                    Trace.endSection();
                    return;
                }
            } catch (Throwable th) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void C(AbstractActivityC0918A abstractActivityC0918A) {
        H1.E e9;
        super.C(abstractActivityC0918A);
        this.f5114m0.getClass();
        C0203d c0203d = new C0203d(this);
        this.f5113l0 = c0203d;
        c0203d.c();
        D0.k kVar = null;
        if (c0203d.f5076b == null) {
            String Z8 = c0203d.f5075a.Z();
            if (Z8 != null) {
                if (P6.c.f5340b == null) {
                    P6.c.f5340b = new P6.c(0);
                }
                P6.b bVar = (P6.b) P6.c.f5340b.f5341a.get(Z8);
                c0203d.f5076b = bVar;
                c0203d.f5081g = true;
                if (bVar == null) {
                    throw new IllegalStateException(B2.v.k("The requested cached FlutterEngine did not exist in the FlutterEngineCache: '", Z8, "'"));
                }
            } else {
                ComponentCallbacks2C0210k componentCallbacks2C0210k = c0203d.f5075a;
                componentCallbacks2C0210k.getClass();
                P6.b i9 = componentCallbacks2C0210k.i();
                c0203d.f5076b = i9;
                if (i9 != null) {
                    c0203d.f5081g = true;
                } else {
                    String string = c0203d.f5075a.f13999f.getString("cached_engine_group_id", null);
                    if (string != null) {
                        if (P6.f.f5345b == null) {
                            synchronized (P6.f.class) {
                                try {
                                    if (P6.f.f5345b == null) {
                                        P6.f fVar = new P6.f();
                                        fVar.f5346a = new HashMap();
                                        P6.f.f5345b = fVar;
                                    }
                                } finally {
                                }
                            }
                        }
                        P6.e eVar = (P6.e) P6.f.f5345b.f5346a.get(string);
                        if (eVar == null) {
                            throw new IllegalStateException(B2.v.k("The requested cached FlutterEngineGroup did not exist in the FlutterEngineGroupCache: '", string, "'"));
                        }
                        C0019l c0019l = new C0019l(c0203d.f5075a.q());
                        c0203d.a(c0019l);
                        c0203d.f5076b = eVar.a(c0019l);
                        c0203d.f5081g = false;
                    } else {
                        Context q4 = c0203d.f5075a.q();
                        String[] stringArray = c0203d.f5075a.f13999f.getStringArray("initialization_args");
                        if (stringArray == null) {
                            stringArray = new String[0];
                        }
                        HashSet hashSet = new HashSet(Arrays.asList(stringArray));
                        P6.e eVar2 = new P6.e(q4, (String[]) hashSet.toArray(new String[hashSet.size()]));
                        C0019l c0019l2 = new C0019l(c0203d.f5075a.q());
                        c0019l2.f936a = false;
                        c0019l2.f937b = c0203d.f5075a.c0();
                        c0203d.a(c0019l2);
                        c0203d.f5076b = eVar2.a(c0019l2);
                        c0203d.f5081g = false;
                    }
                }
            }
        }
        if (c0203d.f5075a.f13999f.getBoolean("should_attach_engine_to_activity")) {
            E0.s sVar = c0203d.f5076b.f5322d;
            C0410v c0410v = c0203d.f5075a.f13995c0;
            sVar.getClass();
            AbstractC1397a.b("FlutterEngineConnectionRegistry#attachToActivity");
            try {
                C0203d c0203d2 = (C0203d) sVar.f1990f;
                if (c0203d2 != null) {
                    c0203d2.b();
                }
                sVar.e();
                sVar.f1990f = c0203d;
                AbstractActivityC0918A o8 = c0203d.f5075a.o();
                if (o8 == null) {
                    throw new AssertionError("FlutterActivityAndFragmentDelegate's getAppComponent should only be queried after onAttach, when the host's activity should always be non-null");
                }
                sVar.b(o8, c0410v);
                Trace.endSection();
            } finally {
                try {
                    Trace.endSection();
                } catch (Throwable th) {
                    th.addSuppressed(th);
                }
            }
        }
        AbstractActivityC0918A o9 = c0203d.f5075a.o();
        ComponentCallbacks2C0210k componentCallbacks2C0210k2 = c0203d.f5075a;
        P6.b bVar2 = c0203d.f5076b;
        if (o9 != null) {
            e9 = new H1.E(componentCallbacks2C0210k2.o(), bVar2.f5329k, componentCallbacks2C0210k2);
        } else {
            componentCallbacks2C0210k2.getClass();
            e9 = null;
        }
        c0203d.f5078d = e9;
        ComponentCallbacks2C0210k componentCallbacks2C0210k3 = c0203d.f5075a;
        P6.b bVar3 = c0203d.f5076b;
        componentCallbacks2C0210k3.getClass();
        if (o9 != null) {
            D0.n nVar = bVar3.m;
            int i10 = f5111o0;
            kVar = new D0.k();
            kVar.f1285b = o9;
            kVar.f1284a = i10;
            kVar.f1286c = nVar;
            nVar.f1314b = kVar;
        }
        c0203d.f5079e = kVar;
        c0203d.f5075a.h(c0203d.f5076b);
        c0203d.f5084j = true;
        if (this.f13999f.getBoolean("should_automatically_handle_on_back_pressed", false)) {
            T().a().a(this, this.f5115n0);
            this.f5115n0.c(false);
        }
        abstractActivityC0918A.registerComponentCallbacks(this);
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void D(Bundle bundle) {
        byte[] bArr;
        super.D(bundle);
        if (bundle != null) {
            this.f5115n0.c(bundle.getBoolean("enableOnBackInvokedCallbackState"));
        }
        C0203d c0203d = this.f5113l0;
        c0203d.c();
        if (bundle != null) {
            bundle.getBundle("plugins");
            bArr = bundle.getByteArray("framework");
        } else {
            bArr = null;
        }
        if (c0203d.f5075a.c0()) {
            O1.e eVar = c0203d.f5076b.f5328j;
            eVar.f4978b = true;
            Y6.i iVar = (Y6.i) eVar.f4982f;
            if (iVar != null) {
                iVar.c(O1.e.f(bArr));
                eVar.f4982f = null;
                eVar.f4980d = bArr;
            } else if (eVar.f4979c) {
                ((Z6.r) eVar.f4981e).a("push", O1.e.f(bArr), new Y6.i(0, eVar, bArr));
            } else {
                eVar.f4980d = bArr;
            }
        }
        if (c0203d.f5075a.f13999f.getBoolean("should_attach_engine_to_activity")) {
            E0.s sVar = c0203d.f5076b.f5322d;
            if (!sVar.f()) {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onRestoreInstanceState, but no Activity was attached.");
                return;
            }
            AbstractC1397a.b("FlutterEngineConnectionRegistry#onRestoreInstanceState");
            try {
                Iterator it = ((HashSet) ((f1) sVar.f1991g).f15294t).iterator();
                if (!it.hasNext()) {
                    Trace.endSection();
                } else {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:0|1|(3:3|(1:5)(1:72)|6)(3:73|(1:75)(1:77)|76)|7|(6:9|(1:11)|12|(2:14|(3:16|(1:18)|19)(2:20|21))|23|24)|25|(1:27)|28|29|30|31|(2:(1:68)(1:35)|36)(1:69)|37|(2:38|(1:40)(1:41))|42|(2:43|(1:45)(1:46))|47|(2:48|(1:50)(1:51))|52|(2:53|(1:55)(1:56))|(2:57|(1:59)(1:60))|61|(6:63|(1:65)|12|(0)|23|24)(2:66|67)) */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0100, code lost:
    
        android.util.Log.e("FlutterView", "TextServicesManager not supported by device, spell check disabled.");
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0250  */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.view.View, io.flutter.embedding.engine.renderer.m] */
    @Override // l0.AbstractComponentCallbacksC0965x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View E(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C0203d c0203d = this.f5113l0;
        boolean z8 = this.f13999f.getBoolean("should_delay_first_android_view_draw");
        c0203d.c();
        int i9 = 0;
        if (B2.v.w(c0203d.f5075a.f13999f.getString("flutterview_render_mode", "surface")) == 1) {
            o oVar = new o(c0203d.f5075a.q(), B2.v.x(c0203d.f5075a.f13999f.getString("flutterview_transparency_mode", "transparent")) == 2);
            c0203d.f5075a.getClass();
            c0203d.f5077c = new v(c0203d.f5075a.q(), oVar);
        } else {
            q qVar = new q(c0203d.f5075a.q());
            qVar.setOpaque(B2.v.x(c0203d.f5075a.f13999f.getString("flutterview_transparency_mode", "transparent")) == 1);
            c0203d.f5075a.getClass();
            c0203d.f5077c = new v(c0203d.f5075a.q(), qVar);
        }
        c0203d.f5077c.f5168u.add(c0203d.l);
        c0203d.f5075a.getClass();
        v vVar = c0203d.f5077c;
        P6.b bVar = c0203d.f5076b;
        vVar.getClass();
        Objects.toString(bVar);
        if (vVar.c()) {
            if (bVar != vVar.f5170w) {
                vVar.a();
            }
            c0203d.f5077c.setId(f5111o0);
            if (z8) {
                v vVar2 = c0203d.f5077c;
                if (B2.v.w(c0203d.f5075a.f13999f.getString("flutterview_render_mode", "surface")) != 1) {
                    throw new IllegalArgumentException("Cannot delay the first Android view draw when the render mode is not set to `RenderMode.surface`.");
                }
                if (c0203d.f5080f != null) {
                    vVar2.getViewTreeObserver().removeOnPreDrawListener(c0203d.f5080f);
                }
                c0203d.f5080f = new ViewTreeObserverOnPreDrawListenerC0202c(c0203d, vVar2);
                vVar2.getViewTreeObserver().addOnPreDrawListener(c0203d.f5080f);
            }
            return c0203d.f5077c;
        }
        vVar.f5170w = bVar;
        io.flutter.embedding.engine.renderer.j jVar = bVar.f5320b;
        vVar.f5169v = jVar.f12697d;
        vVar.f5166f.c(jVar);
        C0201b c0201b = vVar.f5157L;
        jVar.a(c0201b);
        if (vVar.f5162b) {
            jVar.f12694a.addResizingFlutterUiListener(vVar.f5156K);
        }
        vVar.f5172y = new b5.m(vVar, vVar.f5170w.f5326h);
        P6.b bVar2 = vVar.f5170w;
        vVar.f5173z = new io.flutter.plugin.editing.i(vVar, bVar2.f5333q, bVar2.l, bVar2.f5334r, bVar2.f5335s);
        TextServicesManager textServicesManager = (TextServicesManager) vVar.getContext().getSystemService("textservices");
        vVar.f5151F = textServicesManager;
        vVar.f5146A = new io.flutter.plugin.editing.g(textServicesManager, vVar.f5170w.f5331o);
        new b5.m(vVar, vVar.f5173z.f12749b, vVar.f5170w.l);
        vVar.f5147B = vVar.f5170w.f5323e;
        vVar.f5148C = new p2.b(vVar);
        vVar.f5149D = new C0200a(vVar.f5170w.f5320b, false);
        io.flutter.view.h hVar = new io.flutter.view.h(vVar, bVar.f5324f, (AccessibilityManager) vVar.getContext().getSystemService("accessibility"), vVar.getContext().getContentResolver(), bVar.f5336t);
        vVar.f5150E = hVar;
        hVar.f12984s = vVar.f5154I;
        boolean isEnabled = hVar.f12970c.isEnabled();
        boolean isTouchExplorationEnabled = vVar.f5150E.f12970c.isTouchExplorationEnabled();
        if (vVar.f5170w.f5320b.f12694a.getIsSoftwareRenderingEnabled()) {
            vVar.setWillNotDraw(false);
        } else {
            vVar.setWillNotDraw((isEnabled || isTouchExplorationEnabled) ? false : true);
        }
        P6.b bVar3 = vVar.f5170w;
        io.flutter.plugin.platform.p pVar = bVar3.f5334r;
        pVar.f12838v.f12773a = vVar.f5150E;
        pVar.f12831b = new C0200a(bVar3.f5320b, true);
        P6.b bVar4 = vVar.f5170w;
        io.flutter.plugin.platform.o oVar2 = bVar4.f5335s;
        oVar2.f12813u.f12773a = vVar.f5150E;
        oVar2.f12807b = new C0200a(bVar4.f5320b, true);
        vVar.f5173z.f12749b.restartInput(vVar);
        vVar.d();
        vVar.getContext().getContentResolver().registerContentObserver(Settings.System.getUriFor("show_password"), false, vVar.f5155J);
        vVar.e();
        io.flutter.plugin.platform.p pVar2 = bVar.f5334r;
        pVar2.f12833d = vVar;
        int i10 = 0;
        while (true) {
            SparseArray sparseArray = pVar2.f12821B;
            if (i10 >= sparseArray.size()) {
                break;
            }
            pVar2.f12833d.addView((io.flutter.plugin.platform.h) sparseArray.valueAt(i10));
            i10++;
        }
        int i11 = 0;
        while (true) {
            SparseArray sparseArray2 = pVar2.f12842z;
            if (i11 >= sparseArray2.size()) {
                break;
            }
            pVar2.f12833d.addView((U6.b) sparseArray2.valueAt(i11));
            i11++;
        }
        int i12 = 0;
        while (true) {
            SparseArray sparseArray3 = pVar2.f12841y;
            if (i12 >= sparseArray3.size()) {
                break;
            }
            ((io.flutter.plugin.platform.f) sparseArray3.valueAt(i12)).getClass();
            i12++;
        }
        io.flutter.plugin.platform.o oVar3 = bVar.f5335s;
        oVar3.f12809d = vVar;
        int i13 = 0;
        while (true) {
            SparseArray sparseArray4 = oVar3.f12815w;
            if (i13 >= sparseArray4.size()) {
                break;
            }
            oVar3.f12809d.addView((U6.b) sparseArray4.valueAt(i13));
            i13++;
        }
        while (true) {
            SparseArray sparseArray5 = oVar3.f12814v;
            if (i9 >= sparseArray5.size()) {
                break;
            }
            ((io.flutter.plugin.platform.f) sparseArray5.valueAt(i9)).getClass();
            i9++;
        }
        Iterator it = vVar.f5171x.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        if (vVar.f5169v) {
            c0201b.b();
        }
        c0203d.f5077c.setId(f5111o0);
        if (z8) {
        }
        return c0203d.f5077c;
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void G() {
        this.f13982S = true;
        V().getViewTreeObserver().removeOnWindowFocusChangeListener(this.f5112k0);
        if (d0("onDestroyView")) {
            this.f5113l0.e();
        }
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void H() {
        q().unregisterComponentCallbacks(this);
        this.f13982S = true;
        C0203d c0203d = this.f5113l0;
        if (c0203d == null) {
            toString();
            return;
        }
        c0203d.f();
        C0203d c0203d2 = this.f5113l0;
        c0203d2.f5075a = null;
        c0203d2.f5076b = null;
        c0203d2.f5077c = null;
        c0203d2.f5078d = null;
        c0203d2.f5079e = null;
        this.f5113l0 = null;
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void J() {
        this.f13982S = true;
        if (d0("onPause")) {
            C0203d c0203d = this.f5113l0;
            c0203d.c();
            c0203d.f5075a.getClass();
            P6.b bVar = c0203d.f5076b;
            if (bVar != null) {
                O0.k kVar = bVar.f5325g;
                kVar.e(3, kVar.f4881c);
            }
        }
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void K(int i9, String[] strArr, int[] iArr) {
        if (d0("onRequestPermissionsResult")) {
            C0203d c0203d = this.f5113l0;
            c0203d.c();
            if (c0203d.f5076b == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onRequestPermissionResult() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            Arrays.toString(strArr);
            Arrays.toString(iArr);
            E0.s sVar = c0203d.f5076b.f5322d;
            if (!sVar.f()) {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onRequestPermissionsResult, but no Activity was attached.");
                return;
            }
            AbstractC1397a.b("FlutterEngineConnectionRegistry#onRequestPermissionsResult");
            try {
                Iterator it = ((HashSet) ((f1) sVar.f1991g).f15290c).iterator();
                while (true) {
                    boolean z8 = false;
                    while (it.hasNext()) {
                        if (((Z6.v) it.next()).onRequestPermissionsResult(i9, strArr, iArr) || z8) {
                            z8 = true;
                        }
                    }
                    Trace.endSection();
                    return;
                }
            } catch (Throwable th) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void L() {
        this.f13982S = true;
        if (d0("onResume")) {
            C0203d c0203d = this.f5113l0;
            c0203d.c();
            c0203d.f5076b.f5320b.i();
            c0203d.f5075a.getClass();
            P6.b bVar = c0203d.f5076b;
            if (bVar != null) {
                O0.k kVar = bVar.f5325g;
                kVar.e(2, kVar.f4881c);
            }
        }
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void M(Bundle bundle) {
        if (d0("onSaveInstanceState")) {
            C0203d c0203d = this.f5113l0;
            c0203d.c();
            if (c0203d.f5075a.c0()) {
                bundle.putByteArray("framework", (byte[]) c0203d.f5076b.f5328j.f4980d);
            }
            if (c0203d.f5075a.f13999f.getBoolean("should_attach_engine_to_activity")) {
                Bundle bundle2 = new Bundle();
                E0.s sVar = c0203d.f5076b.f5322d;
                if (sVar.f()) {
                    AbstractC1397a.b("FlutterEngineConnectionRegistry#onSaveInstanceState");
                    try {
                        Iterator it = ((HashSet) ((f1) sVar.f1991g).f15294t).iterator();
                        if (it.hasNext()) {
                            if (it.next() != null) {
                                throw new ClassCastException();
                            }
                            throw null;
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
                } else {
                    Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onSaveInstanceState, but no Activity was attached.");
                }
                bundle.putBundle("plugins", bundle2);
            }
            if (c0203d.f5075a.Z() == null || c0203d.f5075a.b0()) {
                return;
            }
            bundle.putBoolean("enableOnBackInvokedCallbackState", c0203d.f5075a.f5115n0.f5087a);
        }
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void N() {
        this.f13982S = true;
        if (d0("onStart")) {
            C0203d c0203d = this.f5113l0;
            c0203d.c();
            if (c0203d.f5075a.Z() == null && !c0203d.f5076b.f5321c.f5469b) {
                String string = c0203d.f5075a.f13999f.getString("initial_route");
                if (string == null && (string = c0203d.d(c0203d.f5075a.o().getIntent())) == null) {
                    string = "/";
                }
                String string2 = c0203d.f5075a.f13999f.getString("dart_entrypoint_uri");
                c0203d.f5075a.f13999f.getString("dart_entrypoint", "main");
                ((Z6.r) c0203d.f5076b.f5327i.f1314b).a("setInitialRoute", string, null);
                String string3 = c0203d.f5075a.f13999f.getString("app_bundle_path");
                if (string3 == null || string3.isEmpty()) {
                    string3 = (String) ((T6.e) p2.b.v().f14912b).f6539d.f3946c;
                }
                c0203d.f5076b.f5321c.d(string2 == null ? new Q6.a(string3, c0203d.f5075a.f13999f.getString("dart_entrypoint", "main")) : new Q6.a(string3, string2, c0203d.f5075a.f13999f.getString("dart_entrypoint", "main")), c0203d.f5075a.f13999f.getStringArrayList("dart_entrypoint_args"));
            }
            Integer num = c0203d.f5085k;
            if (num != null) {
                c0203d.f5077c.setVisibility(num.intValue());
            }
        }
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void O() {
        this.f13982S = true;
        if (d0("onStop")) {
            C0203d c0203d = this.f5113l0;
            c0203d.c();
            c0203d.f5075a.getClass();
            P6.b bVar = c0203d.f5076b;
            if (bVar != null) {
                O0.k kVar = bVar.f5325g;
                kVar.e(5, kVar.f4881c);
            }
            c0203d.f5085k = Integer.valueOf(c0203d.f5077c.getVisibility());
            c0203d.f5077c.setVisibility(8);
            P6.b bVar2 = c0203d.f5076b;
            if (bVar2 != null) {
                bVar2.f5320b.f(40);
            }
        }
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void P(View view) {
        view.getViewTreeObserver().addOnWindowFocusChangeListener(this.f5112k0);
    }

    public final String Z() {
        return this.f13999f.getString("cached_engine_id", null);
    }

    public final void a0() {
        if (d0("onBackPressed")) {
            C0203d c0203d = this.f5113l0;
            c0203d.c();
            P6.b bVar = c0203d.f5076b;
            if (bVar != null) {
                ((Z6.r) bVar.f5327i.f1314b).a("popRoute", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked onBackPressed() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    public final boolean b0() {
        boolean z8 = this.f13999f.getBoolean("destroy_engine_with_fragment", false);
        return (Z() != null || this.f5113l0.f5081g) ? z8 : this.f13999f.getBoolean("destroy_engine_with_fragment", true);
    }

    public final boolean c0() {
        return this.f13999f.containsKey("enable_state_restoration") ? this.f13999f.getBoolean("enable_state_restoration") : Z() == null;
    }

    public final boolean d0(String str) {
        C0203d c0203d = this.f5113l0;
        if (c0203d == null) {
            Log.w("FlutterFragment", "FlutterFragment " + hashCode() + StringUtils.SPACE + str + " called after release.");
            return false;
        }
        if (c0203d.f5084j) {
            return true;
        }
        Log.w("FlutterFragment", "FlutterFragment " + hashCode() + StringUtils.SPACE + str + " called after detach.");
        return false;
    }

    @Override // O6.InterfaceC0204e
    public final void f(P6.b bVar) {
        J.f o8 = o();
        if (o8 instanceof InterfaceC0204e) {
            ((InterfaceC0204e) o8).f(bVar);
        }
    }

    @Override // O6.InterfaceC0204e
    public final void h(P6.b bVar) {
        J.f o8 = o();
        if (o8 instanceof InterfaceC0204e) {
            ((InterfaceC0204e) o8).h(bVar);
        }
    }

    @Override // O6.InterfaceC0205f
    public final P6.b i() {
        J.f o8 = o();
        if (o8 instanceof InterfaceC0205f) {
            return ((InterfaceC0205f) o8).i();
        }
        return null;
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i9) {
        if (d0("onTrimMemory")) {
            C0203d c0203d = this.f5113l0;
            c0203d.c();
            P6.b bVar = c0203d.f5076b;
            if (bVar != null) {
                if (c0203d.f5083i && i9 >= 10) {
                    FlutterJNI flutterJNI = (FlutterJNI) bVar.f5321c.f5470c;
                    if (flutterJNI.isAttached()) {
                        flutterJNI.notifyLowMemoryWarning();
                    }
                    D0.n nVar = c0203d.f5076b.f5332p;
                    nVar.getClass();
                    HashMap hashMap = new HashMap(1);
                    hashMap.put("type", "memoryPressure");
                    ((J5.B) nVar.f1314b).E(hashMap, null);
                }
                c0203d.f5076b.f5320b.f(i9);
                io.flutter.plugin.platform.p pVar = c0203d.f5076b.f5334r;
                if (i9 < 40) {
                    pVar.getClass();
                    return;
                }
                Iterator it = pVar.f12839w.values().iterator();
                while (it.hasNext()) {
                    ((io.flutter.plugin.platform.A) it.next()).f12770h.setSurface(null);
                }
            }
        }
    }
}
