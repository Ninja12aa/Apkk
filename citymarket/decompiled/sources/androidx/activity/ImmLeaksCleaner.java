package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.i;
import androidx.lifecycle.o;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
final class ImmLeaksCleaner implements androidx.lifecycle.m {

    /* renamed from: b, reason: collision with root package name */
    private static int f892b;

    /* renamed from: c, reason: collision with root package name */
    private static Field f893c;

    /* renamed from: d, reason: collision with root package name */
    private static Field f894d;

    /* renamed from: e, reason: collision with root package name */
    private static Field f895e;

    /* renamed from: a, reason: collision with root package name */
    private Activity f896a;

    ImmLeaksCleaner(Activity activity) {
        this.f896a = activity;
    }

    private static void h() {
        try {
            f892b = 2;
            Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
            f894d = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
            f895e = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
            f893c = declaredField3;
            declaredField3.setAccessible(true);
            f892b = 1;
        } catch (NoSuchFieldException unused) {
        }
    }

    @Override // androidx.lifecycle.m
    public void c(o oVar, i.a aVar) {
        if (aVar != i.a.ON_DESTROY) {
            return;
        }
        if (f892b == 0) {
            h();
        }
        if (f892b == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f896a.getSystemService("input_method");
            try {
                Object obj = f893c.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            try {
                                View view = (View) f894d.get(inputMethodManager);
                                if (view == null) {
                                    return;
                                }
                                if (view.isAttachedToWindow()) {
                                    return;
                                }
                                try {
                                    f895e.set(inputMethodManager, null);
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
            } catch (IllegalAccessException unused4) {
            }
        }
    }
}
