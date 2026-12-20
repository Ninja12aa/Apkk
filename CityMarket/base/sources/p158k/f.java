package p158k;

import A0.h;
import android.app.LocaleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import p079f.l;

/* JADX INFO: compiled from: AppCompatDelegate.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f30818a = new c(new d());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f30819b = -100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h f30820c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h f30821d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Boolean f30822e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f30823f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p080f0.b<WeakReference<f>> f30824g = new p080f0.b<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f30825h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object f30826i = new Object();

    /* JADX INFO: compiled from: AppCompatDelegate.java */
    public static class a {
        private a() {
        }

        public static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegate.java */
    public static class b {
        private b() {
        }

        public static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        public static void b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegate.java */
    public static class c implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f30827a = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayDeque f30828b = new ArrayDeque();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Executor f30829c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Runnable f30830d;

        public c(Executor executor) {
            this.f30829c = executor;
        }

        public final void a() {
            synchronized (this.f30827a) {
                try {
                    Runnable runnable = (Runnable) this.f30828b.poll();
                    this.f30830d = runnable;
                    if (runnable != null) {
                        this.f30829c.execute(runnable);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            synchronized (this.f30827a) {
                try {
                    this.f30828b.add(new l(2, this, runnable));
                    if (this.f30830d == null) {
                        a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegate.java */
    public static class d implements Executor {
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            new Thread(runnable).start();
        }
    }

    public static boolean m(Context context) {
        if (f30822e == null) {
            try {
                int i10 = p.f30941a;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) p.class), p.a.a() | 128).metaData;
                if (bundle != null) {
                    f30822e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f30822e = Boolean.FALSE;
            }
        }
        return f30822e.booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void u(@NonNull g gVar) {
        synchronized (f30825h) {
            try {
                p080f0.b<WeakReference<f>> bVar = f30824g;
                bVar.getClass();
                f0.b.a aVar = new f0.b.a();
                while (aVar.hasNext()) {
                    f fVar = (f) ((WeakReference) aVar.next()).get();
                    if (fVar == gVar || fVar == null) {
                        aVar.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void A(Toolbar toolbar);

    public void B(int i10) {
    }

    public abstract void C(CharSequence charSequence);

    public abstract p221o.b D(@NonNull o.b.a aVar);

    public abstract void c(View view, ViewGroup.LayoutParams layoutParams);

    @NonNull
    public Context d(@NonNull Context context) {
        return context;
    }

    public abstract <T extends View> T e(int i10);

    public Context f() {
        return null;
    }

    public abstract g.b g();

    public int h() {
        return -100;
    }

    public abstract MenuInflater i();

    public abstract p158k.a j();

    public abstract void k();

    public abstract void l();

    public abstract void n(Configuration configuration);

    public abstract void o();

    public abstract void p();

    public abstract void q();

    public abstract void r();

    public abstract void s();

    public abstract void t();

    public abstract boolean v(int i10);

    public abstract void w(int i10);

    public abstract void x(View view);

    public abstract void y(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void z(int i10);
}
