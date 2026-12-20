package com.medallia.digital.mobilesdk;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.s;
import com.medallia.digital.mobilesdk.InviteData;
import com.medallia.digital.mobilesdk.a0;
import com.medallia.digital.mobilesdk.c7;
import com.medallia.digital.mobilesdk.q3;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes3.dex */
public class u3 implements q3.h {

    /* renamed from: c, reason: collision with root package name */
    private static final String f24455c = "Medallia Digital Notifications Tag";

    /* renamed from: d, reason: collision with root package name */
    public static final int f24456d = 1000;

    /* renamed from: e, reason: collision with root package name */
    private static u3 f24457e;

    /* renamed from: f, reason: collision with root package name */
    protected static String f24458f;

    /* renamed from: g, reason: collision with root package name */
    private static final BroadcastReceiver f24459g = new a();

    /* renamed from: a, reason: collision with root package name */
    private boolean f24460a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f24461b;

    static class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                try {
                    if (intent.hasExtra(MDLocalNotificationConsts.MEDALLIA_DIGITAL_SDK_SURVEY_FORM_ID)) {
                        String stringExtra = intent.getStringExtra(MDLocalNotificationConsts.MEDALLIA_DIGITAL_SDK_SURVEY_FORM_ID);
                        z3.b("decline LN with formId: " + stringExtra);
                        if (!q3.b().f() && q3.b().a() != null) {
                            u3.c(stringExtra);
                        }
                        z3.b("App is in BG - saving LN id in storage");
                        c7.b().c(c7.a.LN_DEFERRED_IDS, stringExtra);
                    }
                } catch (Exception e10) {
                    z3.c(e10.getMessage());
                }
            }
        }
    }

    private Notification a(s3 s3Var, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
        Bitmap decodeFile;
        Icon createWithBitmap;
        androidx.core.app.g0.a();
        Notification.Builder autoCancel = androidx.core.app.f0.a(g4.c().d(), "Medallia Digital").setShowWhen(true).setWhen(System.currentTimeMillis()).setAutoCancel(true);
        autoCancel.setSmallIcon(R.drawable.local_notification_small_icon);
        if (!TextUtils.isEmpty(s3Var.a())) {
            File d10 = e2.d(s3Var.a());
            if (d10.exists() && (decodeFile = BitmapFactory.decodeFile(d10.getAbsolutePath())) != null) {
                createWithBitmap = Icon.createWithBitmap(decodeFile);
                autoCancel.setSmallIcon(createWithBitmap);
            }
        }
        if (s3Var.getTitle() != null && !s3Var.getTitle().isEmpty()) {
            autoCancel.setContentTitle(s3Var.getTitle());
        }
        if (s3Var.b() != null && !s3Var.b().isEmpty()) {
            autoCancel.setContentText(s3Var.b());
        }
        if (s3Var.d() > 0) {
            autoCancel.setTimeoutAfter(s3Var.d());
        }
        if (pendingIntent != null) {
            autoCancel.setContentIntent(pendingIntent);
        }
        if (pendingIntent2 != null) {
            autoCancel.setDeleteIntent(pendingIntent2);
        }
        return autoCancel.build();
    }

    private Notification b(s3 s3Var, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
        s.e g10 = new s.e(g4.c().d(), "Medallia Digital").z(1).n(-1).B(true).J(System.currentTimeMillis()).g(true);
        g10.C(R.drawable.local_notification_small_icon);
        if (s3Var.getTitle() != null && !s3Var.getTitle().isEmpty()) {
            g10.m(s3Var.getTitle());
        }
        if (s3Var.b() != null && !s3Var.b().isEmpty()) {
            g10.l(s3Var.b());
        }
        if (s3Var.d() > 0) {
            g10.G(s3Var.d());
        }
        if (pendingIntent != null) {
            g10.k(pendingIntent);
        }
        if (pendingIntent2 != null) {
            g10.o(pendingIntent2);
        }
        return g10.b();
    }

    private static void c() {
        String packageName = g4.c().b().getPackageName();
        if (packageName == null || packageName.isEmpty()) {
            z3.b("cannot create delete LN broadcast since package name is null or empty");
            return;
        }
        z3.b("delete LN packageName: " + packageName);
        if (f24458f == null) {
            f24458f = "com.medallia.digital.mobilesdk.LocalNotificationDeclineBroadcastFilter" + packageName;
        }
        z3.b("delete LN filter: " + f24458f);
        g4.c().b().registerReceiver(f24459g, new IntentFilter(f24458f));
    }

    private int e() {
        return Build.VERSION.SDK_INT >= 23 ? 67108864 : 0;
    }

    static u3 f() {
        if (f24457e == null) {
            f24457e = new u3();
        }
        return f24457e;
    }

    private s3 g() {
        e1 a10 = e1.a();
        a0.a aVar = a0.a.LocalNotification;
        if (a10.c(aVar) > 0) {
            return (s3) e1.a().b(aVar, "getLNWithMinDelay");
        }
        z3.b("LocalNotification DB is empty");
        return null;
    }

    void d() {
        try {
            g4.c().b().unregisterReceiver(f24459g);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
        androidx.core.app.u0 f10 = androidx.core.app.u0.f(g4.c().d());
        if (f10 == null) {
            z3.b("notificationManagerCompat is null - cannot cancel Notification");
        } else {
            f10.d();
        }
    }

    void h() {
        if (q3.b().f() || this.f24460a) {
            return;
        }
        z3.e("LocalNotificationService start initialize");
        n4.d().b();
        e1 a10 = e1.a();
        a0.a aVar = a0.a.LocalNotification;
        if (a10.c(aVar) > 0) {
            e1.a().a(aVar);
        }
        c7.b().b(c7.a.IS_ON_DESTROY_CALLED, false);
        c7.b().a(c7.a.BG_STARTED_TIMESTAMP);
        q3.b().a(this);
        this.f24460a = true;
        if (q3.b().a() != null) {
            c7 b10 = c7.b();
            c7.a aVar2 = c7.a.LN_DEFERRED_IDS;
            Set<String> a11 = b10.a(aVar2, new HashSet());
            c7.b().b(aVar2, (Set<String>) null);
            c7 b11 = c7.b();
            c7.a aVar3 = c7.a.LN_DISPLAYED_IDS;
            Set<String> a12 = b11.a(aVar3, new HashSet());
            c7.b().b(aVar3, (Set<String>) null);
            if (a11 != null && !a11.isEmpty()) {
                Iterator<String> it = a11.iterator();
                while (it.hasNext()) {
                    c(it.next());
                }
            }
            if (a12 == null || a12.isEmpty()) {
                return;
            }
            Iterator<String> it2 = a12.iterator();
            while (it2.hasNext()) {
                d(it2.next());
            }
        }
    }

    void i() {
        if (!this.f24460a) {
            h();
        }
        if (this.f24461b) {
            return;
        }
        z3.e("LocalNotificationService start initialize for results");
        c();
        q3.b().a(this);
        n4.d().e();
        this.f24461b = true;
    }

    @Override // com.medallia.digital.mobilesdk.q3.h
    public void onBackground() {
        z3.e("LocalNotificationService onBackground, isInitForResults:" + this.f24461b);
        if (this.f24461b) {
            d();
            if (e1.a().c(a0.a.LocalNotification) > 0) {
                z3.b("LocalNotification DB is not empty - handling BG notifications");
                c7.b().b(c7.a.BG_STARTED_TIMESTAMP, System.currentTimeMillis());
                c7.b().b(c7.a.IS_ON_DESTROY_CALLED, true);
                b();
            } else {
                z3.b("LocalNotification DB is empty");
            }
            n4.d().a();
            this.f24461b = false;
        }
        this.f24460a = false;
    }

    @Override // com.medallia.digital.mobilesdk.q3.h
    public void onForeground() {
        z3.e("LocalNotificationService onForeground");
        h();
    }

    private Notification a(s3 s3Var, Intent intent) {
        PendingIntent b10 = b(s3Var);
        PendingIntent b11 = intent == null ? s3Var != null ? b(s3Var.getFormId()) : null : a(intent);
        if (s3Var != null) {
            return Build.VERSION.SDK_INT >= 26 ? a(s3Var, b11, b10) : b(s3Var, b11, b10);
        }
        z3.b("LocalNotificationData is null - cannot create Notification");
        return null;
    }

    private PendingIntent b(s3 s3Var) {
        if (s3Var == null) {
            z3.b("LocalNotificationData is null - cannot create Delete PendingIntent");
            return null;
        }
        if (f24458f == null) {
            c();
        }
        if (f24458f == null) {
            z3.b("LocalNotificationData is null - cannot create Delete PendingIntent");
            return null;
        }
        Intent intent = new Intent(f24458f);
        intent.putExtra(MDLocalNotificationConsts.MEDALLIA_DIGITAL_SDK_SURVEY_FORM_ID, s3Var.getFormId());
        return PendingIntent.getBroadcast(g4.c().d(), 0, intent, e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(String str) {
        AnalyticsBridge.getInstance().reportInvitationDeferredEvent(str, InviteData.a.LOCAL_NOTIFICATION.name(), new c3(null, false));
    }

    private void d(String str) {
        AnalyticsBridge.getInstance().reportInvitationDisplayedEvent(str, InviteData.a.LOCAL_NOTIFICATION.toString(), null, null);
    }

    private PendingIntent a(Intent intent) {
        return PendingIntent.getActivity(g4.c().d(), 0, intent, e());
    }

    private PendingIntent b(String str) {
        try {
            Intent launchIntentForPackage = g4.c().b().getPackageManager().getLaunchIntentForPackage(g4.c().b().getPackageName());
            launchIntentForPackage.setAction(str);
            launchIntentForPackage.putExtra(MDLocalNotificationConsts.MEDALLIA_DIGITAL_SDK_SURVEY_FORM_ID, str);
            launchIntentForPackage.addFlags(268435456);
            return a(launchIntentForPackage);
        } catch (Exception e10) {
            z3.c("cannot create local notification intent " + e10.getMessage());
            return null;
        }
    }

    void a() {
        s3 g10 = g();
        if (g10 == null) {
            z3.b("LocalNotificationData is null - cannot create BG notification");
            return;
        }
        e1.a().a(g10);
        if (q3.b().f() || q3.b().a() == null) {
            z3.b("App is in BG - saving LN id in storage");
            c7.b().c(c7.a.LN_DISPLAYED_IDS, g10.getFormId());
        } else {
            d(g10.getFormId());
        }
        a(g10);
    }

    void b() {
        if (q3.b().f()) {
            s3 g10 = g();
            if (g10 == null) {
                z3.b("LocalNotificationData is null - cannot create BG LN worker");
                return;
            }
            long c10 = g10.c();
            long currentTimeMillis = System.currentTimeMillis();
            long a10 = c7.b().a(c7.a.BG_STARTED_TIMESTAMP, currentTimeMillis);
            z3.b("LocalNotificationData workerDelay is: " + c10 + " storage: " + a10 + " currentTime: " + currentTimeMillis);
            n4.d().a(Math.max(0L, c10 - ((currentTimeMillis - a10) / 1000)));
        }
    }

    private void a(s3 s3Var) {
        b(s3Var, null);
    }

    void b(s3 s3Var, Intent intent) {
        if (s3Var == null) {
            z3.b("LocalNotificationData is null - cannot generate Notification");
            return;
        }
        if (s3Var.getFormId() == null) {
            z3.b("Form ID is null - cannot display Notification");
            return;
        }
        Notification a10 = a(s3Var, intent);
        if (a10 == null) {
            z3.b("Notification is null - cannot display Notification");
            return;
        }
        androidx.core.app.u0 f10 = androidx.core.app.u0.f(g4.c().d());
        if (f10 == null) {
            z3.b("notificationManagerCompat is null - cannot display Notification");
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            f10.e(y3.o1.a("Medallia Digital", "Medallia Digital", 4));
        }
        f10.j(f24455c, Integer.parseInt(s3Var.getFormId()), a10);
    }
}
