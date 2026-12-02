package e;

import B.C0006d;
import B0.D;
import B0.F;
import B0.H;
import O2.AbstractC0379w5;
import O2.I7;
import android.app.Application;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.C0724w;
import androidx.lifecycle.EnumC0717o;
import androidx.lifecycle.InterfaceC0711i;
import androidx.lifecycle.J;
import androidx.lifecycle.L;
import androidx.lifecycle.P;
import androidx.lifecycle.W;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import c0.AbstractActivityC0754c;
import c0.C0756e;
import com.github.dart_lang.jni.R;
import f.C0927a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import m0.InterfaceC1392a;
import s5.C1682j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class l extends AbstractActivityC0754c implements b0, InterfaceC0711i, M0.f, x, g.h, d0.f {

    /* renamed from: k0 */
    public static final /* synthetic */ int f7214k0 = 0;

    /* renamed from: L */
    public final C0927a f7215L;

    /* renamed from: M */
    public final e3.m f7216M;

    /* renamed from: Q */
    public final C0006d f7217Q;

    /* renamed from: X */
    public a0 f7218X;

    /* renamed from: Y */
    public final i f7219Y;

    /* renamed from: Z */
    public final C1682j f7220Z;

    /* renamed from: a0 */
    public final j f7221a0;

    /* renamed from: b0 */
    public final CopyOnWriteArrayList f7222b0;

    /* renamed from: c0 */
    public final CopyOnWriteArrayList f7223c0;

    /* renamed from: d0 */
    public final CopyOnWriteArrayList f7224d0;

    /* renamed from: e0 */
    public final CopyOnWriteArrayList f7225e0;

    /* renamed from: f0 */
    public final CopyOnWriteArrayList f7226f0;

    /* renamed from: g0 */
    public final CopyOnWriteArrayList f7227g0;
    public boolean h0;

    /* renamed from: i0 */
    public boolean f7228i0;

    /* renamed from: j0 */
    public final C1682j f7229j0;

    public l() {
        C0927a c0927a = new C0927a();
        this.f7215L = c0927a;
        H h6 = (H) this;
        this.f7216M = new e3.m(new RunnableC0912d(h6, 0));
        C0006d c0006d = new C0006d(this);
        this.f7217Q = c0006d;
        this.f7219Y = new i(h6);
        this.f7220Z = I7.b(new k(h6, 2));
        new AtomicInteger();
        this.f7221a0 = new j(h6);
        this.f7222b0 = new CopyOnWriteArrayList();
        this.f7223c0 = new CopyOnWriteArrayList();
        this.f7224d0 = new CopyOnWriteArrayList();
        this.f7225e0 = new CopyOnWriteArrayList();
        this.f7226f0 = new CopyOnWriteArrayList();
        this.f7227g0 = new CopyOnWriteArrayList();
        C0724w c0724w = this.f6331H;
        if (c0724w != null) {
            c0724w.a(new C0913e(0, h6));
            this.f6331H.a(new C0913e(1, h6));
            this.f6331H.a(new M0.b(4, h6));
            c0006d.h();
            P.d(this);
            ((M0.e) c0006d.f237M).c("android:support:activity-result", new D(h6, 1));
            F f2 = new F(h6, 1);
            l lVar = (l) c0927a.f7363a;
            if (lVar != null) {
                f2.a(lVar);
            }
            ((CopyOnWriteArraySet) c0927a.f7364b).add(f2);
            I7.b(new k(h6, 0));
            this.f7229j0 = I7.b(new k(h6, 3));
            return;
        }
        throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
    }

    @Override // androidx.lifecycle.InterfaceC0722u
    public final C0724w a() {
        return this.f6331H;
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        i();
        View decorView = getWindow().getDecorView();
        G5.i.e("window.decorView", decorView);
        this.f7219Y.a(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // e.x
    public final w b() {
        return (w) this.f7229j0.getValue();
    }

    @Override // M0.f
    public final M0.e c() {
        return (M0.e) this.f7217Q.f237M;
    }

    @Override // d0.f
    public final void d(InterfaceC1392a interfaceC1392a) {
        G5.i.f("listener", interfaceC1392a);
        this.f7222b0.add(interfaceC1392a);
    }

    @Override // d0.f
    public final void e(InterfaceC1392a interfaceC1392a) {
        G5.i.f("listener", interfaceC1392a);
        this.f7222b0.remove(interfaceC1392a);
    }

    @Override // androidx.lifecycle.InterfaceC0711i
    public final D0.b f() {
        Bundle bundle;
        D0.b bVar = new D0.b(0);
        LinkedHashMap linkedHashMap = (LinkedHashMap) bVar.f602a;
        if (getApplication() != null) {
            W w6 = W.f6032a;
            Application application = getApplication();
            G5.i.e("application", application);
            linkedHashMap.put(w6, application);
        }
        linkedHashMap.put(P.f6005a, this);
        linkedHashMap.put(P.f6006b, this);
        Intent intent = getIntent();
        if (intent != null) {
            bundle = intent.getExtras();
        } else {
            bundle = null;
        }
        if (bundle != null) {
            linkedHashMap.put(P.f6007c, bundle);
        }
        return bVar;
    }

    @Override // androidx.lifecycle.b0
    public final a0 g() {
        if (getApplication() != null) {
            if (this.f7218X == null) {
                h hVar = (h) getLastNonConfigurationInstance();
                if (hVar != null) {
                    this.f7218X = hVar.f7199a;
                }
                if (this.f7218X == null) {
                    this.f7218X = new a0();
                }
            }
            a0 a0Var = this.f7218X;
            G5.i.c(a0Var);
            return a0Var;
        }
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
    }

    public final void i() {
        View decorView = getWindow().getDecorView();
        G5.i.e("window.decorView", decorView);
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        G5.i.e("window.decorView", decorView2);
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        G5.i.e("window.decorView", decorView3);
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        G5.i.e("window.decorView", decorView4);
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        G5.i.e("window.decorView", decorView5);
        decorView5.setTag(R.id.report_drawn, this);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i6, int i7, Intent intent) {
        if (!this.f7221a0.a(i6, i7, intent)) {
            super.onActivityResult(i6, i7, intent);
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        b().b();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        G5.i.f("newConfig", configuration);
        super.onConfigurationChanged(configuration);
        Iterator it = this.f7222b0.iterator();
        while (it.hasNext()) {
            ((InterfaceC1392a) it.next()).accept(configuration);
        }
    }

    @Override // c0.AbstractActivityC0754c, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f7217Q.i(bundle);
        C0927a c0927a = this.f7215L;
        c0927a.getClass();
        c0927a.f7363a = this;
        Iterator it = ((CopyOnWriteArraySet) c0927a.f7364b).iterator();
        while (it.hasNext()) {
            ((F) it.next()).a(this);
        }
        super.onCreate(bundle);
        int i6 = L.f5994L;
        J.b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i6, Menu menu) {
        G5.i.f("menu", menu);
        if (i6 == 0) {
            super.onCreatePanelMenu(i6, menu);
            getMenuInflater();
            Iterator it = ((CopyOnWriteArrayList) this.f7216M.f7338Q).iterator();
            while (it.hasNext()) {
                ((B0.P) it.next()).f430a.k();
            }
            return true;
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i6, MenuItem menuItem) {
        G5.i.f("item", menuItem);
        if (super.onMenuItemSelected(i6, menuItem)) {
            return true;
        }
        if (i6 == 0) {
            Iterator it = ((CopyOnWriteArrayList) this.f7216M.f7338Q).iterator();
            while (it.hasNext()) {
                if (((B0.P) it.next()).f430a.p()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z3) {
        if (this.h0) {
            return;
        }
        Iterator it = this.f7225e0.iterator();
        while (it.hasNext()) {
            ((InterfaceC1392a) it.next()).accept(new C0756e(z3));
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        G5.i.f("intent", intent);
        super.onNewIntent(intent);
        Iterator it = this.f7224d0.iterator();
        while (it.hasNext()) {
            ((InterfaceC1392a) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i6, Menu menu) {
        G5.i.f("menu", menu);
        Iterator it = ((CopyOnWriteArrayList) this.f7216M.f7338Q).iterator();
        while (it.hasNext()) {
            ((B0.P) it.next()).f430a.q();
        }
        super.onPanelClosed(i6, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z3) {
        if (this.f7228i0) {
            return;
        }
        Iterator it = this.f7226f0.iterator();
        while (it.hasNext()) {
            ((InterfaceC1392a) it.next()).accept(new c0.P(z3));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i6, View view, Menu menu) {
        G5.i.f("menu", menu);
        if (i6 == 0) {
            super.onPreparePanel(i6, view, menu);
            Iterator it = ((CopyOnWriteArrayList) this.f7216M.f7338Q).iterator();
            while (it.hasNext()) {
                ((B0.P) it.next()).f430a.t();
            }
            return true;
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        G5.i.f("permissions", strArr);
        G5.i.f("grantResults", iArr);
        if (!this.f7221a0.a(i6, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            super.onRequestPermissionsResult(i6, strArr, iArr);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, e.h] */
    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        h hVar;
        a0 a0Var = this.f7218X;
        if (a0Var == null && (hVar = (h) getLastNonConfigurationInstance()) != null) {
            a0Var = hVar.f7199a;
        }
        if (a0Var == null) {
            return null;
        }
        ?? obj = new Object();
        obj.f7199a = a0Var;
        return obj;
    }

    @Override // c0.AbstractActivityC0754c, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        G5.i.f("outState", bundle);
        C0724w c0724w = this.f6331H;
        if (c0724w != null) {
            c0724w.g(EnumC0717o.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.f7217Q.j(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i6) {
        super.onTrimMemory(i6);
        Iterator it = this.f7223c0.iterator();
        while (it.hasNext()) {
            ((InterfaceC1392a) it.next()).accept(Integer.valueOf(i6));
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.f7227g0.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (AbstractC0379w5.b()) {
                Trace.beginSection(AbstractC0379w5.d("reportFullyDrawn() for ComponentActivity"));
            }
            super.reportFullyDrawn();
            n nVar = (n) this.f7220Z.getValue();
            synchronized (nVar.f7234b) {
                try {
                    nVar.f7235c = true;
                    Iterator it = nVar.f7236d.iterator();
                    while (it.hasNext()) {
                        ((Function0) it.next()).invoke();
                    }
                    nVar.f7236d.clear();
                } finally {
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i6) {
        i();
        View decorView = getWindow().getDecorView();
        G5.i.e("window.decorView", decorView);
        this.f7219Y.a(decorView);
        super.setContentView(i6);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i6) {
        G5.i.f("intent", intent);
        super.startActivityForResult(intent, i6);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9) {
        G5.i.f("intent", intentSender);
        super.startIntentSenderForResult(intentSender, i6, intent, i7, i8, i9);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i6, Bundle bundle) {
        G5.i.f("intent", intent);
        super.startActivityForResult(intent, i6, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9, Bundle bundle) {
        G5.i.f("intent", intentSender);
        super.startIntentSenderForResult(intentSender, i6, intent, i7, i8, i9, bundle);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z3, Configuration configuration) {
        G5.i.f("newConfig", configuration);
        this.h0 = true;
        try {
            super.onMultiWindowModeChanged(z3, configuration);
            this.h0 = false;
            Iterator it = this.f7225e0.iterator();
            while (it.hasNext()) {
                ((InterfaceC1392a) it.next()).accept(new C0756e(z3));
            }
        } catch (Throwable th) {
            this.h0 = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z3, Configuration configuration) {
        G5.i.f("newConfig", configuration);
        this.f7228i0 = true;
        try {
            super.onPictureInPictureModeChanged(z3, configuration);
            this.f7228i0 = false;
            Iterator it = this.f7226f0.iterator();
            while (it.hasNext()) {
                ((InterfaceC1392a) it.next()).accept(new c0.P(z3));
            }
        } catch (Throwable th) {
            this.f7228i0 = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        i();
        View decorView = getWindow().getDecorView();
        G5.i.e("window.decorView", decorView);
        this.f7219Y.a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        i();
        View decorView = getWindow().getDecorView();
        G5.i.e("window.decorView", decorView);
        this.f7219Y.a(decorView);
        super.setContentView(view, layoutParams);
    }
}
