package O3;

import O2.AbstractC0162a7;
import O2.AbstractC0291n6;
import O2.AbstractC0339s5;
import V4.ViewTreeObserverOnPreDrawListenerC0632f;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.RemoteInput;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.camera2.CameraManager;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.google.android.libraries.barhopper.RecognitionOptions;
import io.sentry.ILogger;
import io.sentry.SentryEvent;
import io.sentry.k1;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.util.ArrayList;
import java.util.List;
import s5.C1678f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class u {
    public static final void a(View view, ViewTreeObserver.OnDrawListener onDrawListener) {
        G5.i.f("listener", onDrawListener);
        if (view != null && view.getViewTreeObserver() != null && view.getViewTreeObserver().isAlive()) {
            try {
                view.getViewTreeObserver().addOnDrawListener(onDrawListener);
            } catch (IllegalStateException unused) {
            }
        }
    }

    public static String b(Context context) {
        return context.getOpPackageName();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c(Context context) {
        boolean z3;
        Context applicationContext;
        PackageManager packageManager;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        if (!AbstractC0339s5.a(context).getBoolean("proxy_notification_initialized", false)) {
            try {
                applicationContext = context.getApplicationContext();
                packageManager = applicationContext.getPackageManager();
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(applicationContext.getPackageName(), RecognitionOptions.ITF)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_messaging_notification_delegation_enabled")) {
                z3 = applicationInfo.metaData.getBoolean("firebase_messaging_notification_delegation_enabled");
                if (Build.VERSION.SDK_INT < 29) {
                    b3.o oVar = new b3.o();
                    try {
                        if (Binder.getCallingUid() == context.getApplicationInfo().uid) {
                            SharedPreferences.Editor edit = AbstractC0339s5.a(context).edit();
                            edit.putBoolean("proxy_notification_initialized", true);
                            edit.apply();
                            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                            if (z3) {
                                notificationManager.setNotificationDelegate("com.google.android.gms");
                            } else if ("com.google.android.gms".equals(notificationManager.getNotificationDelegate())) {
                                notificationManager.setNotificationDelegate(null);
                            }
                        } else {
                            Log.e("FirebaseMessaging", "error configuring notification delegate for package " + context.getPackageName());
                        }
                        oVar.r(null);
                        return;
                    } catch (Throwable th) {
                        oVar.r(null);
                        throw th;
                    }
                }
                AbstractC0291n6.e(null);
                return;
            }
            z3 = true;
            if (Build.VERSION.SDK_INT < 29) {
            }
        }
    }

    public static boolean d(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            if (Binder.getCallingUid() == context.getApplicationInfo().uid) {
                if ("com.google.android.gms".equals(((NotificationManager) context.getSystemService(NotificationManager.class)).getNotificationDelegate())) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "GMS core is set for proxying");
                        return true;
                    }
                    return true;
                }
            } else {
                Log.e("FirebaseMessaging", "error retrieving notification delegate for package " + context.getPackageName());
                return false;
            }
        } else if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Platform doesn't support proxying.");
        }
        return false;
    }

    public static final C1678f e(View view) {
        float f2;
        if (view.isAttachedToWindow()) {
            if (view.getWindowVisibility() != 0) {
                return new C1678f(Boolean.FALSE, null);
            }
            Object obj = view;
            while (obj instanceof View) {
                if (Build.VERSION.SDK_INT >= 29) {
                    f2 = ((View) obj).getTransitionAlpha();
                } else {
                    f2 = 1.0f;
                }
                View view2 = (View) obj;
                if (view2.getAlpha() > 0.0f && f2 > 0.0f && view2.getVisibility() == 0) {
                    obj = view2.getParent();
                } else {
                    return new C1678f(Boolean.FALSE, null);
                }
            }
            Rect rect = new Rect();
            return new C1678f(Boolean.valueOf(view.getGlobalVisibleRect(rect, new Point())), rect);
        }
        return new C1678f(Boolean.FALSE, null);
    }

    public static Insets f(int i6, int i7, int i8, int i9) {
        return Insets.of(i6, i7, i8, i9);
    }

    public static void g(CameraManager.AvailabilityCallback availabilityCallback) {
        availabilityCallback.onCameraAccessPrioritiesChanged();
    }

    public static final void h(View view, ViewTreeObserverOnPreDrawListenerC0632f viewTreeObserverOnPreDrawListenerC0632f) {
        if (view != null && view.getViewTreeObserver() != null && view.getViewTreeObserver().isAlive()) {
            try {
                view.getViewTreeObserver().removeOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0632f);
            } catch (IllegalStateException unused) {
            }
        }
    }

    public static void i(Notification.Builder builder, boolean z3) {
        builder.setAllowSystemGeneratedContextualActions(z3);
    }

    public static void j(Notification.Builder builder) {
        builder.setBubbleMetadata(null);
    }

    public static void k(Notification.Action.Builder builder, boolean z3) {
        builder.setContextual(z3);
    }

    public static void l(RemoteInput.Builder builder) {
        builder.setEditChoicesBeforeSending(0);
    }

    public static final void m(View view, io.sentry.android.replay.viewhierarchy.h hVar, k1 k1Var, ILogger iLogger, List list) {
        G5.i.f(RRWebOptionsEvent.EVENT_TAG, k1Var);
        G5.i.f(SentryEvent.JsonKeys.LOGGER, iLogger);
        if ((view instanceof ViewGroup) && !io.sentry.android.replay.viewhierarchy.b.b(view, hVar, k1Var, iLogger)) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() == 0) {
                return;
            }
            ArrayList arrayList = new ArrayList(viewGroup.getChildCount());
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = viewGroup.getChildAt(i6);
                if (childAt != null) {
                    viewGroup.indexOfChild(childAt);
                    io.sentry.android.replay.viewhierarchy.h a6 = AbstractC0162a7.a(childAt, hVar, k1Var);
                    arrayList.add(a6);
                    if (list != null && (a6 instanceof io.sentry.android.replay.viewhierarchy.f) && a6.f9770e) {
                        list.add(a6);
                    }
                    m(childAt, a6, k1Var, iLogger, list);
                }
            }
            hVar.f9772g = arrayList;
        }
    }
}
