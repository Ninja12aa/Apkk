package V4;

import B.AbstractC0025m0;
import B.n0;
import O2.B6;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.provider.Settings;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.Window;
import android.view.accessibility.AccessibilityManager;
import android.view.textservice.TextServicesManager;
import android.window.OnBackInvokedCallback;
import androidx.lifecycle.C0724w;
import androidx.lifecycle.EnumC0716n;
import androidx.lifecycle.InterfaceC0722u;
import com.google.android.libraries.barhopper.RecognitionOptions;
import f5.C0962C;
import f5.C0964E;
import f5.C0984g;
import f5.EnumC0983f;
import g5.InterfaceC1020n;
import g5.InterfaceC1021o;
import g5.InterfaceC1022p;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.googlemaps.C1081j;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import k5.C1374a;
import q2.C1567k;
import q5.AbstractC1625a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: V4.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractActivityC0630d extends Activity implements InterfaceC0633g, InterfaceC0722u {

    /* renamed from: X, reason: collision with root package name */
    public static final int f4702X = View.generateViewId();

    /* renamed from: H, reason: collision with root package name */
    public boolean f4703H = false;

    /* renamed from: L, reason: collision with root package name */
    public C0634h f4704L;

    /* renamed from: M, reason: collision with root package name */
    public final C0724w f4705M;

    /* renamed from: Q, reason: collision with root package name */
    public final OnBackInvokedCallback f4706Q;

    public AbstractActivityC0630d() {
        OnBackInvokedCallback c0628b;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 33) {
            c0628b = null;
        } else if (i6 >= 34) {
            c0628b = new C0629c(this);
        } else {
            c0628b = new C0628b(0, this);
        }
        this.f4706Q = c0628b;
        this.f4705M = new C0724w(this);
    }

    @Override // androidx.lifecycle.InterfaceC0722u
    public final C0724w a() {
        return this.f4705M;
    }

    public final String d() {
        String dataString;
        if ((getApplicationInfo().flags & 2) != 0 && "android.intent.action.RUN".equals(getIntent().getAction()) && (dataString = getIntent().getDataString()) != null) {
            return dataString;
        }
        return null;
    }

    public final EnumC0635i e() {
        if (getIntent().hasExtra("background_mode")) {
            return EnumC0635i.valueOf(getIntent().getStringExtra("background_mode"));
        }
        return EnumC0635i.opaque;
    }

    public final String f() {
        return getIntent().getStringExtra("cached_engine_id");
    }

    public final String g() {
        String str;
        if (getIntent().hasExtra("dart_entrypoint")) {
            return getIntent().getStringExtra("dart_entrypoint");
        }
        try {
            Bundle i6 = i();
            if (i6 != null) {
                str = i6.getString("io.flutter.Entrypoint");
            } else {
                str = null;
            }
            if (str != null) {
                return str;
            }
            return "main";
        } catch (PackageManager.NameNotFoundException unused) {
            return "main";
        }
    }

    public final String h() {
        if (getIntent().hasExtra("route")) {
            return getIntent().getStringExtra("route");
        }
        try {
            Bundle i6 = i();
            if (i6 != null) {
                return i6.getString("io.flutter.InitialRoute");
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final Bundle i() {
        return getPackageManager().getActivityInfo(getComponentName(), RecognitionOptions.ITF).metaData;
    }

    public final void j(boolean z3) {
        if (z3 && !this.f4703H) {
            if (Build.VERSION.SDK_INT >= 33) {
                getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.f4706Q);
                this.f4703H = true;
                return;
            }
            return;
        }
        if (!z3 && this.f4703H && Build.VERSION.SDK_INT >= 33) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.f4706Q);
            this.f4703H = false;
        }
    }

    public final boolean k() {
        boolean booleanExtra = getIntent().getBooleanExtra("destroy_engine_with_activity", false);
        if (f() == null && !this.f4704L.f4718g) {
            return getIntent().getBooleanExtra("destroy_engine_with_activity", true);
        }
        return booleanExtra;
    }

    public final boolean l() {
        if (getIntent().hasExtra("enable_state_restoration")) {
            return getIntent().getBooleanExtra("enable_state_restoration", false);
        }
        if (f() != null) {
            return false;
        }
        return true;
    }

    public final boolean m(String str) {
        C0634h c0634h = this.f4704L;
        if (c0634h == null) {
            Log.w("FlutterActivity", "FlutterActivity " + hashCode() + " " + str + " called after release.");
            return false;
        }
        if (!c0634h.j) {
            Log.w("FlutterActivity", "FlutterActivity " + hashCode() + " " + str + " called after detach.");
            return false;
        }
        return true;
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i6, int i7, Intent intent) {
        if (m("onActivityResult")) {
            C0634h c0634h = this.f4704L;
            c0634h.c();
            if (c0634h.f4713b != null) {
                Objects.toString(intent);
                n0 n0Var = c0634h.f4713b.f4930d;
                if (n0Var.g()) {
                    AbstractC1625a.b("FlutterEngineConnectionRegistry#onActivityResult");
                    try {
                        W4.d dVar = (W4.d) n0Var.f279h;
                        dVar.getClass();
                        Iterator it = new HashSet(dVar.f4953d).iterator();
                        while (true) {
                            boolean z3 = false;
                            while (it.hasNext()) {
                                if (((InterfaceC1020n) it.next()).onActivityResult(i6, i7, intent) || z3) {
                                    z3 = true;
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
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onActivityResult, but no Activity was attached.");
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "onActivityResult() invoked before FlutterFragment was attached to an Activity.");
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        if (m("onBackPressed")) {
            C0634h c0634h = this.f4704L;
            c0634h.c();
            W4.c cVar = c0634h.f4713b;
            if (cVar != null) {
                ((MethodChannel) cVar.f4935i.f24L).a("popRoute", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked onBackPressed() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(55:1|2|(1:6)|8|(1:10)|11|(2:13|(4:15|(1:17)|18|(2:20|21))(2:23|(4:25|(3:27|88|34)|40|(1:42)(2:43|44))(3:45|(3:47|(5:50|(1:52)|(2:54|55)(1:59)|(1:57)(1:58)|48)|60)(0)|61)))|62|63|64|(1:66)|67|68|(1:70)|71|(1:73)(1:217)|74|(2:76|(1:78)(2:79|(1:81)(1:82)))|83|(6:85|86|87|(4:90|(3:96|97|98)(3:92|93|94)|95|88)|99|100)(1:216)|101|(1:103)|104|(1:106)(1:205)|107|(1:109)(1:204)|110|(1:112)(1:203)|(5:114|(1:116)(1:193)|117|(1:119)(1:192)|120)(5:194|(1:196)(1:202)|197|(1:199)(1:201)|200)|121|(8:123|(1:125)|126|(4:128|(1:130)(1:139)|131|(3:133|(1:135)|136)(2:137|138))|140|(1:142)|143|144)|145|(1:147)|148|149|150|151|(2:(1:188)(1:155)|156)(1:189)|157|(2:160|158)|161|162|(2:165|163)|166|167|(2:170|168)|171|172|(2:175|173)|176|(2:179|177)|180|181|(8:183|(1:185)|126|(0)|140|(0)|143|144)(2:186|187)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0377, code lost:
    
        android.util.Log.e("FlutterView", "TextServicesManager not supported by device, spell check disabled.");
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0513  */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.view.View, io.flutter.embedding.engine.renderer.o] */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        byte[] bArr;
        Bundle bundle2;
        K k6;
        boolean z3;
        K k7;
        O o6;
        boolean z4;
        boolean z6;
        K k8;
        O o7;
        boolean z7;
        int i6;
        try {
            Bundle i7 = i();
            if (i7 != null && (i6 = i7.getInt("io.flutter.embedding.android.NormalTheme", -1)) != -1) {
                setTheme(i6);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("FlutterActivity", "Could not read meta-data for FlutterActivity. Using the launch theme as normal theme.");
        }
        super.onCreate(bundle);
        if (bundle != null) {
            j(bundle.getBoolean("enableOnBackInvokedCallbackState"));
        }
        C0634h c0634h = new C0634h(this);
        this.f4704L = c0634h;
        c0634h.c();
        if (c0634h.f4713b == null) {
            String f2 = c0634h.f4712a.f();
            if (f2 != null) {
                if (W4.j.f4983c == null) {
                    W4.j.f4983c = new W4.j(1);
                }
                W4.c cVar = (W4.c) W4.j.f4983c.f4984a.get(f2);
                c0634h.f4713b = cVar;
                c0634h.f4718g = true;
                if (cVar == null) {
                    throw new IllegalStateException(AbstractC0025m0.D("The requested cached FlutterEngine did not exist in the FlutterEngineCache: '", f2, "'"));
                }
            } else {
                c0634h.f4712a.getClass();
                c0634h.f4713b = null;
                String stringExtra = c0634h.f4712a.getIntent().getStringExtra("cached_engine_group_id");
                if (stringExtra != null) {
                    if (W4.j.f4982b == null) {
                        synchronized (W4.j.class) {
                            try {
                                if (W4.j.f4982b == null) {
                                    W4.j.f4982b = new W4.j(0);
                                }
                            } finally {
                            }
                        }
                    }
                    W4.i iVar = (W4.i) W4.j.f4982b.f4984a.get(stringExtra);
                    if (iVar != null) {
                        AbstractActivityC0630d abstractActivityC0630d = c0634h.f4712a;
                        abstractActivityC0630d.getClass();
                        W4.h hVar = new W4.h(abstractActivityC0630d);
                        c0634h.a(hVar);
                        c0634h.f4713b = iVar.a(hVar);
                        c0634h.f4718g = false;
                    } else {
                        throw new IllegalStateException(AbstractC0025m0.D("The requested cached FlutterEngineGroup did not exist in the FlutterEngineGroupCache: '", stringExtra, "'"));
                    }
                } else {
                    AbstractActivityC0630d abstractActivityC0630d2 = c0634h.f4712a;
                    abstractActivityC0630d2.getClass();
                    Intent intent = abstractActivityC0630d2.getIntent();
                    if (intent.getExtras() != null) {
                        for (String str : intent.getExtras().keySet()) {
                            W4.e a6 = W4.f.a(str);
                            if (a6 == null) {
                                a6 = W4.f.a("--".concat(str));
                            }
                            if (a6 == null) {
                                a6 = W4.f.a("--" + str + "=");
                            }
                            if (a6 != null) {
                                break;
                            }
                        }
                    }
                    AbstractActivityC0630d abstractActivityC0630d3 = c0634h.f4712a;
                    abstractActivityC0630d3.getClass();
                    W4.i iVar2 = new W4.i(abstractActivityC0630d3, A.j.S(c0634h.f4712a.getIntent()).X());
                    AbstractActivityC0630d abstractActivityC0630d4 = c0634h.f4712a;
                    abstractActivityC0630d4.getClass();
                    W4.h hVar2 = new W4.h(abstractActivityC0630d4);
                    hVar2.f4979e = false;
                    hVar2.f4980f = c0634h.f4712a.l();
                    c0634h.a(hVar2);
                    c0634h.f4713b = iVar2.a(hVar2);
                    c0634h.f4718g = false;
                }
            }
        }
        c0634h.f4712a.getClass();
        n0 n0Var = c0634h.f4713b.f4930d;
        C0724w c0724w = c0634h.f4712a.f4705M;
        n0Var.getClass();
        AbstractC1625a.b("FlutterEngineConnectionRegistry#attachToActivity");
        try {
            C0634h c0634h2 = (C0634h) n0Var.f278g;
            if (c0634h2 != null) {
                c0634h2.b();
            }
            n0Var.e();
            n0Var.f278g = c0634h;
            AbstractActivityC0630d abstractActivityC0630d5 = c0634h.f4712a;
            abstractActivityC0630d5.getClass();
            n0Var.b(abstractActivityC0630d5, c0724w);
            Trace.endSection();
            AbstractActivityC0630d abstractActivityC0630d6 = c0634h.f4712a;
            abstractActivityC0630d6.getClass();
            AbstractActivityC0630d abstractActivityC0630d7 = c0634h.f4712a;
            W4.c cVar2 = c0634h.f4713b;
            abstractActivityC0630d7.getClass();
            c0634h.f4715d = new io.flutter.plugin.platform.i(abstractActivityC0630d7, cVar2.f4937l, abstractActivityC0630d7);
            AbstractActivityC0630d abstractActivityC0630d8 = c0634h.f4712a;
            W4.c cVar3 = c0634h.f4713b;
            abstractActivityC0630d8.getClass();
            c0634h.f4716e = new C1374a(f4702X, abstractActivityC0630d6, cVar3.f4939n);
            AbstractActivityC0630d abstractActivityC0630d9 = c0634h.f4712a;
            W4.c cVar4 = c0634h.f4713b;
            if (!abstractActivityC0630d9.f4704L.f4718g) {
                B6.a(cVar4);
            }
            c0634h.j = true;
            C0634h c0634h3 = this.f4704L;
            c0634h3.c();
            if (bundle != null) {
                bundle2 = bundle.getBundle("plugins");
                bArr = bundle.getByteArray("framework");
            } else {
                bArr = null;
                bundle2 = null;
            }
            if (c0634h3.f4712a.l()) {
                C0964E c0964e = c0634h3.f4713b.f4936k;
                c0964e.f7505e = true;
                io.flutter.plugin.common.a aVar = c0964e.f7504d;
                if (aVar != null) {
                    aVar.a(C0964E.a(bArr));
                    c0964e.f7504d = null;
                    c0964e.f7502b = bArr;
                } else if (c0964e.f7506f) {
                    c0964e.f7503c.a("push", C0964E.a(bArr), new C0962C(c0964e, bArr));
                } else {
                    c0964e.f7502b = bArr;
                }
            }
            c0634h3.f4712a.getClass();
            n0 n0Var2 = c0634h3.f4713b.f4930d;
            if (n0Var2.g()) {
                AbstractC1625a.b("FlutterEngineConnectionRegistry#onRestoreInstanceState");
                try {
                    Iterator it = ((W4.d) n0Var2.f279h).f4956g.iterator();
                    while (it.hasNext()) {
                        C1081j c1081j = (C1081j) it.next();
                        if (!c1081j.f8184g0) {
                            c1081j.f8175X.a(bundle2);
                        }
                    }
                    Trace.endSection();
                } finally {
                    try {
                        Trace.endSection();
                        throw th;
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                }
            } else {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onRestoreInstanceState, but no Activity was attached.");
            }
            this.f4705M.e(EnumC0716n.ON_CREATE);
            if (e() == EnumC0635i.transparent) {
                getWindow().setBackgroundDrawable(new ColorDrawable(0));
            }
            C0634h c0634h4 = this.f4704L;
            int i8 = f4702X;
            EnumC0635i e5 = e();
            EnumC0635i enumC0635i = EnumC0635i.opaque;
            if (e5 == enumC0635i) {
                k6 = K.surface;
            } else {
                k6 = K.texture;
            }
            K k9 = K.surface;
            if (k6 == k9) {
                z3 = true;
            } else {
                z3 = false;
            }
            c0634h4.c();
            if (c0634h4.f4712a.e() == enumC0635i) {
                k7 = k9;
            } else {
                k7 = K.texture;
            }
            if (k7 == k9) {
                AbstractActivityC0630d abstractActivityC0630d10 = c0634h4.f4712a;
                abstractActivityC0630d10.getClass();
                if (c0634h4.f4712a.e() == enumC0635i) {
                    o7 = O.opaque;
                } else {
                    o7 = O.transparent;
                }
                if (o7 == O.transparent) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                C0640n c0640n = new C0640n(abstractActivityC0630d10, z7);
                c0634h4.f4712a.getClass();
                AbstractActivityC0630d abstractActivityC0630d11 = c0634h4.f4712a;
                abstractActivityC0630d11.getClass();
                c0634h4.f4714c = new u(abstractActivityC0630d11, c0640n);
            } else {
                AbstractActivityC0630d abstractActivityC0630d12 = c0634h4.f4712a;
                abstractActivityC0630d12.getClass();
                p pVar = new p(abstractActivityC0630d12);
                if (c0634h4.f4712a.e() == enumC0635i) {
                    o6 = O.opaque;
                } else {
                    o6 = O.transparent;
                }
                if (o6 == O.opaque) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                pVar.setOpaque(z4);
                c0634h4.f4712a.getClass();
                AbstractActivityC0630d abstractActivityC0630d13 = c0634h4.f4712a;
                abstractActivityC0630d13.getClass();
                c0634h4.f4714c = new u(abstractActivityC0630d13, pVar);
            }
            c0634h4.f4714c.f4755c0.add(c0634h4.f4722l);
            c0634h4.f4712a.getClass();
            u uVar = c0634h4.f4714c;
            W4.c cVar5 = c0634h4.f4713b;
            C0631e c0631e = uVar.t0;
            Objects.toString(cVar5);
            if (uVar.c()) {
                if (cVar5 != uVar.f4757e0) {
                    uVar.a();
                }
                c0634h4.f4714c.setId(i8);
                if (z3) {
                    u uVar2 = c0634h4.f4714c;
                    if (c0634h4.f4712a.e() == EnumC0635i.opaque) {
                        k8 = K.surface;
                    } else {
                        k8 = K.texture;
                    }
                    if (k8 == K.surface) {
                        if (c0634h4.f4717f != null) {
                            uVar2.getViewTreeObserver().removeOnPreDrawListener(c0634h4.f4717f);
                        }
                        c0634h4.f4717f = new ViewTreeObserverOnPreDrawListenerC0632f(c0634h4, uVar2);
                        uVar2.getViewTreeObserver().addOnPreDrawListener(c0634h4.f4717f);
                    } else {
                        throw new IllegalArgumentException("Cannot delay the first Android view draw when the render mode is not set to `RenderMode.surface`.");
                    }
                }
                setContentView(c0634h4.f4714c);
                Window window = getWindow();
                window.addFlags(Integer.MIN_VALUE);
                if (Build.VERSION.SDK_INT < 35) {
                    window.setStatusBarColor(1073741824);
                }
                window.getDecorView().setSystemUiVisibility(1280);
                return;
            }
            uVar.f4757e0 = cVar5;
            io.flutter.embedding.engine.renderer.l lVar = cVar5.f4928b;
            uVar.f4756d0 = lVar.f7797d;
            uVar.f4753a0.b(lVar);
            lVar.a(c0631e);
            if (uVar.f4749H) {
                lVar.f7794a.addResizingFlutterUiListener(uVar.f4770s0);
            }
            uVar.f4759g0 = new V0.a(uVar, uVar.f4757e0.f4934h);
            W4.c cVar6 = uVar.f4757e0;
            uVar.h0 = new io.flutter.plugin.editing.l(uVar, cVar6.f4943r, cVar6.f4938m, cVar6.f4944s, cVar6.f4945t);
            TextServicesManager textServicesManager = (TextServicesManager) uVar.getContext().getSystemService("textservices");
            uVar.f4765n0 = textServicesManager;
            uVar.f4760i0 = new io.flutter.plugin.editing.i(textServicesManager, uVar.f4757e0.f4941p);
            new io.flutter.plugin.editing.h(uVar, uVar.h0.f7866b, uVar.f4757e0.f4938m);
            uVar.f4761j0 = uVar.f4757e0.f4931e;
            uVar.f4762k0 = new C1567k(uVar);
            uVar.f4763l0 = new C0627a(uVar.f4757e0.f4928b, false);
            io.flutter.view.k kVar = new io.flutter.view.k(uVar, cVar5.f4932f, (AccessibilityManager) uVar.getContext().getSystemService("accessibility"), uVar.getContext().getContentResolver(), cVar5.f4946u);
            uVar.f4764m0 = kVar;
            kVar.f8445s = uVar.f4768q0;
            boolean isEnabled = kVar.f8430c.isEnabled();
            boolean isTouchExplorationEnabled = uVar.f4764m0.f8430c.isTouchExplorationEnabled();
            if (!uVar.f4757e0.f4928b.f7794a.getIsSoftwareRenderingEnabled()) {
                if (!isEnabled && !isTouchExplorationEnabled) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                uVar.setWillNotDraw(z6);
            } else {
                uVar.setWillNotDraw(false);
            }
            W4.c cVar7 = uVar.f4757e0;
            io.flutter.plugin.platform.u uVar3 = cVar7.f4944s;
            uVar3.f7971b0.f7902a = uVar.f4764m0;
            uVar3.f7964L = new C0627a(cVar7.f4928b, true);
            W4.c cVar8 = uVar.f4757e0;
            io.flutter.plugin.platform.t tVar = cVar8.f4945t;
            tVar.f7953a0.f7902a = uVar.f4764m0;
            tVar.f7947L = new C0627a(cVar8.f4928b, true);
            uVar.h0.f7866b.restartInput(uVar);
            uVar.d();
            uVar.getContext().getContentResolver().registerContentObserver(Settings.System.getUriFor("show_password"), false, uVar.f4769r0);
            uVar.e();
            io.flutter.plugin.platform.u uVar4 = cVar5.f4944s;
            SparseArray sparseArray = uVar4.f7974e0;
            SparseArray sparseArray2 = uVar4.f7975f0;
            SparseArray sparseArray3 = uVar4.h0;
            uVar4.f7966Q = uVar;
            for (int i9 = 0; i9 < sparseArray3.size(); i9++) {
                uVar4.f7966Q.addView((io.flutter.plugin.platform.l) sparseArray3.valueAt(i9));
            }
            for (int i10 = 0; i10 < sparseArray2.size(); i10++) {
                uVar4.f7966Q.addView((b5.b) sparseArray2.valueAt(i10));
            }
            for (int i11 = 0; i11 < sparseArray.size(); i11++) {
                ((io.flutter.plugin.platform.j) sparseArray.valueAt(i11)).getClass();
            }
            io.flutter.plugin.platform.t tVar2 = cVar5.f4945t;
            SparseArray sparseArray4 = tVar2.f7954b0;
            SparseArray sparseArray5 = tVar2.f7955c0;
            tVar2.f7949Q = uVar;
            for (int i12 = 0; i12 < sparseArray5.size(); i12++) {
                tVar2.f7949Q.addView((b5.b) sparseArray5.valueAt(i12));
            }
            for (int i13 = 0; i13 < sparseArray4.size(); i13++) {
                ((io.flutter.plugin.platform.j) sparseArray4.valueAt(i13)).getClass();
            }
            Iterator it2 = uVar.f4758f0.iterator();
            if (!it2.hasNext()) {
                if (uVar.f4756d0) {
                    c0631e.b();
                }
                c0634h4.f4714c.setId(i8);
                if (z3) {
                }
                setContentView(c0634h4.f4714c);
                Window window2 = getWindow();
                window2.addFlags(Integer.MIN_VALUE);
                if (Build.VERSION.SDK_INT < 35) {
                }
                window2.getDecorView().setSystemUiVisibility(1280);
                return;
            }
            it2.next().getClass();
            throw new ClassCastException();
        } catch (Throwable th2) {
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (m("onDestroy")) {
            this.f4704L.e();
            this.f4704L.f();
        }
        if (Build.VERSION.SDK_INT >= 33) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.f4706Q);
            this.f4703H = false;
        }
        C0634h c0634h = this.f4704L;
        if (c0634h != null) {
            c0634h.f4712a = null;
            c0634h.f4713b = null;
            c0634h.f4714c = null;
            c0634h.f4715d = null;
            c0634h.f4716e = null;
            this.f4704L = null;
        }
        this.f4705M.e(EnumC0716n.ON_DESTROY);
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (m("onNewIntent")) {
            C0634h c0634h = this.f4704L;
            c0634h.c();
            W4.c cVar = c0634h.f4713b;
            if (cVar != null) {
                n0 n0Var = cVar.f4930d;
                if (n0Var.g()) {
                    AbstractC1625a.b("FlutterEngineConnectionRegistry#onNewIntent");
                    try {
                        Iterator it = ((W4.d) n0Var.f279h).f4954e.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1021o) it.next()).onNewIntent(intent);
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
                    Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onNewIntent, but no Activity was attached.");
                }
                String d6 = c0634h.d(intent);
                if (d6 != null && !d6.isEmpty()) {
                    A.j jVar = c0634h.f4713b.f4935i;
                    jVar.getClass();
                    HashMap hashMap = new HashMap();
                    hashMap.put("location", d6);
                    ((MethodChannel) jVar.f24L).a("pushRouteInformation", hashMap, null);
                    return;
                }
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "onNewIntent() invoked before FlutterFragment was attached to an Activity.");
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        if (m("onPause")) {
            C0634h c0634h = this.f4704L;
            c0634h.c();
            c0634h.f4712a.getClass();
            W4.c cVar = c0634h.f4713b;
            if (cVar != null) {
                C0984g c0984g = cVar.f4933g;
                c0984g.b(EnumC0983f.INACTIVE, c0984g.f7541a);
            }
        }
        this.f4705M.e(EnumC0716n.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        if (m("onPostResume")) {
            C0634h c0634h = this.f4704L;
            c0634h.c();
            if (c0634h.f4713b != null) {
                io.flutter.plugin.platform.i iVar = c0634h.f4715d;
                if (iVar != null) {
                    iVar.b();
                }
                c0634h.f4713b.f4944s.i();
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "onPostResume() invoked before FlutterFragment was attached to an Activity.");
        }
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        if (m("onRequestPermissionsResult")) {
            C0634h c0634h = this.f4704L;
            c0634h.c();
            if (c0634h.f4713b != null) {
                Arrays.toString(strArr);
                Arrays.toString(iArr);
                n0 n0Var = c0634h.f4713b.f4930d;
                if (n0Var.g()) {
                    AbstractC1625a.b("FlutterEngineConnectionRegistry#onRequestPermissionsResult");
                    try {
                        Iterator it = ((W4.d) n0Var.f279h).f4952c.iterator();
                        while (true) {
                            boolean z3 = false;
                            while (it.hasNext()) {
                                if (((InterfaceC1022p) it.next()).onRequestPermissionsResult(i6, strArr, iArr) || z3) {
                                    z3 = true;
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
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onRequestPermissionsResult, but no Activity was attached.");
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "onRequestPermissionResult() invoked before FlutterFragment was attached to an Activity.");
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        this.f4705M.e(EnumC0716n.ON_RESUME);
        if (m("onResume")) {
            C0634h c0634h = this.f4704L;
            c0634h.c();
            c0634h.f4713b.f4928b.i();
            c0634h.f4712a.getClass();
            W4.c cVar = c0634h.f4713b;
            if (cVar != null) {
                C0984g c0984g = cVar.f4933g;
                c0984g.b(EnumC0983f.RESUMED, c0984g.f7541a);
            }
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (m("onSaveInstanceState")) {
            C0634h c0634h = this.f4704L;
            c0634h.c();
            if (c0634h.f4712a.l()) {
                bundle.putByteArray("framework", c0634h.f4713b.f4936k.f7502b);
            }
            c0634h.f4712a.getClass();
            Bundle bundle2 = new Bundle();
            n0 n0Var = c0634h.f4713b.f4930d;
            if (n0Var.g()) {
                AbstractC1625a.b("FlutterEngineConnectionRegistry#onSaveInstanceState");
                try {
                    ((W4.d) n0Var.f279h).h(bundle2);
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
            if (c0634h.f4712a.f() != null && !c0634h.f4712a.k()) {
                bundle.putBoolean("enableOnBackInvokedCallbackState", c0634h.f4712a.f4703H);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0094  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onStart() {
        String str;
        String d6;
        X4.a aVar;
        Bundle i6;
        super.onStart();
        this.f4705M.e(EnumC0716n.ON_START);
        if (m("onStart")) {
            C0634h c0634h = this.f4704L;
            c0634h.c();
            if (c0634h.f4712a.f() == null && !c0634h.f4713b.f4929c.f5184Y) {
                String h6 = c0634h.f4712a.h();
                if (h6 == null) {
                    AbstractActivityC0630d abstractActivityC0630d = c0634h.f4712a;
                    abstractActivityC0630d.getClass();
                    h6 = c0634h.d(abstractActivityC0630d.getIntent());
                    if (h6 == null) {
                        h6 = "/";
                    }
                }
                AbstractActivityC0630d abstractActivityC0630d2 = c0634h.f4712a;
                abstractActivityC0630d2.getClass();
                try {
                    i6 = abstractActivityC0630d2.i();
                } catch (PackageManager.NameNotFoundException unused) {
                }
                if (i6 != null) {
                    str = i6.getString("io.flutter.EntrypointUri");
                    c0634h.f4712a.g();
                    ((MethodChannel) c0634h.f4713b.f4935i.f24L).a("setInitialRoute", h6, null);
                    d6 = c0634h.f4712a.d();
                    if (d6 != null || d6.isEmpty()) {
                        d6 = (String) ((a5.d) C1567k.B().f12438L).f5515e.f3251c;
                    }
                    if (str != null) {
                        aVar = new X4.a(d6, c0634h.f4712a.g());
                    } else {
                        aVar = new X4.a(d6, str, c0634h.f4712a.g());
                    }
                    c0634h.f4713b.f4929c.c(aVar, (List) c0634h.f4712a.getIntent().getSerializableExtra("dart_entrypoint_args"));
                }
                str = null;
                c0634h.f4712a.g();
                ((MethodChannel) c0634h.f4713b.f4935i.f24L).a("setInitialRoute", h6, null);
                d6 = c0634h.f4712a.d();
                if (d6 != null) {
                }
                d6 = (String) ((a5.d) C1567k.B().f12438L).f5515e.f3251c;
                if (str != null) {
                }
                c0634h.f4713b.f4929c.c(aVar, (List) c0634h.f4712a.getIntent().getSerializableExtra("dart_entrypoint_args"));
            }
            Integer num = c0634h.f4721k;
            if (num != null) {
                c0634h.f4714c.setVisibility(num.intValue());
            }
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (m("onStop")) {
            C0634h c0634h = this.f4704L;
            c0634h.c();
            c0634h.f4712a.getClass();
            W4.c cVar = c0634h.f4713b;
            if (cVar != null) {
                C0984g c0984g = cVar.f4933g;
                c0984g.b(EnumC0983f.PAUSED, c0984g.f7541a);
            }
            c0634h.f4721k = Integer.valueOf(c0634h.f4714c.getVisibility());
            c0634h.f4714c.setVisibility(8);
            W4.c cVar2 = c0634h.f4713b;
            if (cVar2 != null) {
                cVar2.f4928b.f(40);
            }
        }
        this.f4705M.e(EnumC0716n.ON_STOP);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i6) {
        super.onTrimMemory(i6);
        if (m("onTrimMemory")) {
            C0634h c0634h = this.f4704L;
            c0634h.c();
            W4.c cVar = c0634h.f4713b;
            if (cVar != null) {
                if (c0634h.f4720i && i6 >= 10) {
                    FlutterJNI flutterJNI = cVar.f4929c.f5179H;
                    if (flutterJNI.isAttached()) {
                        flutterJNI.notifyLowMemoryWarning();
                    }
                    A.j jVar = c0634h.f4713b.f4942q;
                    jVar.getClass();
                    HashMap hashMap = new HashMap(1);
                    hashMap.put("type", "memoryPressure");
                    ((O3.y) jVar.f24L).H(hashMap, null);
                }
                c0634h.f4713b.f4928b.f(i6);
                io.flutter.plugin.platform.u uVar = c0634h.f4713b.f4944s;
                if (i6 < 40) {
                    uVar.getClass();
                    return;
                }
                Iterator it = uVar.f7972c0.values().iterator();
                while (it.hasNext()) {
                    ((io.flutter.plugin.platform.G) it.next()).f7901h.setSurface(null);
                }
            }
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        if (m("onUserLeaveHint")) {
            C0634h c0634h = this.f4704L;
            c0634h.c();
            W4.c cVar = c0634h.f4713b;
            if (cVar != null) {
                n0 n0Var = cVar.f4930d;
                if (n0Var.g()) {
                    AbstractC1625a.b("FlutterEngineConnectionRegistry#onUserLeaveHint");
                    try {
                        Iterator it = ((W4.d) n0Var.f279h).f4955f.iterator();
                        if (!it.hasNext()) {
                            Trace.endSection();
                            return;
                        } else {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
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
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onUserLeaveHint, but no Activity was attached.");
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "onUserLeaveHint() invoked before FlutterFragment was attached to an Activity.");
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
        if (m("onWindowFocusChanged")) {
            C0634h c0634h = this.f4704L;
            c0634h.c();
            c0634h.f4712a.getClass();
            W4.c cVar = c0634h.f4713b;
            if (cVar != null) {
                C0984g c0984g = cVar.f4933g;
                if (z3) {
                    c0984g.b((EnumC0983f) c0984g.f7542b, true);
                } else {
                    c0984g.b((EnumC0983f) c0984g.f7542b, false);
                }
            }
        }
    }
}
