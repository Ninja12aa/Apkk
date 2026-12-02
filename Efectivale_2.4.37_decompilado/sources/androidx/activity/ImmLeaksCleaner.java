package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.RequiresApi;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.e;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@RequiresApi
/* loaded from: classes.dex */
final class ImmLeaksCleaner implements LifecycleEventObserver {

    /* renamed from: e, reason: collision with root package name */
    private static int f504e;

    /* renamed from: f, reason: collision with root package name */
    private static Field f505f;

    /* renamed from: g, reason: collision with root package name */
    private static Field f506g;

    /* renamed from: h, reason: collision with root package name */
    private static Field f507h;

    /* renamed from: b, reason: collision with root package name */
    private Activity f508b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ImmLeaksCleaner(Activity activity) {
        this.f508b = activity;
    }

    private static void e() {
        try {
            f504e = 2;
            Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
            f506g = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
            f507h = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
            f505f = declaredField3;
            declaredField3.setAccessible(true);
            f504e = 1;
        } catch (NoSuchFieldException unused) {
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void c(LifecycleOwner lifecycleOwner, e.a aVar) {
        if (aVar == e.a.ON_DESTROY) {
            if (f504e == 0) {
                e();
            }
            if (f504e == 1) {
                InputMethodManager inputMethodManager = (InputMethodManager) this.f508b.getSystemService("input_method");
                try {
                    Object obj = f505f.get(inputMethodManager);
                    if (obj != null) {
                        synchronized (obj) {
                            try {
                                try {
                                    try {
                                        View view = (View) f506g.get(inputMethodManager);
                                        if (view == null) {
                                            return;
                                        }
                                        if (view.isAttachedToWindow()) {
                                            return;
                                        }
                                        try {
                                            f507h.set(inputMethodManager, null);
                                            inputMethodManager.isActive();
                                        } catch (IllegalAccessException unused) {
                                        }
                                    } catch (ClassCastException unused2) {
                                    }
                                } catch (IllegalAccessException unused3) {
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (IllegalAccessException unused4) {
                }
            }
        }
    }
}
