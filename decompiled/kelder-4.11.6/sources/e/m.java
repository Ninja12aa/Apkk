package e;

import X2.AbstractC0239e4;
import X2.AbstractC0317s;
import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.C0644a0;
import androidx.fragment.app.M;
import androidx.lifecycle.AbstractC0691p;
import androidx.lifecycle.C0697w;
import androidx.lifecycle.EnumC0689n;
import androidx.lifecycle.EnumC0690o;
import androidx.lifecycle.InterfaceC0685j;
import androidx.lifecycle.InterfaceC0693s;
import androidx.lifecycle.InterfaceC0695u;
import androidx.lifecycle.L;
import androidx.lifecycle.N;
import androidx.lifecycle.O;
import androidx.lifecycle.T;
import androidx.lifecycle.Z;
import androidx.lifecycle.b0;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import f.C1315a;
import f.InterfaceC1316b;
import g.AbstractC1332c;
import g.AbstractC1337h;
import g.InterfaceC1331b;
import g.InterfaceC1338i;
import h.AbstractC1423b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import k0.AbstractActivityC1482c;
import k0.C1485f;
import kotlin.jvm.internal.y;
import mx.kelder.R;
import w0.C1825j;
import w0.C1826k;
import w0.InterfaceC1823h;
import w0.InterfaceC1827l;

/* loaded from: classes.dex */
public abstract class m extends AbstractActivityC1482c implements e0, InterfaceC0685j, b1.g, x, InterfaceC1338i, l0.d, l0.e, k0.s, k0.t, InterfaceC1823h {
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";
    private static final h Companion = new h();
    private d0 _viewModelStore;
    private final AbstractC1337h activityResultRegistry;
    private int contentLayoutId;
    private final C1315a contextAwareHelper = new C1315a();
    private final F4.d defaultViewModelProviderFactory$delegate;
    private boolean dispatchingOnMultiWindowModeChanged;
    private boolean dispatchingOnPictureInPictureModeChanged;
    private final F4.d fullyDrawnReporter$delegate;
    private final C1826k menuHostHelper;
    private final AtomicInteger nextLocalRequestCode;
    private final F4.d onBackPressedDispatcher$delegate;
    private final F4.d onBackPressedInput$delegate;
    private final CopyOnWriteArrayList<v0.a> onConfigurationChangedListeners;
    private final CopyOnWriteArrayList<v0.a> onMultiWindowModeChangedListeners;
    private final CopyOnWriteArrayList<v0.a> onNewIntentListeners;
    private final CopyOnWriteArrayList<v0.a> onPictureInPictureModeChangedListeners;
    private final CopyOnWriteArrayList<v0.a> onTrimMemoryListeners;
    private final CopyOnWriteArrayList<Runnable> onUserLeaveHintListeners;
    private final j reportFullyDrawnExecutor;
    private final b1.f savedStateRegistryController;

