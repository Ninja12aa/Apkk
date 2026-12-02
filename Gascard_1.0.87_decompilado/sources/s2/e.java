package s2;

import B.AbstractC0025m0;
import B0.H;
import B0.Y;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import androidx.core.graphics.drawable.IconCompat;
import c0.C0758g;
import c0.C0762k;
import c0.C0764m;
import com.google.android.gms.common.api.GoogleApiActivity;
import u2.InterfaceC1810i;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e extends f {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f12776c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static final e f12777d = new Object();

    public static AlertDialog e(Activity activity, int i6, v2.p pVar, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog.Builder builder = null;
        if (i6 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        if ("Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId))) {
            builder = new AlertDialog.Builder(activity, 5);
        }
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(v2.o.c(activity, i6));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String b6 = v2.o.b(activity, i6);
        if (b6 != null) {
            builder.setPositiveButton(b6, pVar);
        }
        String d6 = v2.o.d(activity, i6);
        if (d6 != null) {
            builder.setTitle(d6);
        }
        Log.w("GoogleApiAvailability", AbstractC0025m0.i(i6, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [s2.c, android.app.DialogFragment] */
    public static void f(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof H) {
                Y j = ((H) activity).j();
                k kVar = new k();
                v.h("Cannot display null dialog", alertDialog);
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                kVar.f12788d1 = alertDialog;
                if (onCancelListener != null) {
                    kVar.f12789e1 = onCancelListener;
                }
                kVar.S(j, str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        ?? dialogFragment = new DialogFragment();
        v.h("Cannot display null dialog", alertDialog);
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        dialogFragment.f12769H = alertDialog;
        if (onCancelListener != null) {
            dialogFragment.f12770L = onCancelListener;
        }
        dialogFragment.show(fragmentManager, str);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i6, GoogleApiActivity googleApiActivity2) {
        AlertDialog e5 = e(googleApiActivity, i6, new v2.p(super.b(i6, googleApiActivity, "d"), googleApiActivity, 0), googleApiActivity2);
        if (e5 == null) {
            return;
        }
        f(googleApiActivity, e5, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void g(Context context, int i6, PendingIntent pendingIntent) {
        String d6;
        String e5;
        int i7;
        int i8;
        Log.w("GoogleApiAvailability", AbstractC0025m0.k("GMS core API Availability. ConnectionResult=", i6, ", tag=null"), new IllegalArgumentException());
        if (i6 == 18) {
            new m(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i6 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        if (i6 == 6) {
            d6 = v2.o.f(context, "common_google_play_services_resolution_required_title");
        } else {
            d6 = v2.o.d(context, i6);
        }
        if (d6 == null) {
            d6 = context.getResources().getString(com.github.dart_lang.jni.R.string.common_google_play_services_notification_ticker);
        }
        if (i6 != 6 && i6 != 19) {
            e5 = v2.o.c(context, i6);
        } else {
            e5 = v2.o.e(context, "common_google_play_services_resolution_required_text", v2.o.a(context));
        }
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        v.g(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        C0764m c0764m = new C0764m(context, null);
        c0764m.f6385u = true;
        c0764m.c(16, true);
        c0764m.f6370e = C0764m.b(d6);
        C0762k c0762k = new C0762k(0);
        c0762k.f6356f = C0764m.b(e5);
        c0764m.f(c0762k);
        PackageManager packageManager = context.getPackageManager();
        if (C2.b.f685b == null) {
            C2.b.f685b = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        if (C2.b.f685b.booleanValue()) {
            c0764m.f6363G.icon = context.getApplicationInfo().icon;
            c0764m.f6375k = 2;
            if (C2.b.b(context)) {
                i7 = 2;
                c0764m.f6367b.add(new C0758g(IconCompat.e(null, "", 2131165292), resources.getString(com.github.dart_lang.jni.R.string.common_open_on_phone), pendingIntent, new Bundle(), null, null, true, true, false));
            } else {
                i7 = 2;
                c0764m.f6372g = pendingIntent;
            }
        } else {
            i7 = 2;
            c0764m.f6363G.icon = R.drawable.stat_sys_warning;
            c0764m.f6363G.tickerText = C0764m.b(resources.getString(com.github.dart_lang.jni.R.string.common_google_play_services_notification_ticker));
            c0764m.f6363G.when = System.currentTimeMillis();
            c0764m.f6372g = pendingIntent;
            c0764m.f6371f = C0764m.b(e5);
        }
        if (C2.b.a()) {
            v.j(C2.b.a());
            synchronized (f12776c) {
            }
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
            String string = context.getResources().getString(com.github.dart_lang.jni.R.string.common_google_play_services_notification_channel_name);
            if (notificationChannel == null) {
                notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
            } else if (!string.contentEquals(notificationChannel.getName())) {
                notificationChannel.setName(string);
                notificationManager.createNotificationChannel(notificationChannel);
            }
            c0764m.f6358B = "com.google.android.gms.availability";
        }
        Notification a6 = c0764m.a();
        if (i6 != 1 && i6 != i7 && i6 != 3) {
            i8 = 39789;
        } else {
            i.f12781a.set(false);
            i8 = 10436;
        }
        notificationManager.notify(i8, a6);
    }

    public final void h(Activity activity, InterfaceC1810i interfaceC1810i, int i6, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e5 = e(activity, i6, new v2.p(super.b(i6, activity, "d"), interfaceC1810i, 1), onCancelListener);
        if (e5 == null) {
            return;
        }
        f(activity, e5, "GooglePlayServicesErrorDialog", onCancelListener);
    }
}
