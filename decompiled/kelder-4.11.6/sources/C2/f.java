package C2;

import F2.AbstractC0143t;
import F2.C;
import F2.C0142s;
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
import android.util.Log;
import android.util.TypedValue;
import androidx.fragment.app.M;
import androidx.fragment.app.j0;
import com.google.android.gms.common.api.GoogleApiActivity;
import k0.C1486g;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class f extends g {

    /* renamed from: d, reason: collision with root package name */
    public static final Object f818d = new Object();

    /* renamed from: e, reason: collision with root package name */
    public static final f f819e = new f();

    /* renamed from: c, reason: collision with root package name */
    public H2.e f820c;

    public static AlertDialog e(Activity activity, int i5, F2.u uVar, DialogInterface.OnCancelListener onCancelListener) {
        if (i5 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(AbstractC0143t.b(activity, i5));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String c6 = AbstractC0143t.c(activity, i5);
        if (c6 != null) {
            builder.setPositiveButton(c6, uVar);
        }
        String a3 = AbstractC0143t.a(activity, i5);
        if (a3 != null) {
            builder.setTitle(a3);
        }
        Log.w("GoogleApiAvailability", android.support.v4.media.session.a.l(i5, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void i(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof M) {
                j0 supportFragmentManager = ((M) activity).getSupportFragmentManager();
                l lVar = new l();
                C.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                lVar.f832g0 = alertDialog;
                if (onCancelListener != null) {
                    lVar.f833h0 = onCancelListener;
                }
                lVar.j(supportFragmentManager, str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        c cVar = new c();
        C.i(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        cVar.f811S = alertDialog;
        if (onCancelListener != null) {
            cVar.f812T = onCancelListener;
        }
        cVar.show(fragmentManager, str);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i5, GoogleApiActivity googleApiActivity2) {
        AlertDialog e6 = e(googleApiActivity, i5, new F2.u(super.b(i5, googleApiActivity, "d"), googleApiActivity, 0), googleApiActivity2);
        if (e6 == null) {
            return;
        }
        i(googleApiActivity, e6, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, E2.f fVar, int i5, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e6 = e(activity, i5, new F2.u(super.b(i5, activity, "d"), fVar, 1), onCancelListener);
        if (e6 == null) {
            return;
        }
        i(activity, e6, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i5, PendingIntent pendingIntent) {
        int i6;
        NotificationChannel notificationChannel;
        CharSequence name;
        Log.w("GoogleApiAvailability", AbstractC1781v.c(i5, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i5 == 18) {
            new m(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i5 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String f6 = i5 == 6 ? AbstractC0143t.f(context, "common_google_play_services_resolution_required_title") : AbstractC0143t.a(context, i5);
        if (f6 == null) {
            f6 = context.getResources().getString(mx.kelder.R.string.common_google_play_services_notification_ticker);
        }
        String e6 = (i5 == 6 || i5 == 19) ? AbstractC0143t.e(context, "common_google_play_services_resolution_required_text", AbstractC0143t.d(context)) : AbstractC0143t.b(context, i5);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        C.h(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        k0.k kVar = new k0.k(context, null);
        kVar.f10427m = true;
        kVar.c(16, true);
        kVar.f10420e = k0.k.b(f6);
        k0.j jVar = new k0.j();
        jVar.f10415T = k0.k.b(e6);
        kVar.e(jVar);
        PackageManager packageManager = context.getPackageManager();
        if (L2.d.f2337c == null) {
            L2.d.f2337c = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        boolean booleanValue = L2.d.f2337c.booleanValue();
        int i7 = R.drawable.stat_sys_warning;
        if (booleanValue) {
            int i8 = context.getApplicationInfo().icon;
            if (i8 != 0) {
                i7 = i8;
            }
            kVar.f10433s.icon = i7;
            kVar.j = 2;
            if (L2.d.f(context)) {
                kVar.f10417b.add(new C1486g(resources.getString(mx.kelder.R.string.common_open_on_phone), pendingIntent));
            } else {
                kVar.f10422g = pendingIntent;
            }
        } else {
            kVar.f10433s.icon = R.drawable.stat_sys_warning;
            kVar.f10433s.tickerText = k0.k.b(resources.getString(mx.kelder.R.string.common_google_play_services_notification_ticker));
            kVar.f10433s.when = System.currentTimeMillis();
            kVar.f10422g = pendingIntent;
            kVar.f10421f = k0.k.b(e6);
        }
        if (L2.d.d()) {
            C.j(L2.d.d());
            synchronized (f818d) {
            }
            notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
            String string = context.getResources().getString(mx.kelder.R.string.common_google_play_services_notification_channel_name);
            if (notificationChannel == null) {
                notificationManager.createNotificationChannel(e.e(string));
            } else {
                name = notificationChannel.getName();
                if (!string.contentEquals(name)) {
                    notificationChannel.setName(string);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }
            kVar.f10431q = "com.google.android.gms.availability";
        }
        Notification a3 = kVar.a();
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i.f824a.set(false);
            i6 = 10436;
        } else {
            i6 = 39789;
        }
        notificationManager.notify(i6, a3);
    }

    public final void h(Context context, b bVar, boolean z2) {
        Integer num = bVar.f810W;
        int intValue = num == null ? -1 : num.intValue();
        C0142s c0142s = new C0142s(intValue, bVar.f807T, System.currentTimeMillis(), context.getPackageName(), z2);
        if (this.f820c == null) {
            this.f820c = new H2.e(context, null, H2.e.f2010k, D2.b.f1195a, D2.f.f1197c);
        }
        H2.e eVar = this.f820c;
        eVar.getClass();
        E2.j b2 = E2.j.b();
        b2.f1350a = new d[]{R2.d.f2994b};
        b2.f1351b = false;
        b2.f1353d = new J3.c(20, c0142s);
        eVar.d(2, b2.a());
    }
}
