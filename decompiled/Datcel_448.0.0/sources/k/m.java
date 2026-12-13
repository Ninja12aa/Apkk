package k;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import x.C1423a;
import x.C1428f;

/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final ExecutorC0901k f13571a = new ExecutorC0901k(new ExecutorC0902l());

    /* renamed from: b, reason: collision with root package name */
    public static final int f13572b = -100;

    /* renamed from: c, reason: collision with root package name */
    public static Q.d f13573c = null;

    /* renamed from: d, reason: collision with root package name */
    public static Q.d f13574d = null;

    /* renamed from: e, reason: collision with root package name */
    public static Boolean f13575e = null;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f13576f = false;

    /* renamed from: t, reason: collision with root package name */
    public static final C1428f f13577t = new C1428f(0);

    /* renamed from: u, reason: collision with root package name */
    public static final Object f13578u = new Object();

    /* renamed from: v, reason: collision with root package name */
    public static final Object f13579v = new Object();

    public static boolean b(Context context) {
        if (f13575e == null) {
            try {
                int i9 = AbstractServiceC0885E.f13479a;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) AbstractServiceC0885E.class), AbstractC0884D.a() | 128).metaData;
                if (bundle != null) {
                    f13575e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f13575e = Boolean.FALSE;
            }
        }
        return f13575e.booleanValue();
    }

    public static void f(x xVar) {
        synchronized (f13578u) {
            try {
                C1428f c1428f = f13577t;
                c1428f.getClass();
                C1423a c1423a = new C1423a(c1428f);
                while (c1423a.hasNext()) {
                    m mVar = (m) ((WeakReference) c1423a.next()).get();
                    if (mVar == xVar || mVar == null) {
                        c1423a.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void a();

    public abstract void d();

    public abstract void e();

    public abstract boolean h(int i9);

    public abstract void i(int i9);

    public abstract void j(View view);

    public abstract void k(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void l(CharSequence charSequence);
}
