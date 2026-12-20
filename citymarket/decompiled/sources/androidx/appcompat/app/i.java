package androidx.appcompat.app;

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
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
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
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.b;
import androidx.appcompat.view.b;
import androidx.appcompat.view.f;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.k1;
import androidx.appcompat.widget.l0;
import androidx.appcompat.widget.t1;
import androidx.appcompat.widget.u1;
import androidx.core.content.res.h;
import androidx.core.view.p;
import androidx.core.view.q0;
import androidx.core.view.s0;
import androidx.core.view.u0;
import androidx.lifecycle.i;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
class i extends androidx.appcompat.app.h implements g.a, LayoutInflater.Factory2 {

    /* renamed from: j0, reason: collision with root package name */
    private static final androidx.collection.g f1094j0 = new androidx.collection.g();

    /* renamed from: k0, reason: collision with root package name */
    private static final boolean f1095k0 = false;

    /* renamed from: l0, reason: collision with root package name */
    private static final int[] f1096l0 = {R.attr.windowBackground};

    /* renamed from: m0, reason: collision with root package name */
    private static final boolean f1097m0 = !"robolectric".equals(Build.FINGERPRINT);

    /* renamed from: n0, reason: collision with root package name */
    private static final boolean f1098n0 = true;
    private boolean A;
    ViewGroup B;
    private TextView C;
    private View D;
    private boolean E;
    private boolean F;
    boolean G;
    boolean H;
    boolean I;
    boolean J;
    boolean K;
    private boolean L;
    private u[] M;
    private u N;
    private boolean O;
    private boolean P;
    private boolean Q;
    boolean R;
    private Configuration S;
    private int T;
    private int U;
    private int V;
    private boolean W;
    private q X;
    private q Y;
    boolean Z;

    /* renamed from: a0, reason: collision with root package name */
    int f1099a0;

    /* renamed from: b0, reason: collision with root package name */
    private final Runnable f1100b0;

    /* renamed from: c0, reason: collision with root package name */
    private boolean f1101c0;

    /* renamed from: d0, reason: collision with root package name */
    private Rect f1102d0;

    /* renamed from: e0, reason: collision with root package name */
    private Rect f1103e0;

    /* renamed from: f0, reason: collision with root package name */
    private a0 f1104f0;

    /* renamed from: g0, reason: collision with root package name */
    private e0 f1105g0;

    /* renamed from: h0, reason: collision with root package name */
    private OnBackInvokedDispatcher f1106h0;

    /* renamed from: i0, reason: collision with root package name */
    private OnBackInvokedCallback f1107i0;

    /* renamed from: j, reason: collision with root package name */
    final Object f1108j;

    /* renamed from: k, reason: collision with root package name */
    final Context f1109k;

    /* renamed from: l, reason: collision with root package name */
    Window f1110l;

    /* renamed from: m, reason: collision with root package name */
    private o f1111m;

    /* renamed from: n, reason: collision with root package name */
    final androidx.appcompat.app.e f1112n;

    /* renamed from: o, reason: collision with root package name */
    androidx.appcompat.app.a f1113o;

    /* renamed from: p, reason: collision with root package name */
    MenuInflater f1114p;

    /* renamed from: q, reason: collision with root package name */
    private CharSequence f1115q;

    /* renamed from: r, reason: collision with root package name */
    private l0 f1116r;

    /* renamed from: s, reason: collision with root package name */
    private h f1117s;

    /* renamed from: t, reason: collision with root package name */
    private v f1118t;

    /* renamed from: u, reason: collision with root package name */
    androidx.appcompat.view.b f1119u;

    /* renamed from: v, reason: collision with root package name */
    ActionBarContextView f1120v;

    /* renamed from: w, reason: collision with root package name */
    PopupWindow f1121w;

    /* renamed from: x, reason: collision with root package name */
    Runnable f1122x;

