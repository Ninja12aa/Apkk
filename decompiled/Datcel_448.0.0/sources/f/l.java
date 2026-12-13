package f;

import B2.x;
import I.AbstractActivityC0059h;
import I.C0060i;
import I.V;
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
import androidx.lifecycle.C0410v;
import androidx.lifecycle.I;
import androidx.lifecycle.InterfaceC0398i;
import androidx.lifecycle.K;
import androidx.lifecycle.P;
import androidx.lifecycle.W;
import androidx.lifecycle.X;
import androidx.lifecycle.Z;
import androidx.lifecycle.a0;
import com.linn.datcel.R;
import g.C0726a;
import g.InterfaceC0727b;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import l0.AbstractActivityC0918A;
import l0.C0922E;
import o0.C1021b;
import o4.AbstractC1032b;
import x7.C1499h;

/* loaded from: classes.dex */
public abstract class l extends AbstractActivityC0059h implements a0, InterfaceC0398i, O1.f, w, J.f {

    /* renamed from: A, reason: collision with root package name */
    public final CopyOnWriteArrayList f11867A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f11868B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f11869C;

    /* renamed from: D, reason: collision with root package name */
    public final C1499h f11870D;

    /* renamed from: E, reason: collision with root package name */
    public final C1499h f11871E;

    /* renamed from: b, reason: collision with root package name */
    public final C0726a f11872b = new C0726a();

    /* renamed from: c, reason: collision with root package name */
    public final p2.b f11873c;

    /* renamed from: d, reason: collision with root package name */
    public final I0.f f11874d;

    /* renamed from: e, reason: collision with root package name */
    public Z f11875e;

    /* renamed from: f, reason: collision with root package name */
    public final j f11876f;

    /* renamed from: t, reason: collision with root package name */
    public final C1499h f11877t;

    /* renamed from: u, reason: collision with root package name */
    public final k f11878u;

    /* renamed from: v, reason: collision with root package name */
    public final CopyOnWriteArrayList f11879v;

    /* renamed from: w, reason: collision with root package name */
    public final CopyOnWriteArrayList f11880w;

    /* renamed from: x, reason: collision with root package name */
    public final CopyOnWriteArrayList f11881x;

    /* renamed from: y, reason: collision with root package name */
    public final CopyOnWriteArrayList f11882y;

    /* renamed from: z, reason: collision with root package name */
    public final CopyOnWriteArrayList f11883z;

    public l() {
        AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) this;
        this.f11873c = new p2.b(new c(abstractActivityC0918A, 0));
        I0.f fVar = new I0.f(this);
        this.f11874d = fVar;
        this.f11876f = new j(abstractActivityC0918A);
        this.f11877t = AbstractC1032b.D(new d(abstractActivityC0918A, 1));
        new AtomicInteger();
        this.f11878u = new k(abstractActivityC0918A);
        this.f11879v = new CopyOnWriteArrayList();
        this.f11880w = new CopyOnWriteArrayList();
        this.f11881x = new CopyOnWriteArrayList();
        this.f11882y = new CopyOnWriteArrayList();
        this.f11883z = new CopyOnWriteArrayList();
        this.f11867A = new CopyOnWriteArrayList();
        C0410v c0410v = this.f2946a;
        if (c0410v == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        c0410v.a(new f(abstractActivityC0918A, 0));
        this.f2946a.a(new f(abstractActivityC0918A, 1));
        this.f2946a.a(new O1.b(abstractActivityC0918A, 3));
        fVar.b();
        P.d(this);
        ((O1.e) fVar.f3032d).g("android:support:activity-result", new g(abstractActivityC0918A, 0));
        m(new h(abstractActivityC0918A, 0));
        this.f11870D = AbstractC1032b.D(new d(abstractActivityC0918A, 2));
        this.f11871E = AbstractC1032b.D(new d(abstractActivityC0918A, 3));
    }

