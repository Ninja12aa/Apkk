package u3;

import I.C0062k;
import I.C0066o;
import I.C0068q;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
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
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.InterfaceC0553l;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.common.internal.w;
import com.google.android.gms.common.internal.x;
import l0.AbstractActivityC0918A;
import l0.C0930M;
import org.apache.tika.utils.StringUtils;

/* renamed from: u3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1287f extends g {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f16541c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static final C1287f f16542d = new C1287f();

    public static AlertDialog e(Activity activity, int i9, x xVar, DialogInterface.OnCancelListener onCancelListener) {
        if (i9 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(w.b(activity, i9));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = activity.getResources();
        String string = i9 != 1 ? i9 != 2 ? i9 != 3 ? resources.getString(R.string.ok) : resources.getString(com.linn.datcel.R.string.common_google_play_services_enable_button) : resources.getString(com.linn.datcel.R.string.common_google_play_services_update_button) : resources.getString(com.linn.datcel.R.string.common_google_play_services_install_button);
        if (string != null) {
            builder.setPositiveButton(string, xVar);
        }
        String a2 = w.a(activity, i9);
        if (a2 != null) {
            builder.setTitle(a2);
        }
        Log.w("GoogleApiAvailability", h.e.i(i9, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof AbstractActivityC0918A) {
                C0930M p9 = ((AbstractActivityC0918A) activity).p();
                l lVar = new l();
                D.h(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                lVar.f16553A0 = alertDialog;
                if (onCancelListener != null) {
                    lVar.f16554B0 = onCancelListener;
                }
                lVar.c0(p9, str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        DialogFragmentC1284c dialogFragmentC1284c = new DialogFragmentC1284c();
        D.h(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        dialogFragmentC1284c.f16535a = alertDialog;
        if (onCancelListener != null) {
            dialogFragmentC1284c.f16536b = onCancelListener;
        }
        dialogFragmentC1284c.show(fragmentManager, str);
    }

    @Override // u3.g
    public final int b(Context context) {
        return c(context, g.f16543a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i9, GoogleApiActivity googleApiActivity2) {
        AlertDialog e9 = e(googleApiActivity, i9, new x(super.a(i9, googleApiActivity, "d"), googleApiActivity, 0), googleApiActivity2);
        if (e9 == null) {
            return;
        }
        h(googleApiActivity, e9, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, InterfaceC0553l interfaceC0553l, int i9, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e9 = e(activity, i9, new x(super.a(i9, activity, "d"), interfaceC0553l, 1), onCancelListener);
        if (e9 == null) {
            return;
        }
        h(activity, e9, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i9, PendingIntent pendingIntent) {
        int i10;
        NotificationChannel notificationChannel;
        CharSequence name;
        Log.w("GoogleApiAvailability", U4.e.g("GMS core API Availability. ConnectionResult=", i9, ", tag=null"), new IllegalArgumentException());
        if (i9 == 18) {
            new m(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i9 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String e9 = i9 == 6 ? w.e(context, "common_google_play_services_resolution_required_title") : w.a(context, i9);
        if (e9 == null) {
            e9 = context.getResources().getString(com.linn.datcel.R.string.common_google_play_services_notification_ticker);
        }
        String d4 = (i9 == 6 || i9 == 19) ? w.d(context, "common_google_play_services_resolution_required_text", w.c(context)) : w.b(context, i9);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        D.g(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        C0068q c0068q = new C0068q(context, null);
        c0068q.f2998u = true;
        c0068q.c(16, true);
        c0068q.f2984e = C0068q.b(e9);
        C0066o c0066o = new C0066o(0);
        c0066o.f2970f = C0068q.b(d4);
        c0068q.f(c0066o);
        PackageManager packageManager = context.getPackageManager();
        if (B3.b.f425b == null) {
            B3.b.f425b = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        boolean booleanValue = B3.b.f425b.booleanValue();
        int i11 = R.drawable.stat_sys_warning;
        if (booleanValue) {
            int i12 = context.getApplicationInfo().icon;
            if (i12 != 0) {
                i11 = i12;
            }
            c0068q.f2977G.icon = i11;
            c0068q.f2990k = 2;
            if (B3.b.e(context)) {
                c0068q.f2981b.add(new C0062k(IconCompat.g(null, StringUtils.EMPTY, 2131230873), resources.getString(com.linn.datcel.R.string.common_open_on_phone), pendingIntent, new Bundle(), null, null, true, true, false));
            } else {
                c0068q.f2986g = pendingIntent;
            }
        } else {
            c0068q.f2977G.icon = R.drawable.stat_sys_warning;
            c0068q.f2977G.tickerText = C0068q.b(resources.getString(com.linn.datcel.R.string.common_google_play_services_notification_ticker));
            c0068q.f2977G.when = System.currentTimeMillis();
            c0068q.f2986g = pendingIntent;
            c0068q.f2985f = C0068q.b(d4);
        }
        if (B3.b.d()) {
            if (!B3.b.d()) {
                throw new IllegalStateException();
            }
            synchronized (f16541c) {
            }
            notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
            String string = context.getResources().getString(com.linn.datcel.R.string.common_google_play_services_notification_channel_name);
            if (notificationChannel == null) {
                notificationManager.createNotificationChannel(AbstractC1286e.b(string));
            } else {
                name = notificationChannel.getName();
                if (!string.contentEquals(name)) {
                    notificationChannel.setName(string);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }
            c0068q.f2972B = "com.google.android.gms.availability";
        }
        Notification a2 = c0068q.a();
        if (i9 == 1 || i9 == 2 || i9 == 3) {
            j.f16546a.set(false);
            i10 = 10436;
        } else {
            i10 = 39789;
        }
        notificationManager.notify(i10, a2);
    }
}
