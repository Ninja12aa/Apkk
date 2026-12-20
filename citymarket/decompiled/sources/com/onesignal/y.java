package com.onesignal;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import com.genexus.android.core.externalobjects.FileAPI;
import com.google.android.gms.common.GoogleApiAvailability;

/* loaded from: classes3.dex */
abstract class y {

    class a implements Runnable {

        /* renamed from: com.onesignal.y$a$a, reason: collision with other inner class name */
        class DialogInterfaceOnClickListenerC0180a implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC0180a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                h4.j(h4.f25168a, "GT_DO_NOT_SHOW_MISSING_GPS", true);
            }
        }

        class b implements DialogInterface.OnClickListener {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Activity f25715a;

            b(Activity activity) {
                this.f25715a = activity;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                y.a(this.f25715a);
            }
        }

        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Activity R = w3.R();
            if (R == null) {
                return;
            }
            String k10 = OSUtils.k(R, "onesignal_gms_missing_alert_text", "To receive push notifications please press 'Update' to enable 'Google Play services'.");
            String k11 = OSUtils.k(R, "onesignal_gms_missing_alert_button_update", "Update");
            String k12 = OSUtils.k(R, "onesignal_gms_missing_alert_button_skip", "Skip");
            new AlertDialog.Builder(R).setMessage(k10).setPositiveButton(k11, new b(R)).setNegativeButton(k12, new DialogInterfaceOnClickListenerC0180a()).setNeutralButton(OSUtils.k(R, "onesignal_gms_missing_alert_button_close", FileAPI.METHOD_CLOSE), (DialogInterface.OnClickListener) null).create().show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(Activity activity) {
        try {
            GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
            PendingIntent errorResolutionPendingIntent = googleApiAvailability.getErrorResolutionPendingIntent(activity, googleApiAvailability.isGooglePlayServicesAvailable(w3.f25638b), 9000);
            if (errorResolutionPendingIntent != null) {
                errorResolutionPendingIntent.send();
            }
        } catch (PendingIntent.CanceledException e10) {
            e10.printStackTrace();
        }
    }

    private static boolean c() {
        try {
            PackageManager packageManager = w3.f25638b.getPackageManager();
            return !((String) packageManager.getPackageInfo("com.google.android.gms", 128).applicationInfo.loadLabel(packageManager)).equals("Market");
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    static void d() {
        if (OSUtils.B() && c() && !w3.Z() && !h4.b(h4.f25168a, "GT_DO_NOT_SHOW_MISSING_GPS", false)) {
            OSUtils.S(new a());
        }
    }
}
