package com.google.android.gms.common;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.LifecycleFragment;
import com.onesignal.NotificationBundleProcessor;
import com.onesignal.OneSignalDbContract;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a extends b {

    /* renamed from: c, reason: collision with root package name */
    private String f7033c;

    /* renamed from: e, reason: collision with root package name */
    private static final Object f7031e = new Object();

    /* renamed from: f, reason: collision with root package name */
    private static final a f7032f = new a();

    /* renamed from: d, reason: collision with root package name */
    public static final int f7030d = b.f7319a;

    public static a p() {
        return f7032f;
    }

    @Override // com.google.android.gms.common.b
    public Intent d(Context context, int i6, String str) {
        return super.d(context, i6, str);
    }

    @Override // com.google.android.gms.common.b
    public PendingIntent e(Context context, int i6, int i7) {
        return super.e(context, i6, i7);
    }

    @Override // com.google.android.gms.common.b
    public final String g(int i6) {
        return super.g(i6);
    }

    @Override // com.google.android.gms.common.b
    public int i(Context context) {
        return super.i(context);
    }

    @Override // com.google.android.gms.common.b
    public int j(Context context, int i6) {
        return super.j(context, i6);
    }

    @Override // com.google.android.gms.common.b
    public final boolean m(int i6) {
        return super.m(i6);
    }

    public Dialog n(Activity activity, int i6, int i7, DialogInterface.OnCancelListener onCancelListener) {
        return s(activity, i6, t1.q.b(activity, d(activity, i6, "d"), i7), onCancelListener, null);
    }

    public PendingIntent o(Context context, ConnectionResult connectionResult) {
        if (connectionResult.w0()) {
            return connectionResult.v0();
        }
        return e(context, connectionResult.t0(), 0);
    }

    public boolean q(Activity activity, int i6, int i7, DialogInterface.OnCancelListener onCancelListener) {
        Dialog n6 = n(activity, i6, i7, onCancelListener);
        if (n6 == null) {
            return false;
        }
        v(activity, n6, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    public void r(Context context, int i6) {
        w(context, i6, null, f(context, i6, 0, NotificationBundleProcessor.PUSH_MINIFIED_BUTTON_TEXT));
    }

    /* JADX WARN: Multi-variable type inference failed */
    final Dialog s(Context context, int i6, t1.q qVar, DialogInterface.OnCancelListener onCancelListener, DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder builder = null;
        if (i6 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        if ("Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId))) {
            builder = new AlertDialog.Builder(context, 5);
        }
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(t1.n.d(context, i6));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String c7 = t1.n.c(context, i6);
        if (c7 != null) {
            if (qVar == null) {
                qVar = onClickListener;
            }
            builder.setPositiveButton(c7, qVar);
        }
        String g6 = t1.n.g(context, i6);
        if (g6 != null) {
            builder.setTitle(g6);
        }
        Log.w("GoogleApiAvailability", String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", Integer.valueOf(i6)), new IllegalArgumentException());
        return builder.create();
    }

    public final Dialog t(Activity activity, DialogInterface.OnCancelListener onCancelListener) {
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleLarge);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(progressBar);
        builder.setMessage(t1.n.d(activity, 18));
        builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
        AlertDialog create = builder.create();
        v(activity, create, "GooglePlayServicesUpdatingDialog", onCancelListener);
        return create;
    }

    public final r1.n u(Context context, r1.m mVar) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        r1.n nVar = new r1.n(mVar);
        f2.g.m(context, nVar, intentFilter);
        nVar.a(context);
        if (!l(context, "com.google.android.gms")) {
            mVar.a();
            nVar.b();
            return null;
        }
        return nVar;
    }

    final void v(Activity activity, Dialog dialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof androidx.fragment.app.q) {
                p1.f.D(dialog, onCancelListener).C(((androidx.fragment.app.q) activity).getSupportFragmentManager(), str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        p1.b.a(dialog, onCancelListener).show(activity.getFragmentManager(), str);
    }

    final void w(Context context, int i6, String str, PendingIntent pendingIntent) {
        int i7;
        String str2;
        Log.w("GoogleApiAvailability", String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", Integer.valueOf(i6), null), new IllegalArgumentException());
        if (i6 == 18) {
            x(context);
            return;
        }
        if (pendingIntent == null) {
            if (i6 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String f6 = t1.n.f(context, i6);
        String e6 = t1.n.e(context, i6);
        Resources resources = context.getResources();
        NotificationManager notificationManager = (NotificationManager) t1.e.m(context.getSystemService(OneSignalDbContract.NotificationTable.TABLE_NAME));
        NotificationCompat.d C = new NotificationCompat.d(context).v(true).g(true).m(f6).C(new NotificationCompat.b().h(e6));
        if (a2.h.c(context)) {
            t1.e.q(a2.m.e());
            C.A(context.getApplicationInfo().icon).y(2);
            if (a2.h.d(context)) {
                C.a(o1.a.f14001a, resources.getString(o1.b.f14016o), pendingIntent);
            } else {
                C.k(pendingIntent);
            }
        } else {
            C.A(R.drawable.stat_sys_warning).D(resources.getString(o1.b.f14009h)).G(System.currentTimeMillis()).k(pendingIntent).l(e6);
        }
        if (a2.m.h()) {
            t1.e.q(a2.m.h());
            synchronized (f7031e) {
                str2 = this.f7033c;
            }
            if (str2 == null) {
                str2 = "com.google.android.gms.availability";
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                String b7 = t1.n.b(context);
                if (notificationChannel == null) {
                    notificationManager.createNotificationChannel(p1.c.a("com.google.android.gms.availability", b7, 4));
                } else if (!b7.contentEquals(notificationChannel.getName())) {
                    notificationChannel.setName(b7);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }
            C.h(str2);
        }
        Notification b8 = C.b();
        if (i6 != 1 && i6 != 2 && i6 != 3) {
            i7 = 39789;
        } else {
            d.f7323b.set(false);
            i7 = 10436;
        }
        notificationManager.notify(i7, b8);
    }

    final void x(Context context) {
        new f(this, context).sendEmptyMessageDelayed(1, 120000L);
    }

    public final boolean y(Activity activity, LifecycleFragment lifecycleFragment, int i6, int i7, DialogInterface.OnCancelListener onCancelListener) {
        Dialog s6 = s(activity, i6, t1.q.c(lifecycleFragment, d(activity, i6, "d"), 2), onCancelListener, null);
        if (s6 == null) {
            return false;
        }
        v(activity, s6, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    public final boolean z(Context context, ConnectionResult connectionResult, int i6) {
        PendingIntent o6;
        if (c2.a.a(context) || (o6 = o(context, connectionResult)) == null) {
            return false;
        }
        w(context, connectionResult.t0(), null, PendingIntent.getActivity(context, 0, GoogleApiActivity.a(context, o6, i6, true), f2.h.f11770a | 134217728));
        return true;
    }
}