    public m() {
        final M m6 = (M) this;
        this.menuHostHelper = new C1826k(new RunnableC1277b(m6, 1));
        b1.f fVar = new b1.f(this);
        this.savedStateRegistryController = fVar;
        this.reportFullyDrawnExecutor = new k(m6);
        this.fullyDrawnReporter$delegate = AbstractC0317s.b(new d(m6, 1));
        this.nextLocalRequestCode = new AtomicInteger();
        this.activityResultRegistry = new l(m6);
        this.onConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.onTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.onNewIntentListeners = new CopyOnWriteArrayList<>();
        this.onMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onUserLeaveHintListeners = new CopyOnWriteArrayList<>();
        this.onBackPressedInput$delegate = AbstractC0317s.b(new d(m6, 2));
        if (getLifecycle() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        getLifecycle().a(new f(0, m6));
        int i5 = 1;
        getLifecycle().a(new f(i5, m6));
        getLifecycle().a(new b1.b(m6, i5));
        fVar.a();
        T.d(this);
        getSavedStateRegistry().c(ACTIVITY_RESULT_TAG, new O(1, m6));
        addOnContextAvailableListener(new InterfaceC1316b() { // from class: e.g
            @Override // f.InterfaceC1316b
            public final void a(m mVar) {
                m.e(M.this, mVar);
            }
        });
        this.defaultViewModelProviderFactory$delegate = AbstractC0317s.b(new d(m6, 3));
        this.onBackPressedDispatcher$delegate = AbstractC0317s.b(new d(m6, 4));
    }

    public static Bundle a(M m6) {
        Bundle bundle = new Bundle();
        AbstractC1337h abstractC1337h = ((m) m6).activityResultRegistry;
        abstractC1337h.getClass();
        LinkedHashMap linkedHashMap = abstractC1337h.f8927b;
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(abstractC1337h.f8929d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(abstractC1337h.f8932g));
        return bundle;
    }

    public static final void access$ensureViewModelStore(m mVar) {
        if (mVar._viewModelStore == null) {
            i iVar = (i) mVar.getLastNonConfigurationInstance();
            if (iVar != null) {
                mVar._viewModelStore = iVar.f8477b;
            }
            if (mVar._viewModelStore == null) {
                mVar._viewModelStore = new d0();
            }
        }
    }

    public static p b(M m6) {
        return new p(((m) m6).reportFullyDrawnExecutor, new d(m6, 0));
    }

    public static void c(M m6, InterfaceC0695u interfaceC0695u, EnumC0689n enumC0689n) {
        if (enumC0689n == EnumC0689n.ON_DESTROY) {
            ((m) m6).contextAwareHelper.f8803b = null;
            if (!m6.isChangingConfigurations()) {
                m6.getViewModelStore().a();
            }
            k kVar = (k) ((m) m6).reportFullyDrawnExecutor;
            M m7 = kVar.f8481V;
            m7.getWindow().getDecorView().removeCallbacks(kVar);
            m7.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(kVar);
        }
    }

    public static void d(M m6) {
        try {
            super.onBackPressed();
        } catch (IllegalStateException e6) {
            if (!kotlin.jvm.internal.l.a(e6.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                throw e6;
            }
        } catch (NullPointerException e7) {
            if (!kotlin.jvm.internal.l.a(e7.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                throw e7;
            }
        }
    }

    public static void e(M m6, m it) {
        kotlin.jvm.internal.l.f(it, "it");
        Bundle a3 = m6.getSavedStateRegistry().a(ACTIVITY_RESULT_TAG);
        if (a3 != null) {
            AbstractC1337h abstractC1337h = ((m) m6).activityResultRegistry;
            abstractC1337h.getClass();
            ArrayList<Integer> integerArrayList = a3.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = a3.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList == null || integerArrayList == null) {
                return;
            }
            ArrayList<String> stringArrayList2 = a3.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            if (stringArrayList2 != null) {
                abstractC1337h.f8929d.addAll(stringArrayList2);
            }
            Bundle bundle = a3.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
            Bundle bundle2 = abstractC1337h.f8932g;
            if (bundle != null) {
                bundle2.putAll(bundle);
            }
            int size = stringArrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                String str = stringArrayList.get(i5);
                LinkedHashMap linkedHashMap = abstractC1337h.f8927b;
                boolean containsKey = linkedHashMap.containsKey(str);
                LinkedHashMap linkedHashMap2 = abstractC1337h.f8926a;
                if (containsKey) {
                    Integer num = (Integer) linkedHashMap.remove(str);
                    if (!bundle2.containsKey(str)) {
                        y.a(linkedHashMap2).remove(num);
                    }
                }
                Integer num2 = integerArrayList.get(i5);
                kotlin.jvm.internal.l.e(num2, "get(...)");
                int intValue = num2.intValue();
                String str2 = stringArrayList.get(i5);
                kotlin.jvm.internal.l.e(str2, "get(...)");
                String str3 = str2;
                linkedHashMap2.put(Integer.valueOf(intValue), str3);
                linkedHashMap.put(str3, Integer.valueOf(intValue));
            }
        }
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        j jVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.l.e(decorView, "getDecorView(...)");
        ((k) jVar).a(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // w0.InterfaceC1823h
    public void addMenuProvider(InterfaceC1827l provider) {
        kotlin.jvm.internal.l.f(provider, "provider");
        C1826k c1826k = this.menuHostHelper;
        c1826k.f12356b.add(provider);
        c1826k.f12355a.run();
    }

    @Override // l0.d
    public final void addOnConfigurationChangedListener(v0.a listener) {
        kotlin.jvm.internal.l.f(listener, "listener");
        this.onConfigurationChangedListeners.add(listener);
    }

    public final void addOnContextAvailableListener(InterfaceC1316b listener) {
        kotlin.jvm.internal.l.f(listener, "listener");
        C1315a c1315a = this.contextAwareHelper;
        c1315a.getClass();
        m mVar = c1315a.f8803b;
        if (mVar != null) {
            listener.a(mVar);
        }
        c1315a.f8802a.add(listener);
    }

    @Override // k0.s
    public final void addOnMultiWindowModeChangedListener(v0.a listener) {
        kotlin.jvm.internal.l.f(listener, "listener");
        this.onMultiWindowModeChangedListeners.add(listener);
    }

    public final void addOnNewIntentListener(v0.a listener) {
        kotlin.jvm.internal.l.f(listener, "listener");
        this.onNewIntentListeners.add(listener);
    }

    @Override // k0.t
    public final void addOnPictureInPictureModeChangedListener(v0.a listener) {
        kotlin.jvm.internal.l.f(listener, "listener");
        this.onPictureInPictureModeChangedListeners.add(listener);
    }

    @Override // l0.e
    public final void addOnTrimMemoryListener(v0.a listener) {
        kotlin.jvm.internal.l.f(listener, "listener");
        this.onTrimMemoryListeners.add(listener);
    }

    public final void addOnUserLeaveHintListener(Runnable listener) {
        kotlin.jvm.internal.l.f(listener, "listener");
        this.onUserLeaveHintListeners.add(listener);
    }

    @Override // g.InterfaceC1338i
    public final AbstractC1337h getActivityResultRegistry() {
        return this.activityResultRegistry;
    }

    @Override // androidx.lifecycle.InterfaceC0685j
    public P0.b getDefaultViewModelCreationExtras() {
        P0.c cVar = new P0.c(0);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = cVar.f2839a;
        if (application != null) {
            linkedHashMap.put(Z.f6164a, getApplication());
        }
        linkedHashMap.put(T.f6146a, this);
        linkedHashMap.put(T.f6147b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(T.f6148c, extras);
        }
        return cVar;
    }

    public b0 getDefaultViewModelProviderFactory() {
        return (b0) this.defaultViewModelProviderFactory$delegate.getValue();
    }

    public p getFullyDrawnReporter() {
        return (p) this.fullyDrawnReporter$delegate.getValue();
    }

    public Object getLastCustomNonConfigurationInstance() {
        i iVar = (i) getLastNonConfigurationInstance();
        if (iVar != null) {
            return iVar.f8476a;
        }
        return null;
    }

    @Override // k0.AbstractActivityC1482c, androidx.lifecycle.InterfaceC0695u
    public AbstractC0691p getLifecycle() {
        return super.getLifecycle();
    }

    public S0.c getNavigationEventDispatcher() {
        return getOnBackPressedDispatcher().b().f8504c;
    }

    @Override // e.x
    public final w getOnBackPressedDispatcher() {
        return (w) this.onBackPressedDispatcher$delegate.getValue();
    }

    @Override // b1.g
    public final b1.e getSavedStateRegistry() {
        return this.savedStateRegistryController.f6338b;
    }

    @Override // androidx.lifecycle.e0
    public d0 getViewModelStore() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this._viewModelStore == null) {
            i iVar = (i) getLastNonConfigurationInstance();
            if (iVar != null) {
                this._viewModelStore = iVar.f8477b;
            }
            if (this._viewModelStore == null) {
                this._viewModelStore = new d0();
            }
        }
        d0 d0Var = this._viewModelStore;
        kotlin.jvm.internal.l.c(d0Var);
        return d0Var;
    }

    public void initializeViewTreeOwners() {
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.l.e(decorView, "getDecorView(...)");
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        kotlin.jvm.internal.l.e(decorView2, "getDecorView(...)");
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        kotlin.jvm.internal.l.e(decorView3, "getDecorView(...)");
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        kotlin.jvm.internal.l.e(decorView4, "getDecorView(...)");
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        kotlin.jvm.internal.l.e(decorView5, "getDecorView(...)");
        decorView5.setTag(R.id.report_drawn, this);
        View decorView6 = getWindow().getDecorView();
        kotlin.jvm.internal.l.e(decorView6, "getDecorView(...)");
        decorView6.setTag(R.id.view_tree_navigation_event_dispatcher_owner, this);
    }

    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i5, int i6, Intent intent) {
        if (this.activityResultRegistry.a(i5, i6, intent)) {
            return;
        }
        super.onActivityResult(i5, i6, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        ((S0.a) this.onBackPressedInput$delegate.getValue()).a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.l.f(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Iterator<v0.a> it = this.onConfigurationChangedListeners.iterator();
        kotlin.jvm.internal.l.e(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().accept(newConfig);
        }
    }

    @Override // k0.AbstractActivityC1482c, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.savedStateRegistryController.b(bundle);
        C1315a c1315a = this.contextAwareHelper;
        c1315a.getClass();
        c1315a.f8803b = this;
        Iterator it = c1315a.f8802a.iterator();
        while (it.hasNext()) {
            ((InterfaceC1316b) it.next()).a(this);
        }
        super.onCreate(bundle);
        int i5 = N.f6133T;
        L.b(this);
        int i6 = this.contentLayoutId;
        if (i6 != 0) {
            setContentView(i6);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i5, Menu menu) {
        kotlin.jvm.internal.l.f(menu, "menu");
        if (i5 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i5, menu);
        C1826k c1826k = this.menuHostHelper;
        MenuInflater menuInflater = getMenuInflater();
        Iterator it = c1826k.f12356b.iterator();
        while (it.hasNext()) {
            ((C0644a0) ((InterfaceC1827l) it.next())).f5912a.k(menu, menuInflater);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i5, MenuItem item) {
        kotlin.jvm.internal.l.f(item, "item");
        if (super.onMenuItemSelected(i5, item)) {
            return true;
        }
        if (i5 == 0) {
            return this.menuHostHelper.a(item);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z2) {
        if (this.dispatchingOnMultiWindowModeChanged) {
            return;
        }
        Iterator<v0.a> it = this.onMultiWindowModeChangedListeners.iterator();
        kotlin.jvm.internal.l.e(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().accept(new C1485f(z2));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        kotlin.jvm.internal.l.f(intent, "intent");
        super.onNewIntent(intent);
        Iterator<v0.a> it = this.onNewIntentListeners.iterator();
        kotlin.jvm.internal.l.e(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i5, Menu menu) {
        kotlin.jvm.internal.l.f(menu, "menu");
        Iterator it = this.menuHostHelper.f12356b.iterator();
        while (it.hasNext()) {
            ((C0644a0) ((InterfaceC1827l) it.next())).f5912a.q(menu);
        }
        super.onPanelClosed(i5, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z2) {
        if (this.dispatchingOnPictureInPictureModeChanged) {
            return;
        }
        Iterator<v0.a> it = this.onPictureInPictureModeChangedListeners.iterator();
        kotlin.jvm.internal.l.e(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().accept(new k0.u(z2));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i5, View view, Menu menu) {
        kotlin.jvm.internal.l.f(menu, "menu");
        if (i5 != 0) {
            return true;
        }
        super.onPreparePanel(i5, view, menu);
        Iterator it = this.menuHostHelper.f12356b.iterator();
        while (it.hasNext()) {
            ((C0644a0) ((InterfaceC1827l) it.next())).f5912a.t(menu);
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i5, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.l.f(permissions, "permissions");
        kotlin.jvm.internal.l.f(grantResults, "grantResults");
        if (this.activityResultRegistry.a(i5, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", permissions).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", grantResults))) {
            return;
        }
        super.onRequestPermissionsResult(i5, permissions, grantResults);
    }

    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        i iVar;
        Object onRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        d0 d0Var = this._viewModelStore;
        if (d0Var == null && (iVar = (i) getLastNonConfigurationInstance()) != null) {
            d0Var = iVar.f8477b;
        }
        if (d0Var == null && onRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        i iVar2 = new i();
        iVar2.f8476a = onRetainCustomNonConfigurationInstance;
        iVar2.f8477b = d0Var;
        return iVar2;
    }

    @Override // k0.AbstractActivityC1482c, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.l.f(outState, "outState");
        if (getLifecycle() instanceof C0697w) {
            AbstractC0691p lifecycle = getLifecycle();
            kotlin.jvm.internal.l.d(lifecycle, "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry");
            ((C0697w) lifecycle).g();
        }
        super.onSaveInstanceState(outState);
        this.savedStateRegistryController.c(outState);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i5) {
        super.onTrimMemory(i5);
        Iterator<v0.a> it = this.onTrimMemoryListeners.iterator();
        kotlin.jvm.internal.l.e(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(i5));
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator<Runnable> it = this.onUserLeaveHintListeners.iterator();
        kotlin.jvm.internal.l.e(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().run();
        }
    }

    public Context peekAvailableContext() {
        return this.contextAwareHelper.f8803b;
    }

    public final <I, O> AbstractC1332c registerForActivityResult(AbstractC1423b contract, AbstractC1337h registry, InterfaceC1331b callback) {
        kotlin.jvm.internal.l.f(contract, "contract");
        kotlin.jvm.internal.l.f(registry, "registry");
        kotlin.jvm.internal.l.f(callback, "callback");
        return registry.c("activity_rq#" + this.nextLocalRequestCode.getAndIncrement(), this, contract, callback);
    }

    @Override // w0.InterfaceC1823h
    public void removeMenuProvider(InterfaceC1827l provider) {
        kotlin.jvm.internal.l.f(provider, "provider");
        this.menuHostHelper.b(provider);
    }

    @Override // l0.d
    public final void removeOnConfigurationChangedListener(v0.a listener) {
        kotlin.jvm.internal.l.f(listener, "listener");
        this.onConfigurationChangedListeners.remove(listener);
    }

    public final void removeOnContextAvailableListener(InterfaceC1316b listener) {
        kotlin.jvm.internal.l.f(listener, "listener");
        C1315a c1315a = this.contextAwareHelper;
        c1315a.getClass();
        c1315a.f8802a.remove(listener);
    }

    @Override // k0.s
    public final void removeOnMultiWindowModeChangedListener(v0.a listener) {
        kotlin.jvm.internal.l.f(listener, "listener");
        this.onMultiWindowModeChangedListeners.remove(listener);
    }

    public final void removeOnNewIntentListener(v0.a listener) {
        kotlin.jvm.internal.l.f(listener, "listener");
        this.onNewIntentListeners.remove(listener);
    }

    @Override // k0.t
    public final void removeOnPictureInPictureModeChangedListener(v0.a listener) {
        kotlin.jvm.internal.l.f(listener, "listener");
        this.onPictureInPictureModeChangedListeners.remove(listener);
    }

    @Override // l0.e
    public final void removeOnTrimMemoryListener(v0.a listener) {
        kotlin.jvm.internal.l.f(listener, "listener");
        this.onTrimMemoryListeners.remove(listener);
    }

    public final void removeOnUserLeaveHintListener(Runnable listener) {
        kotlin.jvm.internal.l.f(listener, "listener");
        this.onUserLeaveHintListeners.remove(listener);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (AbstractC0239e4.b()) {
                Trace.beginSection(AbstractC0239e4.d("reportFullyDrawn() for ComponentActivity"));
            }
            super.reportFullyDrawn();
            p fullyDrawnReporter = getFullyDrawnReporter();
            synchronized (fullyDrawnReporter.f8490b) {
                try {
                    fullyDrawnReporter.f8491c = true;
                    Iterator it = fullyDrawnReporter.f8492d.iterator();
                    while (it.hasNext()) {
                        ((R4.a) it.next()).invoke();
                    }
                    fullyDrawnReporter.f8492d.clear();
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
    public void setContentView(int i5) {
        initializeViewTreeOwners();
        j jVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.l.e(decorView, "getDecorView(...)");
        ((k) jVar).a(decorView);
        super.setContentView(i5);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i5) {
        kotlin.jvm.internal.l.f(intent, "intent");
        super.startActivityForResult(intent, i5);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intent, int i5, Intent intent2, int i6, int i7, int i8) {
        kotlin.jvm.internal.l.f(intent, "intent");
        super.startIntentSenderForResult(intent, i5, intent2, i6, i7, i8);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i5, Bundle bundle) {
        kotlin.jvm.internal.l.f(intent, "intent");
        super.startActivityForResult(intent, i5, bundle);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intent, int i5, Intent intent2, int i6, int i7, int i8, Bundle bundle) {
        kotlin.jvm.internal.l.f(intent, "intent");
        super.startIntentSenderForResult(intent, i5, intent2, i6, i7, i8, bundle);
    }

    public final <I, O> AbstractC1332c registerForActivityResult(AbstractC1423b contract, InterfaceC1331b callback) {
        kotlin.jvm.internal.l.f(contract, "contract");
        kotlin.jvm.internal.l.f(callback, "callback");
        return registerForActivityResult(contract, this.activityResultRegistry, callback);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z2, Configuration newConfig) {
        kotlin.jvm.internal.l.f(newConfig, "newConfig");
        this.dispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(z2, newConfig);
            this.dispatchingOnMultiWindowModeChanged = false;
            Iterator<v0.a> it = this.onMultiWindowModeChangedListeners.iterator();
            kotlin.jvm.internal.l.e(it, "iterator(...)");
            while (it.hasNext()) {
                it.next().accept(new C1485f(z2));
            }
        } catch (Throwable th) {
            this.dispatchingOnMultiWindowModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z2, Configuration newConfig) {
        kotlin.jvm.internal.l.f(newConfig, "newConfig");
        this.dispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(z2, newConfig);
            this.dispatchingOnPictureInPictureModeChanged = false;
            Iterator<v0.a> it = this.onPictureInPictureModeChangedListeners.iterator();
            kotlin.jvm.internal.l.e(it, "iterator(...)");
            while (it.hasNext()) {
                it.next().accept(new k0.u(z2));
            }
        } catch (Throwable th) {
            this.dispatchingOnPictureInPictureModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        initializeViewTreeOwners();
        j jVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.l.e(decorView, "getDecorView(...)");
        ((k) jVar).a(decorView);
        super.setContentView(view);
    }

    public void addMenuProvider(InterfaceC1827l provider, InterfaceC0695u owner) {
        kotlin.jvm.internal.l.f(provider, "provider");
        kotlin.jvm.internal.l.f(owner, "owner");
        C1826k c1826k = this.menuHostHelper;
        c1826k.f12356b.add(provider);
        c1826k.f12355a.run();
        AbstractC0691p lifecycle = owner.getLifecycle();
        HashMap hashMap = c1826k.f12357c;
        C1825j c1825j = (C1825j) hashMap.remove(provider);
        if (c1825j != null) {
            c1825j.f12351a.b(c1825j.f12352b);
            c1825j.f12352b = null;
        }
        hashMap.put(provider, new C1825j(lifecycle, new e(1, c1826k, provider)));
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        j jVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.l.e(decorView, "getDecorView(...)");
        ((k) jVar).a(decorView);
        super.setContentView(view, layoutParams);
    }

    @SuppressLint({"LambdaLast"})
    public void addMenuProvider(final InterfaceC1827l provider, InterfaceC0695u owner, final EnumC0690o state) {
        kotlin.jvm.internal.l.f(provider, "provider");
        kotlin.jvm.internal.l.f(owner, "owner");
        kotlin.jvm.internal.l.f(state, "state");
        final C1826k c1826k = this.menuHostHelper;
        c1826k.getClass();
        AbstractC0691p lifecycle = owner.getLifecycle();
        HashMap hashMap = c1826k.f12357c;
        C1825j c1825j = (C1825j) hashMap.remove(provider);
        if (c1825j != null) {
            c1825j.f12351a.b(c1825j.f12352b);
            c1825j.f12352b = null;
        }
        hashMap.put(provider, new C1825j(lifecycle, new InterfaceC0693s() { // from class: w0.i
            @Override // androidx.lifecycle.InterfaceC0693s
            public final void c(InterfaceC0695u interfaceC0695u, EnumC0689n enumC0689n) {
                C1826k c1826k2 = C1826k.this;
                c1826k2.getClass();
                EnumC0689n.Companion.getClass();
                EnumC0690o enumC0690o = state;
                int ordinal = enumC0690o.ordinal();
                EnumC0689n enumC0689n2 = null;
                EnumC0689n enumC0689n3 = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : EnumC0689n.ON_RESUME : EnumC0689n.ON_START : EnumC0689n.ON_CREATE;
                InterfaceC1827l interfaceC1827l = provider;
                Runnable runnable = c1826k2.f12355a;
                CopyOnWriteArrayList copyOnWriteArrayList = c1826k2.f12356b;
                if (enumC0689n == enumC0689n3) {
                    copyOnWriteArrayList.add(interfaceC1827l);
                    runnable.run();
                    return;
                }
                EnumC0689n enumC0689n4 = EnumC0689n.ON_DESTROY;
                if (enumC0689n == enumC0689n4) {
                    c1826k2.b(interfaceC1827l);
                    return;
                }
                int ordinal2 = enumC0690o.ordinal();
                if (ordinal2 == 2) {
                    enumC0689n2 = enumC0689n4;
                } else if (ordinal2 == 3) {
                    enumC0689n2 = EnumC0689n.ON_STOP;
                } else if (ordinal2 == 4) {
                    enumC0689n2 = EnumC0689n.ON_PAUSE;
                }
                if (enumC0689n == enumC0689n2) {
                    copyOnWriteArrayList.remove(interfaceC1827l);
                    runnable.run();
                }
            }
        }));
    }
}
