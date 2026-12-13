package O6;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import l0.AbstractActivityC0918A;
import l0.C0930M;
import l0.C0942a;
import q.f1;
import v7.AbstractC1397a;

/* renamed from: O6.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractActivityC0211l extends AbstractActivityC0918A implements InterfaceC0205f, InterfaceC0204e {

    /* renamed from: L, reason: collision with root package name */
    public static final int f5116L = View.generateViewId();

    /* renamed from: K, reason: collision with root package name */
    public ComponentCallbacks2C0210k f5117K;

    @Override // O6.InterfaceC0204e
    public final void h(P6.b bVar) {
        ComponentCallbacks2C0210k componentCallbacks2C0210k = this.f5117K;
        if (componentCallbacks2C0210k == null || !componentCallbacks2C0210k.f5113l0.f5081g) {
            P7.i.s(bVar);
        }
    }

    @Override // O6.InterfaceC0205f
    public final P6.b i() {
        return null;
    }

    @Override // l0.AbstractActivityC0918A, f.l, android.app.Activity
    public final void onActivityResult(int i9, int i10, Intent intent) {
        super.onActivityResult(i9, i10, intent);
        this.f5117K.B(i9, i10, intent);
    }

    @Override // f.l, android.app.Activity
    public final void onBackPressed() {
        this.f5117K.a0();
    }

    @Override // l0.AbstractActivityC0918A, f.l, I.AbstractActivityC0059h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        int i9;
        ComponentCallbacks2C0210k componentCallbacks2C0210k;
        int i10;
        try {
            Bundle w9 = w();
            if (w9 != null && (i10 = w9.getInt("io.flutter.embedding.android.NormalTheme", -1)) != -1) {
                setTheme(i10);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("FlutterFragmentActivity", "Could not read meta-data for FlutterFragmentActivity. Using the launch theme as normal theme.");
        }
        this.f5117K = (ComponentCallbacks2C0210k) p().C("flutter_fragment");
        super.onCreate(bundle);
        if (s() == 2) {
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        FrameLayout frameLayout = new FrameLayout(this);
        int i11 = f5116L;
        frameLayout.setId(i11);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setContentView(frameLayout);
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        if (Build.VERSION.SDK_INT < 35) {
            window.setStatusBarColor(1073741824);
        }
        window.getDecorView().setSystemUiVisibility(1280);
        if (this.f5117K == null) {
            this.f5117K = (ComponentCallbacks2C0210k) p().C("flutter_fragment");
        }
        if (this.f5117K == null) {
            int s5 = s();
            int i12 = s() == 1 ? 1 : 2;
            int i13 = s5 == 1 ? 1 : 2;
            boolean z8 = i12 == 1;
            if (getIntent().getStringExtra("cached_engine_id") != null) {
                getIntent().getStringExtra("cached_engine_id");
                getIntent().getBooleanExtra("destroy_engine_with_activity", false);
                String stringExtra = getIntent().getStringExtra("cached_engine_id");
                int i14 = ComponentCallbacks2C0210k.f5111o0;
                boolean x8 = x();
                str = "flutter_fragment";
                boolean booleanExtra = getIntent().getBooleanExtra("destroy_engine_with_activity", false);
                try {
                    i9 = i11;
                    componentCallbacks2C0210k = (ComponentCallbacks2C0210k) ComponentCallbacks2C0210k.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    if (componentCallbacks2C0210k == null) {
                        throw new RuntimeException("The FlutterFragment subclass sent in the constructor (" + ComponentCallbacks2C0210k.class.getCanonicalName() + ") does not match the expected return type.");
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("cached_engine_id", stringExtra);
                    bundle2.putBoolean("destroy_engine_with_fragment", booleanExtra);
                    bundle2.putBoolean("handle_deeplinking", x8);
                    bundle2.putString("flutterview_render_mode", B2.v.r(i12));
                    bundle2.putString("flutterview_transparency_mode", B2.v.s(i13));
                    bundle2.putBoolean("should_attach_engine_to_activity", true);
                    bundle2.putBoolean("should_automatically_handle_on_back_pressed", true);
                    bundle2.putBoolean("should_delay_first_android_view_draw", z8);
                    componentCallbacks2C0210k.X(bundle2);
                } catch (Exception e9) {
                    throw new RuntimeException("Could not instantiate FlutterFragment subclass (" + ComponentCallbacks2C0210k.class.getName() + ")", e9);
                }
            } else {
                str = "flutter_fragment";
                i9 = i11;
                getIntent().getStringExtra("cached_engine_group_id");
                t();
                if (u() != null) {
                    u();
                }
                v();
                r();
                if (getIntent().getStringExtra("cached_engine_group_id") != null) {
                    String stringExtra2 = getIntent().getStringExtra("cached_engine_group_id");
                    int i15 = ComponentCallbacks2C0210k.f5111o0;
                    C0209j c0209j = new C0209j(stringExtra2);
                    c0209j.f5104b = t();
                    c0209j.f5105c = v();
                    c0209j.f5106d = x();
                    c0209j.f5107e = i12;
                    c0209j.f5108f = i13;
                    c0209j.f5110h = z8;
                    c0209j.f5109g = true;
                    try {
                        componentCallbacks2C0210k = (ComponentCallbacks2C0210k) ComponentCallbacks2C0210k.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        if (componentCallbacks2C0210k == null) {
                            throw new RuntimeException("The FlutterFragment subclass sent in the constructor (" + ComponentCallbacks2C0210k.class.getCanonicalName() + ") does not match the expected return type.");
                        }
                        componentCallbacks2C0210k.X(c0209j.a());
                    } catch (Exception e10) {
                        throw new RuntimeException("Could not instantiate FlutterFragment subclass (" + ComponentCallbacks2C0210k.class.getName() + ")", e10);
                    }
                } else {
                    int i16 = ComponentCallbacks2C0210k.f5111o0;
                    C0208i c0208i = new C0208i();
                    c0208i.f5092a = "main";
                    c0208i.f5093b = null;
                    c0208i.f5095d = "/";
                    c0208i.f5096e = false;
                    c0208i.f5097f = null;
                    c0208i.f5098g = null;
                    c0208i.f5099h = 1;
                    c0208i.f5100i = 2;
                    c0208i.f5101j = false;
                    c0208i.f5102k = false;
                    c0208i.f5092a = t();
                    c0208i.f5093b = u();
                    c0208i.f5094c = (List) getIntent().getSerializableExtra("dart_entrypoint_args");
                    c0208i.f5095d = v();
                    c0208i.f5097f = r();
                    c0208i.f5098g = D0.n.t(getIntent());
                    c0208i.f5096e = x();
                    c0208i.f5099h = i12;
                    c0208i.f5100i = i13;
                    c0208i.f5102k = z8;
                    c0208i.f5101j = true;
                    try {
                        componentCallbacks2C0210k = (ComponentCallbacks2C0210k) ComponentCallbacks2C0210k.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        if (componentCallbacks2C0210k == null) {
                            throw new RuntimeException("The FlutterFragment subclass sent in the constructor (" + ComponentCallbacks2C0210k.class.getCanonicalName() + ") does not match the expected return type.");
                        }
                        componentCallbacks2C0210k.X(c0208i.a());
                    } catch (Exception e11) {
                        throw new RuntimeException("Could not instantiate FlutterFragment subclass (" + ComponentCallbacks2C0210k.class.getName() + ")", e11);
                    }
                }
            }
            this.f5117K = componentCallbacks2C0210k;
            C0930M p9 = p();
            p9.getClass();
            C0942a c0942a = new C0942a(p9);
            c0942a.f(i9, this.f5117K, str, 1);
            c0942a.e(false, true);
        }
    }

    @Override // f.l, android.app.Activity
    public final void onNewIntent(Intent intent) {
        ComponentCallbacks2C0210k componentCallbacks2C0210k = this.f5117K;
        if (componentCallbacks2C0210k.d0("onNewIntent")) {
            C0203d c0203d = componentCallbacks2C0210k.f5113l0;
            c0203d.c();
            P6.b bVar = c0203d.f5076b;
            if (bVar != null) {
                E0.s sVar = bVar.f5322d;
                if (sVar.f()) {
                    AbstractC1397a.b("FlutterEngineConnectionRegistry#onNewIntent");
                    try {
                        Iterator it = ((HashSet) ((f1) sVar.f1991g).f15292e).iterator();
                        while (it.hasNext()) {
                            ((Z6.u) it.next()).onNewIntent(intent);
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
                String d4 = c0203d.d(intent);
                if (d4 != null && !d4.isEmpty()) {
                    D0.n nVar = c0203d.f5076b.f5327i;
                    nVar.getClass();
                    HashMap hashMap = new HashMap();
                    hashMap.put("location", d4);
                    ((Z6.r) nVar.f1314b).a("pushRouteInformation", hashMap, null);
                }
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "onNewIntent() invoked before FlutterFragment was attached to an Activity.");
            }
        }
        super.onNewIntent(intent);
    }

    @Override // l0.AbstractActivityC0918A, android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        ComponentCallbacks2C0210k componentCallbacks2C0210k = this.f5117K;
        if (componentCallbacks2C0210k.d0("onPostResume")) {
            C0203d c0203d = componentCallbacks2C0210k.f5113l0;
            c0203d.c();
            if (c0203d.f5076b == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onPostResume() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            H1.E e9 = c0203d.f5078d;
            if (e9 != null) {
                e9.n();
            }
            c0203d.f5076b.f5334r.l();
        }
    }

    @Override // l0.AbstractActivityC0918A, f.l, android.app.Activity
    public final void onRequestPermissionsResult(int i9, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i9, strArr, iArr);
        this.f5117K.K(i9, strArr, iArr);
    }

    @Override // f.l, android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i9) {
        super.onTrimMemory(i9);
        this.f5117K.onTrimMemory(i9);
    }

    @Override // f.l, android.app.Activity
    public final void onUserLeaveHint() {
        ComponentCallbacks2C0210k componentCallbacks2C0210k = this.f5117K;
        if (componentCallbacks2C0210k.d0("onUserLeaveHint")) {
            C0203d c0203d = componentCallbacks2C0210k.f5113l0;
            c0203d.c();
            P6.b bVar = c0203d.f5076b;
            if (bVar == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onUserLeaveHint() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            E0.s sVar = bVar.f5322d;
            if (!sVar.f()) {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onUserLeaveHint, but no Activity was attached.");
                return;
            }
            AbstractC1397a.b("FlutterEngineConnectionRegistry#onUserLeaveHint");
            try {
                Iterator it = ((HashSet) ((f1) sVar.f1991g).f15293f).iterator();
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

    public final String r() {
        String dataString;
        if ((getApplicationInfo().flags & 2) == 0 || !"android.intent.action.RUN".equals(getIntent().getAction()) || (dataString = getIntent().getDataString()) == null) {
            return null;
        }
        return dataString;
    }

    public final int s() {
        if (!getIntent().hasExtra("background_mode")) {
            return 1;
        }
        String stringExtra = getIntent().getStringExtra("background_mode");
        if (stringExtra == null) {
            throw new NullPointerException("Name is null");
        }
        if (stringExtra.equals("opaque")) {
            return 1;
        }
        if (stringExtra.equals("transparent")) {
            return 2;
        }
        throw new IllegalArgumentException("No enum constant io.flutter.embedding.android.FlutterActivityLaunchConfigs.BackgroundMode.".concat(stringExtra));
    }

    public final String t() {
        String string;
        try {
            Bundle w9 = w();
            string = w9 != null ? w9.getString("io.flutter.Entrypoint") : null;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return string != null ? string : "main";
    }

    public final String u() {
        try {
            Bundle w9 = w();
            if (w9 != null) {
                return w9.getString("io.flutter.EntrypointUri");
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final String v() {
        if (getIntent().hasExtra("route")) {
            return getIntent().getStringExtra("route");
        }
        try {
            Bundle w9 = w();
            if (w9 != null) {
                return w9.getString("io.flutter.InitialRoute");
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final Bundle w() {
        return getPackageManager().getActivityInfo(getComponentName(), 128).metaData;
    }

    public final boolean x() {
        try {
            Bundle w9 = w();
            if (w9 == null || !w9.containsKey("flutter_deeplinking_enabled")) {
                return true;
            }
            return w9.getBoolean("flutter_deeplinking_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    @Override // O6.InterfaceC0204e
    public final void f(P6.b bVar) {
    }
}
