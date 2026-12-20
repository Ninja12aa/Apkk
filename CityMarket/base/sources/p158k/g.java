package p158k;

import E0.C0589j;
import E0.K;
import E0.L;
import E0.V;
import E0.X;
import E0.a0;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.camera.camera2.impl.C1324l;
import androidx.lifecycle.InterfaceC1494q;
import androidx.lifecycle.Lifecycle;
import com.medallia.digital.mobilesdk.C2527f4;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.WeakHashMap;
import okhttp3.internal.ws.WebSocketProtocol;
import okio.Segment;
import p079f.q;
import p238p0.C3152i;
import p253q.C3162g;
import p253q.C3165j;
import p253q.C3166k;
import p253q.C3170o;
import p253q.C3172q;
import p253q.C3176v;
import p253q.C3178x;
import p253q.C3180z;
import p253q.G;
import p253q.H;
import p253q.T;
import p253q.d0;
import p253q.g0;
import p253q.h0;
import p253q.r;

/* JADX INFO: compiled from: AppCompatDelegateImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends p158k.f implements androidx.appcompat.view.menu.f.a, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final p080f0.h<String, Integer> f30831i0 = new p080f0.h<>();

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final int[] f30832j0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final boolean f30833k0 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f30834A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public ViewGroup f30835B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public TextView f30836C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public View f30837D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f30838E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f30839F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f30840G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f30841H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f30842I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f30843J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public boolean f30844K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f30845L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public m[] f30846M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public m f30847N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f30848O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f30849P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f30850Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f30851R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public Configuration f30852S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f30853T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f30854U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f30855V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f30856W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public k f30857X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public i f30858Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f30859Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f30860a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final a f30861b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f30862c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Rect f30863d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Rect f30864e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public o f30865f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public OnBackInvokedDispatcher f30866g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public OnBackInvokedCallback f30867h0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f30868j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Context f30869k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Window f30870l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public h f30871m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p158k.e f30872n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p158k.a f30873o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public p221o.g f30874p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f30875q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public H f30876r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c f30877s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public n f30878t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public p221o.b f30879u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ActionBarContextView f30880v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public PopupWindow f30881w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public p158k.k f30882x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public V f30883y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final boolean f30884z;

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            g gVar = g.this;
            if ((gVar.f30860a0 & 1) != 0) {
                gVar.M(0);
            }
            if ((gVar.f30860a0 & 4096) != 0) {
                gVar.M(108);
            }
            gVar.f30859Z = false;
            gVar.f30860a0 = 0;
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public class b implements p158k.b {
        public b(g gVar) {
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public final class c implements androidx.appcompat.view.menu.j.a {
        public c() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final void b(@NonNull androidx.appcompat.view.menu.f fVar, boolean z10) {
            g.this.I(fVar);
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final boolean c(@NonNull androidx.appcompat.view.menu.f fVar) {
            Window.Callback callback = g.this.f30870l.getCallback();
            if (callback == null) {
                return true;
            }
            callback.onMenuOpened(108, fVar);
            return true;
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public class d implements o.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final o.b.a f30887a;

        /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
        public class a extends X {
            public a() {
            }

            @Override // E0.X, E0.W
            public final void b() {
                d dVar = d.this;
                g.this.f30880v.setVisibility(8);
                g gVar = g.this;
                PopupWindow popupWindow = gVar.f30881w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (gVar.f30880v.getParent() instanceof View) {
                    View view = (View) gVar.f30880v.getParent();
                    WeakHashMap<View, V> weakHashMap = L.f1469a;
                    L.c.c(view);
                }
                gVar.f30880v.h();
                gVar.f30883y.d(null);
                gVar.f30883y = null;
                ViewGroup viewGroup = gVar.f30835B;
                WeakHashMap<View, V> weakHashMap2 = L.f1469a;
                L.c.c(viewGroup);
            }
        }

        public d(o.b.a aVar) {
            this.f30887a = aVar;
        }

        @Override // o.b.a
        public final boolean a(p221o.b bVar, MenuItem menuItem) {
            return this.f30887a.a(bVar, menuItem);
        }

        @Override // o.b.a
        public final boolean b(p221o.b bVar, androidx.appcompat.view.menu.f fVar) {
            ViewGroup viewGroup = g.this.f30835B;
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            L.c.c(viewGroup);
            return this.f30887a.b(bVar, fVar);
        }

        @Override // o.b.a
        public final boolean c(p221o.b bVar, androidx.appcompat.view.menu.f fVar) {
            return this.f30887a.c(bVar, fVar);
        }

        @Override // o.b.a
        public final void d(p221o.b bVar) {
            this.f30887a.d(bVar);
            g gVar = g.this;
            if (gVar.f30881w != null) {
                gVar.f30870l.getDecorView().removeCallbacks(gVar.f30882x);
            }
            if (gVar.f30880v != null) {
                V v10 = gVar.f30883y;
                if (v10 != null) {
                    v10.b();
                }
                V vA = L.a(gVar.f30880v);
                vA.a(0.0f);
                gVar.f30883y = vA;
                vA.d(new a());
            }
            p158k.e eVar = gVar.f30872n;
            if (eVar != null) {
                eVar.onSupportActionModeFinished(gVar.f30879u);
            }
            gVar.f30879u = null;
            ViewGroup viewGroup = gVar.f30835B;
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            L.c.c(viewGroup);
            gVar.Z();
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public static class e {
        private e() {
        }

        public static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        public static String b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public static class f {
        private f() {
        }

        public static void a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        public static A0.h b(Configuration configuration) {
            return A0.h.a(configuration.getLocales().toLanguageTags());
        }

        public static void c(A0.h hVar) {
            LocaleList.setDefault(LocaleList.forLanguageTags(hVar.f74a.a()));
        }

        public static void d(Configuration configuration, A0.h hVar) {
            configuration.setLocales(LocaleList.forLanguageTags(hVar.f74a.a()));
        }
    }

    /* JADX INFO: renamed from: k.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public static class C0381g {
        private C0381g() {
        }

        public static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        public static OnBackInvokedCallback b(Object obj, g gVar) {
            Objects.requireNonNull(gVar);
            q qVar = new q(gVar, 1);
            C.c.f(obj).registerOnBackInvokedCallback(1000000, qVar);
            return qVar;
        }

        public static void c(Object obj, Object obj2) {
            C.c.f(obj).unregisterOnBackInvokedCallback(C1324l.g(obj2));
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public class h extends p221o.i {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public q.e f30890b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f30891c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f30892d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f30893e;

        public h(Window.Callback callback) {
            super(callback);
        }

        public final void a(Window.Callback callback) {
            try {
                this.f30891c = true;
                callback.onContentChanged();
            } finally {
                this.f30891c = false;
            }
        }

        @Override // p221o.i, android.view.Window.Callback
        public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
            boolean z10 = this.f30892d;
            Window.Callback callback = this.f33828a;
            if (z10) {
                return callback.dispatchKeyEvent(keyEvent);
            }
            return g.this.L(keyEvent) || callback.dispatchKeyEvent(keyEvent);
        }

        @Override // p221o.i, android.view.Window.Callback
        public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            if (this.f33828a.dispatchKeyShortcutEvent(keyEvent)) {
                return true;
            }
            int keyCode = keyEvent.getKeyCode();
            g gVar = g.this;
            gVar.R();
            p158k.a aVar = gVar.f30873o;
            if (aVar != null && aVar.i(keyCode, keyEvent)) {
                return true;
            }
            m mVar = gVar.f30847N;
            if (mVar != null && gVar.W(mVar, keyEvent.getKeyCode(), keyEvent)) {
                m mVar2 = gVar.f30847N;
                if (mVar2 == null) {
                    return true;
                }
                mVar2.f30914l = true;
                return true;
            }
            if (gVar.f30847N == null) {
                m mVarQ = gVar.Q(0);
                gVar.X(mVarQ, keyEvent);
                boolean zW = gVar.W(mVarQ, keyEvent.getKeyCode(), keyEvent);
                mVarQ.f30913k = false;
                if (zW) {
                    return true;
                }
            }
            return false;
        }

        @Override // p221o.i, android.view.Window.Callback
        public final void onContentChanged() {
            if (this.f30891c) {
                this.f33828a.onContentChanged();
            }
        }

        @Override // p221o.i, android.view.Window.Callback
        public final boolean onCreatePanelMenu(int i10, Menu menu) {
            if (i10 != 0 || (menu instanceof androidx.appcompat.view.menu.f)) {
                return this.f33828a.onCreatePanelMenu(i10, menu);
            }
            return false;
        }

        @Override // p221o.i, android.view.Window.Callback
        public final View onCreatePanelView(int i10) {
            q.e eVar = this.f30890b;
            if (eVar != null) {
                View view = i10 == 0 ? new View(q.this.f30942a.f11519a.getContext()) : null;
                if (view != null) {
                    return view;
                }
            }
            return this.f33828a.onCreatePanelView(i10);
        }

        @Override // p221o.i, android.view.Window.Callback
        public final boolean onMenuOpened(int i10, Menu menu) {
            super.onMenuOpened(i10, menu);
            g gVar = g.this;
            if (i10 == 108) {
                gVar.R();
                p158k.a aVar = gVar.f30873o;
                if (aVar != null) {
                    aVar.c(true);
                }
            } else {
                gVar.getClass();
            }
            return true;
        }

        @Override // p221o.i, android.view.Window.Callback
        public final void onPanelClosed(int i10, Menu menu) {
            if (this.f30893e) {
                this.f33828a.onPanelClosed(i10, menu);
                return;
            }
            super.onPanelClosed(i10, menu);
            g gVar = g.this;
            if (i10 == 108) {
                gVar.R();
                p158k.a aVar = gVar.f30873o;
                if (aVar != null) {
                    aVar.c(false);
                    return;
                }
                return;
            }
            if (i10 != 0) {
                gVar.getClass();
                return;
            }
            m mVarQ = gVar.Q(i10);
            if (mVarQ.f30915m) {
                gVar.J(mVarQ, false);
            }
        }

        @Override // p221o.i, android.view.Window.Callback
        public final boolean onPreparePanel(int i10, View view, Menu menu) {
            androidx.appcompat.view.menu.f fVar = menu instanceof androidx.appcompat.view.menu.f ? (androidx.appcompat.view.menu.f) menu : null;
            if (i10 == 0 && fVar == null) {
                return false;
            }
            if (fVar != null) {
                fVar.f11132x = true;
            }
            q.e eVar = this.f30890b;
            if (eVar != null && i10 == 0) {
                q qVar = q.this;
                if (!qVar.f30945d) {
                    qVar.f30942a.f11530l = true;
                    qVar.f30945d = true;
                }
            }
            boolean zOnPreparePanel = this.f33828a.onPreparePanel(i10, view, menu);
            if (fVar != null) {
                fVar.f11132x = false;
            }
            return zOnPreparePanel;
        }

        @Override // p221o.i, android.view.Window.Callback
        public final void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i10) {
            androidx.appcompat.view.menu.f fVar = g.this.Q(0).f30910h;
            if (fVar != null) {
                super.onProvideKeyboardShortcuts(list, fVar, i10);
            } else {
                super.onProvideKeyboardShortcuts(list, menu, i10);
            }
        }

        @Override // p221o.i, android.view.Window.Callback
        public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // p221o.i, android.view.Window.Callback
        public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i10) {
            g gVar = g.this;
            if (!gVar.f30884z || i10 != 0) {
                return o.i.a.b(this.f33828a, callback, i10);
            }
            o.f.a aVar = new o.f.a(gVar.f30869k, callback);
            p221o.b bVarD = gVar.D(aVar);
            if (bVarD != null) {
                return aVar.e(bVarD);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public class i extends j {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final PowerManager f30895c;

        public i(Context context) {
            super();
            this.f30895c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // k.g.j
        public final IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // k.g.j
        public final int c() {
            return e.a(this.f30895c) ? 2 : 1;
        }

        @Override // k.g.j
        public final void d() {
            g.this.E(true, true);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public abstract class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a f30897a;

        /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
        public class a extends BroadcastReceiver {
            public a() {
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                j.this.d();
            }
        }

        public j() {
        }

        public final void a() {
            a aVar = this.f30897a;
            if (aVar != null) {
                try {
                    g.this.f30869k.unregisterReceiver(aVar);
                } catch (IllegalArgumentException unused) {
                }
                this.f30897a = null;
            }
        }

        public abstract IntentFilter b();

        public abstract int c();

        public abstract void d();

        public final void e() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB.countActions() == 0) {
                return;
            }
            if (this.f30897a == null) {
                this.f30897a = new a();
            }
            g.this.f30869k.registerReceiver(this.f30897a, intentFilterB);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public class k extends j {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final s f30900c;

        public k(s sVar) {
            super();
            this.f30900c = sVar;
        }

        @Override // k.g.j
        public final IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // k.g.j
        public final int c() {
            Location location;
            boolean z10;
            long j10;
            Location lastKnownLocation;
            s sVar = this.f30900c;
            s.a aVar = sVar.f30963c;
            if (aVar.f30965b > System.currentTimeMillis()) {
                z10 = aVar.f30964a;
            } else {
                Context context = sVar.f30961a;
                int iA = p270r0.f.a(context, "android.permission.ACCESS_COARSE_LOCATION");
                Location lastKnownLocation2 = null;
                LocationManager locationManager = sVar.f30962b;
                if (iA == 0) {
                    try {
                        lastKnownLocation = locationManager.isProviderEnabled("network") ? locationManager.getLastKnownLocation("network") : null;
                    } catch (Exception e10) {
                        Log.d("TwilightManager", "Failed to get last known location", e10);
                    }
                    location = lastKnownLocation;
                } else {
                    location = null;
                }
                if (p270r0.f.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                    try {
                        if (locationManager.isProviderEnabled("gps")) {
                            lastKnownLocation2 = locationManager.getLastKnownLocation("gps");
                        }
                    } catch (Exception e11) {
                        Log.d("TwilightManager", "Failed to get last known location", e11);
                    }
                }
                if (lastKnownLocation2 == null || location == null ? lastKnownLocation2 != null : lastKnownLocation2.getTime() > location.getTime()) {
                    location = lastKnownLocation2;
                }
                z10 = false;
                if (location != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (r.f30956d == null) {
                        r.f30956d = new r();
                    }
                    r rVar = r.f30956d;
                    rVar.a(jCurrentTimeMillis - C2527f4.b.f24738d, location.getLatitude(), location.getLongitude());
                    rVar.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
                    z10 = rVar.f30959c == 1;
                    long j11 = rVar.f30958b;
                    long j12 = rVar.f30957a;
                    rVar.a(jCurrentTimeMillis + C2527f4.b.f24738d, location.getLatitude(), location.getLongitude());
                    long j13 = rVar.f30958b;
                    if (j11 == -1 || j12 == -1) {
                        j10 = jCurrentTimeMillis + 43200000;
                    } else {
                        if (jCurrentTimeMillis <= j12) {
                            j13 = jCurrentTimeMillis > j11 ? j12 : j11;
                        }
                        j10 = j13 + C2527f4.b.f24736b;
                    }
                    aVar.f30964a = z10;
                    aVar.f30965b = j10;
                } else {
                    Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                    int i10 = Calendar.getInstance().get(11);
                    if (i10 < 6 || i10 >= 22) {
                        z10 = true;
                    }
                }
            }
            return z10 ? 2 : 1;
        }

        @Override // k.g.j
        public final void d() {
            g.this.E(true, true);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public class l extends ContentFrameLayout {
        public l(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return g.this.L(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                int x10 = (int) motionEvent.getX();
                int y10 = (int) motionEvent.getY();
                if (x10 < -5 || y10 < -5 || x10 > getWidth() + 5 || y10 > getHeight() + 5) {
                    g gVar = g.this;
                    gVar.J(gVar.Q(0), true);
                    return true;
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public final void setBackgroundResource(int i10) {
            setBackgroundDrawable(p175l.a.a(getContext(), i10));
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public static final class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f30903a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f30904b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f30905c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f30906d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public l f30907e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public View f30908f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public View f30909g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public androidx.appcompat.view.menu.f f30910h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public androidx.appcompat.view.menu.d f30911i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public p221o.d f30912j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f30913k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f30914l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f30915m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f30916n = false;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f30917o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Bundle f30918p;

        public m(int i10) {
            this.f30903a = i10;
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public final class n implements androidx.appcompat.view.menu.j.a {
        public n() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final void b(@NonNull androidx.appcompat.view.menu.f fVar, boolean z10) {
            m mVar;
            androidx.appcompat.view.menu.f fVarK = fVar.k();
            int i10 = 0;
            boolean z11 = fVarK != fVar;
            if (z11) {
                fVar = fVarK;
            }
            g gVar = g.this;
            m[] mVarArr = gVar.f30846M;
            int length = mVarArr != null ? mVarArr.length : 0;
            while (true) {
                if (i10 < length) {
                    mVar = mVarArr[i10];
                    if (mVar != null && mVar.f30910h == fVar) {
                        break;
                    } else {
                        i10++;
                    }
                } else {
                    mVar = null;
                    break;
                }
            }
            if (mVar != null) {
                if (!z11) {
                    gVar.J(mVar, z10);
                } else {
                    gVar.H(mVar.f30903a, mVar, fVarK);
                    gVar.J(mVar, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final boolean c(@NonNull androidx.appcompat.view.menu.f fVar) {
            Window.Callback callback;
            if (fVar != fVar.k()) {
                return true;
            }
            g gVar = g.this;
            if (!gVar.f30840G || (callback = gVar.f30870l.getCallback()) == null || gVar.f30851R) {
                return true;
            }
            callback.onMenuOpened(108, fVar);
            return true;
        }
    }

    public g(Activity activity, p158k.e eVar) {
        this(activity, null, eVar, activity);
    }

    public g(Dialog dialog, p158k.e eVar) {
        this(dialog.getContext(), dialog.getWindow(), eVar, dialog);
    }

    public g(Context context, Activity activity, p158k.e eVar) {
        this(context, null, eVar, activity);
    }

    public g(Context context, Window window, p158k.e eVar) {
        this(context, window, eVar, context);
    }

    private g(Context context, Window window, p158k.e eVar, Object obj) {
        p080f0.h<String, Integer> hVar;
        Integer num;
        p158k.d dVar = null;
        this.f30883y = null;
        this.f30884z = true;
        this.f30853T = -100;
        this.f30861b0 = new a();
        this.f30869k = context;
        this.f30872n = eVar;
        this.f30868j = obj;
        if (this.f30853T == -100 && (obj instanceof Dialog)) {
            while (context != null) {
                if (!(context instanceof p158k.d)) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    dVar = (p158k.d) context;
                    break;
                }
            }
            if (dVar != null) {
                this.f30853T = dVar.getDelegate().h();
            }
        }
        if (this.f30853T == -100 && (num = (hVar = f30831i0).get(this.f30868j.getClass().getName())) != null) {
            this.f30853T = num.intValue();
            hVar.remove(this.f30868j.getClass().getName());
        }
        if (window != null) {
            F(window);
        }
        C3165j.d();
    }

    public static A0.h G(@NonNull Context context) {
        A0.h hVar;
        A0.h hVarB;
        if (Build.VERSION.SDK_INT >= 33 || (hVar = p158k.f.f30820c) == null) {
            return null;
        }
        A0.h hVarB2 = f.b(context.getApplicationContext().getResources().getConfiguration());
        A0.i iVar = hVar.f74a;
        if (iVar.isEmpty()) {
            hVarB = A0.h.f73b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i10 = 0;
            while (i10 < hVarB2.f74a.size() + iVar.size()) {
                Locale locale = i10 < iVar.size() ? iVar.get(i10) : hVarB2.f74a.get(i10 - iVar.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i10++;
            }
            hVarB = A0.h.b(A0.h.b.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()])));
        }
        return hVarB.f74a.isEmpty() ? hVarB2 : hVarB;
    }

    @NonNull
    public static Configuration K(@NonNull Context context, int i10, A0.h hVar, Configuration configuration, boolean z10) {
        int i11;
        if (i10 == 1) {
            i11 = 16;
        } else if (i10 != 2) {
            i11 = z10 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i11 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i11 | (configuration2.uiMode & (-49));
        if (hVar != null) {
            f.d(configuration2, hVar);
        }
        return configuration2;
    }

    @Override // p158k.f
    public final void A(Toolbar toolbar) {
        Object obj = this.f30868j;
        if (obj instanceof Activity) {
            R();
            p158k.a aVar = this.f30873o;
            if (aVar instanceof t) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.f30874p = null;
            if (aVar != null) {
                aVar.h();
            }
            this.f30873o = null;
            if (toolbar != null) {
                q qVar = new q(toolbar, obj instanceof Activity ? ((Activity) obj).getTitle() : this.f30875q, this.f30871m);
                this.f30873o = qVar;
                this.f30871m.f30890b = qVar.f30944c;
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.f30871m.f30890b = null;
            }
            l();
        }
    }

    @Override // p158k.f
    public final void B(int i10) {
        this.f30854U = i10;
    }

    @Override // p158k.f
    public final void C(CharSequence charSequence) {
        this.f30875q = charSequence;
        H h10 = this.f30876r;
        if (h10 != null) {
            h10.setWindowTitle(charSequence);
            return;
        }
        p158k.a aVar = this.f30873o;
        if (aVar != null) {
            aVar.s(charSequence);
            return;
        }
        TextView textView = this.f30836C;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // p158k.f
    public final p221o.b D(@NonNull o.b.a aVar) {
        p221o.b bVarOnWindowStartingSupportActionMode;
        ViewGroup viewGroup;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        p221o.b bVar = this.f30879u;
        if (bVar != null) {
            bVar.c();
        }
        d dVar = new d(aVar);
        R();
        p158k.a aVar2 = this.f30873o;
        p158k.e eVar = this.f30872n;
        if (aVar2 != null) {
            p221o.b bVarT = aVar2.t(dVar);
            this.f30879u = bVarT;
            if (bVarT != null && eVar != null) {
                eVar.onSupportActionModeStarted(bVarT);
            }
        }
        if (this.f30879u == null) {
            V v10 = this.f30883y;
            if (v10 != null) {
                v10.b();
            }
            p221o.b bVar2 = this.f30879u;
            if (bVar2 != null) {
                bVar2.c();
            }
            if (eVar == null || this.f30851R) {
                bVarOnWindowStartingSupportActionMode = null;
            } else {
                try {
                    bVarOnWindowStartingSupportActionMode = eVar.onWindowStartingSupportActionMode(dVar);
                } catch (AbstractMethodError unused) {
                    bVarOnWindowStartingSupportActionMode = null;
                }
            }
            if (bVarOnWindowStartingSupportActionMode != null) {
                this.f30879u = bVarOnWindowStartingSupportActionMode;
            } else {
                if (this.f30880v == null) {
                    boolean z10 = this.f30843J;
                    Context context = this.f30869k;
                    if (z10) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(com.citymarket.nuevaapp.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            Resources.Theme themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            p221o.d dVar2 = new p221o.d(context, 0);
                            dVar2.getTheme().setTo(themeNewTheme);
                            context = dVar2;
                        }
                        this.f30880v = new ActionBarContextView(context);
                        PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, com.citymarket.nuevaapp.R.attr.actionModePopupWindowStyle);
                        this.f30881w = popupWindow;
                        K0.g.d(popupWindow, 2);
                        this.f30881w.setContentView(this.f30880v);
                        this.f30881w.setWidth(-1);
                        context.getTheme().resolveAttribute(com.citymarket.nuevaapp.R.attr.actionBarSize, typedValue, true);
                        this.f30880v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                        this.f30881w.setHeight(-2);
                        this.f30882x = new p158k.k(this);
                    } else {
                        ViewStubCompat viewStubCompat = (ViewStubCompat) this.f30835B.findViewById(com.citymarket.nuevaapp.R.id.action_mode_bar_stub);
                        if (viewStubCompat != null) {
                            R();
                            p158k.a aVar3 = this.f30873o;
                            Context contextE = aVar3 != null ? aVar3.e() : null;
                            if (contextE != null) {
                                context = contextE;
                            }
                            viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                            this.f30880v = (ActionBarContextView) viewStubCompat.a();
                        }
                    }
                }
                if (this.f30880v != null) {
                    V v11 = this.f30883y;
                    if (v11 != null) {
                        v11.b();
                    }
                    this.f30880v.h();
                    p221o.e eVar2 = new p221o.e(this.f30880v.getContext(), this.f30880v, dVar, this.f30881w == null);
                    if (dVar.f30887a.c(eVar2, eVar2.f33772h)) {
                        eVar2.i();
                        this.f30880v.f(eVar2);
                        this.f30879u = eVar2;
                        if (this.f30834A && (viewGroup = this.f30835B) != null && viewGroup.isLaidOut()) {
                            this.f30880v.setAlpha(0.0f);
                            V vA = L.a(this.f30880v);
                            vA.a(1.0f);
                            this.f30883y = vA;
                            vA.d(new p158k.l(this));
                        } else {
                            this.f30880v.setAlpha(1.0f);
                            this.f30880v.setVisibility(0);
                            if (this.f30880v.getParent() instanceof View) {
                                View view = (View) this.f30880v.getParent();
                                WeakHashMap<View, V> weakHashMap = L.f1469a;
                                L.c.c(view);
                            }
                        }
                        if (this.f30881w != null) {
                            this.f30870l.getDecorView().post(this.f30882x);
                        }
                    } else {
                        this.f30879u = null;
                    }
                }
            }
            p221o.b bVar3 = this.f30879u;
            if (bVar3 != null && eVar != null) {
                eVar.onSupportActionModeStarted(bVar3);
            }
            Z();
            this.f30879u = this.f30879u;
        }
        Z();
        return this.f30879u;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x00fd  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean E(boolean z10, boolean z11) {
        int i10;
        boolean z12;
        if (this.f30851R) {
            return false;
        }
        int i11 = this.f30853T;
        if (i11 == -100) {
            i11 = p158k.f.f30819b;
        }
        int i12 = i11;
        Context context = this.f30869k;
        int iT = T(context, i12);
        int i13 = Build.VERSION.SDK_INT;
        A0.h hVarG = i13 < 33 ? G(context) : null;
        if (!z11 && hVarG != null) {
            hVarG = f.b(context.getResources().getConfiguration());
        }
        Configuration configurationK = K(context, iT, hVarG, null, false);
        boolean z13 = this.f30856W;
        boolean z14 = true;
        Object obj = this.f30868j;
        if (z13 || !(obj instanceof Activity)) {
            this.f30856W = true;
            i10 = this.f30855V;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i10 = 0;
            } else {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj.getClass()), i13 >= 29 ? 269221888 : 786432);
                    if (activityInfo != null) {
                        this.f30855V = activityInfo.configChanges;
                    }
                } catch (PackageManager.NameNotFoundException e10) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e10);
                    this.f30855V = 0;
                }
                this.f30856W = true;
                i10 = this.f30855V;
            }
        }
        Configuration configuration = this.f30852S;
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i14 = configuration.uiMode & 48;
        int i15 = configurationK.uiMode & 48;
        A0.h hVarB = f.b(configuration);
        A0.h hVarB2 = hVarG == null ? null : f.b(configurationK);
        int i16 = i14 != i15 ? 512 : 0;
        if (hVarB2 != null && !hVarB.equals(hVarB2)) {
            i16 |= 8196;
        }
        if (((~i10) & i16) != 0 && z10 && this.f30849P && ((f30833k0 || this.f30850Q) && (obj instanceof Activity))) {
            Activity activity = (Activity) obj;
            if (activity.isChild()) {
                z12 = false;
            } else {
                int i17 = Build.VERSION.SDK_INT;
                if (i17 >= 31 && (i16 & Segment.SIZE) != 0) {
                    activity.getWindow().getDecorView().setLayoutDirection(configurationK.getLayoutDirection());
                }
                if (i17 >= 28) {
                    activity.recreate();
                } else {
                    new Handler(activity.getMainLooper()).post(new p163k4.b(activity, 9));
                }
                z12 = true;
            }
        } else {
            z12 = false;
        }
        if (z12 || i16 == 0) {
            z14 = z12;
        } else {
            boolean z15 = (i10 & i16) == i16;
            Resources resources = context.getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i15;
            if (hVarB2 != null) {
                f.d(configuration2, hVarB2);
            }
            resources.updateConfiguration(configuration2, null);
            int i18 = this.f30854U;
            if (i18 != 0) {
                context.setTheme(i18);
                context.getTheme().applyStyle(this.f30854U, true);
            }
            if (z15 && (obj instanceof Activity)) {
                Activity activity2 = (Activity) obj;
                if (activity2 instanceof InterfaceC1494q) {
                    if (((InterfaceC1494q) activity2).getLifecycle().getF15315d().isAtLeast(Lifecycle.State.CREATED)) {
                        activity2.onConfigurationChanged(configuration2);
                    }
                } else if (this.f30850Q && !this.f30851R) {
                    activity2.onConfigurationChanged(configuration2);
                }
            }
        }
        if (z14 && (obj instanceof p158k.d)) {
            if ((i16 & 512) != 0) {
                ((p158k.d) obj).onNightModeChanged(iT);
            }
            if ((i16 & 4) != 0) {
                ((p158k.d) obj).onLocalesChanged(hVarG);
            }
        }
        if (hVarB2 != null) {
            f.c(f.b(context.getResources().getConfiguration()));
        }
        if (i12 == 0) {
            P(context).e();
        } else {
            k kVar = this.f30857X;
            if (kVar != null) {
                kVar.a();
            }
        }
        if (i12 == 3) {
            if (this.f30858Y == null) {
                this.f30858Y = new i(context);
            }
            this.f30858Y.e();
        } else {
            i iVar = this.f30858Y;
            if (iVar != null) {
                iVar.a();
            }
        }
        return z14;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    public final void F(@NonNull Window window) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        if (this.f30870l != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof h) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        h hVar = new h(callback);
        this.f30871m = hVar;
        window.setCallback(hVar);
        d0 d0VarF = d0.f(this.f30869k, null, f30832j0);
        Drawable drawableC = d0VarF.c(0);
        if (drawableC != null) {
            window.setBackgroundDrawable(drawableC);
        }
        d0VarF.h();
        this.f30870l = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.f30866g0) != null) {
            return;
        }
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.f30867h0) != null) {
            C0381g.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f30867h0 = null;
        }
        Object obj = this.f30868j;
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.f30866g0 = C0381g.a(activity);
            } else {
                this.f30866g0 = null;
            }
        } else {
            this.f30866g0 = null;
        }
        Z();
    }

    public final void H(int i10, m mVar, androidx.appcompat.view.menu.f fVar) {
        if (fVar == null) {
            if (mVar == null && i10 >= 0) {
                m[] mVarArr = this.f30846M;
                if (i10 < mVarArr.length) {
                    mVar = mVarArr[i10];
                }
            }
            if (mVar != null) {
                fVar = mVar.f30910h;
            }
        }
        if ((mVar == null || mVar.f30915m) && !this.f30851R) {
            h hVar = this.f30871m;
            Window.Callback callback = this.f30870l.getCallback();
            hVar.getClass();
            try {
                hVar.f30893e = true;
                callback.onPanelClosed(i10, fVar);
            } finally {
                hVar.f30893e = false;
            }
        }
    }

    public final void I(@NonNull androidx.appcompat.view.menu.f fVar) {
        if (this.f30845L) {
            return;
        }
        this.f30845L = true;
        this.f30876r.i();
        Window.Callback callback = this.f30870l.getCallback();
        if (callback != null && !this.f30851R) {
            callback.onPanelClosed(108, fVar);
        }
        this.f30845L = false;
    }

    public final void J(m mVar, boolean z10) {
        l lVar;
        H h10;
        if (z10 && mVar.f30903a == 0 && (h10 = this.f30876r) != null && h10.a()) {
            I(mVar.f30910h);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f30869k.getSystemService("window");
        if (windowManager != null && mVar.f30915m && (lVar = mVar.f30907e) != null) {
            windowManager.removeView(lVar);
            if (z10) {
                H(mVar.f30903a, mVar, null);
            }
        }
        mVar.f30913k = false;
        mVar.f30914l = false;
        mVar.f30915m = false;
        mVar.f30908f = null;
        mVar.f30916n = true;
        if (this.f30847N == mVar) {
            this.f30847N = null;
        }
        if (mVar.f30903a == 0) {
            Z();
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x00d4  */
    public final boolean L(KeyEvent keyEvent) {
        View decorView;
        boolean zF;
        boolean zX;
        Object obj = this.f30868j;
        if (((obj instanceof C0589j.a) || (obj instanceof p158k.n)) && (decorView = this.f30870l.getDecorView()) != null && C0589j.a(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82) {
            h hVar = this.f30871m;
            Window.Callback callback = this.f30870l.getCallback();
            hVar.getClass();
            try {
                hVar.f30892d = true;
                boolean zDispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                hVar.f30892d = false;
                if (zDispatchKeyEvent) {
                    return true;
                }
            } catch (Throwable th) {
                hVar.f30892d = false;
                throw th;
            }
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() == 0) {
            if (keyCode == 4) {
                this.f30848O = (keyEvent.getFlags() & 128) != 0;
            } else if (keyCode == 82) {
                if (keyEvent.getRepeatCount() != 0) {
                    return true;
                }
                m mVarQ = Q(0);
                if (mVarQ.f30915m) {
                    return true;
                }
                X(mVarQ, keyEvent);
                return true;
            }
        } else if (keyCode != 4) {
            if (keyCode == 82) {
                if (this.f30879u != null) {
                    return true;
                }
                m mVarQ2 = Q(0);
                H h10 = this.f30876r;
                Context context = this.f30869k;
                if (h10 == null || !h10.c() || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                    boolean z10 = mVarQ2.f30915m;
                    if (z10 || mVarQ2.f30914l) {
                        J(mVarQ2, true);
                        zF = z10;
                    } else if (mVarQ2.f30913k) {
                        if (mVarQ2.f30917o) {
                            mVarQ2.f30913k = false;
                            zX = X(mVarQ2, keyEvent);
                        } else {
                            zX = true;
                        }
                        if (zX) {
                            V(mVarQ2, keyEvent);
                            zF = true;
                        } else {
                            zF = false;
                        }
                    } else {
                        zF = false;
                    }
                } else if (this.f30876r.a()) {
                    zF = this.f30876r.f();
                } else if (this.f30851R || !X(mVarQ2, keyEvent)) {
                    zF = false;
                } else {
                    zF = this.f30876r.g();
                }
                if (!zF) {
                    return true;
                }
                AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                if (audioManager != null) {
                    audioManager.playSoundEffect(0);
                    return true;
                }
                Log.w("AppCompatDelegate", "Couldn't get audio manager");
                return true;
            }
        } else if (U()) {
            return true;
        }
        return false;
    }

    public final void M(int i10) {
        m mVarQ = Q(i10);
        if (mVarQ.f30910h != null) {
            Bundle bundle = new Bundle();
            mVarQ.f30910h.t(bundle);
            if (bundle.size() > 0) {
                mVarQ.f30918p = bundle;
            }
            mVarQ.f30910h.w();
            mVarQ.f30910h.clear();
        }
        mVarQ.f30917o = true;
        mVarQ.f30916n = true;
        if ((i10 == 108 || i10 == 0) && this.f30876r != null) {
            m mVarQ2 = Q(0);
            mVarQ2.f30913k = false;
            X(mVarQ2, null);
        }
    }

    public final void N() {
        ViewGroup viewGroup;
        if (this.f30834A) {
            return;
        }
        int[] iArr = p142j.a.f30496j;
        Context context = this.f30869k;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(WebSocketProtocol.PAYLOAD_SHORT, false)) {
            v(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            v(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            v(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            v(10);
        }
        this.f30843J = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        O();
        this.f30870l.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.f30844K) {
            viewGroup = this.f30842I ? (ViewGroup) layoutInflaterFrom.inflate(com.citymarket.nuevaapp.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.citymarket.nuevaapp.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.f30843J) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.citymarket.nuevaapp.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.f30841H = false;
            this.f30840G = false;
        } else if (this.f30840G) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.citymarket.nuevaapp.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new p221o.d(context, typedValue.resourceId) : context).inflate(com.citymarket.nuevaapp.R.layout.abc_screen_toolbar, (ViewGroup) null);
            H h10 = (H) viewGroup.findViewById(com.citymarket.nuevaapp.R.id.decor_content_parent);
            this.f30876r = h10;
            h10.setWindowCallback(this.f30870l.getCallback());
            if (this.f30841H) {
                this.f30876r.h(109);
            }
            if (this.f30838E) {
                this.f30876r.h(2);
            }
            if (this.f30839F) {
                this.f30876r.h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f30840G + ", windowActionBarOverlay: " + this.f30841H + ", android:windowIsFloating: " + this.f30843J + ", windowActionModeOverlay: " + this.f30842I + ", windowNoTitle: " + this.f30844K + " }");
        }
        p158k.h hVar = new p158k.h(this);
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        L.d.u(viewGroup, hVar);
        if (this.f30876r == null) {
            this.f30836C = (TextView) viewGroup.findViewById(com.citymarket.nuevaapp.R.id.title);
        }
        boolean z10 = h0.f34779a;
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException e10) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e10);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e11) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e11);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.citymarket.nuevaapp.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f30870l.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f30870l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new p158k.j(this));
        this.f30835B = viewGroup;
        Object obj = this.f30868j;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.f30875q;
        if (!TextUtils.isEmpty(title)) {
            H h11 = this.f30876r;
            if (h11 != null) {
                h11.setWindowTitle(title);
            } else {
                p158k.a aVar = this.f30873o;
                if (aVar != null) {
                    aVar.s(title);
                } else {
                    TextView textView = this.f30836C;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f30835B.findViewById(R.id.content);
        View decorView = this.f30870l.getDecorView();
        contentFrameLayout2.f11289g.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.f30834A = true;
        m mVarQ = Q(0);
        if (this.f30851R || mVarQ.f30910h != null) {
            return;
        }
        S(108);
    }

    public final void O() {
        if (this.f30870l == null) {
            Object obj = this.f30868j;
            if (obj instanceof Activity) {
                F(((Activity) obj).getWindow());
            }
        }
        if (this.f30870l == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final j P(@NonNull Context context) {
        if (this.f30857X == null) {
            if (s.f30960d == null) {
                Context applicationContext = context.getApplicationContext();
                s.f30960d = new s(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.f30857X = new k(s.f30960d);
        }
        return this.f30857X;
    }

    public final m Q(int i10) {
        m[] mVarArr = this.f30846M;
        if (mVarArr == null || mVarArr.length <= i10) {
            m[] mVarArr2 = new m[i10 + 1];
            if (mVarArr != null) {
                System.arraycopy(mVarArr, 0, mVarArr2, 0, mVarArr.length);
            }
            this.f30846M = mVarArr2;
            mVarArr = mVarArr2;
        }
        m mVar = mVarArr[i10];
        if (mVar != null) {
            return mVar;
        }
        m mVar2 = new m(i10);
        mVarArr[i10] = mVar2;
        return mVar2;
    }

    public final void R() {
        N();
        if (this.f30840G && this.f30873o == null) {
            Object obj = this.f30868j;
            if (obj instanceof Activity) {
                this.f30873o = new t((Activity) obj, this.f30841H);
            } else if (obj instanceof Dialog) {
                this.f30873o = new t((Dialog) obj);
            }
            p158k.a aVar = this.f30873o;
            if (aVar != null) {
                aVar.m(this.f30862c0);
            }
        }
    }

    public final void S(int i10) {
        this.f30860a0 = (1 << i10) | this.f30860a0;
        if (this.f30859Z) {
            return;
        }
        View decorView = this.f30870l.getDecorView();
        a aVar = this.f30861b0;
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        decorView.postOnAnimation(aVar);
        this.f30859Z = true;
    }

    public final int T(@NonNull Context context, int i10) {
        if (i10 == -100) {
            return -1;
        }
        if (i10 != -1) {
            if (i10 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return P(context).c();
            }
            if (i10 != 1 && i10 != 2) {
                if (i10 != 3) {
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
                if (this.f30858Y == null) {
                    this.f30858Y = new i(context);
                }
                return this.f30858Y.c();
            }
        }
        return i10;
    }

    public final boolean U() {
        boolean z10 = this.f30848O;
        this.f30848O = false;
        m mVarQ = Q(0);
        if (mVarQ.f30915m) {
            if (!z10) {
                J(mVarQ, true);
            }
            return true;
        }
        p221o.b bVar = this.f30879u;
        if (bVar != null) {
            bVar.c();
            return true;
        }
        R();
        p158k.a aVar = this.f30873o;
        return aVar != null && aVar.b();
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x017b, code lost:
    
        if (r3.f11099h.getCount() > 0) goto L93;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V(k.g.m r18, android.view.KeyEvent r19) {
        /*
            Method dump skipped, instruction units count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p158k.g.V(k.g$m, android.view.KeyEvent):void");
    }

    public final boolean W(m mVar, int i10, KeyEvent keyEvent) {
        androidx.appcompat.view.menu.f fVar;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((mVar.f30913k || X(mVar, keyEvent)) && (fVar = mVar.f30910h) != null) {
            return fVar.performShortcut(i10, keyEvent, 1);
        }
        return false;
    }

    public final boolean X(m mVar, KeyEvent keyEvent) {
        H h10;
        Resources.Theme themeNewTheme;
        H h11;
        H h12;
        if (this.f30851R) {
            return false;
        }
        if (mVar.f30913k) {
            return true;
        }
        m mVar2 = this.f30847N;
        if (mVar2 != null && mVar2 != mVar) {
            J(mVar2, false);
        }
        Window.Callback callback = this.f30870l.getCallback();
        int i10 = mVar.f30903a;
        if (callback != null) {
            mVar.f30909g = callback.onCreatePanelView(i10);
        }
        boolean z10 = i10 == 0 || i10 == 108;
        if (z10 && (h12 = this.f30876r) != null) {
            h12.b();
        }
        if (mVar.f30909g == null && (!z10 || !(this.f30873o instanceof q))) {
            androidx.appcompat.view.menu.f fVar = mVar.f30910h;
            if (fVar == null || mVar.f30917o) {
                if (fVar == null) {
                    Context context = this.f30869k;
                    if ((i10 == 0 || i10 == 108) && this.f30876r != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(com.citymarket.nuevaapp.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            themeNewTheme.resolveAttribute(com.citymarket.nuevaapp.R.attr.actionBarWidgetTheme, typedValue, true);
                        } else {
                            theme.resolveAttribute(com.citymarket.nuevaapp.R.attr.actionBarWidgetTheme, typedValue, true);
                            themeNewTheme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (themeNewTheme == null) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                            }
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                        }
                        if (themeNewTheme != null) {
                            p221o.d dVar = new p221o.d(context, 0);
                            dVar.getTheme().setTo(themeNewTheme);
                            context = dVar;
                        }
                    }
                    androidx.appcompat.view.menu.f fVar2 = new androidx.appcompat.view.menu.f(context);
                    fVar2.f11113e = this;
                    androidx.appcompat.view.menu.f fVar3 = mVar.f30910h;
                    if (fVar2 != fVar3) {
                        if (fVar3 != null) {
                            fVar3.r(mVar.f30911i);
                        }
                        mVar.f30910h = fVar2;
                        androidx.appcompat.view.menu.d dVar2 = mVar.f30911i;
                        if (dVar2 != null) {
                            fVar2.b(dVar2, fVar2.f11109a);
                        }
                    }
                    if (mVar.f30910h == null) {
                        return false;
                    }
                }
                if (z10 && this.f30876r != null) {
                    if (this.f30877s == null) {
                        this.f30877s = new c();
                    }
                    this.f30876r.d(mVar.f30910h, this.f30877s);
                }
                mVar.f30910h.w();
                if (!callback.onCreatePanelMenu(i10, mVar.f30910h)) {
                    androidx.appcompat.view.menu.f fVar4 = mVar.f30910h;
                    if (fVar4 != null) {
                        if (fVar4 != null) {
                            fVar4.r(mVar.f30911i);
                        }
                        mVar.f30910h = null;
                    }
                    if (z10 && (h10 = this.f30876r) != null) {
                        h10.d(null, this.f30877s);
                    }
                    return false;
                }
                mVar.f30917o = false;
            }
            mVar.f30910h.w();
            Bundle bundle = mVar.f30918p;
            if (bundle != null) {
                mVar.f30910h.s(bundle);
                mVar.f30918p = null;
            }
            if (!callback.onPreparePanel(0, mVar.f30909g, mVar.f30910h)) {
                if (z10 && (h11 = this.f30876r) != null) {
                    h11.d(null, this.f30877s);
                }
                mVar.f30910h.v();
                return false;
            }
            mVar.f30910h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
            mVar.f30910h.v();
        }
        mVar.f30913k = true;
        mVar.f30914l = false;
        this.f30847N = mVar;
        return true;
    }

    public final void Y() {
        if (this.f30834A) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void Z() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z10 = false;
            if (this.f30866g0 != null && (Q(0).f30915m || this.f30879u != null)) {
                z10 = true;
            }
            if (z10 && this.f30867h0 == null) {
                this.f30867h0 = C0381g.b(this.f30866g0, this);
            } else {
                if (z10 || (onBackInvokedCallback = this.f30867h0) == null) {
                    return;
                }
                C0381g.c(this.f30866g0, onBackInvokedCallback);
                this.f30867h0 = null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    @Override // androidx.appcompat.view.menu.f.a
    public final boolean a(@NonNull androidx.appcompat.view.menu.f fVar, @NonNull MenuItem menuItem) {
        m mVar;
        Window.Callback callback = this.f30870l.getCallback();
        if (callback != null && !this.f30851R) {
            androidx.appcompat.view.menu.f fVarK = fVar.k();
            m[] mVarArr = this.f30846M;
            int length = mVarArr != null ? mVarArr.length : 0;
            for (int i10 = 0; i10 < length; i10++) {
                mVar = mVarArr[i10];
                if (mVar != null && mVar.f30910h == fVarK) {
                    if (mVar != null) {
                        return callback.onMenuItemSelected(mVar.f30903a, menuItem);
                    }
                }
            }
            mVar = null;
            if (mVar != null) {
                return callback.onMenuItemSelected(mVar.f30903a, menuItem);
            }
        }
        return false;
    }

    public final int a0(Rect rect, a0 a0Var) {
        int iD;
        boolean z10;
        boolean z11;
        if (a0Var != null) {
            iD = a0Var.d();
        } else {
            iD = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.f30880v;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z10 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f30880v.getLayoutParams();
            boolean z12 = true;
            if (this.f30880v.isShown()) {
                if (this.f30863d0 == null) {
                    this.f30863d0 = new Rect();
                    this.f30864e0 = new Rect();
                }
                Rect rect2 = this.f30863d0;
                Rect rect3 = this.f30864e0;
                if (a0Var == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(a0Var.b(), a0Var.d(), a0Var.c(), a0Var.a());
                }
                ViewGroup viewGroup = this.f30835B;
                if (Build.VERSION.SDK_INT >= 29) {
                    boolean z13 = h0.f34779a;
                    h0.a.a(viewGroup, rect2, rect3);
                } else {
                    if (!h0.f34779a) {
                        h0.f34779a = true;
                        try {
                            Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                            h0.f34780b = declaredMethod;
                            if (!declaredMethod.isAccessible()) {
                                h0.f34780b.setAccessible(true);
                            }
                        } catch (NoSuchMethodException unused) {
                            Log.d("ViewUtils", "Could not find method computeFitSystemWindows. Oh well.");
                        }
                    }
                    Method method = h0.f34780b;
                    if (method != null) {
                        try {
                            method.invoke(viewGroup, rect2, rect3);
                        } catch (Exception e10) {
                            Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e10);
                        }
                    }
                }
                int i10 = rect2.top;
                int i11 = rect2.left;
                int i12 = rect2.right;
                ViewGroup viewGroup2 = this.f30835B;
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                a0 a0VarA = L.e.a(viewGroup2);
                int iB = a0VarA == null ? 0 : a0VarA.b();
                int iC = a0VarA == null ? 0 : a0VarA.c();
                if (marginLayoutParams.topMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12) {
                    z11 = false;
                } else {
                    marginLayoutParams.topMargin = i10;
                    marginLayoutParams.leftMargin = i11;
                    marginLayoutParams.rightMargin = i12;
                    z11 = true;
                }
                Context context = this.f30869k;
                if (i10 <= 0 || this.f30837D != null) {
                    View view = this.f30837D;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i13 = marginLayoutParams2.height;
                        int i14 = marginLayoutParams.topMargin;
                        if (i13 != i14 || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                            marginLayoutParams2.height = i14;
                            marginLayoutParams2.leftMargin = iB;
                            marginLayoutParams2.rightMargin = iC;
                            this.f30837D.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(context);
                    this.f30837D = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iB;
                    layoutParams.rightMargin = iC;
                    this.f30835B.addView(this.f30837D, -1, layoutParams);
                }
                View view3 = this.f30837D;
                z12 = view3 != null;
                if (z12 && view3.getVisibility() != 0) {
                    View view4 = this.f30837D;
                    view4.setBackgroundColor((view4.getWindowSystemUiVisibility() & Segment.SIZE) != 0 ? r0.a.b.a(context, com.citymarket.nuevaapp.R.color.abc_decor_view_status_guard_light) : r0.a.b.a(context, com.citymarket.nuevaapp.R.color.abc_decor_view_status_guard));
                }
                if (!this.f30842I && z12) {
                    iD = 0;
                }
                z10 = z12;
                z12 = z11;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z10 = false;
            } else {
                z10 = false;
                z12 = false;
            }
            if (z12) {
                this.f30880v.setLayoutParams(marginLayoutParams);
            }
        }
        View view5 = this.f30837D;
        if (view5 != null) {
            view5.setVisibility(z10 ? 0 : 8);
        }
        return iD;
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final void b(@NonNull androidx.appcompat.view.menu.f fVar) {
        H h10 = this.f30876r;
        if (h10 == null || !h10.c() || (ViewConfiguration.get(this.f30869k).hasPermanentMenuKey() && !this.f30876r.e())) {
            m mVarQ = Q(0);
            mVarQ.f30916n = true;
            J(mVarQ, false);
            V(mVarQ, null);
            return;
        }
        Window.Callback callback = this.f30870l.getCallback();
        if (this.f30876r.a()) {
            this.f30876r.f();
            if (this.f30851R) {
                return;
            }
            callback.onPanelClosed(108, Q(0).f30910h);
            return;
        }
        if (callback == null || this.f30851R) {
            return;
        }
        if (this.f30859Z && (1 & this.f30860a0) != 0) {
            View decorView = this.f30870l.getDecorView();
            a aVar = this.f30861b0;
            decorView.removeCallbacks(aVar);
            aVar.run();
        }
        m mVarQ2 = Q(0);
        androidx.appcompat.view.menu.f fVar2 = mVarQ2.f30910h;
        if (fVar2 == null || mVarQ2.f30917o || !callback.onPreparePanel(0, mVarQ2.f30909g, fVar2)) {
            return;
        }
        callback.onMenuOpened(108, mVarQ2.f30910h);
        this.f30876r.g();
    }

    @Override // p158k.f
    public final void c(View view, ViewGroup.LayoutParams layoutParams) {
        N();
        ((ViewGroup) this.f30835B.findViewById(R.id.content)).addView(view, layoutParams);
        this.f30871m.a(this.f30870l.getCallback());
    }

    @Override // p158k.f
    @NonNull
    public final Context d(@NonNull Context context) {
        Configuration configuration;
        this.f30849P = true;
        int i10 = this.f30853T;
        if (i10 == -100) {
            i10 = p158k.f.f30819b;
        }
        int iT = T(context, i10);
        if (p158k.f.m(context) && p158k.f.m(context)) {
            if (Build.VERSION.SDK_INT < 33) {
                synchronized (p158k.f.f30826i) {
                    try {
                        A0.h hVar = p158k.f.f30820c;
                        if (hVar == null) {
                            if (p158k.f.f30821d == null) {
                                p158k.f.f30821d = A0.h.a(C3152i.b(context));
                            }
                            if (!p158k.f.f30821d.f74a.isEmpty()) {
                                p158k.f.f30820c = p158k.f.f30821d;
                            }
                        } else if (!hVar.equals(p158k.f.f30821d)) {
                            A0.h hVar2 = p158k.f.f30820c;
                            p158k.f.f30821d = hVar2;
                            C3152i.a(context, hVar2.f74a.a());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else if (!p158k.f.f30823f) {
                p158k.f.f30818a.execute(new Cc.f(context, 2));
            }
        }
        A0.h hVarG = G(context);
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(K(context, iT, hVarG, null, false));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof p221o.d) {
            try {
                ((p221o.d) context).a(K(context, iT, hVarG, null, false));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f30833k0) {
            return context;
        }
        Configuration configuration2 = new Configuration();
        configuration2.uiMode = -1;
        configuration2.fontScale = 0.0f;
        Configuration configuration3 = context.createConfigurationContext(configuration2).getResources().getConfiguration();
        Configuration configuration4 = context.getResources().getConfiguration();
        configuration3.uiMode = configuration4.uiMode;
        if (configuration3.equals(configuration4)) {
            configuration = null;
        } else {
            configuration = new Configuration();
            configuration.fontScale = 0.0f;
            if (configuration3.diff(configuration4) != 0) {
                float f10 = configuration3.fontScale;
                float f11 = configuration4.fontScale;
                if (f10 != f11) {
                    configuration.fontScale = f11;
                }
                int i11 = configuration3.mcc;
                int i12 = configuration4.mcc;
                if (i11 != i12) {
                    configuration.mcc = i12;
                }
                int i13 = configuration3.mnc;
                int i14 = configuration4.mnc;
                if (i13 != i14) {
                    configuration.mnc = i14;
                }
                f.a(configuration3, configuration4, configuration);
                int i15 = configuration3.touchscreen;
                int i16 = configuration4.touchscreen;
                if (i15 != i16) {
                    configuration.touchscreen = i16;
                }
                int i17 = configuration3.keyboard;
                int i18 = configuration4.keyboard;
                if (i17 != i18) {
                    configuration.keyboard = i18;
                }
                int i19 = configuration3.keyboardHidden;
                int i20 = configuration4.keyboardHidden;
                if (i19 != i20) {
                    configuration.keyboardHidden = i20;
                }
                int i21 = configuration3.navigation;
                int i22 = configuration4.navigation;
                if (i21 != i22) {
                    configuration.navigation = i22;
                }
                int i23 = configuration3.navigationHidden;
                int i24 = configuration4.navigationHidden;
                if (i23 != i24) {
                    configuration.navigationHidden = i24;
                }
                int i25 = configuration3.orientation;
                int i26 = configuration4.orientation;
                if (i25 != i26) {
                    configuration.orientation = i26;
                }
                int i27 = configuration3.screenLayout & 15;
                int i28 = configuration4.screenLayout & 15;
                if (i27 != i28) {
                    configuration.screenLayout |= i28;
                }
                int i29 = configuration3.screenLayout & 192;
                int i30 = configuration4.screenLayout & 192;
                if (i29 != i30) {
                    configuration.screenLayout |= i30;
                }
                int i31 = configuration3.screenLayout & 48;
                int i32 = configuration4.screenLayout & 48;
                if (i31 != i32) {
                    configuration.screenLayout |= i32;
                }
                int i33 = configuration3.screenLayout & 768;
                int i34 = configuration4.screenLayout & 768;
                if (i33 != i34) {
                    configuration.screenLayout |= i34;
                }
                int i35 = configuration3.colorMode & 3;
                int i36 = configuration4.colorMode & 3;
                if (i35 != i36) {
                    configuration.colorMode |= i36;
                }
                int i37 = configuration3.colorMode & 12;
                int i38 = configuration4.colorMode & 12;
                if (i37 != i38) {
                    configuration.colorMode |= i38;
                }
                int i39 = configuration3.uiMode & 15;
                int i40 = configuration4.uiMode & 15;
                if (i39 != i40) {
                    configuration.uiMode |= i40;
                }
                int i41 = configuration3.uiMode & 48;
                int i42 = configuration4.uiMode & 48;
                if (i41 != i42) {
                    configuration.uiMode |= i42;
                }
                int i43 = configuration3.screenWidthDp;
                int i44 = configuration4.screenWidthDp;
                if (i43 != i44) {
                    configuration.screenWidthDp = i44;
                }
                int i45 = configuration3.screenHeightDp;
                int i46 = configuration4.screenHeightDp;
                if (i45 != i46) {
                    configuration.screenHeightDp = i46;
                }
                int i47 = configuration3.smallestScreenWidthDp;
                int i48 = configuration4.smallestScreenWidthDp;
                if (i47 != i48) {
                    configuration.smallestScreenWidthDp = i48;
                }
                int i49 = configuration3.densityDpi;
                int i50 = configuration4.densityDpi;
                if (i49 != i50) {
                    configuration.densityDpi = i50;
                }
            }
        }
        Configuration configurationK = K(context, iT, hVarG, configuration, true);
        p221o.d dVar = new p221o.d(context, com.citymarket.nuevaapp.R.style.Theme_AppCompat_Empty);
        dVar.a(configurationK);
        try {
            if (context.getTheme() != null) {
                Resources.Theme theme = dVar.getTheme();
                if (Build.VERSION.SDK_INT >= 29) {
                    p302t0.i.a(theme);
                } else {
                    synchronized (p302t0.h.f36010a) {
                        if (!p302t0.h.f36012c) {
                            try {
                                Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                p302t0.h.f36011b = declaredMethod;
                                declaredMethod.setAccessible(true);
                            } catch (NoSuchMethodException e10) {
                                Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e10);
                            }
                            p302t0.h.f36012c = true;
                        }
                        Method method = p302t0.h.f36011b;
                        if (method != null) {
                            try {
                                method.invoke(theme, null);
                            } catch (IllegalAccessException | InvocationTargetException e11) {
                                Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e11);
                                p302t0.h.f36011b = null;
                            }
                        }
                    }
                }
            }
        } catch (NullPointerException unused3) {
        }
        return dVar;
    }

    @Override // p158k.f
    public final <T extends View> T e(int i10) {
        N();
        return (T) this.f30870l.findViewById(i10);
    }

    @Override // p158k.f
    public final Context f() {
        return this.f30869k;
    }

    @Override // p158k.f
    public final b g() {
        return new b(this);
    }

    @Override // p158k.f
    public final int h() {
        return this.f30853T;
    }

    @Override // p158k.f
    public final MenuInflater i() {
        if (this.f30874p == null) {
            R();
            p158k.a aVar = this.f30873o;
            this.f30874p = new p221o.g(aVar != null ? aVar.e() : this.f30869k);
        }
        return this.f30874p;
    }

    @Override // p158k.f
    public final p158k.a j() {
        R();
        return this.f30873o;
    }

    @Override // p158k.f
    public final void k() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f30869k);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof g) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // p158k.f
    public final void l() {
        if (this.f30873o != null) {
            R();
            if (this.f30873o.f()) {
                return;
            }
            S(0);
        }
    }

    @Override // p158k.f
    public final void n(Configuration configuration) {
        if (this.f30840G && this.f30834A) {
            R();
            p158k.a aVar = this.f30873o;
            if (aVar != null) {
                aVar.g();
            }
        }
        C3165j c3165jA = C3165j.a();
        Context context = this.f30869k;
        synchronized (c3165jA) {
            T t10 = c3165jA.f34790a;
            synchronized (t10) {
                p080f0.e<WeakReference<Drawable.ConstantState>> eVar = t10.f34689b.get(context);
                if (eVar != null) {
                    eVar.a();
                }
            }
        }
        this.f30852S = new Configuration(this.f30869k.getResources().getConfiguration());
        E(false, false);
    }

    @Override // p158k.f
    public final void o() {
        String strC;
        this.f30849P = true;
        E(false, true);
        O();
        Object obj = this.f30868j;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strC = p238p0.n.c(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e10) {
                    throw new IllegalArgumentException(e10);
                }
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                p158k.a aVar = this.f30873o;
                if (aVar == null) {
                    this.f30862c0 = true;
                } else {
                    aVar.m(true);
                }
            }
            synchronized (p158k.f.f30825h) {
                p158k.f.u(this);
                p158k.f.f30824g.add(new WeakReference<>(this));
            }
        }
        this.f30852S = new Configuration(this.f30869k.getResources().getConfiguration());
        this.f30850Q = true;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View c3176v;
        byte b10 = 4;
        View view2 = null;
        if (this.f30865f0 == null) {
            int[] iArr = p142j.a.f30496j;
            Context context2 = this.f30869k;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = typedArrayObtainStyledAttributes.getString(116);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.f30865f0 = new o();
            } else {
                try {
                    this.f30865f0 = (o) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f30865f0 = new o();
                }
            }
        }
        o oVar = this.f30865f0;
        int i10 = g0.f34771c;
        oVar.getClass();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, p142j.a.f30484A, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes2.recycle();
        Context dVar = (resourceId == 0 || ((context instanceof p221o.d) && ((p221o.d) context).f33762a == resourceId)) ? context : new p221o.d(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                b10 = !str.equals("RatingBar") ? (byte) -1 : (byte) 0;
                break;
            case -1455429095:
                b10 = !str.equals("CheckedTextView") ? (byte) -1 : (byte) 1;
                break;
            case -1346021293:
                b10 = !str.equals("MultiAutoCompleteTextView") ? (byte) -1 : (byte) 2;
                break;
            case -938935918:
                b10 = !str.equals("TextView") ? (byte) -1 : (byte) 3;
                break;
            case -937446323:
                if (!str.equals("ImageButton")) {
                    b10 = -1;
                }
                break;
            case -658531749:
                b10 = !str.equals("SeekBar") ? (byte) -1 : (byte) 5;
                break;
            case -339785223:
                b10 = !str.equals("Spinner") ? (byte) -1 : (byte) 6;
                break;
            case 776382189:
                b10 = !str.equals("RadioButton") ? (byte) -1 : (byte) 7;
                break;
            case 799298502:
                b10 = !str.equals("ToggleButton") ? (byte) -1 : (byte) 8;
                break;
            case 1125864064:
                b10 = !str.equals("ImageView") ? (byte) -1 : (byte) 9;
                break;
            case 1413872058:
                b10 = !str.equals("AutoCompleteTextView") ? (byte) -1 : (byte) 10;
                break;
            case 1601505219:
                b10 = !str.equals("CheckBox") ? (byte) -1 : (byte) 11;
                break;
            case 1666676343:
                b10 = !str.equals("EditText") ? (byte) -1 : (byte) 12;
                break;
            case 2001146706:
                b10 = !str.equals("Button") ? (byte) -1 : (byte) 13;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                c3176v = new C3176v(dVar, attributeSet);
                break;
            case 1:
                c3176v = new C3162g(dVar, attributeSet);
                break;
            case 2:
                c3176v = new r(dVar, attributeSet);
                break;
            case 3:
                c3176v = oVar.e(dVar, attributeSet);
                break;
            case 4:
                c3176v = new C3170o(dVar, attributeSet);
                break;
            case 5:
                c3176v = new C3178x(dVar, attributeSet);
                break;
            case 6:
                c3176v = new C3180z(dVar, attributeSet);
                break;
            case 7:
                c3176v = oVar.d(dVar, attributeSet);
                break;
            case 8:
                c3176v = new G(dVar, attributeSet);
                break;
            case 9:
                c3176v = new C3172q(dVar, attributeSet);
                break;
            case 10:
                c3176v = oVar.a(dVar, attributeSet);
                break;
            case 11:
                c3176v = oVar.c(dVar, attributeSet);
                break;
            case 12:
                c3176v = new C3166k(dVar, attributeSet);
                break;
            case 13:
                c3176v = oVar.b(dVar, attributeSet);
                break;
            default:
                c3176v = null;
                break;
        }
        if (c3176v == null && context != dVar) {
            Object[] objArr = oVar.f30936a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, Constants.CLASS);
            }
            try {
                objArr[0] = dVar;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i11 = 0;
                    while (true) {
                        String[] strArr = o.f30934g;
                        if (i11 < 3) {
                            View viewF = oVar.f(dVar, str, strArr[i11]);
                            if (viewF != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewF;
                            } else {
                                i11++;
                            }
                        } else {
                            objArr[0] = null;
                            objArr[1] = null;
                        }
                    }
                } else {
                    View viewF2 = oVar.f(dVar, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewF2;
                }
            } catch (Exception unused) {
                objArr[0] = null;
                objArr[1] = null;
            } catch (Throwable th2) {
                objArr[0] = null;
                objArr[1] = null;
                throw th2;
            }
            c3176v = view2;
        }
        if (c3176v != null) {
            Context context3 = c3176v.getContext();
            if ((context3 instanceof ContextWrapper) && c3176v.hasOnClickListeners()) {
                TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, o.f30930c);
                String string2 = typedArrayObtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    c3176v.setOnClickListener(new o.a(c3176v, string2));
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray typedArrayObtainStyledAttributes4 = dVar.obtainStyledAttributes(attributeSet, o.f30931d);
                if (typedArrayObtainStyledAttributes4.hasValue(0)) {
                    boolean z10 = typedArrayObtainStyledAttributes4.getBoolean(0, false);
                    WeakHashMap<View, V> weakHashMap = L.f1469a;
                    new K(com.citymarket.nuevaapp.R.id.tag_accessibility_heading, Boolean.class, 28).d(c3176v, Boolean.valueOf(z10));
                }
                typedArrayObtainStyledAttributes4.recycle();
                TypedArray typedArrayObtainStyledAttributes5 = dVar.obtainStyledAttributes(attributeSet, o.f30932e);
                if (typedArrayObtainStyledAttributes5.hasValue(0)) {
                    L.o(c3176v, typedArrayObtainStyledAttributes5.getString(0));
                }
                typedArrayObtainStyledAttributes5.recycle();
                TypedArray typedArrayObtainStyledAttributes6 = dVar.obtainStyledAttributes(attributeSet, o.f30933f);
                if (typedArrayObtainStyledAttributes6.hasValue(0)) {
                    boolean z11 = typedArrayObtainStyledAttributes6.getBoolean(0, false);
                    WeakHashMap<View, V> weakHashMap2 = L.f1469a;
                    new E0.H(com.citymarket.nuevaapp.R.id.tag_screen_reader_focusable, Boolean.class, 28).d(c3176v, Boolean.valueOf(z11));
                }
                typedArrayObtainStyledAttributes6.recycle();
            }
        }
        return c3176v;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // p158k.f
    public final void p() {
        if (this.f30868j instanceof Activity) {
            synchronized (p158k.f.f30825h) {
                p158k.f.u(this);
            }
        }
        if (this.f30859Z) {
            this.f30870l.getDecorView().removeCallbacks(this.f30861b0);
        }
        this.f30851R = true;
        if (this.f30853T != -100) {
            Object obj = this.f30868j;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f30831i0.put(this.f30868j.getClass().getName(), Integer.valueOf(this.f30853T));
            } else {
                f30831i0.remove(this.f30868j.getClass().getName());
            }
        } else {
            f30831i0.remove(this.f30868j.getClass().getName());
        }
        p158k.a aVar = this.f30873o;
        if (aVar != null) {
            aVar.h();
        }
        k kVar = this.f30857X;
        if (kVar != null) {
            kVar.a();
        }
        i iVar = this.f30858Y;
        if (iVar != null) {
            iVar.a();
        }
    }

    @Override // p158k.f
    public final void q() {
        N();
    }

    @Override // p158k.f
    public final void r() {
        R();
        p158k.a aVar = this.f30873o;
        if (aVar != null) {
            aVar.q(true);
        }
    }

    @Override // p158k.f
    public final void s() {
        E(true, false);
    }

    @Override // p158k.f
    public final void t() {
        R();
        p158k.a aVar = this.f30873o;
        if (aVar != null) {
            aVar.q(false);
        }
    }

    @Override // p158k.f
    public final boolean v(int i10) {
        if (i10 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i10 = 108;
        } else if (i10 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i10 = 109;
        }
        if (this.f30844K && i10 == 108) {
            return false;
        }
        if (this.f30840G && i10 == 1) {
            this.f30840G = false;
        }
        if (i10 == 1) {
            Y();
            this.f30844K = true;
            return true;
        }
        if (i10 == 2) {
            Y();
            this.f30838E = true;
            return true;
        }
        if (i10 == 5) {
            Y();
            this.f30839F = true;
            return true;
        }
        if (i10 == 10) {
            Y();
            this.f30842I = true;
            return true;
        }
        if (i10 == 108) {
            Y();
            this.f30840G = true;
            return true;
        }
        if (i10 != 109) {
            return this.f30870l.requestFeature(i10);
        }
        Y();
        this.f30841H = true;
        return true;
    }

    @Override // p158k.f
    public final void w(int i10) {
        N();
        ViewGroup viewGroup = (ViewGroup) this.f30835B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f30869k).inflate(i10, viewGroup);
        this.f30871m.a(this.f30870l.getCallback());
    }

    @Override // p158k.f
    public final void x(View view) {
        N();
        ViewGroup viewGroup = (ViewGroup) this.f30835B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f30871m.a(this.f30870l.getCallback());
    }

    @Override // p158k.f
    public final void y(View view, ViewGroup.LayoutParams layoutParams) {
        N();
        ViewGroup viewGroup = (ViewGroup) this.f30835B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f30871m.a(this.f30870l.getCallback());
    }

    @Override // p158k.f
    public final void z(int i10) {
        if (this.f30853T != i10) {
            this.f30853T = i10;
            if (this.f30849P) {
                E(true, true);
            }
        }
    }
}
