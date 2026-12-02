package androidx.core.app;

import android.app.Activity;
import android.app.SharedElementCallback;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.DoNotInline;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.os.BuildCompat;
import java.util.Arrays;
import java.util.HashSet;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class ActivityCompat extends ContextCompat {

    /* renamed from: c, reason: collision with root package name */
    private static PermissionCompatDelegate f2560c;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnRequestPermissionsResultCallback {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface PermissionCompatDelegate {
        boolean a(Activity activity, String[] strArr, int i6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @RestrictTo
    /* loaded from: classes.dex */
    public interface RequestPermissionsRequestCodeValidator {
        void validateRequestPermissionsRequestCode(int i6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class a {
        @DoNotInline
        static void a(Activity activity) {
            activity.finishAffinity();
        }

        @DoNotInline
        static void b(Activity activity, Intent intent, int i6, Bundle bundle) {
            activity.startActivityForResult(intent, i6, bundle);
        }

        @DoNotInline
        static void c(Activity activity, IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9, Bundle bundle) {
            activity.startIntentSenderForResult(intentSender, i6, intent, i7, i8, i9, bundle);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class b {
        @DoNotInline
        static void a(Activity activity) {
            activity.finishAfterTransition();
        }

        @DoNotInline
        static void b(Activity activity) {
            activity.postponeEnterTransition();
        }

        @DoNotInline
        static void c(Activity activity, android.app.SharedElementCallback sharedElementCallback) {
            activity.setEnterSharedElementCallback(sharedElementCallback);
        }

        @DoNotInline
        static void d(Activity activity, android.app.SharedElementCallback sharedElementCallback) {
            activity.setExitSharedElementCallback(sharedElementCallback);
        }

        @DoNotInline
        static void e(Activity activity) {
            activity.startPostponedEnterTransition();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class c {
        @DoNotInline
        static void a(Object obj) {
            ((SharedElementCallback.OnSharedElementsReadyListener) obj).onSharedElementsReady();
        }

        @DoNotInline
        static void b(Activity activity, String[] strArr, int i6) {
            activity.requestPermissions(strArr, i6);
        }

        @DoNotInline
        static boolean c(Activity activity, String str) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
    }

    public static /* synthetic */ void m(Activity activity) {
        if (!activity.isFinishing() && !androidx.core.app.c.i(activity)) {
            activity.recreate();
        }
    }

    public static void n(Activity activity) {
        a.a(activity);
    }

    public static void o(Activity activity) {
        b.a(activity);
    }

    public static void p(Activity activity) {
        b.b(activity);
    }

    public static void q(final Activity activity) {
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
        } else {
            new Handler(activity.getMainLooper()).post(new Runnable() { // from class: androidx.core.app.a
                @Override // java.lang.Runnable
                public final void run() {
                    ActivityCompat.m(activity);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void r(Activity activity, String[] strArr, int i6) {
        String[] strArr2;
        PermissionCompatDelegate permissionCompatDelegate = f2560c;
        if (permissionCompatDelegate == null || !permissionCompatDelegate.a(activity, strArr, i6)) {
            HashSet hashSet = new HashSet();
            for (int i7 = 0; i7 < strArr.length; i7++) {
                if (!TextUtils.isEmpty(strArr[i7])) {
                    if (!BuildCompat.d() && TextUtils.equals(strArr[i7], "android.permission.POST_NOTIFICATIONS")) {
                        hashSet.add(Integer.valueOf(i7));
                    }
                } else {
                    throw new IllegalArgumentException("Permission request for permissions " + Arrays.toString(strArr) + " must not contain null or empty values");
                }
            }
            int size = hashSet.size();
            if (size > 0) {
                strArr2 = new String[strArr.length - size];
            } else {
                strArr2 = strArr;
            }
            if (size > 0) {
                if (size == strArr.length) {
                    return;
                }
                int i8 = 0;
                for (int i9 = 0; i9 < strArr.length; i9++) {
                    if (!hashSet.contains(Integer.valueOf(i9))) {
                        strArr2[i8] = strArr[i9];
                        i8++;
                    }
                }
            }
            if (activity instanceof RequestPermissionsRequestCodeValidator) {
                ((RequestPermissionsRequestCodeValidator) activity).validateRequestPermissionsRequestCode(i6);
            }
            c.b(activity, strArr, i6);
        }
    }

    public static void s(Activity activity, SharedElementCallback sharedElementCallback) {
        b.c(activity, null);
    }

    public static void t(Activity activity, SharedElementCallback sharedElementCallback) {
        b.d(activity, null);
    }

    public static boolean u(Activity activity, String str) {
        if (!BuildCompat.d() && TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return false;
        }
        return c.c(activity, str);
    }

    public static void v(Activity activity, Intent intent, int i6, Bundle bundle) {
        a.b(activity, intent, i6, bundle);
    }

    public static void w(Activity activity, IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9, Bundle bundle) {
        a.c(activity, intentSender, i6, intent, i7, i8, i9, bundle);
    }

    public static void x(Activity activity) {
        b.e(activity);
    }
}
