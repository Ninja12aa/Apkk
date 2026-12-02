package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.LocaleList;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.DoNotInline;
import androidx.annotation.RestrictTo;
import androidx.appcompat.app.o;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.widget.Toolbar;
import androidx.core.os.BuildCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class AppCompatDelegate {

    /* renamed from: b, reason: collision with root package name */
    static o.a f662b = new o.a(new o.b());

    /* renamed from: e, reason: collision with root package name */
    private static int f663e = -100;

    /* renamed from: f, reason: collision with root package name */
    private static androidx.core.os.g f664f = null;

    /* renamed from: g, reason: collision with root package name */
    private static androidx.core.os.g f665g = null;

    /* renamed from: h, reason: collision with root package name */
    private static Boolean f666h = null;

    /* renamed from: i, reason: collision with root package name */
    private static boolean f667i = false;

    /* renamed from: j, reason: collision with root package name */
    private static final k.b f668j = new k.b();

    /* renamed from: k, reason: collision with root package name */
    private static final Object f669k = new Object();

    /* renamed from: l, reason: collision with root package name */
    private static final Object f670l = new Object();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface NightMode {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {
        /* JADX INFO: Access modifiers changed from: package-private */
        @DoNotInline
        public static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {
        @DoNotInline
        static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @DoNotInline
        public static void b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void E(AppCompatDelegate appCompatDelegate) {
        synchronized (f669k) {
            F(appCompatDelegate);
        }
    }

    private static void F(AppCompatDelegate appCompatDelegate) {
        synchronized (f669k) {
            try {
                Iterator it = f668j.iterator();
                while (it.hasNext()) {
                    AppCompatDelegate appCompatDelegate2 = (AppCompatDelegate) ((WeakReference) it.next()).get();
                    if (appCompatDelegate2 == appCompatDelegate || appCompatDelegate2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void P(final Context context) {
        if (v(context)) {
            if (BuildCompat.d()) {
                if (!f667i) {
                    f662b.execute(new Runnable() { // from class: androidx.appcompat.app.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            AppCompatDelegate.c(context);
                        }
                    });
                    return;
                }
                return;
            }
            synchronized (f670l) {
                try {
                    androidx.core.os.g gVar = f664f;
                    if (gVar == null) {
                        if (f665g == null) {
                            f665g = androidx.core.os.g.c(o.b(context));
                        }
                        if (f665g.f()) {
                        } else {
                            f664f = f665g;
                        }
                    } else if (!gVar.equals(f665g)) {
                        androidx.core.os.g gVar2 = f664f;
                        f665g = gVar2;
                        o.a(context, gVar2.h());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static /* synthetic */ void c(Context context) {
        o.c(context);
        f667i = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(AppCompatDelegate appCompatDelegate) {
        synchronized (f669k) {
            F(appCompatDelegate);
            f668j.add(new WeakReference(appCompatDelegate));
        }
    }

    public static AppCompatDelegate h(Activity activity, AppCompatCallback appCompatCallback) {
        return new AppCompatDelegateImpl(activity, appCompatCallback);
    }

    public static AppCompatDelegate i(Dialog dialog, AppCompatCallback appCompatCallback) {
        return new AppCompatDelegateImpl(dialog, appCompatCallback);
    }

    public static androidx.core.os.g k() {
        if (BuildCompat.d()) {
            Object p6 = p();
            if (p6 != null) {
                return androidx.core.os.g.i(b.a(p6));
            }
        } else {
            androidx.core.os.g gVar = f664f;
            if (gVar != null) {
                return gVar;
            }
        }
        return androidx.core.os.g.e();
    }

    public static int m() {
        return f663e;
    }

    static Object p() {
        Context l6;
        Iterator it = f668j.iterator();
        while (it.hasNext()) {
            AppCompatDelegate appCompatDelegate = (AppCompatDelegate) ((WeakReference) it.next()).get();
            if (appCompatDelegate != null && (l6 = appCompatDelegate.l()) != null) {
                return l6.getSystemService("locale");
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static androidx.core.os.g r() {
        return f664f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean v(Context context) {
        if (f666h == null) {
            try {
                Bundle bundle = m.a(context).metaData;
                if (bundle != null) {
                    f666h = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                f666h = Boolean.FALSE;
            }
        }
        return f666h.booleanValue();
    }

    public abstract void A();

    public abstract void B(Bundle bundle);

    public abstract void C();

    public abstract void D();

    public abstract boolean G(int i6);

    public abstract void H(int i6);

    public abstract void I(View view);

    public abstract void J(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void L(Toolbar toolbar);

    public abstract void M(int i6);

    public abstract void N(CharSequence charSequence);

    public abstract ActionMode O(ActionMode.Callback callback);

    public abstract void e(View view, ViewGroup.LayoutParams layoutParams);

    public Context g(Context context) {
        f(context);
        return context;
    }

    public abstract View j(int i6);

    public abstract Context l();

    public abstract ActionBarDrawerToggle$Delegate n();

    public abstract int o();

    public abstract MenuInflater q();

    public abstract ActionBar s();

    public abstract void t();

    public abstract void u();

    public abstract void w(Configuration configuration);

    public abstract void x(Bundle bundle);

    public abstract void y();

    public abstract void z(Bundle bundle);

    public void K(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    public void f(Context context) {
    }
}
