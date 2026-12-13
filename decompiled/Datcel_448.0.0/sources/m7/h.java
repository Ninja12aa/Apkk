package m7;

import android.app.Activity;
import android.app.Application;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.InterfaceC0408t;
import l0.AbstractActivityC0918A;

/* loaded from: classes.dex */
public final class h implements Application.ActivityLifecycleCallbacks, DefaultLifecycleObserver {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractActivityC0918A f14296a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f14297b;

    public h(i iVar, AbstractActivityC0918A abstractActivityC0918A) {
        this.f14297b = iVar;
        this.f14296a = abstractActivityC0918A;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void b(InterfaceC0408t interfaceC0408t) {
        onActivityDestroyed(this.f14296a);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void g(InterfaceC0408t interfaceC0408t) {
        onActivityStopped(this.f14296a);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.f14296a != activity || activity.getApplicationContext() == null) {
            return;
        }
        ((Application) activity.getApplicationContext()).unregisterActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        if (this.f14296a == activity) {
            g gVar = (g) this.f14297b.f14299b.f15290c;
            synchronized (gVar.f14295y) {
                try {
                    p2.b bVar = gVar.f14294x;
                    if (bVar == null) {
                        return;
                    }
                    p pVar = (p) bVar.f14912b;
                    C0995a c0995a = gVar.f14287d;
                    int i9 = pVar != null ? 1 : 2;
                    c0995a.getClass();
                    int d4 = B.j.d(i9);
                    if (d4 == 0) {
                        c0995a.f14271a.getSharedPreferences("flutter_image_picker_shared_preference", 0).edit().putString("flutter_image_picker_type", "image").apply();
                    } else if (d4 == 1) {
                        c0995a.f14271a.getSharedPreferences("flutter_image_picker_shared_preference", 0).edit().putString("flutter_image_picker_type", "video").apply();
                    }
                    if (pVar != null) {
                        SharedPreferences.Editor edit = gVar.f14287d.f14271a.getSharedPreferences("flutter_image_picker_shared_preference", 0).edit();
                        Double d7 = pVar.f14315a;
                        if (d7 != null) {
                            edit.putLong("flutter_image_picker_max_width", Double.doubleToRawLongBits(d7.doubleValue()));
                        }
                        Double d9 = pVar.f14316b;
                        if (d9 != null) {
                            edit.putLong("flutter_image_picker_max_height", Double.doubleToRawLongBits(d9.doubleValue()));
                        }
                        edit.putInt("flutter_image_picker_image_quality", pVar.f14317c.intValue());
                        edit.apply();
                    }
                    Uri uri = gVar.f14293w;
                    if (uri != null) {
                        gVar.f14287d.f14271a.getSharedPreferences("flutter_image_picker_shared_preference", 0).edit().putString("flutter_image_picker_pending_image_uri", uri.getPath()).apply();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void a(InterfaceC0408t interfaceC0408t) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void c(InterfaceC0408t interfaceC0408t) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void e(InterfaceC0408t interfaceC0408t) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void f(InterfaceC0408t interfaceC0408t) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
