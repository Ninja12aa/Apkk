package androidx.appcompat.app;

import android.R;
import android.annotation.SuppressLint;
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
import android.os.Parcel;
import android.os.Parcelable;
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
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.d;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.DecorContentParent;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.a1;
import androidx.appcompat.widget.p0;
import androidx.appcompat.widget.z0;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.g;
import androidx.core.view.KeyEventDispatcher;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.e;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class AppCompatDelegateImpl extends AppCompatDelegate implements MenuBuilder.Callback, LayoutInflater.Factory2 {

    /* renamed from: m0, reason: collision with root package name */
    private static final k.g f671m0 = new k.g();

    /* renamed from: n0, reason: collision with root package name */
    private static final boolean f672n0 = false;

    /* renamed from: o0, reason: collision with root package name */
    private static final int[] f673o0 = {R.attr.windowBackground};

    /* renamed from: p0, reason: collision with root package name */
    private static final boolean f674p0 = !"robolectric".equals(Build.FINGERPRINT);

    /* renamed from: q0, reason: collision with root package name */
    private static final boolean f675q0 = true;
    Runnable A;
    androidx.core.view.u B;
    private boolean C;
    private boolean D;
    ViewGroup E;
    private TextView F;
    private View G;
    private boolean H;
    private boolean I;
    boolean J;
    boolean K;
    boolean L;
    boolean M;
    boolean N;
    private boolean O;
    private PanelFeatureState[] P;
    private PanelFeatureState Q;
    private boolean R;
    private boolean S;
    private boolean T;
    boolean U;
    private Configuration V;
    private int W;
    private int X;
    private int Y;
    private boolean Z;

    /* renamed from: a0, reason: collision with root package name */
    private p f676a0;

    /* renamed from: b0, reason: collision with root package name */
    private p f677b0;

    /* renamed from: c0, reason: collision with root package name */
    boolean f678c0;

    /* renamed from: d0, reason: collision with root package name */
    int f679d0;

    /* renamed from: e0, reason: collision with root package name */
    private final Runnable f680e0;

    /* renamed from: f0, reason: collision with root package name */
    private boolean f681f0;

    /* renamed from: g0, reason: collision with root package name */
    private Rect f682g0;

    /* renamed from: h0, reason: collision with root package name */
    private Rect f683h0;

    /* renamed from: i0, reason: collision with root package name */
    private androidx.appcompat.app.l f684i0;

    /* renamed from: j0, reason: collision with root package name */
    private androidx.appcompat.app.p f685j0;

    /* renamed from: k0, reason: collision with root package name */
    private OnBackInvokedDispatcher f686k0;

    /* renamed from: l0, reason: collision with root package name */
    private OnBackInvokedCallback f687l0;

    /* renamed from: m, reason: collision with root package name */
    final Object f688m;

    /* renamed from: n, reason: collision with root package name */
    final Context f689n;

    /* renamed from: o, reason: collision with root package name */
    Window f690o;

    /* renamed from: p, reason: collision with root package name */
    private n f691p;

    /* renamed from: q, reason: collision with root package name */
    final AppCompatCallback f692q;

    /* renamed from: r, reason: collision with root package name */
    ActionBar f693r;

    /* renamed from: s, reason: collision with root package name */
    MenuInflater f694s;

    /* renamed from: t, reason: collision with root package name */
    private CharSequence f695t;

    /* renamed from: u, reason: collision with root package name */
    private DecorContentParent f696u;

    /* renamed from: v, reason: collision with root package name */
    private g f697v;

    /* renamed from: w, reason: collision with root package name */
    private t f698w;

    /* renamed from: x, reason: collision with root package name */
    ActionMode f699x;

    /* renamed from: y, reason: collision with root package name */
    ActionBarContextView f700y;

    /* renamed from: z, reason: collision with root package name */
    PopupWindow f701z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface ActionBarMenuCallback {
        boolean a(int i6);

        View onCreatePanelView(int i6);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class PanelFeatureState {

        /* renamed from: a, reason: collision with root package name */
        int f702a;

        /* renamed from: b, reason: collision with root package name */
        int f703b;

        /* renamed from: c, reason: collision with root package name */
        int f704c;

        /* renamed from: d, reason: collision with root package name */
        int f705d;

        /* renamed from: e, reason: collision with root package name */
        int f706e;

        /* renamed from: f, reason: collision with root package name */
        int f707f;

        /* renamed from: g, reason: collision with root package name */
        ViewGroup f708g;

        /* renamed from: h, reason: collision with root package name */
        View f709h;

        /* renamed from: i, reason: collision with root package name */
        View f710i;

        /* renamed from: j, reason: collision with root package name */
        MenuBuilder f711j;

        /* renamed from: k, reason: collision with root package name */
        androidx.appcompat.view.menu.d f712k;

        /* renamed from: l, reason: collision with root package name */
        Context f713l;

        /* renamed from: m, reason: collision with root package name */
        boolean f714m;

        /* renamed from: n, reason: collision with root package name */
        boolean f715n;

        /* renamed from: o, reason: collision with root package name */
        boolean f716o;

        /* renamed from: p, reason: collision with root package name */
        public boolean f717p;

        /* renamed from: q, reason: collision with root package name */
        boolean f718q = false;

        /* renamed from: r, reason: collision with root package name */
        boolean f719r;

        /* renamed from: s, reason: collision with root package name */
        Bundle f720s;

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        @SuppressLint({"BanParcelableUsage"})
        /* loaded from: classes.dex */
        public static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = new a();

            /* renamed from: b, reason: collision with root package name */
            int f721b;

            /* renamed from: e, reason: collision with root package name */
            boolean f722e;

            /* renamed from: f, reason: collision with root package name */
            Bundle f723f;

            /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
            /* loaded from: classes.dex */
            class a implements Parcelable.ClassLoaderCreator {
                a() {
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel) {
                    return SavedState.a(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return SavedState.a(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: c, reason: merged with bridge method [inline-methods] */
                public SavedState[] newArray(int i6) {
                    return new SavedState[i6];
                }
            }

            SavedState() {
            }

            static SavedState a(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState();
                savedState.f721b = parcel.readInt();
                boolean z6 = true;
                if (parcel.readInt() != 1) {
                    z6 = false;
                }
                savedState.f722e = z6;
                if (z6) {
                    savedState.f723f = parcel.readBundle(classLoader);
                }
                return savedState;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i6) {
                parcel.writeInt(this.f721b);
                parcel.writeInt(this.f722e ? 1 : 0);
                if (this.f722e) {
                    parcel.writeBundle(this.f723f);
                }
            }
        }

        PanelFeatureState(int i6) {
            this.f702a = i6;
        }

        MenuView a(MenuPresenter.Callback callback) {
            if (this.f711j == null) {
                return null;
            }
            if (this.f712k == null) {
                androidx.appcompat.view.menu.d dVar = new androidx.appcompat.view.menu.d(this.f713l, c.g.f5533j);
                this.f712k = dVar;
                dVar.g(callback);
                this.f711j.b(this.f712k);
            }
            return this.f712k.h(this.f708g);
        }

        public boolean b() {
            if (this.f709h == null) {
                return false;
            }
            if (this.f710i == null && this.f712k.a().getCount() <= 0) {
                return false;
            }
            return true;
        }

        void c(MenuBuilder menuBuilder) {
            androidx.appcompat.view.menu.d dVar;
            MenuBuilder menuBuilder2 = this.f711j;
            if (menuBuilder != menuBuilder2) {
                if (menuBuilder2 != null) {
                    menuBuilder2.Q(this.f712k);
                }
                this.f711j = menuBuilder;
                if (menuBuilder != null && (dVar = this.f712k) != null) {
                    menuBuilder.b(dVar);
                }
            }
        }

        void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme newTheme = context.getResources().newTheme();
            newTheme.setTo(context.getTheme());
            newTheme.resolveAttribute(c.a.f5424a, typedValue, true);
            int i6 = typedValue.resourceId;
            if (i6 != 0) {
                newTheme.applyStyle(i6, true);
            }
            newTheme.resolveAttribute(c.a.D, typedValue, true);
            int i7 = typedValue.resourceId;
            if (i7 != 0) {
                newTheme.applyStyle(i7, true);
            } else {
                newTheme.applyStyle(c.i.f5557b, true);
            }
            androidx.appcompat.view.b bVar = new androidx.appcompat.view.b(context, 0);
            bVar.getTheme().setTo(newTheme);
            this.f713l = bVar;
            TypedArray obtainStyledAttributes = bVar.obtainStyledAttributes(c.j.f5681y0);
            this.f703b = obtainStyledAttributes.getResourceId(c.j.B0, 0);
            this.f707f = obtainStyledAttributes.getResourceId(c.j.A0, 0);
            obtainStyledAttributes.recycle();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl.f679d0 & 1) != 0) {
                appCompatDelegateImpl.h0(0);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl2.f679d0 & 4096) != 0) {
                appCompatDelegateImpl2.h0(108);
            }
            AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl3.f678c0 = false;
            appCompatDelegateImpl3.f679d0 = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b implements OnApplyWindowInsetsListener {
        b() {
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat) {
            int m6 = windowInsetsCompat.m();
            int d12 = AppCompatDelegateImpl.this.d1(windowInsetsCompat, null);
            if (m6 != d12) {
                windowInsetsCompat = windowInsetsCompat.r(windowInsetsCompat.k(), d12, windowInsetsCompat.l(), windowInsetsCompat.j());
            }
            return ViewCompat.b0(view, windowInsetsCompat);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class d implements Runnable {

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a extends androidx.core.view.v {
            a() {
            }

            @Override // androidx.core.view.ViewPropertyAnimatorListener
            public void b(View view) {
                AppCompatDelegateImpl.this.f700y.setAlpha(1.0f);
                AppCompatDelegateImpl.this.B.g(null);
                AppCompatDelegateImpl.this.B = null;
            }

            @Override // androidx.core.view.v, androidx.core.view.ViewPropertyAnimatorListener
            public void c(View view) {
                AppCompatDelegateImpl.this.f700y.setVisibility(0);
            }
        }

        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            appCompatDelegateImpl.f701z.showAtLocation(appCompatDelegateImpl.f700y, 55, 0, 0);
            AppCompatDelegateImpl.this.i0();
            if (AppCompatDelegateImpl.this.T0()) {
                AppCompatDelegateImpl.this.f700y.setAlpha(0.0f);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.B = ViewCompat.e(appCompatDelegateImpl2.f700y).b(1.0f);
                AppCompatDelegateImpl.this.B.g(new a());
                return;
            }
            AppCompatDelegateImpl.this.f700y.setAlpha(1.0f);
            AppCompatDelegateImpl.this.f700y.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class e extends androidx.core.view.v {
        e() {
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        public void b(View view) {
            AppCompatDelegateImpl.this.f700y.setAlpha(1.0f);
            AppCompatDelegateImpl.this.B.g(null);
            AppCompatDelegateImpl.this.B = null;
        }

        @Override // androidx.core.view.v, androidx.core.view.ViewPropertyAnimatorListener
        public void c(View view) {
            AppCompatDelegateImpl.this.f700y.setVisibility(0);
            if (AppCompatDelegateImpl.this.f700y.getParent() instanceof View) {
                ViewCompat.m0((View) AppCompatDelegateImpl.this.f700y.getParent());
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private class f implements ActionBarDrawerToggle$Delegate {
        f() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public final class g implements MenuPresenter.Callback {
        g() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public void b(MenuBuilder menuBuilder, boolean z6) {
            AppCompatDelegateImpl.this.Y(menuBuilder);
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public boolean c(MenuBuilder menuBuilder) {
            Window.Callback u02 = AppCompatDelegateImpl.this.u0();
            if (u02 != null) {
                u02.onMenuOpened(108, menuBuilder);
                return true;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class h implements ActionMode.Callback {

        /* renamed from: a, reason: collision with root package name */
        private ActionMode.Callback f732a;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a extends androidx.core.view.v {
            a() {
            }

            @Override // androidx.core.view.ViewPropertyAnimatorListener
            public void b(View view) {
                AppCompatDelegateImpl.this.f700y.setVisibility(8);
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                PopupWindow popupWindow = appCompatDelegateImpl.f701z;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (appCompatDelegateImpl.f700y.getParent() instanceof View) {
                    ViewCompat.m0((View) AppCompatDelegateImpl.this.f700y.getParent());
                }
                AppCompatDelegateImpl.this.f700y.k();
                AppCompatDelegateImpl.this.B.g(null);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.B = null;
                ViewCompat.m0(appCompatDelegateImpl2.E);
            }
        }

        public h(ActionMode.Callback callback) {
            this.f732a = callback;
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public void a(ActionMode actionMode) {
            this.f732a.a(actionMode);
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl.f701z != null) {
                appCompatDelegateImpl.f690o.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.A);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl2.f700y != null) {
                appCompatDelegateImpl2.i0();
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl3.B = ViewCompat.e(appCompatDelegateImpl3.f700y).b(0.0f);
                AppCompatDelegateImpl.this.B.g(new a());
            }
            AppCompatDelegateImpl appCompatDelegateImpl4 = AppCompatDelegateImpl.this;
            AppCompatCallback appCompatCallback = appCompatDelegateImpl4.f692q;
            if (appCompatCallback != null) {
                appCompatCallback.onSupportActionModeFinished(appCompatDelegateImpl4.f699x);
            }
            AppCompatDelegateImpl appCompatDelegateImpl5 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl5.f699x = null;
            ViewCompat.m0(appCompatDelegateImpl5.E);
            AppCompatDelegateImpl.this.b1();
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public boolean b(ActionMode actionMode, Menu menu) {
            return this.f732a.b(actionMode, menu);
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public boolean c(ActionMode actionMode, Menu menu) {
            ViewCompat.m0(AppCompatDelegateImpl.this.E);
            return this.f732a.c(actionMode, menu);
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public boolean d(ActionMode actionMode, MenuItem menuItem) {
            return this.f732a.d(actionMode, menuItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class i {
        static Context a(Context context, Configuration configuration) {
            return context.createConfigurationContext(configuration);
        }

        static void b(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i6 = configuration.densityDpi;
            int i7 = configuration2.densityDpi;
            if (i6 != i7) {
                configuration3.densityDpi = i7;
            }
        }

        @DoNotInline
        static void c(Configuration configuration, Locale locale) {
            configuration.setLayoutDirection(locale);
        }

        @DoNotInline
        static void d(Configuration configuration, Locale locale) {
            configuration.setLocale(locale);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class j {
        static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        @DoNotInline
        static String b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class k {
        @DoNotInline
        static void a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (!locales.equals(locales2)) {
                configuration3.setLocales(locales2);
                configuration3.locale = configuration2.locale;
            }
        }

        @DoNotInline
        static androidx.core.os.g b(Configuration configuration) {
            return androidx.core.os.g.c(configuration.getLocales().toLanguageTags());
        }

        @DoNotInline
        public static void c(androidx.core.os.g gVar) {
            LocaleList.setDefault(LocaleList.forLanguageTags(gVar.h()));
        }

        @DoNotInline
        static void d(Configuration configuration, androidx.core.os.g gVar) {
            configuration.setLocales(LocaleList.forLanguageTags(gVar.h()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class l {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i6;
            int i7;
            int i8;
            int i9;
            int i10;
            int i11;
            i6 = configuration.colorMode;
            int i12 = i6 & 3;
            i7 = configuration2.colorMode;
            if (i12 != (i7 & 3)) {
                i11 = configuration3.colorMode;
                configuration3.colorMode = i11 | (i7 & 3);
            }
            i8 = configuration.colorMode;
            int i13 = i8 & 12;
            i9 = configuration2.colorMode;
            if (i13 != (i9 & 12)) {
                i10 = configuration3.colorMode;
                configuration3.colorMode = i10 | (i9 & 12);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class m {
        @DoNotInline
        static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        @DoNotInline
        static OnBackInvokedCallback b(Object obj, final AppCompatDelegateImpl appCompatDelegateImpl) {
            Objects.requireNonNull(appCompatDelegateImpl);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.h
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    AppCompatDelegateImpl.this.C0();
                }
            };
            androidx.appcompat.app.g.a(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        @DoNotInline
        static void c(Object obj, Object obj2) {
            androidx.appcompat.app.g.a(obj).unregisterOnBackInvokedCallback(androidx.appcompat.app.f.a(obj2));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class n extends androidx.appcompat.view.g {

        /* renamed from: e, reason: collision with root package name */
        private ActionBarMenuCallback f735e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f736f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f737g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f738h;

        n(Window.Callback callback) {
            super(callback);
        }

        public boolean b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f737g = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f737g = false;
            }
        }

        public void c(Window.Callback callback) {
            try {
                this.f736f = true;
                callback.onContentChanged();
            } finally {
                this.f736f = false;
            }
        }

        public void d(Window.Callback callback, int i6, Menu menu) {
            try {
                this.f738h = true;
                callback.onPanelClosed(i6, menu);
            } finally {
                this.f738h = false;
            }
        }

        @Override // androidx.appcompat.view.g, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (this.f737g) {
                return a().dispatchKeyEvent(keyEvent);
            }
            if (!AppCompatDelegateImpl.this.g0(keyEvent) && !super.dispatchKeyEvent(keyEvent)) {
                return false;
            }
            return true;
        }

        @Override // androidx.appcompat.view.g, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            if (!super.dispatchKeyShortcutEvent(keyEvent) && !AppCompatDelegateImpl.this.F0(keyEvent.getKeyCode(), keyEvent)) {
                return false;
            }
            return true;
        }

        void e(ActionBarMenuCallback actionBarMenuCallback) {
            this.f735e = actionBarMenuCallback;
        }

        final android.view.ActionMode f(ActionMode.Callback callback) {
            d.a aVar = new d.a(AppCompatDelegateImpl.this.f689n, callback);
            androidx.appcompat.view.ActionMode O = AppCompatDelegateImpl.this.O(aVar);
            if (O != null) {
                return aVar.e(O);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.f736f) {
                a().onContentChanged();
            }
        }

        @Override // androidx.appcompat.view.g, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i6, Menu menu) {
            if (i6 == 0 && !(menu instanceof MenuBuilder)) {
                return false;
            }
            return super.onCreatePanelMenu(i6, menu);
        }

        @Override // androidx.appcompat.view.g, android.view.Window.Callback
        public View onCreatePanelView(int i6) {
            View onCreatePanelView;
            ActionBarMenuCallback actionBarMenuCallback = this.f735e;
            if (actionBarMenuCallback != null && (onCreatePanelView = actionBarMenuCallback.onCreatePanelView(i6)) != null) {
                return onCreatePanelView;
            }
            return super.onCreatePanelView(i6);
        }

        @Override // androidx.appcompat.view.g, android.view.Window.Callback
        public boolean onMenuOpened(int i6, Menu menu) {
            super.onMenuOpened(i6, menu);
            AppCompatDelegateImpl.this.I0(i6);
            return true;
        }

        @Override // androidx.appcompat.view.g, android.view.Window.Callback
        public void onPanelClosed(int i6, Menu menu) {
            if (this.f738h) {
                a().onPanelClosed(i6, menu);
            } else {
                super.onPanelClosed(i6, menu);
                AppCompatDelegateImpl.this.J0(i6);
            }
        }

        @Override // androidx.appcompat.view.g, android.view.Window.Callback
        public boolean onPreparePanel(int i6, View view, Menu menu) {
            MenuBuilder menuBuilder;
            if (menu instanceof MenuBuilder) {
                menuBuilder = (MenuBuilder) menu;
            } else {
                menuBuilder = null;
            }
            if (i6 == 0 && menuBuilder == null) {
                return false;
            }
            boolean z6 = true;
            if (menuBuilder != null) {
                menuBuilder.e0(true);
            }
            ActionBarMenuCallback actionBarMenuCallback = this.f735e;
            if (actionBarMenuCallback == null || !actionBarMenuCallback.a(i6)) {
                z6 = false;
            }
            if (!z6) {
                z6 = super.onPreparePanel(i6, view, menu);
            }
            if (menuBuilder != null) {
                menuBuilder.e0(false);
            }
            return z6;
        }

        @Override // androidx.appcompat.view.g, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List list, Menu menu, int i6) {
            MenuBuilder menuBuilder;
            PanelFeatureState s02 = AppCompatDelegateImpl.this.s0(0, true);
            if (s02 != null && (menuBuilder = s02.f711j) != null) {
                super.onProvideKeyboardShortcuts(list, menuBuilder, i6);
            } else {
                super.onProvideKeyboardShortcuts(list, menu, i6);
            }
        }

        @Override // android.view.Window.Callback
        public android.view.ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // androidx.appcompat.view.g, android.view.Window.Callback
        public android.view.ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i6) {
            if (AppCompatDelegateImpl.this.A0() && i6 == 0) {
                return f(callback);
            }
            return super.onWindowStartingActionMode(callback, i6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class o extends p {

        /* renamed from: c, reason: collision with root package name */
        private final PowerManager f740c;

        o(Context context) {
            super();
            this.f740c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.p
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.p
        public int c() {
            if (j.a(this.f740c)) {
                return 2;
            }
            return 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.p
        public void d() {
            AppCompatDelegateImpl.this.S();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public abstract class p {

        /* renamed from: a, reason: collision with root package name */
        private BroadcastReceiver f742a;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                p.this.d();
            }
        }

        p() {
        }

        void a() {
            BroadcastReceiver broadcastReceiver = this.f742a;
            if (broadcastReceiver != null) {
                try {
                    AppCompatDelegateImpl.this.f689n.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f742a = null;
            }
        }

        abstract IntentFilter b();

        abstract int c();

        abstract void d();

        void e() {
            a();
            IntentFilter b7 = b();
            if (b7 != null && b7.countActions() != 0) {
                if (this.f742a == null) {
                    this.f742a = new a();
                }
                AppCompatDelegateImpl.this.f689n.registerReceiver(this.f742a, b7);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class q extends p {

        /* renamed from: c, reason: collision with root package name */
        private final u f745c;

        q(u uVar) {
            super();
            this.f745c = uVar;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.p
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.p
        public int c() {
            if (this.f745c.d()) {
                return 2;
            }
            return 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.p
        public void d() {
            AppCompatDelegateImpl.this.S();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class r {
        static void a(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class s extends ContentFrameLayout {
        public s(Context context) {
            super(context);
        }

        private boolean b(int i6, int i7) {
            if (i6 >= -5 && i7 >= -5 && i6 <= getWidth() + 5 && i7 <= getHeight() + 5) {
                return false;
            }
            return true;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (!AppCompatDelegateImpl.this.g0(keyEvent) && !super.dispatchKeyEvent(keyEvent)) {
                return false;
            }
            return true;
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0 && b((int) motionEvent.getX(), (int) motionEvent.getY())) {
                AppCompatDelegateImpl.this.a0(0);
                return true;
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public void setBackgroundResource(int i6) {
            setBackgroundDrawable(d.a.b(getContext(), i6));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public final class t implements MenuPresenter.Callback {
        t() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public void b(MenuBuilder menuBuilder, boolean z6) {
            boolean z7;
            MenuBuilder F = menuBuilder.F();
            if (F != menuBuilder) {
                z7 = true;
            } else {
                z7 = false;
            }
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (z7) {
                menuBuilder = F;
            }
            PanelFeatureState l02 = appCompatDelegateImpl.l0(menuBuilder);
            if (l02 != null) {
                if (z7) {
                    AppCompatDelegateImpl.this.X(l02.f702a, l02, F);
                    AppCompatDelegateImpl.this.b0(l02, true);
                } else {
                    AppCompatDelegateImpl.this.b0(l02, z6);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public boolean c(MenuBuilder menuBuilder) {
            Window.Callback u02;
            if (menuBuilder == menuBuilder.F()) {
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                if (appCompatDelegateImpl.J && (u02 = appCompatDelegateImpl.u0()) != null && !AppCompatDelegateImpl.this.U) {
                    u02.onMenuOpened(108, menuBuilder);
                    return true;
                }
                return true;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatDelegateImpl(Activity activity, AppCompatCallback appCompatCallback) {
        this(activity, null, appCompatCallback, activity);
    }

    private boolean E0(int i6, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() == 0) {
            PanelFeatureState s02 = s0(i6, true);
            if (!s02.f716o) {
                return O0(s02, keyEvent);
            }
            return false;
        }
        return false;
    }

    private boolean H0(int i6, KeyEvent keyEvent) {
        boolean z6;
        DecorContentParent decorContentParent;
        if (this.f699x != null) {
            return false;
        }
        boolean z7 = true;
        PanelFeatureState s02 = s0(i6, true);
        if (i6 == 0 && (decorContentParent = this.f696u) != null && decorContentParent.d() && !ViewConfiguration.get(this.f689n).hasPermanentMenuKey()) {
            if (!this.f696u.b()) {
                if (!this.U && O0(s02, keyEvent)) {
                    z7 = this.f696u.g();
                }
                z7 = false;
            } else {
                z7 = this.f696u.f();
            }
        } else {
            boolean z8 = s02.f716o;
            if (!z8 && !s02.f715n) {
                if (s02.f714m) {
                    if (s02.f719r) {
                        s02.f714m = false;
                        z6 = O0(s02, keyEvent);
                    } else {
                        z6 = true;
                    }
                    if (z6) {
                        L0(s02, keyEvent);
                    }
                }
                z7 = false;
            } else {
                b0(s02, true);
                z7 = z8;
            }
        }
        if (z7) {
            AudioManager audioManager = (AudioManager) this.f689n.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
                return z7;
            }
            Log.w("AppCompatDelegate", "Couldn't get audio manager");
        }
        return z7;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void L0(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        int i6;
        ViewGroup.LayoutParams layoutParams;
        if (!panelFeatureState.f716o && !this.U) {
            if (panelFeatureState.f702a == 0 && (this.f689n.getResources().getConfiguration().screenLayout & 15) == 4) {
                return;
            }
            Window.Callback u02 = u0();
            if (u02 != null && !u02.onMenuOpened(panelFeatureState.f702a, panelFeatureState.f711j)) {
                b0(panelFeatureState, true);
                return;
            }
            WindowManager windowManager = (WindowManager) this.f689n.getSystemService("window");
            if (windowManager != null && O0(panelFeatureState, keyEvent)) {
                ViewGroup viewGroup = panelFeatureState.f708g;
                if (viewGroup != null && !panelFeatureState.f718q) {
                    View view = panelFeatureState.f710i;
                    if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                        i6 = -1;
                        panelFeatureState.f715n = false;
                        WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i6, -2, panelFeatureState.f705d, panelFeatureState.f706e, 1002, 8519680, -3);
                        layoutParams2.gravity = panelFeatureState.f704c;
                        layoutParams2.windowAnimations = panelFeatureState.f707f;
                        windowManager.addView(panelFeatureState.f708g, layoutParams2);
                        panelFeatureState.f716o = true;
                        if (panelFeatureState.f702a != 0) {
                            b1();
                            return;
                        }
                        return;
                    }
                } else {
                    if (viewGroup == null) {
                        if (!x0(panelFeatureState) || panelFeatureState.f708g == null) {
                            return;
                        }
                    } else if (panelFeatureState.f718q && viewGroup.getChildCount() > 0) {
                        panelFeatureState.f708g.removeAllViews();
                    }
                    if (w0(panelFeatureState) && panelFeatureState.b()) {
                        ViewGroup.LayoutParams layoutParams3 = panelFeatureState.f709h.getLayoutParams();
                        if (layoutParams3 == null) {
                            layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
                        }
                        panelFeatureState.f708g.setBackgroundResource(panelFeatureState.f703b);
                        ViewParent parent = panelFeatureState.f709h.getParent();
                        if (parent instanceof ViewGroup) {
                            ((ViewGroup) parent).removeView(panelFeatureState.f709h);
                        }
                        panelFeatureState.f708g.addView(panelFeatureState.f709h, layoutParams3);
                        if (!panelFeatureState.f709h.hasFocus()) {
                            panelFeatureState.f709h.requestFocus();
                        }
                    } else {
                        panelFeatureState.f718q = true;
                        return;
                    }
                }
                i6 = -2;
                panelFeatureState.f715n = false;
                WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i6, -2, panelFeatureState.f705d, panelFeatureState.f706e, 1002, 8519680, -3);
                layoutParams22.gravity = panelFeatureState.f704c;
                layoutParams22.windowAnimations = panelFeatureState.f707f;
                windowManager.addView(panelFeatureState.f708g, layoutParams22);
                panelFeatureState.f716o = true;
                if (panelFeatureState.f702a != 0) {
                }
            }
        }
    }

    private boolean N0(PanelFeatureState panelFeatureState, int i6, KeyEvent keyEvent, int i7) {
        MenuBuilder menuBuilder;
        boolean z6 = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((panelFeatureState.f714m || O0(panelFeatureState, keyEvent)) && (menuBuilder = panelFeatureState.f711j) != null) {
            z6 = menuBuilder.performShortcut(i6, keyEvent, i7);
        }
        if (z6 && (i7 & 1) == 0 && this.f696u == null) {
            b0(panelFeatureState, true);
        }
        return z6;
    }

    private boolean O0(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        boolean z6;
        DecorContentParent decorContentParent;
        int i6;
        boolean z7;
        DecorContentParent decorContentParent2;
        DecorContentParent decorContentParent3;
        if (this.U) {
            return false;
        }
        if (panelFeatureState.f714m) {
            return true;
        }
        PanelFeatureState panelFeatureState2 = this.Q;
        if (panelFeatureState2 != null && panelFeatureState2 != panelFeatureState) {
            b0(panelFeatureState2, false);
        }
        Window.Callback u02 = u0();
        if (u02 != null) {
            panelFeatureState.f710i = u02.onCreatePanelView(panelFeatureState.f702a);
        }
        int i7 = panelFeatureState.f702a;
        if (i7 != 0 && i7 != 108) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (z6 && (decorContentParent3 = this.f696u) != null) {
            decorContentParent3.c();
        }
        if (panelFeatureState.f710i == null && (!z6 || !(M0() instanceof androidx.appcompat.app.s))) {
            MenuBuilder menuBuilder = panelFeatureState.f711j;
            if (menuBuilder == null || panelFeatureState.f719r) {
                if (menuBuilder == null && (!y0(panelFeatureState) || panelFeatureState.f711j == null)) {
                    return false;
                }
                if (z6 && this.f696u != null) {
                    if (this.f697v == null) {
                        this.f697v = new g();
                    }
                    this.f696u.a(panelFeatureState.f711j, this.f697v);
                }
                panelFeatureState.f711j.h0();
                if (!u02.onCreatePanelMenu(panelFeatureState.f702a, panelFeatureState.f711j)) {
                    panelFeatureState.c(null);
                    if (z6 && (decorContentParent = this.f696u) != null) {
                        decorContentParent.a(null, this.f697v);
                    }
                    return false;
                }
                panelFeatureState.f719r = false;
            }
            panelFeatureState.f711j.h0();
            Bundle bundle = panelFeatureState.f720s;
            if (bundle != null) {
                panelFeatureState.f711j.R(bundle);
                panelFeatureState.f720s = null;
            }
            if (!u02.onPreparePanel(0, panelFeatureState.f710i, panelFeatureState.f711j)) {
                if (z6 && (decorContentParent2 = this.f696u) != null) {
                    decorContentParent2.a(null, this.f697v);
                }
                panelFeatureState.f711j.g0();
                return false;
            }
            if (keyEvent != null) {
                i6 = keyEvent.getDeviceId();
            } else {
                i6 = -1;
            }
            if (KeyCharacterMap.load(i6).getKeyboardType() != 1) {
                z7 = true;
            } else {
                z7 = false;
            }
            panelFeatureState.f717p = z7;
            panelFeatureState.f711j.setQwertyMode(z7);
            panelFeatureState.f711j.g0();
        }
        panelFeatureState.f714m = true;
        panelFeatureState.f715n = false;
        this.Q = panelFeatureState;
        return true;
    }

    private void P0(boolean z6) {
        DecorContentParent decorContentParent = this.f696u;
        if (decorContentParent != null && decorContentParent.d() && (!ViewConfiguration.get(this.f689n).hasPermanentMenuKey() || this.f696u.e())) {
            Window.Callback u02 = u0();
            if (this.f696u.b() && z6) {
                this.f696u.f();
                if (!this.U) {
                    u02.onPanelClosed(108, s0(0, true).f711j);
                    return;
                }
                return;
            }
            if (u02 != null && !this.U) {
                if (this.f678c0 && (this.f679d0 & 1) != 0) {
                    this.f690o.getDecorView().removeCallbacks(this.f680e0);
                    this.f680e0.run();
                }
                PanelFeatureState s02 = s0(0, true);
                MenuBuilder menuBuilder = s02.f711j;
                if (menuBuilder != null && !s02.f719r && u02.onPreparePanel(0, s02.f710i, menuBuilder)) {
                    u02.onMenuOpened(108, s02.f711j);
                    this.f696u.g();
                    return;
                }
                return;
            }
            return;
        }
        PanelFeatureState s03 = s0(0, true);
        s03.f718q = true;
        b0(s03, false);
        L0(s03, null);
    }

    private boolean Q(boolean z6) {
        return R(z6, true);
    }

    private int Q0(int i6) {
        if (i6 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i6 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            return 109;
        }
        return i6;
    }

    private boolean R(boolean z6, boolean z7) {
        androidx.core.os.g gVar;
        if (this.U) {
            return false;
        }
        int W = W();
        int B0 = B0(this.f689n, W);
        if (Build.VERSION.SDK_INT < 33) {
            gVar = V(this.f689n);
        } else {
            gVar = null;
        }
        if (!z7 && gVar != null) {
            gVar = r0(this.f689n.getResources().getConfiguration());
        }
        boolean a12 = a1(B0, gVar, z6);
        if (W == 0) {
            q0(this.f689n).e();
        } else {
            p pVar = this.f676a0;
            if (pVar != null) {
                pVar.a();
            }
        }
        if (W == 3) {
            p0(this.f689n).e();
            return a12;
        }
        p pVar2 = this.f677b0;
        if (pVar2 != null) {
            pVar2.a();
        }
        return a12;
    }

    private void T() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.E.findViewById(R.id.content);
        View decorView = this.f690o.getDecorView();
        contentFrameLayout.a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray obtainStyledAttributes = this.f689n.obtainStyledAttributes(c.j.f5681y0);
        obtainStyledAttributes.getValue(c.j.K0, contentFrameLayout.getMinWidthMajor());
        obtainStyledAttributes.getValue(c.j.L0, contentFrameLayout.getMinWidthMinor());
        int i6 = c.j.I0;
        if (obtainStyledAttributes.hasValue(i6)) {
            obtainStyledAttributes.getValue(i6, contentFrameLayout.getFixedWidthMajor());
        }
        int i7 = c.j.J0;
        if (obtainStyledAttributes.hasValue(i7)) {
            obtainStyledAttributes.getValue(i7, contentFrameLayout.getFixedWidthMinor());
        }
        int i8 = c.j.G0;
        if (obtainStyledAttributes.hasValue(i8)) {
            obtainStyledAttributes.getValue(i8, contentFrameLayout.getFixedHeightMajor());
        }
        int i9 = c.j.H0;
        if (obtainStyledAttributes.hasValue(i9)) {
            obtainStyledAttributes.getValue(i9, contentFrameLayout.getFixedHeightMinor());
        }
        obtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private void U(Window window) {
        if (this.f690o == null) {
            Window.Callback callback = window.getCallback();
            if (!(callback instanceof n)) {
                n nVar = new n(callback);
                this.f691p = nVar;
                window.setCallback(nVar);
                p0 u6 = p0.u(this.f689n, null, f673o0);
                Drawable h6 = u6.h(0);
                if (h6 != null) {
                    window.setBackgroundDrawable(h6);
                }
                u6.w();
                this.f690o = window;
                if (Build.VERSION.SDK_INT >= 33 && this.f686k0 == null) {
                    K(null);
                    return;
                }
                return;
            }
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    private boolean U0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f690o.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ViewCompat.T((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private int W() {
        int i6 = this.W;
        if (i6 != -100) {
            return i6;
        }
        return AppCompatDelegate.m();
    }

    private void X0() {
        if (!this.D) {
        } else {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private androidx.appcompat.app.b Y0() {
        for (Context context = this.f689n; context != null; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof androidx.appcompat.app.b) {
                return (androidx.appcompat.app.b) context;
            }
            if (!(context instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    private void Z() {
        p pVar = this.f676a0;
        if (pVar != null) {
            pVar.a();
        }
        p pVar2 = this.f677b0;
        if (pVar2 != null) {
            pVar2.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Z0(Configuration configuration) {
        Activity activity = (Activity) this.f688m;
        if (activity instanceof LifecycleOwner) {
            if (((LifecycleOwner) activity).getLifecycle().b().b(e.b.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else if (this.T && !this.U) {
            activity.onConfigurationChanged(configuration);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean a1(int i6, androidx.core.os.g gVar, boolean z6) {
        androidx.core.os.g r02;
        int i7;
        boolean z7;
        Configuration c02 = c0(this.f689n, i6, gVar, null, false);
        int o02 = o0(this.f689n);
        Configuration configuration = this.V;
        if (configuration == null) {
            configuration = this.f689n.getResources().getConfiguration();
        }
        int i8 = configuration.uiMode & 48;
        int i9 = c02.uiMode & 48;
        androidx.core.os.g r03 = r0(configuration);
        if (gVar == null) {
            r02 = null;
        } else {
            r02 = r0(c02);
        }
        boolean z8 = false;
        if (i8 != i9) {
            i7 = 512;
        } else {
            i7 = 0;
        }
        if (r02 != null && !r03.equals(r02)) {
            i7 |= 8196;
        }
        boolean z9 = true;
        if (((~o02) & i7) != 0 && z6 && this.S && (f674p0 || this.T)) {
            Object obj = this.f688m;
            if ((obj instanceof Activity) && !((Activity) obj).isChild()) {
                ActivityCompat.q((Activity) this.f688m);
                z7 = true;
                if (z7 && i7 != 0) {
                    if ((o02 & i7) == i7) {
                        z8 = true;
                    }
                    c1(i9, r02, z8, null);
                } else {
                    z9 = z7;
                }
                if (z9) {
                    Object obj2 = this.f688m;
                    if (obj2 instanceof androidx.appcompat.app.b) {
                        if ((i7 & 512) != 0) {
                            ((androidx.appcompat.app.b) obj2).onNightModeChanged(i6);
                        }
                        if ((i7 & 4) != 0) {
                            ((androidx.appcompat.app.b) this.f688m).onLocalesChanged(gVar);
                        }
                    }
                }
                if (z9 && r02 != null) {
                    S0(r0(this.f689n.getResources().getConfiguration()));
                }
                return z9;
            }
        }
        z7 = false;
        if (z7) {
        }
        z9 = z7;
        if (z9) {
        }
        if (z9) {
            S0(r0(this.f689n.getResources().getConfiguration()));
        }
        return z9;
    }

    private Configuration c0(Context context, int i6, androidx.core.os.g gVar, Configuration configuration, boolean z6) {
        int i7;
        if (i6 != 1) {
            if (i6 != 2) {
                if (z6) {
                    i7 = 0;
                } else {
                    i7 = context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
                }
            } else {
                i7 = 32;
            }
        } else {
            i7 = 16;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i7 | (configuration2.uiMode & (-49));
        if (gVar != null) {
            R0(configuration2, gVar);
        }
        return configuration2;
    }

    private void c1(int i6, androidx.core.os.g gVar, boolean z6, Configuration configuration) {
        Resources resources = this.f689n.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i6 | (resources.getConfiguration().uiMode & (-49));
        if (gVar != null) {
            R0(configuration2, gVar);
        }
        resources.updateConfiguration(configuration2, null);
        if (Build.VERSION.SDK_INT < 26) {
            androidx.appcompat.app.r.a(resources);
        }
        int i7 = this.X;
        if (i7 != 0) {
            this.f689n.setTheme(i7);
            this.f689n.getTheme().applyStyle(this.X, true);
        }
        if (z6 && (this.f688m instanceof Activity)) {
            Z0(configuration2);
        }
    }

    private ViewGroup d0() {
        ViewGroup viewGroup;
        Context context;
        TypedArray obtainStyledAttributes = this.f689n.obtainStyledAttributes(c.j.f5681y0);
        int i6 = c.j.D0;
        if (obtainStyledAttributes.hasValue(i6)) {
            if (obtainStyledAttributes.getBoolean(c.j.M0, false)) {
                G(1);
            } else if (obtainStyledAttributes.getBoolean(i6, false)) {
                G(108);
            }
            if (obtainStyledAttributes.getBoolean(c.j.E0, false)) {
                G(109);
            }
            if (obtainStyledAttributes.getBoolean(c.j.F0, false)) {
                G(10);
            }
            this.M = obtainStyledAttributes.getBoolean(c.j.f5686z0, false);
            obtainStyledAttributes.recycle();
            k0();
            this.f690o.getDecorView();
            LayoutInflater from = LayoutInflater.from(this.f689n);
            if (!this.N) {
                if (this.M) {
                    viewGroup = (ViewGroup) from.inflate(c.g.f5529f, (ViewGroup) null);
                    this.K = false;
                    this.J = false;
                } else if (this.J) {
                    TypedValue typedValue = new TypedValue();
                    this.f689n.getTheme().resolveAttribute(c.a.f5427d, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        context = new androidx.appcompat.view.b(this.f689n, typedValue.resourceId);
                    } else {
                        context = this.f689n;
                    }
                    viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(c.g.f5539p, (ViewGroup) null);
                    DecorContentParent decorContentParent = (DecorContentParent) viewGroup.findViewById(c.f.f5513p);
                    this.f696u = decorContentParent;
                    decorContentParent.setWindowCallback(u0());
                    if (this.K) {
                        this.f696u.h(109);
                    }
                    if (this.H) {
                        this.f696u.h(2);
                    }
                    if (this.I) {
                        this.f696u.h(5);
                    }
                } else {
                    viewGroup = null;
                }
            } else {
                viewGroup = this.L ? (ViewGroup) from.inflate(c.g.f5538o, (ViewGroup) null) : (ViewGroup) from.inflate(c.g.f5537n, (ViewGroup) null);
            }
            if (viewGroup != null) {
                ViewCompat.C0(viewGroup, new b());
                if (this.f696u == null) {
                    this.F = (TextView) viewGroup.findViewById(c.f.M);
                }
                a1.c(viewGroup);
                ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(c.f.f5499b);
                ViewGroup viewGroup2 = (ViewGroup) this.f690o.findViewById(R.id.content);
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
                this.f690o.setContentView(viewGroup);
                contentFrameLayout.setAttachListener(new c());
                return viewGroup;
            }
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.J + ", windowActionBarOverlay: " + this.K + ", android:windowIsFloating: " + this.M + ", windowActionModeOverlay: " + this.L + ", windowNoTitle: " + this.N + " }");
        }
        obtainStyledAttributes.recycle();
        throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
    }

    private void e1(View view) {
        int c7;
        if ((ViewCompat.M(view) & 8192) != 0) {
            c7 = ContextCompat.c(this.f689n, c.c.f5452b);
        } else {
            c7 = ContextCompat.c(this.f689n, c.c.f5451a);
        }
        view.setBackgroundColor(c7);
    }

    private void j0() {
        if (!this.D) {
            this.E = d0();
            CharSequence t02 = t0();
            if (!TextUtils.isEmpty(t02)) {
                DecorContentParent decorContentParent = this.f696u;
                if (decorContentParent != null) {
                    decorContentParent.setWindowTitle(t02);
                } else if (M0() != null) {
                    M0().v(t02);
                } else {
                    TextView textView = this.F;
                    if (textView != null) {
                        textView.setText(t02);
                    }
                }
            }
            T();
            K0(this.E);
            this.D = true;
            PanelFeatureState s02 = s0(0, false);
            if (!this.U) {
                if (s02 == null || s02.f711j == null) {
                    z0(108);
                }
            }
        }
    }

    private void k0() {
        if (this.f690o == null) {
            Object obj = this.f688m;
            if (obj instanceof Activity) {
                U(((Activity) obj).getWindow());
            }
        }
        if (this.f690o != null) {
        } else {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private static Configuration m0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f6 = configuration.fontScale;
            float f7 = configuration2.fontScale;
            if (f6 != f7) {
                configuration3.fontScale = f7;
            }
            int i6 = configuration.mcc;
            int i7 = configuration2.mcc;
            if (i6 != i7) {
                configuration3.mcc = i7;
            }
            int i8 = configuration.mnc;
            int i9 = configuration2.mnc;
            if (i8 != i9) {
                configuration3.mnc = i9;
            }
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 24) {
                k.a(configuration, configuration2, configuration3);
            } else if (!androidx.core.util.b.a(configuration.locale, configuration2.locale)) {
                configuration3.locale = configuration2.locale;
            }
            int i11 = configuration.touchscreen;
            int i12 = configuration2.touchscreen;
            if (i11 != i12) {
                configuration3.touchscreen = i12;
            }
            int i13 = configuration.keyboard;
            int i14 = configuration2.keyboard;
            if (i13 != i14) {
                configuration3.keyboard = i14;
            }
            int i15 = configuration.keyboardHidden;
            int i16 = configuration2.keyboardHidden;
            if (i15 != i16) {
                configuration3.keyboardHidden = i16;
            }
            int i17 = configuration.navigation;
            int i18 = configuration2.navigation;
            if (i17 != i18) {
                configuration3.navigation = i18;
            }
            int i19 = configuration.navigationHidden;
            int i20 = configuration2.navigationHidden;
            if (i19 != i20) {
                configuration3.navigationHidden = i20;
            }
            int i21 = configuration.orientation;
            int i22 = configuration2.orientation;
            if (i21 != i22) {
                configuration3.orientation = i22;
            }
            int i23 = configuration.screenLayout & 15;
            int i24 = configuration2.screenLayout;
            if (i23 != (i24 & 15)) {
                configuration3.screenLayout |= i24 & 15;
            }
            int i25 = configuration.screenLayout & 192;
            int i26 = configuration2.screenLayout;
            if (i25 != (i26 & 192)) {
                configuration3.screenLayout |= i26 & 192;
            }
            int i27 = configuration.screenLayout & 48;
            int i28 = configuration2.screenLayout;
            if (i27 != (i28 & 48)) {
                configuration3.screenLayout |= i28 & 48;
            }
            int i29 = configuration.screenLayout & 768;
            int i30 = configuration2.screenLayout;
            if (i29 != (i30 & 768)) {
                configuration3.screenLayout |= i30 & 768;
            }
            if (i10 >= 26) {
                l.a(configuration, configuration2, configuration3);
            }
            int i31 = configuration.uiMode & 15;
            int i32 = configuration2.uiMode;
            if (i31 != (i32 & 15)) {
                configuration3.uiMode |= i32 & 15;
            }
            int i33 = configuration.uiMode & 48;
            int i34 = configuration2.uiMode;
            if (i33 != (i34 & 48)) {
                configuration3.uiMode |= i34 & 48;
            }
            int i35 = configuration.screenWidthDp;
            int i36 = configuration2.screenWidthDp;
            if (i35 != i36) {
                configuration3.screenWidthDp = i36;
            }
            int i37 = configuration.screenHeightDp;
            int i38 = configuration2.screenHeightDp;
            if (i37 != i38) {
                configuration3.screenHeightDp = i38;
            }
            int i39 = configuration.smallestScreenWidthDp;
            int i40 = configuration2.smallestScreenWidthDp;
            if (i39 != i40) {
                configuration3.smallestScreenWidthDp = i40;
            }
            i.b(configuration, configuration2, configuration3);
        }
        return configuration3;
    }

    private int o0(Context context) {
        int i6;
        if (!this.Z && (this.f688m instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 29) {
                    i6 = 269221888;
                } else if (i7 >= 24) {
                    i6 = 786432;
                } else {
                    i6 = 0;
                }
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f688m.getClass()), i6);
                if (activityInfo != null) {
                    this.Y = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                this.Y = 0;
            }
        }
        this.Z = true;
        return this.Y;
    }

    private p p0(Context context) {
        if (this.f677b0 == null) {
            this.f677b0 = new o(context);
        }
        return this.f677b0;
    }

    private p q0(Context context) {
        if (this.f676a0 == null) {
            this.f676a0 = new q(u.a(context));
        }
        return this.f676a0;
    }

    private void v0() {
        j0();
        if (this.J && this.f693r == null) {
            Object obj = this.f688m;
            if (obj instanceof Activity) {
                this.f693r = new v((Activity) this.f688m, this.K);
            } else if (obj instanceof Dialog) {
                this.f693r = new v((Dialog) this.f688m);
            }
            ActionBar actionBar = this.f693r;
            if (actionBar != null) {
                actionBar.r(this.f681f0);
            }
        }
    }

    private boolean w0(PanelFeatureState panelFeatureState) {
        View view = panelFeatureState.f710i;
        if (view != null) {
            panelFeatureState.f709h = view;
            return true;
        }
        if (panelFeatureState.f711j == null) {
            return false;
        }
        if (this.f698w == null) {
            this.f698w = new t();
        }
        View view2 = (View) panelFeatureState.a(this.f698w);
        panelFeatureState.f709h = view2;
        if (view2 != null) {
            return true;
        }
        return false;
    }

    private boolean x0(PanelFeatureState panelFeatureState) {
        panelFeatureState.d(n0());
        panelFeatureState.f708g = new s(panelFeatureState.f713l);
        panelFeatureState.f704c = 81;
        return true;
    }

    private boolean y0(PanelFeatureState panelFeatureState) {
        Resources.Theme theme;
        Context context = this.f689n;
        int i6 = panelFeatureState.f702a;
        if ((i6 == 0 || i6 == 108) && this.f696u != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme2 = context.getTheme();
            theme2.resolveAttribute(c.a.f5427d, typedValue, true);
            if (typedValue.resourceId != 0) {
                theme = context.getResources().newTheme();
                theme.setTo(theme2);
                theme.applyStyle(typedValue.resourceId, true);
                theme.resolveAttribute(c.a.f5428e, typedValue, true);
            } else {
                theme2.resolveAttribute(c.a.f5428e, typedValue, true);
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
                androidx.appcompat.view.b bVar = new androidx.appcompat.view.b(context, 0);
                bVar.getTheme().setTo(theme);
                context = bVar;
            }
        }
        MenuBuilder menuBuilder = new MenuBuilder(context);
        menuBuilder.V(this);
        panelFeatureState.c(menuBuilder);
        return true;
    }

    private void z0(int i6) {
        this.f679d0 = (1 << i6) | this.f679d0;
        if (!this.f678c0) {
            ViewCompat.h0(this.f690o.getDecorView(), this.f680e0);
            this.f678c0 = true;
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void A() {
        ActionBar s6 = s();
        if (s6 != null) {
            s6.t(true);
        }
    }

    public boolean A0() {
        return this.C;
    }

    int B0(Context context, int i6) {
        if (i6 == -100) {
            return -1;
        }
        if (i6 != -1) {
            if (i6 != 0) {
                if (i6 != 1 && i6 != 2) {
                    if (i6 == 3) {
                        return p0(context).c();
                    }
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
            } else {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return q0(context).c();
            }
        }
        return i6;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void C() {
        R(true, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean C0() {
        boolean z6 = this.R;
        this.R = false;
        PanelFeatureState s02 = s0(0, false);
        if (s02 != null && s02.f716o) {
            if (!z6) {
                b0(s02, true);
            }
            return true;
        }
        androidx.appcompat.view.ActionMode actionMode = this.f699x;
        if (actionMode != null) {
            actionMode.c();
            return true;
        }
        ActionBar s6 = s();
        if (s6 == null || !s6.g()) {
            return false;
        }
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void D() {
        ActionBar s6 = s();
        if (s6 != null) {
            s6.t(false);
        }
    }

    boolean D0(int i6, KeyEvent keyEvent) {
        boolean z6 = true;
        if (i6 != 4) {
            if (i6 == 82) {
                E0(0, keyEvent);
                return true;
            }
        } else {
            if ((keyEvent.getFlags() & 128) == 0) {
                z6 = false;
            }
            this.R = z6;
        }
        return false;
    }

    boolean F0(int i6, KeyEvent keyEvent) {
        ActionBar s6 = s();
        if (s6 != null && s6.o(i6, keyEvent)) {
            return true;
        }
        PanelFeatureState panelFeatureState = this.Q;
        if (panelFeatureState != null && N0(panelFeatureState, keyEvent.getKeyCode(), keyEvent, 1)) {
            PanelFeatureState panelFeatureState2 = this.Q;
            if (panelFeatureState2 != null) {
                panelFeatureState2.f715n = true;
            }
            return true;
        }
        if (this.Q == null) {
            PanelFeatureState s02 = s0(0, true);
            O0(s02, keyEvent);
            boolean N0 = N0(s02, keyEvent.getKeyCode(), keyEvent, 1);
            s02.f714m = false;
            if (N0) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public boolean G(int i6) {
        int Q0 = Q0(i6);
        if (this.N && Q0 == 108) {
            return false;
        }
        if (this.J && Q0 == 1) {
            this.J = false;
        }
        if (Q0 != 1) {
            if (Q0 != 2) {
                if (Q0 != 5) {
                    if (Q0 != 10) {
                        if (Q0 != 108) {
                            if (Q0 != 109) {
                                return this.f690o.requestFeature(Q0);
                            }
                            X0();
                            this.K = true;
                            return true;
                        }
                        X0();
                        this.J = true;
                        return true;
                    }
                    X0();
                    this.L = true;
                    return true;
                }
                X0();
                this.I = true;
                return true;
            }
            X0();
            this.H = true;
            return true;
        }
        X0();
        this.N = true;
        return true;
    }

    boolean G0(int i6, KeyEvent keyEvent) {
        if (i6 != 4) {
            if (i6 == 82) {
                H0(0, keyEvent);
                return true;
            }
        } else if (C0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void H(int i6) {
        j0();
        ViewGroup viewGroup = (ViewGroup) this.E.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f689n).inflate(i6, viewGroup);
        this.f691p.c(this.f690o.getCallback());
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void I(View view) {
        j0();
        ViewGroup viewGroup = (ViewGroup) this.E.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f691p.c(this.f690o.getCallback());
    }

    void I0(int i6) {
        ActionBar s6;
        if (i6 == 108 && (s6 = s()) != null) {
            s6.h(true);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void J(View view, ViewGroup.LayoutParams layoutParams) {
        j0();
        ViewGroup viewGroup = (ViewGroup) this.E.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f691p.c(this.f690o.getCallback());
    }

    void J0(int i6) {
        if (i6 == 108) {
            ActionBar s6 = s();
            if (s6 != null) {
                s6.h(false);
                return;
            }
            return;
        }
        if (i6 == 0) {
            PanelFeatureState s02 = s0(i6, true);
            if (s02.f716o) {
                b0(s02, false);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void K(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.K(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.f686k0;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.f687l0) != null) {
            m.c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.f687l0 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.f688m;
            if ((obj instanceof Activity) && ((Activity) obj).getWindow() != null) {
                this.f686k0 = m.a((Activity) this.f688m);
                b1();
            }
        }
        this.f686k0 = onBackInvokedDispatcher;
        b1();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void L(Toolbar toolbar) {
        if (!(this.f688m instanceof Activity)) {
            return;
        }
        ActionBar s6 = s();
        if (!(s6 instanceof v)) {
            this.f694s = null;
            if (s6 != null) {
                s6.n();
            }
            this.f693r = null;
            if (toolbar != null) {
                androidx.appcompat.app.s sVar = new androidx.appcompat.app.s(toolbar, t0(), this.f691p);
                this.f693r = sVar;
                this.f691p.e(sVar.f788c);
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.f691p.e(null);
            }
            u();
            return;
        }
        throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void M(int i6) {
        this.X = i6;
    }

    final ActionBar M0() {
        return this.f693r;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void N(CharSequence charSequence) {
        this.f695t = charSequence;
        DecorContentParent decorContentParent = this.f696u;
        if (decorContentParent != null) {
            decorContentParent.setWindowTitle(charSequence);
            return;
        }
        if (M0() != null) {
            M0().v(charSequence);
            return;
        }
        TextView textView = this.F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public androidx.appcompat.view.ActionMode O(ActionMode.Callback callback) {
        AppCompatCallback appCompatCallback;
        if (callback != null) {
            androidx.appcompat.view.ActionMode actionMode = this.f699x;
            if (actionMode != null) {
                actionMode.c();
            }
            h hVar = new h(callback);
            ActionBar s6 = s();
            if (s6 != null) {
                androidx.appcompat.view.ActionMode x6 = s6.x(hVar);
                this.f699x = x6;
                if (x6 != null && (appCompatCallback = this.f692q) != null) {
                    appCompatCallback.onSupportActionModeStarted(x6);
                }
            }
            if (this.f699x == null) {
                this.f699x = W0(hVar);
            }
            b1();
            return this.f699x;
        }
        throw new IllegalArgumentException("ActionMode callback can not be null.");
    }

    void R0(Configuration configuration, androidx.core.os.g gVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            k.d(configuration, gVar);
        } else {
            i.d(configuration, gVar.d(0));
            i.c(configuration, gVar.d(0));
        }
    }

    public boolean S() {
        return Q(true);
    }

    void S0(androidx.core.os.g gVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            k.c(gVar);
        } else {
            Locale.setDefault(gVar.d(0));
        }
    }

    final boolean T0() {
        ViewGroup viewGroup;
        if (this.D && (viewGroup = this.E) != null && ViewCompat.U(viewGroup)) {
            return true;
        }
        return false;
    }

    androidx.core.os.g V(Context context) {
        androidx.core.os.g r6;
        androidx.core.os.g c7;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 33 || (r6 = AppCompatDelegate.r()) == null) {
            return null;
        }
        androidx.core.os.g r02 = r0(context.getApplicationContext().getResources().getConfiguration());
        if (i6 >= 24) {
            c7 = androidx.appcompat.app.q.b(r6, r02);
        } else if (r6.f()) {
            c7 = androidx.core.os.g.e();
        } else {
            c7 = androidx.core.os.g.c(r6.d(0).toString());
        }
        if (c7.f()) {
            return r02;
        }
        return c7;
    }

    boolean V0() {
        if (this.f686k0 == null) {
            return false;
        }
        PanelFeatureState s02 = s0(0, false);
        if ((s02 == null || !s02.f716o) && this.f699x == null) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    androidx.appcompat.view.ActionMode W0(ActionMode.Callback callback) {
        androidx.appcompat.view.ActionMode actionMode;
        Context context;
        androidx.appcompat.view.ActionMode actionMode2;
        AppCompatCallback appCompatCallback;
        i0();
        androidx.appcompat.view.ActionMode actionMode3 = this.f699x;
        if (actionMode3 != null) {
            actionMode3.c();
        }
        if (!(callback instanceof h)) {
            callback = new h(callback);
        }
        AppCompatCallback appCompatCallback2 = this.f692q;
        if (appCompatCallback2 != null && !this.U) {
            try {
                actionMode = appCompatCallback2.onWindowStartingSupportActionMode(callback);
            } catch (AbstractMethodError unused) {
            }
            if (actionMode == null) {
                this.f699x = actionMode;
            } else {
                boolean z6 = true;
                if (this.f700y == null) {
                    if (this.M) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = this.f689n.getTheme();
                        theme.resolveAttribute(c.a.f5427d, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            Resources.Theme newTheme = this.f689n.getResources().newTheme();
                            newTheme.setTo(theme);
                            newTheme.applyStyle(typedValue.resourceId, true);
                            context = new androidx.appcompat.view.b(this.f689n, 0);
                            context.getTheme().setTo(newTheme);
                        } else {
                            context = this.f689n;
                        }
                        this.f700y = new ActionBarContextView(context);
                        PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, c.a.f5429f);
                        this.f701z = popupWindow;
                        androidx.core.widget.h.b(popupWindow, 2);
                        this.f701z.setContentView(this.f700y);
                        this.f701z.setWidth(-1);
                        context.getTheme().resolveAttribute(c.a.f5425b, typedValue, true);
                        this.f700y.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                        this.f701z.setHeight(-2);
                        this.A = new d();
                    } else {
                        ViewStubCompat viewStubCompat = (ViewStubCompat) this.E.findViewById(c.f.f5505h);
                        if (viewStubCompat != null) {
                            viewStubCompat.setLayoutInflater(LayoutInflater.from(n0()));
                            this.f700y = (ActionBarContextView) viewStubCompat.a();
                        }
                    }
                }
                if (this.f700y != null) {
                    i0();
                    this.f700y.k();
                    Context context2 = this.f700y.getContext();
                    ActionBarContextView actionBarContextView = this.f700y;
                    if (this.f701z != null) {
                        z6 = false;
                    }
                    androidx.appcompat.view.c cVar = new androidx.appcompat.view.c(context2, actionBarContextView, callback, z6);
                    if (callback.b(cVar, cVar.e())) {
                        cVar.k();
                        this.f700y.h(cVar);
                        this.f699x = cVar;
                        if (T0()) {
                            this.f700y.setAlpha(0.0f);
                            androidx.core.view.u b7 = ViewCompat.e(this.f700y).b(1.0f);
                            this.B = b7;
                            b7.g(new e());
                        } else {
                            this.f700y.setAlpha(1.0f);
                            this.f700y.setVisibility(0);
                            if (this.f700y.getParent() instanceof View) {
                                ViewCompat.m0((View) this.f700y.getParent());
                            }
                        }
                        if (this.f701z != null) {
                            this.f690o.getDecorView().post(this.A);
                        }
                    } else {
                        this.f699x = null;
                    }
                }
            }
            actionMode2 = this.f699x;
            if (actionMode2 != null && (appCompatCallback = this.f692q) != null) {
                appCompatCallback.onSupportActionModeStarted(actionMode2);
            }
            b1();
            return this.f699x;
        }
        actionMode = null;
        if (actionMode == null) {
        }
        actionMode2 = this.f699x;
        if (actionMode2 != null) {
            appCompatCallback.onSupportActionModeStarted(actionMode2);
        }
        b1();
        return this.f699x;
    }

    void X(int i6, PanelFeatureState panelFeatureState, Menu menu) {
        if (menu == null) {
            if (panelFeatureState == null && i6 >= 0) {
                PanelFeatureState[] panelFeatureStateArr = this.P;
                if (i6 < panelFeatureStateArr.length) {
                    panelFeatureState = panelFeatureStateArr[i6];
                }
            }
            if (panelFeatureState != null) {
                menu = panelFeatureState.f711j;
            }
        }
        if ((panelFeatureState == null || panelFeatureState.f716o) && !this.U) {
            this.f691p.d(this.f690o.getCallback(), i6, menu);
        }
    }

    void Y(MenuBuilder menuBuilder) {
        if (this.O) {
            return;
        }
        this.O = true;
        this.f696u.i();
        Window.Callback u02 = u0();
        if (u02 != null && !this.U) {
            u02.onPanelClosed(108, menuBuilder);
        }
        this.O = false;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    public boolean a(MenuBuilder menuBuilder, MenuItem menuItem) {
        PanelFeatureState l02;
        Window.Callback u02 = u0();
        if (u02 != null && !this.U && (l02 = l0(menuBuilder.F())) != null) {
            return u02.onMenuItemSelected(l02.f702a, menuItem);
        }
        return false;
    }

    void a0(int i6) {
        b0(s0(i6, true), true);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    public void b(MenuBuilder menuBuilder) {
        P0(true);
    }

    void b0(PanelFeatureState panelFeatureState, boolean z6) {
        ViewGroup viewGroup;
        DecorContentParent decorContentParent;
        if (z6 && panelFeatureState.f702a == 0 && (decorContentParent = this.f696u) != null && decorContentParent.b()) {
            Y(panelFeatureState.f711j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f689n.getSystemService("window");
        if (windowManager != null && panelFeatureState.f716o && (viewGroup = panelFeatureState.f708g) != null) {
            windowManager.removeView(viewGroup);
            if (z6) {
                X(panelFeatureState.f702a, panelFeatureState, null);
            }
        }
        panelFeatureState.f714m = false;
        panelFeatureState.f715n = false;
        panelFeatureState.f716o = false;
        panelFeatureState.f709h = null;
        panelFeatureState.f718q = true;
        if (this.Q == panelFeatureState) {
            this.Q = null;
        }
        if (panelFeatureState.f702a == 0) {
            b1();
        }
    }

    void b1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean V0 = V0();
            if (V0 && this.f687l0 == null) {
                this.f687l0 = m.b(this.f686k0, this);
            } else if (!V0 && (onBackInvokedCallback = this.f687l0) != null) {
                m.c(this.f686k0, onBackInvokedCallback);
            }
        }
    }

    final int d1(WindowInsetsCompat windowInsetsCompat, Rect rect) {
        int i6;
        boolean z6;
        int k6;
        int l6;
        boolean z7;
        int i7 = 0;
        if (windowInsetsCompat != null) {
            i6 = windowInsetsCompat.m();
        } else if (rect != null) {
            i6 = rect.top;
        } else {
            i6 = 0;
        }
        ActionBarContextView actionBarContextView = this.f700y;
        if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f700y.getLayoutParams();
            boolean z8 = true;
            if (this.f700y.isShown()) {
                if (this.f682g0 == null) {
                    this.f682g0 = new Rect();
                    this.f683h0 = new Rect();
                }
                Rect rect2 = this.f682g0;
                Rect rect3 = this.f683h0;
                if (windowInsetsCompat == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(windowInsetsCompat.k(), windowInsetsCompat.m(), windowInsetsCompat.l(), windowInsetsCompat.j());
                }
                a1.a(this.E, rect2, rect3);
                int i8 = rect2.top;
                int i9 = rect2.left;
                int i10 = rect2.right;
                WindowInsetsCompat I = ViewCompat.I(this.E);
                if (I == null) {
                    k6 = 0;
                } else {
                    k6 = I.k();
                }
                if (I == null) {
                    l6 = 0;
                } else {
                    l6 = I.l();
                }
                if (marginLayoutParams.topMargin == i8 && marginLayoutParams.leftMargin == i9 && marginLayoutParams.rightMargin == i10) {
                    z7 = false;
                } else {
                    marginLayoutParams.topMargin = i8;
                    marginLayoutParams.leftMargin = i9;
                    marginLayoutParams.rightMargin = i10;
                    z7 = true;
                }
                if (i8 > 0 && this.G == null) {
                    View view = new View(this.f689n);
                    this.G = view;
                    view.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = k6;
                    layoutParams.rightMargin = l6;
                    this.E.addView(this.G, -1, layoutParams);
                } else {
                    View view2 = this.G;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i11 = marginLayoutParams2.height;
                        int i12 = marginLayoutParams.topMargin;
                        if (i11 != i12 || marginLayoutParams2.leftMargin != k6 || marginLayoutParams2.rightMargin != l6) {
                            marginLayoutParams2.height = i12;
                            marginLayoutParams2.leftMargin = k6;
                            marginLayoutParams2.rightMargin = l6;
                            this.G.setLayoutParams(marginLayoutParams2);
                        }
                    }
                }
                View view3 = this.G;
                if (view3 == null) {
                    z8 = false;
                }
                if (z8 && view3.getVisibility() != 0) {
                    e1(this.G);
                }
                if (!this.L && z8) {
                    i6 = 0;
                }
                z6 = z8;
                z8 = z7;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z6 = false;
            } else {
                z6 = false;
                z8 = false;
            }
            if (z8) {
                this.f700y.setLayoutParams(marginLayoutParams);
            }
        } else {
            z6 = false;
        }
        View view4 = this.G;
        if (view4 != null) {
            if (!z6) {
                i7 = 8;
            }
            view4.setVisibility(i7);
        }
        return i6;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void e(View view, ViewGroup.LayoutParams layoutParams) {
        j0();
        ((ViewGroup) this.E.findViewById(R.id.content)).addView(view, layoutParams);
        this.f691p.c(this.f690o.getCallback());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View e0(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z6;
        if (this.f684i0 == null) {
            String string = this.f689n.obtainStyledAttributes(c.j.f5681y0).getString(c.j.C0);
            if (string == null) {
                this.f684i0 = new androidx.appcompat.app.l();
            } else {
                try {
                    this.f684i0 = (androidx.appcompat.app.l) this.f689n.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f684i0 = new androidx.appcompat.app.l();
                }
            }
        }
        boolean z7 = f672n0;
        boolean z8 = false;
        if (z7) {
            if (this.f685j0 == null) {
                this.f685j0 = new androidx.appcompat.app.p();
            }
            if (this.f685j0.a(attributeSet)) {
                z6 = true;
                return this.f684i0.r(view, str, context, attributeSet, z6, z7, true, z0.c());
            }
            if (attributeSet instanceof XmlPullParser) {
                if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    z8 = true;
                }
            } else {
                z8 = U0((ViewParent) view);
            }
        }
        z6 = z8;
        return this.f684i0.r(view, str, context, attributeSet, z6, z7, true, z0.c());
    }

    void f0() {
        MenuBuilder menuBuilder;
        DecorContentParent decorContentParent = this.f696u;
        if (decorContentParent != null) {
            decorContentParent.i();
        }
        if (this.f701z != null) {
            this.f690o.getDecorView().removeCallbacks(this.A);
            if (this.f701z.isShowing()) {
                try {
                    this.f701z.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f701z = null;
        }
        i0();
        PanelFeatureState s02 = s0(0, false);
        if (s02 != null && (menuBuilder = s02.f711j) != null) {
            menuBuilder.close();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public Context g(Context context) {
        Context context2;
        Configuration configuration;
        this.S = true;
        int B0 = B0(context, W());
        if (AppCompatDelegate.v(context)) {
            AppCompatDelegate.P(context);
        }
        androidx.core.os.g V = V(context);
        if (f675q0 && (context instanceof ContextThemeWrapper)) {
            context2 = context;
            try {
                r.a((ContextThemeWrapper) context2, c0(context2, B0, V, null, false));
                return context2;
            } catch (IllegalStateException unused) {
            }
        } else {
            context2 = context;
        }
        if (context2 instanceof androidx.appcompat.view.b) {
            try {
                ((androidx.appcompat.view.b) context2).a(c0(context2, B0, V, null, false));
                return context2;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f674p0) {
            return super.g(context2);
        }
        Configuration configuration2 = new Configuration();
        configuration2.uiMode = -1;
        configuration2.fontScale = 0.0f;
        Configuration configuration3 = i.a(context2, configuration2).getResources().getConfiguration();
        Configuration configuration4 = context2.getResources().getConfiguration();
        configuration3.uiMode = configuration4.uiMode;
        if (!configuration3.equals(configuration4)) {
            configuration = m0(configuration3, configuration4);
        } else {
            configuration = null;
        }
        Configuration c02 = c0(context2, B0, V, configuration, true);
        androidx.appcompat.view.b bVar = new androidx.appcompat.view.b(context2, c.i.f5558c);
        bVar.a(c02);
        try {
            if (context2.getTheme() != null) {
                g.f.a(bVar.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.g(bVar);
    }

    boolean g0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f688m;
        if (((obj instanceof KeyEventDispatcher.Component) || (obj instanceof androidx.appcompat.app.j)) && (decorView = this.f690o.getDecorView()) != null && KeyEventDispatcher.d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f691p.b(this.f690o.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() == 0) {
            return D0(keyCode, keyEvent);
        }
        return G0(keyCode, keyEvent);
    }

    void h0(int i6) {
        PanelFeatureState s02;
        PanelFeatureState s03 = s0(i6, true);
        if (s03.f711j != null) {
            Bundle bundle = new Bundle();
            s03.f711j.T(bundle);
            if (bundle.size() > 0) {
                s03.f720s = bundle;
            }
            s03.f711j.h0();
            s03.f711j.clear();
        }
        s03.f719r = true;
        s03.f718q = true;
        if ((i6 == 108 || i6 == 0) && this.f696u != null && (s02 = s0(0, false)) != null) {
            s02.f714m = false;
            O0(s02, null);
        }
    }

    void i0() {
        androidx.core.view.u uVar = this.B;
        if (uVar != null) {
            uVar.c();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public View j(int i6) {
        j0();
        return this.f690o.findViewById(i6);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public Context l() {
        return this.f689n;
    }

    PanelFeatureState l0(Menu menu) {
        int i6;
        PanelFeatureState[] panelFeatureStateArr = this.P;
        if (panelFeatureStateArr != null) {
            i6 = panelFeatureStateArr.length;
        } else {
            i6 = 0;
        }
        for (int i7 = 0; i7 < i6; i7++) {
            PanelFeatureState panelFeatureState = panelFeatureStateArr[i7];
            if (panelFeatureState != null && panelFeatureState.f711j == menu) {
                return panelFeatureState;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final ActionBarDrawerToggle$Delegate n() {
        return new f();
    }

    final Context n0() {
        Context context;
        ActionBar s6 = s();
        if (s6 != null) {
            context = s6.j();
        } else {
            context = null;
        }
        if (context == null) {
            return this.f689n;
        }
        return context;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public int o() {
        return this.W;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return e0(view, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public MenuInflater q() {
        Context context;
        if (this.f694s == null) {
            v0();
            ActionBar actionBar = this.f693r;
            if (actionBar != null) {
                context = actionBar.j();
            } else {
                context = this.f689n;
            }
            this.f694s = new androidx.appcompat.view.e(context);
        }
        return this.f694s;
    }

    androidx.core.os.g r0(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return k.b(configuration);
        }
        return androidx.core.os.g.c(j.b(configuration.locale));
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public ActionBar s() {
        v0();
        return this.f693r;
    }

    protected PanelFeatureState s0(int i6, boolean z6) {
        PanelFeatureState[] panelFeatureStateArr = this.P;
        if (panelFeatureStateArr == null || panelFeatureStateArr.length <= i6) {
            PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[i6 + 1];
            if (panelFeatureStateArr != null) {
                System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
            }
            this.P = panelFeatureStateArr2;
            panelFeatureStateArr = panelFeatureStateArr2;
        }
        PanelFeatureState panelFeatureState = panelFeatureStateArr[i6];
        if (panelFeatureState == null) {
            PanelFeatureState panelFeatureState2 = new PanelFeatureState(i6);
            panelFeatureStateArr[i6] = panelFeatureState2;
            return panelFeatureState2;
        }
        return panelFeatureState;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void t() {
        LayoutInflater from = LayoutInflater.from(this.f689n);
        if (from.getFactory() == null) {
            androidx.core.view.f.a(from, this);
        } else if (!(from.getFactory2() instanceof AppCompatDelegateImpl)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    final CharSequence t0() {
        Object obj = this.f688m;
        if (obj instanceof Activity) {
            return ((Activity) obj).getTitle();
        }
        return this.f695t;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void u() {
        if (M0() != null && !s().l()) {
            z0(0);
        }
    }

    final Window.Callback u0() {
        return this.f690o.getCallback();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void w(Configuration configuration) {
        ActionBar s6;
        if (this.J && this.D && (s6 = s()) != null) {
            s6.m(configuration);
        }
        androidx.appcompat.widget.j.b().g(this.f689n);
        this.V = new Configuration(this.f689n.getResources().getConfiguration());
        R(false, false);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void x(Bundle bundle) {
        String str;
        this.S = true;
        Q(false);
        k0();
        Object obj = this.f688m;
        if (obj instanceof Activity) {
            try {
                str = androidx.core.app.h.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                ActionBar M0 = M0();
                if (M0 == null) {
                    this.f681f0 = true;
                } else {
                    M0.r(true);
                }
            }
            AppCompatDelegate.d(this);
        }
        this.V = new Configuration(this.f689n.getResources().getConfiguration());
        this.T = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
    @Override // androidx.appcompat.app.AppCompatDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void y() {
        ActionBar actionBar;
        if (this.f688m instanceof Activity) {
            AppCompatDelegate.E(this);
        }
        if (this.f678c0) {
            this.f690o.getDecorView().removeCallbacks(this.f680e0);
        }
        this.U = true;
        if (this.W != -100) {
            Object obj = this.f688m;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f671m0.put(this.f688m.getClass().getName(), Integer.valueOf(this.W));
                actionBar = this.f693r;
                if (actionBar != null) {
                    actionBar.n();
                }
                Z();
            }
        }
        f671m0.remove(this.f688m.getClass().getName());
        actionBar = this.f693r;
        if (actionBar != null) {
        }
        Z();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void z(Bundle bundle) {
        j0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatDelegateImpl(Dialog dialog, AppCompatCallback appCompatCallback) {
        this(dialog.getContext(), dialog.getWindow(), appCompatCallback, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    private AppCompatDelegateImpl(Context context, Window window, AppCompatCallback appCompatCallback, Object obj) {
        androidx.appcompat.app.b Y0;
        this.B = null;
        this.C = true;
        this.W = -100;
        this.f680e0 = new a();
        this.f689n = context;
        this.f692q = appCompatCallback;
        this.f688m = obj;
        if (this.W == -100 && (obj instanceof Dialog) && (Y0 = Y0()) != null) {
            this.W = Y0.getDelegate().o();
        }
        if (this.W == -100) {
            k.g gVar = f671m0;
            Integer num = (Integer) gVar.get(obj.getClass().getName());
            if (num != null) {
                this.W = num.intValue();
                gVar.remove(obj.getClass().getName());
            }
        }
        if (window != null) {
            U(window);
        }
        androidx.appcompat.widget.j.h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class c implements ContentFrameLayout.OnAttachListener {
        c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.OnAttachListener
        public void onDetachedFromWindow() {
            AppCompatDelegateImpl.this.f0();
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.OnAttachListener
        public void a() {
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void B(Bundle bundle) {
    }

    void K0(ViewGroup viewGroup) {
    }
}
