package p227o5;

import Dc.a;
import F5.d;
import W5.C1246k;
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
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Parcel;
import android.util.Log;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import androidx.fragment.app.ActivityC1473j;
import androidx.fragment.app.C1464a;
import androidx.fragment.app.t;
import com.google.android.gms.common.api.GoogleApiActivity;
import p183l7.i;
import p238p0.p;
import p238p0.u;
import p238p0.w;
import p259q5.AbstractC3202k0;
import p259q5.AbstractC3218t;
import p259q5.C3204l0;
import p259q5.InterfaceC3199j;
import p259q5.InterfaceC3213q;
import p275r5.B;
import p275r5.C;
import p275r5.C3247p;
import p275r5.C3255y;
import p275r5.D;
import p275r5.E;
import p307t5.f;
import p370x5.c;

/* JADX INFO: renamed from: o5.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class C3128e extends C3129f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f33899d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C3128e f33900e = new C3128e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f33901c;

    public static AlertDialog e(@NonNull Activity activity, int i10, E e10, DialogInterface.OnCancelListener onCancelListener) {
        if (i10 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(B.b(activity, i10));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String strC = B.c(activity, i10);
        if (strC != null) {
            builder.setPositiveButton(strC, e10);
        }
        String strA = B.a(activity, i10);
        if (strA != null) {
            builder.setTitle(strA);
        }
        Log.w("GoogleApiAvailability", a.k(i10, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static C3204l0 i(Context context, AbstractC3202k0 abstractC3202k0) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        C3204l0 c3204l0 = new C3204l0(abstractC3202k0);
        p270r0.a.d(context, c3204l0, intentFilter, null);
        c3204l0.f35134a = context;
        if (C3132i.c(context)) {
            return c3204l0;
        }
        abstractC3202k0.a();
        c3204l0.a();
        return null;
    }

    public static void j(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof ActivityC1473j) {
                t supportFragmentManager = ((ActivityC1473j) activity).getSupportFragmentManager();
                k kVar = new k();
                C3247p.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                kVar.f33913q = alertDialog;
                if (onCancelListener != null) {
                    kVar.f33914r = onCancelListener;
                }
                kVar.f15057n = false;
                kVar.f15058o = true;
                supportFragmentManager.getClass();
                C1464a c1464a = new C1464a(supportFragmentManager);
                c1464a.f14914o = true;
                c1464a.c(0, kVar, str, 1);
                c1464a.f(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        DialogFragmentC3126c dialogFragmentC3126c = new DialogFragmentC3126c();
        C3247p.i(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        dialogFragmentC3126c.f33892a = alertDialog;
        if (onCancelListener != null) {
            dialogFragmentC3126c.f33893b = onCancelListener;
        }
        dialogFragmentC3126c.show(fragmentManager, str);
    }

    public final void d(@NonNull GoogleApiActivity googleApiActivity, int i10, GoogleApiActivity googleApiActivity2) {
        AlertDialog alertDialogE = e(googleApiActivity, i10, new C(super.b(googleApiActivity, i10, "d"), googleApiActivity, 2), googleApiActivity2);
        if (alertDialogE == null) {
            return;
        }
        j(googleApiActivity, alertDialogE, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(@NonNull Activity activity, @NonNull InterfaceC3199j interfaceC3199j, int i10, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogE = e(activity, i10, new D(super.b(activity, i10, "d"), interfaceC3199j, 2), onCancelListener);
        if (alertDialogE == null) {
            return;
        }
        j(activity, alertDialogE, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i10, PendingIntent pendingIntent) {
        int i11;
        Log.w("GoogleApiAvailability", i.h("GMS core API Availability. ConnectionResult=", i10, ", tag=null"), new IllegalArgumentException());
        if (i10 == 18) {
            new l(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i10 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strF = i10 == 6 ? B.f(context, "common_google_play_services_resolution_required_title") : B.a(context, i10);
        if (strF == null) {
            strF = context.getResources().getString(com.citymarket.nuevaapp.R.string.common_google_play_services_notification_ticker);
        }
        String strE = (i10 == 6 || i10 == 19) ? B.e(context, "common_google_play_services_resolution_required_text", B.d(context)) : B.b(context, i10);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        C3247p.h(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        w wVar = new w(context);
        wVar.f34338x = true;
        wVar.d(16, true);
        wVar.f34319e = w.b(strF);
        u uVar = new u();
        uVar.f34283e = w.b(strE);
        wVar.h(uVar);
        PackageManager packageManager = context.getPackageManager();
        if (c.f37342a == null) {
            c.f37342a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        boolean zBooleanValue = c.f37342a.booleanValue();
        int i12 = R.drawable.stat_sys_warning;
        if (zBooleanValue) {
            int i13 = context.getApplicationInfo().icon;
            if (i13 != 0) {
                i12 = i13;
            }
            wVar.f34311N.icon = i12;
            wVar.f34326l = 2;
            if (c.a(context)) {
                wVar.f34316b.add(new p(2131230857, resources.getString(com.citymarket.nuevaapp.R.string.common_open_on_phone), pendingIntent));
            } else {
                wVar.f34321g = pendingIntent;
            }
        } else {
            wVar.f34311N.icon = R.drawable.stat_sys_warning;
            wVar.i(resources.getString(com.citymarket.nuevaapp.R.string.common_google_play_services_notification_ticker));
            wVar.f34311N.when = System.currentTimeMillis();
            wVar.f34321g = pendingIntent;
            wVar.f34320f = w.b(strE);
        }
        synchronized (f33899d) {
        }
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
        String string = context.getResources().getString(com.citymarket.nuevaapp.R.string.common_google_play_services_notification_channel_name);
        if (notificationChannel == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
        } else if (!string.contentEquals(notificationChannel.getName())) {
            notificationChannel.setName(string);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        wVar.f34303F = "com.google.android.gms.availability";
        Notification notificationA = wVar.a();
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            C3132i.f33906a.set(false);
            i11 = 10436;
        } else {
            i11 = 39789;
        }
        notificationManager.notify(i11, notificationA);
    }

    public final void h(@NonNull Context context, @NonNull C3125b c3125b, boolean z10) {
        Integer num = c3125b.f33891e;
        final C3255y c3255y = new C3255y(num == null ? -1 : num.intValue(), context.getPackageName(), System.currentTimeMillis(), c3125b.f33888b, z10);
        if (this.f33901c == null) {
            this.f33901c = new f(context);
        }
        f fVar = this.f33901c;
        fVar.getClass();
        AbstractC3218t.a aVarA = AbstractC3218t.a();
        aVarA.f35177c = new C3127d[]{d.f1999b};
        aVarA.f35176b = false;
        aVarA.f35175a = new InterfaceC3213q() { // from class: t5.e
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p259q5.InterfaceC3213q
            public final void b(p5.a.b bVar, C1246k c1246k) {
                p243p5.a aVar = f.f36052k;
                b bVar2 = (b) ((a) bVar).y();
                Parcel parcelL = bVar2.l();
                F5.c.b(parcelL, c3255y);
                try {
                    bVar2.f1996e.transact(1, parcelL, null, 1);
                    parcelL.recycle();
                    c1246k.b(null);
                } catch (Throwable th) {
                    parcelL.recycle();
                    throw th;
                }
            }
        };
        fVar.h(2, aVarA.a());
    }
}