    /* renamed from: y, reason: collision with root package name */
    q0 f1123y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f1124z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i iVar = i.this;
            if ((iVar.f1099a0 & 1) != 0) {
                iVar.p0(0);
            }
            i iVar2 = i.this;
            if ((iVar2.f1099a0 & 4096) != 0) {
                iVar2.p0(108);
            }
            i iVar3 = i.this;
            iVar3.Z = false;
            iVar3.f1099a0 = 0;
        }
    }

    class b implements androidx.core.view.d0 {
        b() {
        }

        @Override // androidx.core.view.d0
        public u0 onApplyWindowInsets(View view, u0 u0Var) {
            int l10 = u0Var.l();
            int l12 = i.this.l1(u0Var, null);
            if (l10 != l12) {
                u0Var = u0Var.q(u0Var.j(), l12, u0Var.k(), u0Var.i());
            }
            return androidx.core.view.k0.e0(view, u0Var);
        }
    }

    class c implements ContentFrameLayout.a {
        c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            i.this.n0();
        }
    }

    class d implements Runnable {

        class a extends s0 {
            a() {
            }

            @Override // androidx.core.view.r0
            public void b(View view) {
                i.this.f1120v.setAlpha(1.0f);
                i.this.f1123y.h(null);
                i.this.f1123y = null;
            }

            @Override // androidx.core.view.s0, androidx.core.view.r0
            public void c(View view) {
                i.this.f1120v.setVisibility(0);
            }
        }

        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i iVar = i.this;
            iVar.f1121w.showAtLocation(iVar.f1120v, 55, 0, 0);
            i.this.q0();
            if (!i.this.b1()) {
                i.this.f1120v.setAlpha(1.0f);
                i.this.f1120v.setVisibility(0);
            } else {
                i.this.f1120v.setAlpha(0.0f);
                i iVar2 = i.this;
                iVar2.f1123y = androidx.core.view.k0.e(iVar2.f1120v).b(1.0f);
                i.this.f1123y.h(new a());
            }
        }
    }

    class e extends s0 {
        e() {
        }

        @Override // androidx.core.view.r0
        public void b(View view) {
            i.this.f1120v.setAlpha(1.0f);
            i.this.f1123y.h(null);
            i.this.f1123y = null;
        }

        @Override // androidx.core.view.s0, androidx.core.view.r0
        public void c(View view) {
            i.this.f1120v.setVisibility(0);
            if (i.this.f1120v.getParent() instanceof View) {
                androidx.core.view.k0.p0((View) i.this.f1120v.getParent());
            }
        }
    }

    private class f implements b.InterfaceC0011b {
        f() {
        }

        @Override // androidx.appcompat.app.b.InterfaceC0011b
        public boolean a() {
            androidx.appcompat.app.a x10 = i.this.x();
            return (x10 == null || (x10.j() & 4) == 0) ? false : true;
        }

        @Override // androidx.appcompat.app.b.InterfaceC0011b
        public Context b() {
            return i.this.v0();
        }

        @Override // androidx.appcompat.app.b.InterfaceC0011b
        public void c(Drawable drawable, int i10) {
            androidx.appcompat.app.a x10 = i.this.x();
            if (x10 != null) {
                x10.E(drawable);
                x10.C(i10);
            }
        }

        @Override // androidx.appcompat.app.b.InterfaceC0011b
        public Drawable d() {
            k1 u10 = k1.u(b(), null, new int[]{f.a.C});
            Drawable g10 = u10.g(0);
            u10.w();
            return g10;
        }
    }

    interface g {
        boolean a(int i10);

        View onCreatePanelView(int i10);
    }

    private final class h implements m.a {
        h() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean a(androidx.appcompat.view.menu.g gVar) {
            Window.Callback C0 = i.this.C0();
            if (C0 == null) {
                return true;
            }
            C0.onMenuOpened(108, gVar);
            return true;
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void onCloseMenu(androidx.appcompat.view.menu.g gVar, boolean z10) {
            i.this.g0(gVar);
        }
    }

    /* renamed from: androidx.appcompat.app.i$i, reason: collision with other inner class name */
    class C0012i implements b.a {

        /* renamed from: a, reason: collision with root package name */
        private b.a f1133a;

        /* renamed from: androidx.appcompat.app.i$i$a */
        class a extends s0 {
            a() {
            }

            @Override // androidx.core.view.r0
            public void b(View view) {
                i.this.f1120v.setVisibility(8);
                i iVar = i.this;
                PopupWindow popupWindow = iVar.f1121w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (iVar.f1120v.getParent() instanceof View) {
                    androidx.core.view.k0.p0((View) i.this.f1120v.getParent());
                }
                i.this.f1120v.k();
                i.this.f1123y.h(null);
                i iVar2 = i.this;
                iVar2.f1123y = null;
                androidx.core.view.k0.p0(iVar2.B);
            }
        }

        public C0012i(b.a aVar) {
            this.f1133a = aVar;
        }

        @Override // androidx.appcompat.view.b.a
        public void a(androidx.appcompat.view.b bVar) {
            this.f1133a.a(bVar);
            i iVar = i.this;
            if (iVar.f1121w != null) {
                iVar.f1110l.getDecorView().removeCallbacks(i.this.f1122x);
            }
            i iVar2 = i.this;
            if (iVar2.f1120v != null) {
                iVar2.q0();
                i iVar3 = i.this;
                iVar3.f1123y = androidx.core.view.k0.e(iVar3.f1120v).b(0.0f);
                i.this.f1123y.h(new a());
            }
            i iVar4 = i.this;
            androidx.appcompat.app.e eVar = iVar4.f1112n;
            if (eVar != null) {
                eVar.onSupportActionModeFinished(iVar4.f1119u);
            }
            i iVar5 = i.this;
            iVar5.f1119u = null;
            androidx.core.view.k0.p0(iVar5.B);
            i.this.j1();
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(androidx.appcompat.view.b bVar, Menu menu) {
            return this.f1133a.b(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(androidx.appcompat.view.b bVar, Menu menu) {
            androidx.core.view.k0.p0(i.this.B);
            return this.f1133a.c(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean d(androidx.appcompat.view.b bVar, MenuItem menuItem) {
            return this.f1133a.d(bVar, menuItem);
        }
    }

    static class j {
        static Context a(Context context, Configuration configuration) {
            return context.createConfigurationContext(configuration);
        }

        static void b(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i10 = configuration.densityDpi;
            int i11 = configuration2.densityDpi;
            if (i10 != i11) {
                configuration3.densityDpi = i11;
            }
        }

        static void c(Configuration configuration, Locale locale) {
            configuration.setLayoutDirection(locale);
        }

        static void d(Configuration configuration, Locale locale) {
            configuration.setLocale(locale);
        }
    }

    static class k {
        static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        static String b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    static class l {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales;
            LocaleList locales2;
            boolean equals;
            locales = configuration.getLocales();
            locales2 = configuration2.getLocales();
            equals = locales.equals(locales2);
            if (equals) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        static androidx.core.os.i b(Configuration configuration) {
            LocaleList locales;
            String languageTags;
            locales = configuration.getLocales();
            languageTags = locales.toLanguageTags();
            return androidx.core.os.i.c(languageTags);
        }

        public static void c(androidx.core.os.i iVar) {
            LocaleList forLanguageTags;
            forLanguageTags = LocaleList.forLanguageTags(iVar.i());
            LocaleList.setDefault(forLanguageTags);
        }

        static void d(Configuration configuration, androidx.core.os.i iVar) {
            LocaleList forLanguageTags;
            forLanguageTags = LocaleList.forLanguageTags(iVar.i());
            configuration.setLocales(forLanguageTags);
        }
    }

    static class m {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i10;
            int i11;
            int i12;
            int i13;
            int i14;
            int i15;
            int i16;
            int i17;
            i10 = configuration.colorMode;
            int i18 = i10 & 3;
            i11 = configuration2.colorMode;
            if (i18 != (i11 & 3)) {
                i16 = configuration3.colorMode;
                i17 = configuration2.colorMode;
                configuration3.colorMode = i16 | (i17 & 3);
            }
            i12 = configuration.colorMode;
            int i19 = i12 & 12;
            i13 = configuration2.colorMode;
            if (i19 != (i13 & 12)) {
                i14 = configuration3.colorMode;
                i15 = configuration2.colorMode;
                configuration3.colorMode = i14 | (i15 & 12);
            }
        }
    }

    static class n {
        static OnBackInvokedDispatcher a(Activity activity) {
            OnBackInvokedDispatcher onBackInvokedDispatcher;
            onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
            return onBackInvokedDispatcher;
        }

        static OnBackInvokedCallback b(Object obj, final i iVar) {
            Objects.requireNonNull(iVar);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.w
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    i.this.K0();
                }
            };
            androidx.appcompat.app.t.a(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        static void c(Object obj, Object obj2) {
            androidx.appcompat.app.t.a(obj).unregisterOnBackInvokedCallback(androidx.appcompat.app.s.a(obj2));
        }
    }

    class o extends androidx.appcompat.view.i {

        /* renamed from: b, reason: collision with root package name */
        private g f1136b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f1137c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f1138d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f1139e;

        o(Window.Callback callback) {
            super(callback);
        }

        public boolean b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f1138d = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f1138d = false;
            }
        }

        public void c(Window.Callback callback) {
            try {
                this.f1137c = true;
                callback.onContentChanged();
            } finally {
                this.f1137c = false;
            }
        }

        public void d(Window.Callback callback, int i10, Menu menu) {
            try {
                this.f1139e = true;
                callback.onPanelClosed(i10, menu);
            } finally {
                this.f1139e = false;
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return this.f1138d ? a().dispatchKeyEvent(keyEvent) : i.this.o0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || i.this.N0(keyEvent.getKeyCode(), keyEvent);
        }

        void e(g gVar) {
            this.f1136b = gVar;
        }

        final ActionMode f(ActionMode.Callback callback) {
            f.a aVar = new f.a(i.this.f1109k, callback);
            androidx.appcompat.view.b X = i.this.X(aVar);
            if (X != null) {
                return aVar.e(X);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.f1137c) {
                a().onContentChanged();
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i10, Menu menu) {
            if (i10 != 0 || (menu instanceof androidx.appcompat.view.menu.g)) {
                return super.onCreatePanelMenu(i10, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public View onCreatePanelView(int i10) {
            View onCreatePanelView;
            g gVar = this.f1136b;
            return (gVar == null || (onCreatePanelView = gVar.onCreatePanelView(i10)) == null) ? super.onCreatePanelView(i10) : onCreatePanelView;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onMenuOpened(int i10, Menu menu) {
            super.onMenuOpened(i10, menu);
            i.this.Q0(i10);
            return true;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onPanelClosed(int i10, Menu menu) {
            if (this.f1139e) {
                a().onPanelClosed(i10, menu);
            } else {
                super.onPanelClosed(i10, menu);
                i.this.R0(i10);
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onPreparePanel(int i10, View view, Menu menu) {
            androidx.appcompat.view.menu.g gVar = menu instanceof androidx.appcompat.view.menu.g ? (androidx.appcompat.view.menu.g) menu : null;
            if (i10 == 0 && gVar == null) {
                return false;
            }
            if (gVar != null) {
                gVar.setOverrideVisibleItems(true);
            }
            g gVar2 = this.f1136b;
            boolean z10 = gVar2 != null && gVar2.a(i10);
            if (!z10) {
                z10 = super.onPreparePanel(i10, view, menu);
            }
            if (gVar != null) {
                gVar.setOverrideVisibleItems(false);
            }
            return z10;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List list, Menu menu, int i10) {
            androidx.appcompat.view.menu.g gVar;
            u A0 = i.this.A0(0, true);
            if (A0 == null || (gVar = A0.f1158j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i10);
            } else {
                super.onProvideKeyboardShortcuts(list, gVar, i10);
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            return i.this.I0() ? f(callback) : super.onWindowStartingActionMode(callback);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i10) {
            return (i.this.I0() && i10 == 0) ? f(callback) : super.onWindowStartingActionMode(callback, i10);
        }
    }

    private class p extends q {

        /* renamed from: c, reason: collision with root package name */
        private final PowerManager f1141c;

        p(Context context) {
            super();
            this.f1141c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.i.q
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.i.q
        public int c() {
            return k.a(this.f1141c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.i.q
        public void d() {
            i.this.f();
        }
    }

    abstract class q {

        /* renamed from: a, reason: collision with root package name */
        private BroadcastReceiver f1143a;

        class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                q.this.d();
            }
        }

        q() {
        }

        void a() {
            BroadcastReceiver broadcastReceiver = this.f1143a;
            if (broadcastReceiver != null) {
                try {
                    i.this.f1109k.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f1143a = null;
            }
        }

        abstract IntentFilter b();

        abstract int c();

        abstract void d();

        void e() {
            a();
            IntentFilter b10 = b();
            if (b10 == null || b10.countActions() == 0) {
                return;
            }
            if (this.f1143a == null) {
                this.f1143a = new a();
            }
            i.this.f1109k.registerReceiver(this.f1143a, b10);
        }
    }

    private class r extends q {

        /* renamed from: c, reason: collision with root package name */
        private final j0 f1146c;

        r(j0 j0Var) {
            super();
            this.f1146c = j0Var;
        }

        @Override // androidx.appcompat.app.i.q
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.i.q
        public int c() {
            return this.f1146c.d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.i.q
        public void d() {
            i.this.f();
        }
    }

    private static class s {
        static void a(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
    }

    private class t extends ContentFrameLayout {
        public t(Context context) {
            super(context);
        }

        private boolean b(int i10, int i11) {
            return i10 < -5 || i11 < -5 || i10 > getWidth() + 5 || i11 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return i.this.o0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !b((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            i.this.i0(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i10) {
            setBackgroundDrawable(g.a.b(getContext(), i10));
        }
    }

    protected static final class u {

        /* renamed from: a, reason: collision with root package name */
        int f1149a;

        /* renamed from: b, reason: collision with root package name */
        int f1150b;

        /* renamed from: c, reason: collision with root package name */
        int f1151c;

        /* renamed from: d, reason: collision with root package name */
        int f1152d;

        /* renamed from: e, reason: collision with root package name */
        int f1153e;

        /* renamed from: f, reason: collision with root package name */
        int f1154f;

        /* renamed from: g, reason: collision with root package name */
        ViewGroup f1155g;

        /* renamed from: h, reason: collision with root package name */
        View f1156h;

        /* renamed from: i, reason: collision with root package name */
        View f1157i;

        /* renamed from: j, reason: collision with root package name */
        androidx.appcompat.view.menu.g f1158j;

        /* renamed from: k, reason: collision with root package name */
        androidx.appcompat.view.menu.e f1159k;

        /* renamed from: l, reason: collision with root package name */
        Context f1160l;

        /* renamed from: m, reason: collision with root package name */
        boolean f1161m;

        /* renamed from: n, reason: collision with root package name */
        boolean f1162n;

        /* renamed from: o, reason: collision with root package name */
        boolean f1163o;

        /* renamed from: p, reason: collision with root package name */
        public boolean f1164p;

        /* renamed from: q, reason: collision with root package name */
        boolean f1165q = false;

        /* renamed from: r, reason: collision with root package name */
        boolean f1166r;

        /* renamed from: s, reason: collision with root package name */
        Bundle f1167s;

        u(int i10) {
            this.f1149a = i10;
        }

        androidx.appcompat.view.menu.n a(m.a aVar) {
            if (this.f1158j == null) {
                return null;
            }
            if (this.f1159k == null) {
                androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(this.f1160l, f.g.f27563l);
                this.f1159k = eVar;
                eVar.setCallback(aVar);
                this.f1158j.addMenuPresenter(this.f1159k);
            }
            return this.f1159k.b(this.f1155g);
        }

        public boolean b() {
            if (this.f1156h == null) {
                return false;
            }
            return this.f1157i != null || this.f1159k.a().getCount() > 0;
        }

        void c(androidx.appcompat.view.menu.g gVar) {
            androidx.appcompat.view.menu.e eVar;
            androidx.appcompat.view.menu.g gVar2 = this.f1158j;
            if (gVar == gVar2) {
                return;
            }
            if (gVar2 != null) {
                gVar2.removeMenuPresenter(this.f1159k);
            }
            this.f1158j = gVar;
            if (gVar == null || (eVar = this.f1159k) == null) {
                return;
            }
            gVar.addMenuPresenter(eVar);
        }

        void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme newTheme = context.getResources().newTheme();
            newTheme.setTo(context.getTheme());
            newTheme.resolveAttribute(f.a.f27452a, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                newTheme.applyStyle(i10, true);
            }
            newTheme.resolveAttribute(f.a.G, typedValue, true);
            int i11 = typedValue.resourceId;
            if (i11 == 0) {
                i11 = f.i.f27595d;
            }
            newTheme.applyStyle(i11, true);
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
            dVar.getTheme().setTo(newTheme);
            this.f1160l = dVar;
            TypedArray obtainStyledAttributes = dVar.obtainStyledAttributes(f.j.A0);
            this.f1150b = obtainStyledAttributes.getResourceId(f.j.D0, 0);
            this.f1154f = obtainStyledAttributes.getResourceId(f.j.C0, 0);
            obtainStyledAttributes.recycle();
        }
    }

    private final class v implements m.a {
        v() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean a(androidx.appcompat.view.menu.g gVar) {
            Window.Callback C0;
            if (gVar != gVar.getRootMenu()) {
                return true;
            }
            i iVar = i.this;
            if (!iVar.G || (C0 = iVar.C0()) == null || i.this.R) {
                return true;
            }
            C0.onMenuOpened(108, gVar);
            return true;
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void onCloseMenu(androidx.appcompat.view.menu.g gVar, boolean z10) {
            androidx.appcompat.view.menu.g rootMenu = gVar.getRootMenu();
            boolean z11 = rootMenu != gVar;
            i iVar = i.this;
            if (z11) {
                gVar = rootMenu;
            }
            u t02 = iVar.t0(gVar);
            if (t02 != null) {
                if (!z11) {
                    i.this.j0(t02, z10);
                } else {
                    i.this.f0(t02.f1149a, t02, rootMenu);
                    i.this.j0(t02, true);
                }
            }
        }
    }

    i(Activity activity, androidx.appcompat.app.e eVar) {
        this(activity, null, eVar, activity);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void D0() {
        k0 k0Var;
        androidx.appcompat.app.a aVar;
        r0();
        if (!this.G || this.f1113o != null) {
            return;
        }
        Object obj = this.f1108j;
        if (!(obj instanceof Activity)) {
            if (obj instanceof Dialog) {
                k0Var = new k0((Dialog) this.f1108j);
            }
            aVar = this.f1113o;
            if (aVar == null) {
                aVar.w(this.f1101c0);
                return;
            }
            return;
        }
        k0Var = new k0((Activity) this.f1108j, this.H);
        this.f1113o = k0Var;
        aVar = this.f1113o;
        if (aVar == null) {
        }
    }

    private boolean E0(u uVar) {
        View view = uVar.f1157i;
        if (view != null) {
            uVar.f1156h = view;
            return true;
        }
        if (uVar.f1158j == null) {
            return false;
        }
        if (this.f1118t == null) {
            this.f1118t = new v();
        }
        View view2 = (View) uVar.a(this.f1118t);
        uVar.f1156h = view2;
        return view2 != null;
    }

    private boolean F0(u uVar) {
        uVar.d(v0());
        uVar.f1155g = new t(uVar.f1160l);
        uVar.f1151c = 81;
        return true;
    }

    private boolean G0(u uVar) {
        Resources.Theme theme;
        Context context = this.f1109k;
        int i10 = uVar.f1149a;
        if ((i10 == 0 || i10 == 108) && this.f1116r != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme2 = context.getTheme();
            theme2.resolveAttribute(f.a.f27455d, typedValue, true);
            if (typedValue.resourceId != 0) {
                theme = context.getResources().newTheme();
                theme.setTo(theme2);
                theme.applyStyle(typedValue.resourceId, true);
                theme.resolveAttribute(f.a.f27456e, typedValue, true);
            } else {
                theme2.resolveAttribute(f.a.f27456e, typedValue, true);
                theme = null;
            }
            if (typedValue.resourceId != 0) {
                if (theme == null) {
                    theme = context.getResources().newTheme();
                    theme.setTo(theme2);
                }
                theme.applyStyle(typedValue.resourceId, true);
            }
            if (theme != null) {
                androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
                dVar.getTheme().setTo(theme);
                context = dVar;
            }
        }
        androidx.appcompat.view.menu.g gVar = new androidx.appcompat.view.menu.g(context);
        gVar.setCallback(this);
        uVar.c(gVar);
        return true;
    }

    private void H0(int i10) {
        this.f1099a0 = (1 << i10) | this.f1099a0;
        if (this.Z) {
            return;
        }
        androidx.core.view.k0.k0(this.f1110l.getDecorView(), this.f1100b0);
        this.Z = true;
    }

    private boolean M0(int i10, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        u A0 = A0(i10, true);
        if (A0.f1163o) {
            return false;
        }
        return W0(A0, keyEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x005a, code lost:
    
        if (W0(r2, r6) != false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean P0(int i10, KeyEvent keyEvent) {
        l0 l0Var;
        if (this.f1119u != null) {
            return false;
        }
        boolean z10 = true;
        u A0 = A0(i10, true);
        if (i10 != 0 || (l0Var = this.f1116r) == null || !l0Var.d() || ViewConfiguration.get(this.f1109k).hasPermanentMenuKey()) {
            boolean z11 = A0.f1163o;
            if (z11 || A0.f1162n) {
                j0(A0, true);
                z10 = z11;
            } else {
                if (A0.f1161m) {
                    if (A0.f1166r) {
                        A0.f1161m = false;
                    }
                    T0(A0, keyEvent);
                }
                z10 = false;
            }
        } else if (this.f1116r.b()) {
            z10 = this.f1116r.f();
        } else {
            if (!this.R && W0(A0, keyEvent)) {
                z10 = this.f1116r.g();
            }
            z10 = false;
        }
        if (z10) {
            AudioManager audioManager = (AudioManager) this.f1109k.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
            } else {
                Log.w("AppCompatDelegate", "Couldn't get audio manager");
            }
        }
        return z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void T0(u uVar, KeyEvent keyEvent) {
        int i10;
        ViewGroup.LayoutParams layoutParams;
        if (uVar.f1163o || this.R) {
            return;
        }
        if (uVar.f1149a == 0 && (this.f1109k.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback C0 = C0();
        if (C0 != null && !C0.onMenuOpened(uVar.f1149a, uVar.f1158j)) {
            j0(uVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f1109k.getSystemService("window");
        if (windowManager == null || !W0(uVar, keyEvent)) {
            return;
        }
        ViewGroup viewGroup = uVar.f1155g;
        if (viewGroup == null || uVar.f1165q) {
            if (viewGroup == null) {
                if (!F0(uVar) || uVar.f1155g == null) {
                    return;
                }
            } else if (uVar.f1165q && viewGroup.getChildCount() > 0) {
                uVar.f1155g.removeAllViews();
            }
            if (!E0(uVar) || !uVar.b()) {
                uVar.f1165q = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams2 = uVar.f1156h.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new ViewGroup.LayoutParams(-2, -2);
            }
            uVar.f1155g.setBackgroundResource(uVar.f1150b);
            ViewParent parent = uVar.f1156h.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(uVar.f1156h);
            }
            uVar.f1155g.addView(uVar.f1156h, layoutParams2);
            if (!uVar.f1156h.hasFocus()) {
                uVar.f1156h.requestFocus();
            }
        } else {
            View view = uVar.f1157i;
            if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                i10 = -1;
                uVar.f1162n = false;
                WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(i10, -2, uVar.f1152d, uVar.f1153e, 1002, 8519680, -3);
                layoutParams3.gravity = uVar.f1151c;
                layoutParams3.windowAnimations = uVar.f1154f;
                windowManager.addView(uVar.f1155g, layoutParams3);
                uVar.f1163o = true;
                if (uVar.f1149a != 0) {
                    j1();
                    return;
                }
                return;
            }
        }
        i10 = -2;
        uVar.f1162n = false;
        WindowManager.LayoutParams layoutParams32 = new WindowManager.LayoutParams(i10, -2, uVar.f1152d, uVar.f1153e, 1002, 8519680, -3);
        layoutParams32.gravity = uVar.f1151c;
        layoutParams32.windowAnimations = uVar.f1154f;
        windowManager.addView(uVar.f1155g, layoutParams32);
        uVar.f1163o = true;
        if (uVar.f1149a != 0) {
        }
    }

    private boolean V0(u uVar, int i10, KeyEvent keyEvent, int i11) {
        androidx.appcompat.view.menu.g gVar;
        boolean z10 = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((uVar.f1161m || W0(uVar, keyEvent)) && (gVar = uVar.f1158j) != null) {
            z10 = gVar.performShortcut(i10, keyEvent, i11);
        }
        if (z10 && (i11 & 1) == 0 && this.f1116r == null) {
            j0(uVar, true);
        }
        return z10;
    }

    private boolean W0(u uVar, KeyEvent keyEvent) {
        l0 l0Var;
        l0 l0Var2;
        l0 l0Var3;
        if (this.R) {
            return false;
        }
        if (uVar.f1161m) {
            return true;
        }
        u uVar2 = this.N;
        if (uVar2 != null && uVar2 != uVar) {
            j0(uVar2, false);
        }
        Window.Callback C0 = C0();
        if (C0 != null) {
            uVar.f1157i = C0.onCreatePanelView(uVar.f1149a);
        }
        int i10 = uVar.f1149a;
        boolean z10 = i10 == 0 || i10 == 108;
        if (z10 && (l0Var3 = this.f1116r) != null) {
            l0Var3.c();
        }
        if (uVar.f1157i == null && (!z10 || !(U0() instanceof h0))) {
            androidx.appcompat.view.menu.g gVar = uVar.f1158j;
            if (gVar == null || uVar.f1166r) {
                if (gVar == null && (!G0(uVar) || uVar.f1158j == null)) {
                    return false;
                }
                if (z10 && this.f1116r != null) {
                    if (this.f1117s == null) {
                        this.f1117s = new h();
                    }
                    this.f1116r.a(uVar.f1158j, this.f1117s);
                }
                uVar.f1158j.stopDispatchingItemsChanged();
                if (!C0.onCreatePanelMenu(uVar.f1149a, uVar.f1158j)) {
                    uVar.c(null);
                    if (z10 && (l0Var = this.f1116r) != null) {
                        l0Var.a(null, this.f1117s);
                    }
                    return false;
                }
                uVar.f1166r = false;
            }
            uVar.f1158j.stopDispatchingItemsChanged();
            Bundle bundle = uVar.f1167s;
            if (bundle != null) {
                uVar.f1158j.restoreActionViewStates(bundle);
                uVar.f1167s = null;
            }
            if (!C0.onPreparePanel(0, uVar.f1157i, uVar.f1158j)) {
                if (z10 && (l0Var2 = this.f1116r) != null) {
                    l0Var2.a(null, this.f1117s);
                }
                uVar.f1158j.startDispatchingItemsChanged();
                return false;
            }
            boolean z11 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            uVar.f1164p = z11;
            uVar.f1158j.setQwertyMode(z11);
            uVar.f1158j.startDispatchingItemsChanged();
        }
        uVar.f1161m = true;
        uVar.f1162n = false;
        this.N = uVar;
        return true;
    }

    private void X0(boolean z10) {
        l0 l0Var = this.f1116r;
        if (l0Var == null || !l0Var.d() || (ViewConfiguration.get(this.f1109k).hasPermanentMenuKey() && !this.f1116r.e())) {
            u A0 = A0(0, true);
            A0.f1165q = true;
            j0(A0, false);
            T0(A0, null);
            return;
        }
        Window.Callback C0 = C0();
        if (this.f1116r.b() && z10) {
            this.f1116r.f();
            if (this.R) {
                return;
            }
            C0.onPanelClosed(108, A0(0, true).f1158j);
            return;
        }
        if (C0 == null || this.R) {
            return;
        }
        if (this.Z && (this.f1099a0 & 1) != 0) {
            this.f1110l.getDecorView().removeCallbacks(this.f1100b0);
            this.f1100b0.run();
        }
        u A02 = A0(0, true);
        androidx.appcompat.view.menu.g gVar = A02.f1158j;
        if (gVar == null || A02.f1166r || !C0.onPreparePanel(0, A02.f1157i, gVar)) {
            return;
        }
        C0.onMenuOpened(108, A02.f1158j);
        this.f1116r.g();
    }

    private int Y0(int i10) {
        if (i10 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i10 != 9) {
            return i10;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    private boolean Z(boolean z10) {
        return a0(z10, true);
    }

    private boolean a0(boolean z10, boolean z11) {
        if (this.R) {
            return false;
        }
        int e02 = e0();
        int J0 = J0(this.f1109k, e02);
        androidx.core.os.i d02 = Build.VERSION.SDK_INT < 33 ? d0(this.f1109k) : null;
        if (!z11 && d02 != null) {
            d02 = z0(this.f1109k.getResources().getConfiguration());
        }
        boolean i12 = i1(J0, d02, z10);
        if (e02 == 0) {
            y0(this.f1109k).e();
        } else {
            q qVar = this.X;
            if (qVar != null) {
                qVar.a();
            }
        }
        if (e02 == 3) {
            x0(this.f1109k).e();
        } else {
            q qVar2 = this.Y;
            if (qVar2 != null) {
                qVar2.a();
            }
        }
        return i12;
    }

    private void b0() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.B.findViewById(R.id.content);
        View decorView = this.f1110l.getDecorView();
        contentFrameLayout.a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray obtainStyledAttributes = this.f1109k.obtainStyledAttributes(f.j.A0);
        obtainStyledAttributes.getValue(f.j.M0, contentFrameLayout.getMinWidthMajor());
        obtainStyledAttributes.getValue(f.j.N0, contentFrameLayout.getMinWidthMinor());
        if (obtainStyledAttributes.hasValue(f.j.K0)) {
            obtainStyledAttributes.getValue(f.j.K0, contentFrameLayout.getFixedWidthMajor());
        }
        if (obtainStyledAttributes.hasValue(f.j.L0)) {
            obtainStyledAttributes.getValue(f.j.L0, contentFrameLayout.getFixedWidthMinor());
        }
        if (obtainStyledAttributes.hasValue(f.j.I0)) {
            obtainStyledAttributes.getValue(f.j.I0, contentFrameLayout.getFixedHeightMajor());
        }
        if (obtainStyledAttributes.hasValue(f.j.J0)) {
            obtainStyledAttributes.getValue(f.j.J0, contentFrameLayout.getFixedHeightMinor());
        }
        obtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private void c0(Window window) {
        if (this.f1110l != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof o) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        o oVar = new o(callback);
        this.f1111m = oVar;
        window.setCallback(oVar);
        k1 u10 = k1.u(this.f1109k, null, f1096l0);
        Drawable h10 = u10.h(0);
        if (h10 != null) {
            window.setBackgroundDrawable(h10);
        }
        u10.w();
        this.f1110l = window;
        if (Build.VERSION.SDK_INT < 33 || this.f1106h0 != null) {
            return;
        }
        T(null);
    }

    private boolean c1(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f1110l.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || androidx.core.view.k0.V((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private int e0() {
        int i10 = this.T;
        return i10 != -100 ? i10 : androidx.appcompat.app.h.q();
    }

    private void f1() {
        if (this.A) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private androidx.appcompat.app.d g1() {
        for (Context context = this.f1109k; context != null; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof androidx.appcompat.app.d) {
                return (androidx.appcompat.app.d) context;
            }
            if (!(context instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    private void h0() {
        q qVar = this.X;
        if (qVar != null) {
            qVar.a();
        }
        q qVar2 = this.Y;
        if (qVar2 != null) {
            qVar2.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void h1(Configuration configuration) {
        Activity activity = (Activity) this.f1108j;
        if (activity instanceof androidx.lifecycle.o) {
            if (!((androidx.lifecycle.o) activity).getLifecycle().b().b(i.b.CREATED)) {
                return;
            }
        } else if (!this.Q || this.R) {
            return;
        }
        activity.onConfigurationChanged(configuration);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean i1(int i10, androidx.core.os.i iVar, boolean z10) {
        boolean z11;
        Configuration k02 = k0(this.f1109k, i10, iVar, null, false);
        int w02 = w0(this.f1109k);
        Configuration configuration = this.S;
        if (configuration == null) {
            configuration = this.f1109k.getResources().getConfiguration();
        }
        int i11 = configuration.uiMode & 48;
        int i12 = k02.uiMode & 48;
        androidx.core.os.i z02 = z0(configuration);
        androidx.core.os.i z03 = iVar == null ? null : z0(k02);
        int i13 = i11 != i12 ? 512 : 0;
        if (z03 != null && !z02.equals(z03)) {
            i13 |= 8196;
        }
        boolean z12 = true;
        if (((~w02) & i13) != 0 && z10 && this.P && (f1097m0 || this.Q)) {
            Object obj = this.f1108j;
            if ((obj instanceof Activity) && !((Activity) obj).isChild()) {
                androidx.core.app.b.f((Activity) this.f1108j);
                z11 = true;
                if (!z11 || i13 == 0) {
                    z12 = z11;
                } else {
                    k1(i12, z03, (i13 & w02) == i13, null);
                }
                if (z12) {
                    Object obj2 = this.f1108j;
                    if (obj2 instanceof androidx.appcompat.app.d) {
                        if ((i13 & 512) != 0) {
                            ((androidx.appcompat.app.d) obj2).onNightModeChanged(i10);
                        }
                        if ((i13 & 4) != 0) {
                            ((androidx.appcompat.app.d) this.f1108j).onLocalesChanged(iVar);
                        }
                    }
                }
                if (z12 && z03 != null) {
                    a1(z0(this.f1109k.getResources().getConfiguration()));
                }
                return z12;
            }
        }
        z11 = false;
        if (z11) {
        }
        z12 = z11;
        if (z12) {
        }
        if (z12) {
            a1(z0(this.f1109k.getResources().getConfiguration()));
        }
        return z12;
    }

    private Configuration k0(Context context, int i10, androidx.core.os.i iVar, Configuration configuration, boolean z10) {
        int i11 = i10 != 1 ? i10 != 2 ? z10 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i11 | (configuration2.uiMode & (-49));
        if (iVar != null) {
            Z0(configuration2, iVar);
        }
        return configuration2;
    }

    private void k1(int i10, androidx.core.os.i iVar, boolean z10, Configuration configuration) {
        Resources resources = this.f1109k.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i10 | (resources.getConfiguration().uiMode & (-49));
        if (iVar != null) {
            Z0(configuration2, iVar);
        }
        resources.updateConfiguration(configuration2, null);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 26) {
            g0.a(resources);
        }
        int i12 = this.U;
        if (i12 != 0) {
            this.f1109k.setTheme(i12);
            if (i11 >= 23) {
                this.f1109k.getTheme().applyStyle(this.U, true);
            }
        }
        if (z10 && (this.f1108j instanceof Activity)) {
            h1(configuration2);
        }
    }

    private ViewGroup l0() {
        ViewGroup viewGroup;
        TypedArray obtainStyledAttributes = this.f1109k.obtainStyledAttributes(f.j.A0);
        if (!obtainStyledAttributes.hasValue(f.j.F0)) {
            obtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (obtainStyledAttributes.getBoolean(f.j.O0, false)) {
            N(1);
        } else if (obtainStyledAttributes.getBoolean(f.j.F0, false)) {
            N(108);
        }
        if (obtainStyledAttributes.getBoolean(f.j.G0, false)) {
            N(109);
        }
        if (obtainStyledAttributes.getBoolean(f.j.H0, false)) {
            N(10);
        }
        this.J = obtainStyledAttributes.getBoolean(f.j.B0, false);
        obtainStyledAttributes.recycle();
        s0();
        this.f1110l.getDecorView();
        LayoutInflater from = LayoutInflater.from(this.f1109k);
        if (this.K) {
            viewGroup = (ViewGroup) from.inflate(this.I ? f.g.f27568q : f.g.f27567p, (ViewGroup) null);
        } else if (this.J) {
            viewGroup = (ViewGroup) from.inflate(f.g.f27559h, (ViewGroup) null);
            this.H = false;
            this.G = false;
        } else if (this.G) {
            TypedValue typedValue = new TypedValue();
            this.f1109k.getTheme().resolveAttribute(f.a.f27455d, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new androidx.appcompat.view.d(this.f1109k, typedValue.resourceId) : this.f1109k).inflate(f.g.f27569r, (ViewGroup) null);
            l0 l0Var = (l0) viewGroup.findViewById(f.f.f27542q);
            this.f1116r = l0Var;
            l0Var.setWindowCallback(C0());
            if (this.H) {
                this.f1116r.h(109);
            }
            if (this.E) {
                this.f1116r.h(2);
            }
            if (this.F) {
                this.f1116r.h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.G + ", windowActionBarOverlay: " + this.H + ", android:windowIsFloating: " + this.J + ", windowActionModeOverlay: " + this.I + ", windowNoTitle: " + this.K + " }");
        }
        androidx.core.view.k0.F0(viewGroup, new b());
        if (this.f1116r == null) {
            this.C = (TextView) viewGroup.findViewById(f.f.S);
        }
        u1.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(f.f.f27527b);
        ViewGroup viewGroup2 = (ViewGroup) this.f1110l.findViewById(R.id.content);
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
        this.f1110l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new c());
        return viewGroup;
    }

    private void m1(View view) {
        Context context;
        int i10;
        if ((androidx.core.view.k0.P(view) & 8192) != 0) {
            context = this.f1109k;
            i10 = f.c.f27480b;
        } else {
            context = this.f1109k;
            i10 = f.c.f27479a;
        }
        view.setBackgroundColor(androidx.core.content.a.getColor(context, i10));
    }

    private void r0() {
        if (this.A) {
            return;
        }
        this.B = l0();
        CharSequence B0 = B0();
        if (!TextUtils.isEmpty(B0)) {
            l0 l0Var = this.f1116r;
            if (l0Var != null) {
                l0Var.setWindowTitle(B0);
            } else if (U0() != null) {
                U0().I(B0);
            } else {
                TextView textView = this.C;
                if (textView != null) {
                    textView.setText(B0);
                }
            }
        }
        b0();
        S0(this.B);
        this.A = true;
        u A0 = A0(0, false);
        if (this.R) {
            return;
        }
        if (A0 == null || A0.f1158j == null) {
            H0(108);
        }
    }

    private void s0() {
        if (this.f1110l == null) {
            Object obj = this.f1108j;
            if (obj instanceof Activity) {
                c0(((Activity) obj).getWindow());
            }
        }
        if (this.f1110l == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private static Configuration u0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f10 = configuration.fontScale;
            float f11 = configuration2.fontScale;
            if (f10 != f11) {
                configuration3.fontScale = f11;
            }
            int i10 = configuration.mcc;
            int i11 = configuration2.mcc;
            if (i10 != i11) {
                configuration3.mcc = i11;
            }
            int i12 = configuration.mnc;
            int i13 = configuration2.mnc;
            if (i12 != i13) {
                configuration3.mnc = i13;
            }
            int i14 = Build.VERSION.SDK_INT;
            if (i14 >= 24) {
                l.a(configuration, configuration2, configuration3);
            } else if (!androidx.core.util.c.a(configuration.locale, configuration2.locale)) {
                configuration3.locale = configuration2.locale;
            }
            int i15 = configuration.touchscreen;
            int i16 = configuration2.touchscreen;
            if (i15 != i16) {
                configuration3.touchscreen = i16;
            }
            int i17 = configuration.keyboard;
            int i18 = configuration2.keyboard;
            if (i17 != i18) {
                configuration3.keyboard = i18;
            }
            int i19 = configuration.keyboardHidden;
            int i20 = configuration2.keyboardHidden;
            if (i19 != i20) {
                configuration3.keyboardHidden = i20;
            }
            int i21 = configuration.navigation;
            int i22 = configuration2.navigation;
            if (i21 != i22) {
                configuration3.navigation = i22;
            }
            int i23 = configuration.navigationHidden;
            int i24 = configuration2.navigationHidden;
            if (i23 != i24) {
                configuration3.navigationHidden = i24;
            }
            int i25 = configuration.orientation;
            int i26 = configuration2.orientation;
            if (i25 != i26) {
                configuration3.orientation = i26;
            }
            int i27 = configuration.screenLayout & 15;
            int i28 = configuration2.screenLayout;
            if (i27 != (i28 & 15)) {
                configuration3.screenLayout |= i28 & 15;
            }
            int i29 = configuration.screenLayout & 192;
            int i30 = configuration2.screenLayout;
            if (i29 != (i30 & 192)) {
                configuration3.screenLayout |= i30 & 192;
            }
            int i31 = configuration.screenLayout & 48;
            int i32 = configuration2.screenLayout;
            if (i31 != (i32 & 48)) {
                configuration3.screenLayout |= i32 & 48;
            }
            int i33 = configuration.screenLayout & 768;
            int i34 = configuration2.screenLayout;
            if (i33 != (i34 & 768)) {
                configuration3.screenLayout |= i34 & 768;
            }
            if (i14 >= 26) {
                m.a(configuration, configuration2, configuration3);
            }
            int i35 = configuration.uiMode & 15;
            int i36 = configuration2.uiMode;
            if (i35 != (i36 & 15)) {
                configuration3.uiMode |= i36 & 15;
            }
            int i37 = configuration.uiMode & 48;
            int i38 = configuration2.uiMode;
            if (i37 != (i38 & 48)) {
                configuration3.uiMode |= i38 & 48;
            }
            int i39 = configuration.screenWidthDp;
            int i40 = configuration2.screenWidthDp;
            if (i39 != i40) {
                configuration3.screenWidthDp = i40;
            }
            int i41 = configuration.screenHeightDp;
            int i42 = configuration2.screenHeightDp;
            if (i41 != i42) {
                configuration3.screenHeightDp = i42;
            }
            int i43 = configuration.smallestScreenWidthDp;
            int i44 = configuration2.smallestScreenWidthDp;
            if (i43 != i44) {
                configuration3.smallestScreenWidthDp = i44;
            }
            j.b(configuration, configuration2, configuration3);
        }
        return configuration3;
    }

    private int w0(Context context) {
        if (!this.W && (this.f1108j instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                int i10 = Build.VERSION.SDK_INT;
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f1108j.getClass()), i10 >= 29 ? 269221888 : i10 >= 24 ? 786432 : 0);
                if (activityInfo != null) {
                    this.V = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e10) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e10);
                this.V = 0;
            }
        }
        this.W = true;
        return this.V;
    }

    private q x0(Context context) {
        if (this.Y == null) {
            this.Y = new p(context);
        }
        return this.Y;
    }

    private q y0(Context context) {
        if (this.X == null) {
            this.X = new r(j0.a(context));
        }
        return this.X;
    }

    protected u A0(int i10, boolean z10) {
        u[] uVarArr = this.M;
        if (uVarArr == null || uVarArr.length <= i10) {
            u[] uVarArr2 = new u[i10 + 1];
            if (uVarArr != null) {
                System.arraycopy(uVarArr, 0, uVarArr2, 0, uVarArr.length);
            }
            this.M = uVarArr2;
            uVarArr = uVarArr2;
        }
        u uVar = uVarArr[i10];
        if (uVar != null) {
            return uVar;
        }
        u uVar2 = new u(i10);
        uVarArr[i10] = uVar2;
        return uVar2;
    }

    final CharSequence B0() {
        Object obj = this.f1108j;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f1115q;
    }

    final Window.Callback C0() {
        return this.f1110l.getCallback();
    }

    @Override // androidx.appcompat.app.h
    public void D(Configuration configuration) {
        androidx.appcompat.app.a x10;
        if (this.G && this.A && (x10 = x()) != null) {
            x10.p(configuration);
        }
        androidx.appcompat.widget.l.b().g(this.f1109k);
        this.S = new Configuration(this.f1109k.getResources().getConfiguration());
        a0(false, false);
    }

    @Override // androidx.appcompat.app.h
    public void E(Bundle bundle) {
        String str;
        this.P = true;
        Z(false);
        s0();
        Object obj = this.f1108j;
        if (obj instanceof Activity) {
            try {
                str = androidx.core.app.q.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                androidx.appcompat.app.a U0 = U0();
                if (U0 == null) {
                    this.f1101c0 = true;
                } else {
                    U0.w(true);
                }
            }
            androidx.appcompat.app.h.c(this);
        }
        this.S = new Configuration(this.f1109k.getResources().getConfiguration());
        this.Q = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
    @Override // androidx.appcompat.app.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void F() {
        androidx.appcompat.app.a aVar;
        if (this.f1108j instanceof Activity) {
            androidx.appcompat.app.h.L(this);
        }
        if (this.Z) {
            this.f1110l.getDecorView().removeCallbacks(this.f1100b0);
        }
        this.R = true;
        if (this.T != -100) {
            Object obj = this.f1108j;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f1094j0.put(this.f1108j.getClass().getName(), Integer.valueOf(this.T));
                aVar = this.f1113o;
                if (aVar != null) {
                    aVar.q();
                }
                h0();
            }
        }
        f1094j0.remove(this.f1108j.getClass().getName());
        aVar = this.f1113o;
        if (aVar != null) {
        }
        h0();
    }

    @Override // androidx.appcompat.app.h
    public void G(Bundle bundle) {
        r0();
    }

    @Override // androidx.appcompat.app.h
    public void H() {
        androidx.appcompat.app.a x10 = x();
        if (x10 != null) {
            x10.H(true);
        }
    }

    @Override // androidx.appcompat.app.h
    public void I(Bundle bundle) {
    }

    public boolean I0() {
        return this.f1124z;
    }

    @Override // androidx.appcompat.app.h
    public void J() {
        a0(true, false);
    }

    int J0(Context context, int i10) {
        q y02;
        if (i10 == -100) {
            return -1;
        }
        if (i10 != -1) {
            if (i10 != 0) {
                if (i10 != 1 && i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                    }
                    y02 = x0(context);
                }
            } else {
                if (Build.VERSION.SDK_INT >= 23 && ((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                y02 = y0(context);
            }
            return y02.c();
        }
        return i10;
    }

    @Override // androidx.appcompat.app.h
    public void K() {
        androidx.appcompat.app.a x10 = x();
        if (x10 != null) {
            x10.H(false);
        }
    }

    boolean K0() {
        boolean z10 = this.O;
        this.O = false;
        u A0 = A0(0, false);
        if (A0 != null && A0.f1163o) {
            if (!z10) {
                j0(A0, true);
            }
            return true;
        }
        androidx.appcompat.view.b bVar = this.f1119u;
        if (bVar != null) {
            bVar.a();
            return true;
        }
        androidx.appcompat.app.a x10 = x();
        return x10 != null && x10.h();
    }

    boolean L0(int i10, KeyEvent keyEvent) {
        if (i10 == 4) {
            this.O = (keyEvent.getFlags() & 128) != 0;
        } else if (i10 == 82) {
            M0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.h
    public boolean N(int i10) {
        int Y0 = Y0(i10);
        if (this.K && Y0 == 108) {
            return false;
        }
        if (this.G && Y0 == 1) {
            this.G = false;
        }
        if (Y0 == 1) {
            f1();
            this.K = true;
            return true;
        }
        if (Y0 == 2) {
            f1();
            this.E = true;
            return true;
        }
        if (Y0 == 5) {
            f1();
            this.F = true;
            return true;
        }
        if (Y0 == 10) {
            f1();
            this.I = true;
            return true;
        }
        if (Y0 == 108) {
            f1();
            this.G = true;
            return true;
        }
        if (Y0 != 109) {
            return this.f1110l.requestFeature(Y0);
        }
        f1();
        this.H = true;
        return true;
    }

    boolean N0(int i10, KeyEvent keyEvent) {
        androidx.appcompat.app.a x10 = x();
        if (x10 != null && x10.r(i10, keyEvent)) {
            return true;
        }
        u uVar = this.N;
        if (uVar != null && V0(uVar, keyEvent.getKeyCode(), keyEvent, 1)) {
            u uVar2 = this.N;
            if (uVar2 != null) {
                uVar2.f1162n = true;
            }
            return true;
        }
        if (this.N == null) {
            u A0 = A0(0, true);
            W0(A0, keyEvent);
            boolean V0 = V0(A0, keyEvent.getKeyCode(), keyEvent, 1);
            A0.f1161m = false;
            if (V0) {
                return true;
            }
        }
        return false;
    }

    boolean O0(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            if (i10 == 82) {
                P0(0, keyEvent);
                return true;
            }
        } else if (K0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.h
    public void P(int i10) {
        r0();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f1109k).inflate(i10, viewGroup);
        this.f1111m.c(this.f1110l.getCallback());
    }

    @Override // androidx.appcompat.app.h
    public void Q(View view) {
        r0();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f1111m.c(this.f1110l.getCallback());
    }

    void Q0(int i10) {
        androidx.appcompat.app.a x10;
        if (i10 != 108 || (x10 = x()) == null) {
            return;
        }
        x10.i(true);
    }

    @Override // androidx.appcompat.app.h
    public void R(View view, ViewGroup.LayoutParams layoutParams) {
        r0();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f1111m.c(this.f1110l.getCallback());
    }

    void R0(int i10) {
        if (i10 == 108) {
            androidx.appcompat.app.a x10 = x();
            if (x10 != null) {
                x10.i(false);
                return;
            }
            return;
        }
        if (i10 == 0) {
            u A0 = A0(i10, true);
            if (A0.f1163o) {
                j0(A0, false);
            }
        }
    }

    void S0(ViewGroup viewGroup) {
    }

    @Override // androidx.appcompat.app.h
    public void T(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.T(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.f1106h0;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.f1107i0) != null) {
            n.c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.f1107i0 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.f1108j;
            if ((obj instanceof Activity) && ((Activity) obj).getWindow() != null) {
                onBackInvokedDispatcher = n.a((Activity) this.f1108j);
            }
        }
        this.f1106h0 = onBackInvokedDispatcher;
        j1();
    }

    @Override // androidx.appcompat.app.h
    public void U(Toolbar toolbar) {
        if (this.f1108j instanceof Activity) {
            androidx.appcompat.app.a x10 = x();
            if (x10 instanceof k0) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.f1114p = null;
            if (x10 != null) {
                x10.q();
            }
            this.f1113o = null;
            if (toolbar != null) {
                h0 h0Var = new h0(toolbar, B0(), this.f1111m);
                this.f1113o = h0Var;
                this.f1111m.e(h0Var.f1081c);
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.f1111m.e(null);
            }
            z();
        }
    }

    final androidx.appcompat.app.a U0() {
        return this.f1113o;
    }

    @Override // androidx.appcompat.app.h
    public void V(int i10) {
        this.U = i10;
    }

    @Override // androidx.appcompat.app.h
    public final void W(CharSequence charSequence) {
        this.f1115q = charSequence;
        l0 l0Var = this.f1116r;
        if (l0Var != null) {
            l0Var.setWindowTitle(charSequence);
            return;
        }
        if (U0() != null) {
            U0().I(charSequence);
            return;
        }
        TextView textView = this.C;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // androidx.appcompat.app.h
    public androidx.appcompat.view.b X(b.a aVar) {
        androidx.appcompat.app.e eVar;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        androidx.appcompat.view.b bVar = this.f1119u;
        if (bVar != null) {
            bVar.a();
        }
        C0012i c0012i = new C0012i(aVar);
        androidx.appcompat.app.a x10 = x();
        if (x10 != null) {
            androidx.appcompat.view.b K = x10.K(c0012i);
            this.f1119u = K;
            if (K != null && (eVar = this.f1112n) != null) {
                eVar.onSupportActionModeStarted(K);
            }
        }
        if (this.f1119u == null) {
            this.f1119u = e1(c0012i);
        }
        j1();
        return this.f1119u;
    }

    void Z0(Configuration configuration, androidx.core.os.i iVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            l.d(configuration, iVar);
        } else {
            j.d(configuration, iVar.d(0));
            j.c(configuration, iVar.d(0));
        }
    }

    void a1(androidx.core.os.i iVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            l.c(iVar);
        } else {
            Locale.setDefault(iVar.d(0));
        }
    }

    final boolean b1() {
        ViewGroup viewGroup;
        return this.A && (viewGroup = this.B) != null && androidx.core.view.k0.W(viewGroup);
    }

    @Override // androidx.appcompat.app.h
    public void d(View view, ViewGroup.LayoutParams layoutParams) {
        r0();
        ((ViewGroup) this.B.findViewById(R.id.content)).addView(view, layoutParams);
        this.f1111m.c(this.f1110l.getCallback());
    }

    androidx.core.os.i d0(Context context) {
        androidx.core.os.i v10;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33 || (v10 = androidx.appcompat.app.h.v()) == null) {
            return null;
        }
        androidx.core.os.i z02 = z0(context.getApplicationContext().getResources().getConfiguration());
        androidx.core.os.i b10 = i10 >= 24 ? f0.b(v10, z02) : v10.g() ? androidx.core.os.i.f() : androidx.core.os.i.c(v10.d(0).toString());
        return b10.g() ? z02 : b10;
    }

    boolean d1() {
        if (this.f1106h0 == null) {
            return false;
        }
        u A0 = A0(0, false);
        return (A0 != null && A0.f1163o) || this.f1119u != null;
    }

    @Override // androidx.appcompat.app.h
    boolean e() {
        if (androidx.appcompat.app.h.A(this.f1109k) && androidx.appcompat.app.h.v() != null && !androidx.appcompat.app.h.v().equals(androidx.appcompat.app.h.w())) {
            i(this.f1109k);
        }
        return Z(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    androidx.appcompat.view.b e1(b.a aVar) {
        androidx.appcompat.view.b bVar;
        Context context;
        androidx.appcompat.view.b bVar2;
        androidx.appcompat.app.e eVar;
        q0();
        androidx.appcompat.view.b bVar3 = this.f1119u;
        if (bVar3 != null) {
            bVar3.a();
        }
        if (!(aVar instanceof C0012i)) {
            aVar = new C0012i(aVar);
        }
        androidx.appcompat.app.e eVar2 = this.f1112n;
        if (eVar2 != null && !this.R) {
            try {
                bVar = eVar2.onWindowStartingSupportActionMode(aVar);
            } catch (AbstractMethodError unused) {
            }
            if (bVar == null) {
                this.f1119u = bVar;
            } else {
                if (this.f1120v == null) {
                    if (this.J) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = this.f1109k.getTheme();
                        theme.resolveAttribute(f.a.f27455d, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            Resources.Theme newTheme = this.f1109k.getResources().newTheme();
                            newTheme.setTo(theme);
                            newTheme.applyStyle(typedValue.resourceId, true);
                            context = new androidx.appcompat.view.d(this.f1109k, 0);
                            context.getTheme().setTo(newTheme);
                        } else {
                            context = this.f1109k;
                        }
                        this.f1120v = new ActionBarContextView(context);
                        PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, f.a.f27457f);
                        this.f1121w = popupWindow;
                        androidx.core.widget.h.b(popupWindow, 2);
                        this.f1121w.setContentView(this.f1120v);
                        this.f1121w.setWidth(-1);
                        context.getTheme().resolveAttribute(f.a.f27453b, typedValue, true);
                        this.f1120v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                        this.f1121w.setHeight(-2);
                        this.f1122x = new d();
                    } else {
                        ViewStubCompat viewStubCompat = (ViewStubCompat) this.B.findViewById(f.f.f27533h);
                        if (viewStubCompat != null) {
                            viewStubCompat.setLayoutInflater(LayoutInflater.from(v0()));
                            this.f1120v = (ActionBarContextView) viewStubCompat.a();
                        }
                    }
                }
                if (this.f1120v != null) {
                    q0();
                    this.f1120v.k();
                    androidx.appcompat.view.e eVar3 = new androidx.appcompat.view.e(this.f1120v.getContext(), this.f1120v, aVar, this.f1121w == null);
                    if (aVar.b(eVar3, eVar3.c())) {
                        eVar3.i();
                        this.f1120v.h(eVar3);
                        this.f1119u = eVar3;
                        if (b1()) {
                            this.f1120v.setAlpha(0.0f);
                            q0 b10 = androidx.core.view.k0.e(this.f1120v).b(1.0f);
                            this.f1123y = b10;
                            b10.h(new e());
                        } else {
                            this.f1120v.setAlpha(1.0f);
                            this.f1120v.setVisibility(0);
                            if (this.f1120v.getParent() instanceof View) {
                                androidx.core.view.k0.p0((View) this.f1120v.getParent());
                            }
                        }
                        if (this.f1121w != null) {
                            this.f1110l.getDecorView().post(this.f1122x);
                        }
                    } else {
                        this.f1119u = null;
                    }
                }
            }
            bVar2 = this.f1119u;
            if (bVar2 != null && (eVar = this.f1112n) != null) {
                eVar.onSupportActionModeStarted(bVar2);
            }
            j1();
            return this.f1119u;
        }
        bVar = null;
        if (bVar == null) {
        }
        bVar2 = this.f1119u;
        if (bVar2 != null) {
            eVar.onSupportActionModeStarted(bVar2);
        }
        j1();
        return this.f1119u;
    }

    @Override // androidx.appcompat.app.h
    public boolean f() {
        return Z(true);
    }

    void f0(int i10, u uVar, Menu menu) {
        if (menu == null) {
            if (uVar == null && i10 >= 0) {
                u[] uVarArr = this.M;
                if (i10 < uVarArr.length) {
                    uVar = uVarArr[i10];
                }
            }
            if (uVar != null) {
                menu = uVar.f1158j;
            }
        }
        if ((uVar == null || uVar.f1163o) && !this.R) {
            this.f1111m.d(this.f1110l.getCallback(), i10, menu);
        }
    }

    void g0(androidx.appcompat.view.menu.g gVar) {
        if (this.L) {
            return;
        }
        this.L = true;
        this.f1116r.i();
        Window.Callback C0 = C0();
        if (C0 != null && !this.R) {
            C0.onPanelClosed(108, gVar);
        }
        this.L = false;
    }

    void i0(int i10) {
        j0(A0(i10, true), true);
    }

    void j0(u uVar, boolean z10) {
        ViewGroup viewGroup;
        l0 l0Var;
        if (z10 && uVar.f1149a == 0 && (l0Var = this.f1116r) != null && l0Var.b()) {
            g0(uVar.f1158j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f1109k.getSystemService("window");
        if (windowManager != null && uVar.f1163o && (viewGroup = uVar.f1155g) != null) {
            windowManager.removeView(viewGroup);
            if (z10) {
                f0(uVar.f1149a, uVar, null);
            }
        }
        uVar.f1161m = false;
        uVar.f1162n = false;
        uVar.f1163o = false;
        uVar.f1156h = null;
        uVar.f1165q = true;
        if (this.N == uVar) {
            this.N = null;
        }
        if (uVar.f1149a == 0) {
            j1();
        }
    }

    void j1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean d12 = d1();
            if (d12 && this.f1107i0 == null) {
                this.f1107i0 = n.b(this.f1106h0, this);
            } else {
                if (d12 || (onBackInvokedCallback = this.f1107i0) == null) {
                    return;
                }
                n.c(this.f1106h0, onBackInvokedCallback);
            }
        }
    }

    @Override // androidx.appcompat.app.h
    public Context k(Context context) {
        this.P = true;
        int J0 = J0(context, e0());
        if (androidx.appcompat.app.h.A(context)) {
            androidx.appcompat.app.h.Y(context);
        }
        androidx.core.os.i d02 = d0(context);
        if (f1098n0 && (context instanceof ContextThemeWrapper)) {
            try {
                s.a((ContextThemeWrapper) context, k0(context, J0, d02, null, false));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof androidx.appcompat.view.d) {
            try {
                ((androidx.appcompat.view.d) context).a(k0(context, J0, d02, null, false));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f1097m0) {
            return super.k(context);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = j.a(context, configuration).getResources().getConfiguration();
        Configuration configuration3 = context.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration k02 = k0(context, J0, d02, !configuration2.equals(configuration3) ? u0(configuration2, configuration3) : null, true);
        androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, f.i.f27596e);
        dVar.a(k02);
        try {
            if (context.getTheme() != null) {
                h.f.a(dVar.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.k(dVar);
    }

    final int l1(u0 u0Var, Rect rect) {
        boolean z10;
        boolean z11;
        int l10 = u0Var != null ? u0Var.l() : rect != null ? rect.top : 0;
        ActionBarContextView actionBarContextView = this.f1120v;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z10 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1120v.getLayoutParams();
            if (this.f1120v.isShown()) {
                if (this.f1102d0 == null) {
                    this.f1102d0 = new Rect();
                    this.f1103e0 = new Rect();
                }
                Rect rect2 = this.f1102d0;
                Rect rect3 = this.f1103e0;
                if (u0Var == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(u0Var.j(), u0Var.l(), u0Var.k(), u0Var.i());
                }
                u1.a(this.B, rect2, rect3);
                int i10 = rect2.top;
                int i11 = rect2.left;
                int i12 = rect2.right;
                u0 L = androidx.core.view.k0.L(this.B);
                int j10 = L == null ? 0 : L.j();
                int k10 = L == null ? 0 : L.k();
                if (marginLayoutParams.topMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12) {
                    z11 = false;
                } else {
                    marginLayoutParams.topMargin = i10;
                    marginLayoutParams.leftMargin = i11;
                    marginLayoutParams.rightMargin = i12;
                    z11 = true;
                }
                if (i10 <= 0 || this.D != null) {
                    View view = this.D;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i13 = marginLayoutParams2.height;
                        int i14 = marginLayoutParams.topMargin;
                        if (i13 != i14 || marginLayoutParams2.leftMargin != j10 || marginLayoutParams2.rightMargin != k10) {
                            marginLayoutParams2.height = i14;
                            marginLayoutParams2.leftMargin = j10;
                            marginLayoutParams2.rightMargin = k10;
                            this.D.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f1109k);
                    this.D = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = j10;
                    layoutParams.rightMargin = k10;
                    this.B.addView(this.D, -1, layoutParams);
                }
                View view3 = this.D;
                r5 = view3 != null;
                if (r5 && view3.getVisibility() != 0) {
                    m1(this.D);
                }
                if (!this.I && r5) {
                    l10 = 0;
                }
                z10 = r5;
                r5 = z11;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z10 = false;
            } else {
                z10 = false;
                r5 = false;
            }
            if (r5) {
                this.f1120v.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.D;
        if (view4 != null) {
            view4.setVisibility(z10 ? 0 : 8);
        }
        return l10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View m0(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z10;
        a0 a0Var;
        boolean z11 = false;
        if (this.f1104f0 == null) {
            String string = this.f1109k.obtainStyledAttributes(f.j.A0).getString(f.j.E0);
            if (string == null) {
                a0Var = new a0();
            } else {
                try {
                    this.f1104f0 = (a0) this.f1109k.getClassLoader().loadClass(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    a0Var = new a0();
                }
            }
            this.f1104f0 = a0Var;
        }
        boolean z12 = f1095k0;
        if (z12) {
            if (this.f1105g0 == null) {
                this.f1105g0 = new e0();
            }
            if (this.f1105g0.a(attributeSet)) {
                z10 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    z11 = c1((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    z11 = true;
                }
                z10 = z11;
            }
        } else {
            z10 = false;
        }
        return this.f1104f0.createView(view, str, context, attributeSet, z10, z12, true, t1.c());
    }

    @Override // androidx.appcompat.app.h
    public View n(int i10) {
        r0();
        return this.f1110l.findViewById(i10);
    }

    void n0() {
        androidx.appcompat.view.menu.g gVar;
        l0 l0Var = this.f1116r;
        if (l0Var != null) {
            l0Var.i();
        }
        if (this.f1121w != null) {
            this.f1110l.getDecorView().removeCallbacks(this.f1122x);
            if (this.f1121w.isShowing()) {
                try {
                    this.f1121w.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f1121w = null;
        }
        q0();
        u A0 = A0(0, false);
        if (A0 == null || (gVar = A0.f1158j) == null) {
            return;
        }
        gVar.close();
    }

    boolean o0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f1108j;
        if (((obj instanceof p.a) || (obj instanceof y)) && (decorView = this.f1110l.getDecorView()) != null && androidx.core.view.p.d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f1111m.b(this.f1110l.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? L0(keyCode, keyEvent) : O0(keyCode, keyEvent);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return m0(view, str, context, attributeSet);
    }

    @Override // androidx.appcompat.view.menu.g.a
    public boolean onMenuItemSelected(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
        u t02;
        Window.Callback C0 = C0();
        if (C0 == null || this.R || (t02 = t0(gVar.getRootMenu())) == null) {
            return false;
        }
        return C0.onMenuItemSelected(t02.f1149a, menuItem);
    }

    @Override // androidx.appcompat.view.menu.g.a
    public void onMenuModeChange(androidx.appcompat.view.menu.g gVar) {
        X0(true);
    }

    @Override // androidx.appcompat.app.h
    public Context p() {
        return this.f1109k;
    }

    void p0(int i10) {
        u A0;
        u A02 = A0(i10, true);
        if (A02.f1158j != null) {
            Bundle bundle = new Bundle();
            A02.f1158j.saveActionViewStates(bundle);
            if (bundle.size() > 0) {
                A02.f1167s = bundle;
            }
            A02.f1158j.stopDispatchingItemsChanged();
            A02.f1158j.clear();
        }
        A02.f1166r = true;
        A02.f1165q = true;
        if ((i10 != 108 && i10 != 0) || this.f1116r == null || (A0 = A0(0, false)) == null) {
            return;
        }
        A0.f1161m = false;
        W0(A0, null);
    }

    void q0() {
        q0 q0Var = this.f1123y;
        if (q0Var != null) {
            q0Var.c();
        }
    }

    @Override // androidx.appcompat.app.h
    public final b.InterfaceC0011b r() {
        return new f();
    }

    @Override // androidx.appcompat.app.h
    public int s() {
        return this.T;
    }

    u t0(Menu menu) {
        u[] uVarArr = this.M;
        int length = uVarArr != null ? uVarArr.length : 0;
        for (int i10 = 0; i10 < length; i10++) {
            u uVar = uVarArr[i10];
            if (uVar != null && uVar.f1158j == menu) {
                return uVar;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.app.h
    public MenuInflater u() {
        if (this.f1114p == null) {
            D0();
            androidx.appcompat.app.a aVar = this.f1113o;
            this.f1114p = new androidx.appcompat.view.g(aVar != null ? aVar.l() : this.f1109k);
        }
        return this.f1114p;
    }

    final Context v0() {
        androidx.appcompat.app.a x10 = x();
        Context l10 = x10 != null ? x10.l() : null;
        return l10 == null ? this.f1109k : l10;
    }

    @Override // androidx.appcompat.app.h
    public androidx.appcompat.app.a x() {
        D0();
        return this.f1113o;
    }

    @Override // androidx.appcompat.app.h
    public void y() {
        LayoutInflater from = LayoutInflater.from(this.f1109k);
        if (from.getFactory() == null) {
            androidx.core.view.q.a(from, this);
        } else {
            if (from.getFactory2() instanceof i) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // androidx.appcompat.app.h
    public void z() {
        if (U0() == null || x().n()) {
            return;
        }
        H0(0);
    }

    androidx.core.os.i z0(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? l.b(configuration) : androidx.core.os.i.c(k.b(configuration.locale));
    }

    i(Dialog dialog, androidx.appcompat.app.e eVar) {
        this(dialog.getContext(), dialog.getWindow(), eVar, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    private i(Context context, Window window, androidx.appcompat.app.e eVar, Object obj) {
        androidx.appcompat.app.d g12;
        this.f1123y = null;
        this.f1124z = true;
        this.T = -100;
        this.f1100b0 = new a();
        this.f1109k = context;
        this.f1112n = eVar;
        this.f1108j = obj;
        if (this.T == -100 && (obj instanceof Dialog) && (g12 = g1()) != null) {
            this.T = g12.getDelegate().s();
        }
        if (this.T == -100) {
            androidx.collection.g gVar = f1094j0;
            Integer num = (Integer) gVar.get(obj.getClass().getName());
            if (num != null) {
                this.T = num.intValue();
                gVar.remove(obj.getClass().getName());
            }
        }
        if (window != null) {
            c0(window);
        }
        androidx.appcompat.widget.l.h();
    }
}
