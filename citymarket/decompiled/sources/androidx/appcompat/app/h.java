package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.b;
import androidx.appcompat.app.d0;
import androidx.appcompat.view.b;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    static d0.a f1070a = new d0.a(new d0.b());

    /* renamed from: b, reason: collision with root package name */
    private static int f1071b = -100;

    /* renamed from: c, reason: collision with root package name */
    private static androidx.core.os.i f1072c = null;

    /* renamed from: d, reason: collision with root package name */
    private static androidx.core.os.i f1073d = null;

    /* renamed from: e, reason: collision with root package name */
    private static Boolean f1074e = null;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f1075f = false;

    /* renamed from: g, reason: collision with root package name */
    private static final androidx.collection.b f1076g = new androidx.collection.b();

    /* renamed from: h, reason: collision with root package name */
    private static final Object f1077h = new Object();

    /* renamed from: i, reason: collision with root package name */
    private static final Object f1078i = new Object();

    static class a {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    static class b {
        static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        static void b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    h() {
    }

    static boolean A(Context context) {
        if (f1074e == null) {
            try {
                Bundle bundle = b0.a(context).metaData;
                if (bundle != null) {
                    f1074e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f1074e = Boolean.FALSE;
            }
        }
        return f1074e.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void C(Context context) {
        d0.c(context);
        f1075f = true;
    }

    static void L(h hVar) {
        synchronized (f1077h) {
            M(hVar);
        }
    }

    private static void M(h hVar) {
        synchronized (f1077h) {
            try {
                Iterator it = f1076g.iterator();
                while (it.hasNext()) {
                    h hVar2 = (h) ((WeakReference) it.next()).get();
                    if (hVar2 == hVar || hVar2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void O(androidx.core.os.i iVar) {
        Objects.requireNonNull(iVar);
        if (androidx.core.os.a.d()) {
            Object t10 = t();
            if (t10 != null) {
                b.b(t10, a.a(iVar.i()));
                return;
            }
            return;
        }
        if (iVar.equals(f1072c)) {
            return;
        }
        synchronized (f1077h) {
            f1072c = iVar;
            h();
        }
    }

    public static void S(int i10) {
        if (i10 != -1 && i10 != 0 && i10 != 1 && i10 != 2 && i10 != 3) {
            Log.d("AppCompatDelegate", "setDefaultNightMode() called with an unknown mode");
        } else if (f1071b != i10) {
            f1071b = i10;
            g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void Y(final Context context) {
        if (A(context)) {
            if (androidx.core.os.a.d()) {
                if (f1075f) {
                    return;
                }
                f1070a.execute(new Runnable() { // from class: androidx.appcompat.app.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        h.C(context);
                    }
                });
                return;
            }
            synchronized (f1078i) {
                try {
                    androidx.core.os.i iVar = f1072c;
                    if (iVar == null) {
                        if (f1073d == null) {
                            f1073d = androidx.core.os.i.c(d0.b(context));
                        }
                        if (f1073d.g()) {
                        } else {
                            f1072c = f1073d;
                        }
                    } else if (!iVar.equals(f1073d)) {
                        androidx.core.os.i iVar2 = f1072c;
                        f1073d = iVar2;
                        d0.a(context, iVar2.i());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    static void c(h hVar) {
        synchronized (f1077h) {
            M(hVar);
            f1076g.add(new WeakReference(hVar));
        }
    }

    private static void g() {
        synchronized (f1077h) {
            try {
                Iterator it = f1076g.iterator();
                while (it.hasNext()) {
                    h hVar = (h) ((WeakReference) it.next()).get();
                    if (hVar != null) {
                        hVar.f();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void h() {
        Iterator it = f1076g.iterator();
        while (it.hasNext()) {
            h hVar = (h) ((WeakReference) it.next()).get();
            if (hVar != null) {
                hVar.e();
            }
        }
    }

    public static h l(Activity activity, e eVar) {
        return new i(activity, eVar);
    }

    public static h m(Dialog dialog, e eVar) {
        return new i(dialog, eVar);
    }

    public static androidx.core.os.i o() {
        if (androidx.core.os.a.d()) {
            Object t10 = t();
            if (t10 != null) {
                return androidx.core.os.i.j(b.a(t10));
            }
        } else {
            androidx.core.os.i iVar = f1072c;
            if (iVar != null) {
                return iVar;
            }
        }
        return androidx.core.os.i.f();
    }

    public static int q() {
        return f1071b;
    }

    static Object t() {
        Context p10;
        Iterator it = f1076g.iterator();
        while (it.hasNext()) {
            h hVar = (h) ((WeakReference) it.next()).get();
            if (hVar != null && (p10 = hVar.p()) != null) {
                return p10.getSystemService("locale");
            }
        }
        return null;
    }

    static androidx.core.os.i v() {
        return f1072c;
    }

    static androidx.core.os.i w() {
        return f1073d;
    }

    public abstract void D(Configuration configuration);

    public abstract void E(Bundle bundle);

    public abstract void F();

    public abstract void G(Bundle bundle);

    public abstract void H();

    public abstract void I(Bundle bundle);

    public abstract void J();

    public abstract void K();

    public abstract boolean N(int i10);

    public abstract void P(int i10);

    public abstract void Q(View view);

    public abstract void R(View view, ViewGroup.LayoutParams layoutParams);

    public void T(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    public abstract void U(Toolbar toolbar);

    public abstract void V(int i10);

    public abstract void W(CharSequence charSequence);

    public abstract androidx.appcompat.view.b X(b.a aVar);

    public abstract void d(View view, ViewGroup.LayoutParams layoutParams);

    abstract boolean e();

    public abstract boolean f();

    void i(final Context context) {
        f1070a.execute(new Runnable() { // from class: androidx.appcompat.app.g
            @Override // java.lang.Runnable
            public final void run() {
                h.Y(context);
            }
        });
    }

    public void j(Context context) {
    }

    public Context k(Context context) {
        j(context);
        return context;
    }

    public abstract View n(int i10);

    public abstract Context p();

    public abstract b.InterfaceC0011b r();

    public abstract int s();

    public abstract MenuInflater u();

    public abstract androidx.appcompat.app.a x();

    public abstract void y();

    public abstract void z();
}
