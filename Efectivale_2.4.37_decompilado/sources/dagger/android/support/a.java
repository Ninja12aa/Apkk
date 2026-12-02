package dagger.android.support;

import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import dagger.android.AndroidInjector;
import dagger.android.HasAndroidInjector;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a {
    /* JADX WARN: Multi-variable type inference failed */
    private static HasAndroidInjector a(Fragment fragment) {
        Fragment fragment2 = fragment;
        do {
            fragment2 = fragment2.getParentFragment();
            if (fragment2 == 0) {
                q activity = fragment.getActivity();
                if (activity instanceof HasAndroidInjector) {
                    return (HasAndroidInjector) activity;
                }
                if (activity.getApplication() instanceof HasAndroidInjector) {
                    return (HasAndroidInjector) activity.getApplication();
                }
                throw new IllegalArgumentException(String.format("No injector was found for %s", fragment.getClass().getCanonicalName()));
            }
        } while (!(fragment2 instanceof HasAndroidInjector));
        return (HasAndroidInjector) fragment2;
    }

    public static void b(Fragment fragment) {
        dagger.internal.c.c(fragment, "fragment");
        HasAndroidInjector a7 = a(fragment);
        if (Log.isLoggable("dagger.android.support", 3)) {
            String.format("An injector for %s was found in %s", fragment.getClass().getCanonicalName(), a7.getClass().getCanonicalName());
        }
        c(fragment, a7);
    }

    private static void c(Object obj, HasAndroidInjector hasAndroidInjector) {
        AndroidInjector a7 = hasAndroidInjector.a();
        dagger.internal.c.d(a7, "%s.androidInjector() returned null", hasAndroidInjector.getClass());
        a7.a(obj);
    }
}