    public static void l(AbstractActivityC0918A abstractActivityC0918A) {
        try {
            super.onBackPressed();
        } catch (IllegalStateException e9) {
            if (!kotlin.jvm.internal.k.a(e9.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                throw e9;
            }
        } catch (NullPointerException e10) {
            if (!kotlin.jvm.internal.k.a(e10.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                throw e10;
            }
        }
    }

    @Override // f.w
    public final v a() {
        return (v) this.f11871E.getValue();
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        o();
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.k.e(decorView, "getDecorView(...)");
        this.f11876f.a(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // O1.f
    public final O1.e b() {
        return (O1.e) this.f11874d.f3032d;
    }

    @Override // J.f
    public final void c(T.a listener) {
        kotlin.jvm.internal.k.f(listener, "listener");
        this.f11879v.remove(listener);
    }

    @Override // J.f
    public final void d(T.a listener) {
        kotlin.jvm.internal.k.f(listener, "listener");
        this.f11879v.add(listener);
    }

    @Override // androidx.lifecycle.InterfaceC0398i
    public final C1021b g() {
        C1021b c1021b = new C1021b(0);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = (LinkedHashMap) c1021b.f10757a;
        if (application != null) {
            linkedHashMap.put(W.f9088d, getApplication());
        }
        linkedHashMap.put(P.f9071a, this);
        linkedHashMap.put(P.f9072b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(P.f9073c, extras);
        }
        return c1021b;
    }

    @Override // androidx.lifecycle.a0
    public final Z j() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this.f11875e == null) {
            i iVar = (i) getLastNonConfigurationInstance();
            if (iVar != null) {
                this.f11875e = iVar.f11854a;
            }
            if (this.f11875e == null) {
                this.f11875e = new Z();
            }
        }
        Z z8 = this.f11875e;
        kotlin.jvm.internal.k.c(z8);
        return z8;
    }

    @Override // androidx.lifecycle.InterfaceC0408t
    public final C0410v k() {
        return this.f2946a;
    }

    public final void m(InterfaceC0727b interfaceC0727b) {
        C0726a c0726a = this.f11872b;
        c0726a.getClass();
        l lVar = c0726a.f12043b;
        if (lVar != null) {
            interfaceC0727b.a(lVar);
        }
        c0726a.f12042a.add(interfaceC0727b);
    }

    public final X n() {
        return (X) this.f11870D.getValue();
    }

    public final void o() {
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.k.e(decorView, "getDecorView(...)");
        P.f(decorView, this);
        View decorView2 = getWindow().getDecorView();
        kotlin.jvm.internal.k.e(decorView2, "getDecorView(...)");
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        kotlin.jvm.internal.k.e(decorView3, "getDecorView(...)");
        s8.k.r(decorView3, this);
        View decorView4 = getWindow().getDecorView();
        kotlin.jvm.internal.k.e(decorView4, "getDecorView(...)");
        x.u(decorView4, this);
        View decorView5 = getWindow().getDecorView();
        kotlin.jvm.internal.k.e(decorView5, "getDecorView(...)");
        decorView5.setTag(R.id.report_drawn, this);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i9, int i10, Intent intent) {
        if (this.f11878u.a(i9, i10, intent)) {
            return;
        }
        super.onActivityResult(i9, i10, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        a().c();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.k.f(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Iterator it = this.f11879v.iterator();
        kotlin.jvm.internal.k.e(it, "iterator(...)");
        while (it.hasNext()) {
            ((T.a) it.next()).accept(newConfig);
        }
    }

    @Override // I.AbstractActivityC0059h, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f11874d.c(bundle);
        C0726a c0726a = this.f11872b;
        c0726a.getClass();
        c0726a.f12043b = this;
        Iterator it = c0726a.f12042a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0727b) it.next()).a(this);
        }
        super.onCreate(bundle);
        int i9 = K.f9058b;
        I.b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i9, Menu menu) {
        kotlin.jvm.internal.k.f(menu, "menu");
        if (i9 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i9, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.f11873c.f14913c).iterator();
        while (it.hasNext()) {
            ((C0922E) it.next()).f13745a.k();
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i9, MenuItem item) {
        kotlin.jvm.internal.k.f(item, "item");
        if (super.onMenuItemSelected(i9, item)) {
            return true;
        }
        if (i9 == 0) {
            Iterator it = ((CopyOnWriteArrayList) this.f11873c.f14913c).iterator();
            while (it.hasNext()) {
                if (((C0922E) it.next()).f13745a.p()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z8) {
        if (this.f11868B) {
            return;
        }
        Iterator it = this.f11882y.iterator();
        kotlin.jvm.internal.k.e(it, "iterator(...)");
        while (it.hasNext()) {
            ((T.a) it.next()).accept(new C0060i(z8));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        kotlin.jvm.internal.k.f(intent, "intent");
        super.onNewIntent(intent);
        Iterator it = this.f11881x.iterator();
        kotlin.jvm.internal.k.e(it, "iterator(...)");
        while (it.hasNext()) {
            ((T.a) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i9, Menu menu) {
        kotlin.jvm.internal.k.f(menu, "menu");
        Iterator it = ((CopyOnWriteArrayList) this.f11873c.f14913c).iterator();
        while (it.hasNext()) {
            ((C0922E) it.next()).f13745a.q();
        }
        super.onPanelClosed(i9, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z8) {
        if (this.f11869C) {
            return;
        }
        Iterator it = this.f11883z.iterator();
        kotlin.jvm.internal.k.e(it, "iterator(...)");
        while (it.hasNext()) {
            ((T.a) it.next()).accept(new V(z8));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i9, View view, Menu menu) {
        kotlin.jvm.internal.k.f(menu, "menu");
        if (i9 != 0) {
            return true;
        }
        super.onPreparePanel(i9, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.f11873c.f14913c).iterator();
        while (it.hasNext()) {
            ((C0922E) it.next()).f13745a.t();
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i9, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.k.f(permissions, "permissions");
        kotlin.jvm.internal.k.f(grantResults, "grantResults");
        if (this.f11878u.a(i9, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", permissions).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", grantResults))) {
            return;
        }
        super.onRequestPermissionsResult(i9, permissions, grantResults);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        i iVar;
        Z z8 = this.f11875e;
        if (z8 == null && (iVar = (i) getLastNonConfigurationInstance()) != null) {
            z8 = iVar.f11854a;
        }
        if (z8 == null) {
            return null;
        }
        i iVar2 = new i();
        iVar2.f11854a = z8;
        return iVar2;
    }

    @Override // I.AbstractActivityC0059h, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.k.f(outState, "outState");
        C0410v c0410v = this.f2946a;
        if (c0410v != null) {
            c0410v.g();
        }
        super.onSaveInstanceState(outState);
        this.f11874d.d(outState);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i9) {
        super.onTrimMemory(i9);
        Iterator it = this.f11880w.iterator();
        kotlin.jvm.internal.k.e(it, "iterator(...)");
        while (it.hasNext()) {
            ((T.a) it.next()).accept(Integer.valueOf(i9));
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.f11867A.iterator();
        kotlin.jvm.internal.k.e(it, "iterator(...)");
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (android.support.v4.media.session.b.w()) {
                Trace.beginSection(android.support.v4.media.session.b.B("reportFullyDrawn() for ComponentActivity"));
            }
            super.reportFullyDrawn();
            n nVar = (n) this.f11877t.getValue();
            synchronized (nVar.f11888b) {
                try {
                    nVar.f11889c = true;
                    Iterator it = nVar.f11890d.iterator();
                    while (it.hasNext()) {
                        ((I7.a) it.next()).invoke();
                    }
                    nVar.f11890d.clear();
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
    public void setContentView(int i9) {
        o();
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.k.e(decorView, "getDecorView(...)");
        this.f11876f.a(decorView);
        super.setContentView(i9);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i9) {
        kotlin.jvm.internal.k.f(intent, "intent");
        super.startActivityForResult(intent, i9);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intent, int i9, Intent intent2, int i10, int i11, int i12) {
        kotlin.jvm.internal.k.f(intent, "intent");
        super.startIntentSenderForResult(intent, i9, intent2, i10, i11, i12);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i9, Bundle bundle) {
        kotlin.jvm.internal.k.f(intent, "intent");
        super.startActivityForResult(intent, i9, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intent, int i9, Intent intent2, int i10, int i11, int i12, Bundle bundle) {
        kotlin.jvm.internal.k.f(intent, "intent");
        super.startIntentSenderForResult(intent, i9, intent2, i10, i11, i12, bundle);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z8, Configuration newConfig) {
        kotlin.jvm.internal.k.f(newConfig, "newConfig");
        this.f11868B = true;
        try {
            super.onMultiWindowModeChanged(z8, newConfig);
            this.f11868B = false;
            Iterator it = this.f11882y.iterator();
            kotlin.jvm.internal.k.e(it, "iterator(...)");
            while (it.hasNext()) {
                ((T.a) it.next()).accept(new C0060i(z8));
            }
        } catch (Throwable th) {
            this.f11868B = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z8, Configuration newConfig) {
        kotlin.jvm.internal.k.f(newConfig, "newConfig");
        this.f11869C = true;
        try {
            super.onPictureInPictureModeChanged(z8, newConfig);
            this.f11869C = false;
            Iterator it = this.f11883z.iterator();
            kotlin.jvm.internal.k.e(it, "iterator(...)");
            while (it.hasNext()) {
                ((T.a) it.next()).accept(new V(z8));
            }
        } catch (Throwable th) {
            this.f11869C = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        o();
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.k.e(decorView, "getDecorView(...)");
        this.f11876f.a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        o();
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.k.e(decorView, "getDecorView(...)");
        this.f11876f.a(decorView);
        super.setContentView(view, layoutParams);
    }
}
