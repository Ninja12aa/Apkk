package com.onesignal;

import android.R;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import com.onesignal.a;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
abstract class s3 {

    /* renamed from: a, reason: collision with root package name */
    private static final int f25583a = b(24);

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f25584a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f25585b;

        /* renamed from: com.onesignal.s3$a$a, reason: collision with other inner class name */
        class C0179a extends a.b {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.onesignal.a f25586a;

            C0179a(com.onesignal.a aVar) {
                this.f25586a = aVar;
            }

            @Override // com.onesignal.a.b
            void a(Activity activity) {
                this.f25586a.q(a.this.f25584a);
                if (s3.k(activity)) {
                    a.this.f25585b.run();
                } else {
                    s3.a(activity, a.this.f25585b);
                }
            }
        }

        a(String str, Runnable runnable) {
            this.f25584a = str;
            this.f25585b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.onesignal.a b10 = b.b();
            if (b10 != null) {
                b10.b(this.f25584a, new C0179a(b10));
            }
        }
    }

    static void a(Activity activity, Runnable runnable) {
        activity.getWindow().getDecorView().post(new a("decorViewReady:" + runnable, runnable));
    }

    static int b(int i10) {
        return (int) (i10 * Resources.getSystem().getDisplayMetrics().density);
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x003b, code lost:
    
        r4 = r4.getWindowManager().getDefaultDisplay().getCutout();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static int[] c(Activity activity) {
        float f10;
        float f11;
        DisplayCutout cutout;
        int safeInsetRight;
        int safeInsetLeft;
        Rect i10 = i(activity);
        View findViewById = activity.getWindow().findViewById(R.id.content);
        float top = (i10.top - findViewById.getTop()) / Resources.getSystem().getDisplayMetrics().density;
        float bottom = (findViewById.getBottom() - i10.bottom) / Resources.getSystem().getDisplayMetrics().density;
        if (Build.VERSION.SDK_INT != 29 || cutout == null) {
            f10 = 0.0f;
            f11 = 0.0f;
        } else {
            safeInsetRight = cutout.getSafeInsetRight();
            f10 = safeInsetRight / Resources.getSystem().getDisplayMetrics().density;
            safeInsetLeft = cutout.getSafeInsetLeft();
            f11 = safeInsetLeft / Resources.getSystem().getDisplayMetrics().density;
        }
        return new int[]{Math.round(top), Math.round(bottom), Math.round(f10), Math.round(f11)};
    }

    private static int d(Activity activity) {
        Point point = new Point();
        activity.getWindowManager().getDefaultDisplay().getSize(point);
        return point.y;
    }

    static int e(Activity activity) {
        return Build.VERSION.SDK_INT >= 23 ? activity.getWindow().getDecorView().getWidth() : j(activity);
    }

    static int f(Activity activity) {
        return Build.VERSION.SDK_INT >= 23 ? g(activity) : h(activity);
    }

    private static int g(Activity activity) {
        WindowInsets rootWindowInsets;
        View decorView = activity.getWindow().getDecorView();
        rootWindowInsets = decorView.getRootWindowInsets();
        int height = decorView.getHeight();
        return rootWindowInsets == null ? height : (height - rootWindowInsets.getStableInsetBottom()) - rootWindowInsets.getStableInsetTop();
    }

    private static int h(Activity activity) {
        return activity.getResources().getConfiguration().orientation == 2 ? i(activity).height() : d(activity);
    }

    private static Rect i(Activity activity) {
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        return rect;
    }

    static int j(Activity activity) {
        return i(activity).width();
    }

    static boolean k(Activity activity) {
        WindowInsets rootWindowInsets;
        boolean z10 = activity.getWindow().getDecorView().getApplicationWindowToken() != null;
        if (Build.VERSION.SDK_INT < 23) {
            return z10;
        }
        rootWindowInsets = activity.getWindow().getDecorView().getRootWindowInsets();
        return z10 && (rootWindowInsets != null);
    }

    static boolean l(WeakReference weakReference) {
        View view;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Rect rect = new Rect();
        if (weakReference.get() != null) {
            Window window = ((Activity) weakReference.get()).getWindow();
            view = window.getDecorView();
            view.getWindowVisibleDisplayFrame(rect);
            window.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        } else {
            view = null;
        }
        return view != null && displayMetrics.heightPixels - rect.bottom > f25583a;
    }
}
