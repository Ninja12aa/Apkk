package com.medallia.digital.mobilesdk;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Icon;
import android.text.TextUtils;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class E1 implements A1.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f23485c = "Medallia Digital Notifications Tag";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f23486d = 1000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static E1 f23487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static String f23488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final BroadcastReceiver f23489g = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f23490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f23491b;

    public class a extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                try {
                    if (intent.hasExtra(MDLocalNotificationConsts.MEDALLIA_DIGITAL_SDK_SURVEY_FORM_ID)) {
                        String stringExtra = intent.getStringExtra(MDLocalNotificationConsts.MEDALLIA_DIGITAL_SDK_SURVEY_FORM_ID);
                        J1.b("decline LN with formId: " + stringExtra);
                        if (!A1.b().f() && A1.b().a() != null) {
                            E1.b(stringExtra);
                            return;
                        }
                        J1.b("App is in BG - saving LN id in storage");
                        C2638z3.b().c(C2638z3.a.LN_DEFERRED_IDS, stringExtra);
                    }
                } catch (Exception e10) {
                    J1.c(e10.getMessage());
                }
            }
        }
    }

    private Notification a(C1 c10, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
        Bitmap bitmapDecodeFile;
        Notification.Builder autoCancel = new Notification.Builder(S1.c().d(), "Medallia Digital").setShowWhen(true).setWhen(System.currentTimeMillis()).setAutoCancel(true);
        autoCancel.setSmallIcon(R.drawable.local_notification_small_icon);
        if (!TextUtils.isEmpty(c10.a())) {
            File fileD = L0.d(c10.a());
            if (fileD.exists() && (bitmapDecodeFile = BitmapFactory.decodeFile(fileD.getAbsolutePath())) != null) {
                autoCancel.setSmallIcon(Icon.createWithBitmap(bitmapDecodeFile));
            }
        }
        if (c10.getTitle() != null && !c10.getTitle().isEmpty()) {
            autoCancel.setContentTitle(c10.getTitle());
        }
        if (c10.b() != null && !c10.b().isEmpty()) {
            autoCancel.setContentText(c10.b());
        }
        if (c10.d() > 0) {
            autoCancel.setTimeoutAfter(c10.d());
        }
        if (pendingIntent != null) {
            autoCancel.setContentIntent(pendingIntent);
        }
        if (pendingIntent2 != null) {
            autoCancel.setDeleteIntent(pendingIntent2);
        }
        return autoCancel.build();
    }

    private Notification a(C1 c10, Intent intent) {
        PendingIntent pendingIntentA;
        PendingIntent pendingIntentB = b(c10);
        if (intent == null) {
            pendingIntentA = c10 != null ? a(c10.getFormId()) : null;
        } else {
            pendingIntentA = a(intent);
        }
        if (c10 != null) {
            return a(c10, pendingIntentA, pendingIntentB);
        }
        J1.b("LocalNotificationData is null - cannot create Notification");
        return null;
    }

    private PendingIntent a(Intent intent) {
        return PendingIntent.getActivity(S1.c().d(), 0, intent, e());
    }

    private PendingIntent a(String str) {
        try {
            Intent launchIntentForPackage = S1.c().b().getPackageManager().getLaunchIntentForPackage(S1.c().b().getPackageName());
            launchIntentForPackage.setAction(str);
            launchIntentForPackage.putExtra(MDLocalNotificationConsts.MEDALLIA_DIGITAL_SDK_SURVEY_FORM_ID, str);
            launchIntentForPackage.addFlags(268435456);
            return a(launchIntentForPackage);
        } catch (Exception e10) {
            J1.c(android.support.v4.media.session.c.i(e10, new StringBuilder("cannot create local notification intent ")));
            return null;
        }
    }

    private void a(C1 c10) {
        b(c10, null);
    }

    private Notification b(C1 c10, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
        p238p0.w wVar = new p238p0.w(S1.c().d(), "Medallia Digital");
        wVar.f34326l = 1;
        wVar.c(-1);
        wVar.f34327m = true;
        wVar.f34311N.when = System.currentTimeMillis();
        wVar.d(16, true);
        wVar.f34311N.icon = R.drawable.local_notification_small_icon;
        if (c10.getTitle() != null && !c10.getTitle().isEmpty()) {
            wVar.f34319e = p238p0.w.b(c10.getTitle());
        }
        if (c10.b() != null && !c10.b().isEmpty()) {
            wVar.f34320f = p238p0.w.b(c10.b());
        }
        if (c10.d() > 0) {
            wVar.f34307J = c10.d();
        }
        if (pendingIntent != null) {
            wVar.f34321g = pendingIntent;
        }
        if (pendingIntent2 != null) {
            wVar.f34311N.deleteIntent = pendingIntent2;
        }
        return wVar.a();
    }

    private PendingIntent b(C1 c10) {
        if (c10 == null) {
            J1.b("LocalNotificationData is null - cannot create Delete PendingIntent");
            return null;
        }
        if (f23488f == null) {
            c();
        }
        if (f23488f == null) {
            J1.b("LocalNotificationData is null - cannot create Delete PendingIntent");
            return null;
        }
        Intent intent = new Intent(f23488f);
        intent.putExtra(MDLocalNotificationConsts.MEDALLIA_DIGITAL_SDK_SURVEY_FORM_ID, c10.getFormId());
        return PendingIntent.getBroadcast(S1.c().d(), 0, intent, e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str) {
        AnalyticsBridge.getInstance().reportInvitationDeferredEvent(str, InviteData.a.LOCAL_NOTIFICATION.name(), new C2566m1(null, false));
    }

    private static void c() {
        String packageName = S1.c().b().getPackageName();
        if (packageName == null || packageName.isEmpty()) {
            J1.b("cannot create delete LN broadcast since package name is null or empty");
            return;
        }
        J1.b("delete LN packageName: ".concat(packageName));
        if (f23488f == null) {
            f23488f = "com.medallia.digital.mobilesdk.LocalNotificationDeclineBroadcastFilter".concat(packageName);
        }
        J1.b("delete LN filter: " + f23488f);
        S1.c().b().registerReceiver(f23489g, new IntentFilter(f23488f), 4);
    }

    private void c(String str) {
        AnalyticsBridge.getInstance().reportInvitationDisplayedEvent(str, InviteData.a.LOCAL_NOTIFICATION.toString(), null, null);
        Broadcasts.i.a(Broadcasts.i.a.invitationDisplayed);
    }

    private int e() {
        return 201326592;
    }

    public static E1 f() {
        if (f23487e == null) {
            f23487e = new E1();
        }
        return f23487e;
    }

    private C1 g() {
        C2541i0 c2541i0A = C2541i0.a();
        A.a aVar = A.a.LocalNotification;
        if (c2541i0A.c(aVar) > 0) {
            return (C1) C2541i0.a().b(aVar, "getLNWithMinDelay");
        }
        J1.b("LocalNotification DB is empty");
        return null;
    }

    public void a() {
        C1 c1G = g();
        if (c1G == null) {
            J1.b("LocalNotificationData is null - cannot create BG notification");
            return;
        }
        C2541i0.a().a(c1G);
        if (A1.b().f() || A1.b().a() == null) {
            J1.b("App is in BG - saving LN id in storage");
            C2638z3.b().c(C2638z3.a.LN_DISPLAYED_IDS, c1G.getFormId());
        } else {
            c(c1G.getFormId());
        }
        a(c1G);
    }

    public void b() {
        if (A1.b().f()) {
            C1 c1G = g();
            if (c1G == null) {
                J1.b("LocalNotificationData is null - cannot create BG LN worker");
                return;
            }
            long jC = c1G.c();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jA = C2638z3.b().a(C2638z3.a.BG_STARTED_TIMESTAMP, jCurrentTimeMillis);
            StringBuilder sbM = android.support.v4.media.session.c.m(jC, "LocalNotificationData workerDelay is: ", " storage: ");
            sbM.append(jA);
            sbM.append(" currentTime: ");
            sbM.append(jCurrentTimeMillis);
            J1.b(sbM.toString());
            C2537h2.d().a(Math.max(0L, jC - ((jCurrentTimeMillis - jA) / 1000)));
        }
    }

    public void b(C1 c10, Intent intent) {
        if (c10 == null) {
            J1.b("LocalNotificationData is null - cannot generate Notification");
            return;
        }
        if (c10.getFormId() == null) {
            J1.b("Form ID is null - cannot display Notification");
            return;
        }
        Notification notificationA = a(c10, intent);
        if (notificationA == null) {
            J1.b("Notification is null - cannot display Notification");
            return;
        }
        p238p0.E eB = p238p0.E.b(S1.c().d());
        p0.E.b.a(eB.f34189b, new NotificationChannel("Medallia Digital", "Medallia Digital", 4));
        eB.c(f23485c, Integer.parseInt(c10.getFormId()), notificationA);
    }

    public void d() {
        try {
            S1.c().b().unregisterReceiver(f23489g);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
        p238p0.E.b(S1.c().d()).f34189b.cancelAll();
    }

    public void h() {
        if (A1.b().f() || this.f23490a) {
            return;
        }
        J1.e("LocalNotificationService start initialize");
        C2537h2.d().b();
        C2541i0 c2541i0A = C2541i0.a();
        A.a aVar = A.a.LocalNotification;
        if (c2541i0A.c(aVar) > 0) {
            C2541i0.a().a(aVar);
        }
        C2638z3.b().b(C2638z3.a.IS_ON_DESTROY_CALLED, false);
        C2638z3.b().a(C2638z3.a.BG_STARTED_TIMESTAMP);
        A1.b().a(this);
        this.f23490a = true;
        if (A1.b().a() != null) {
            C2638z3 c2638z3B = C2638z3.b();
            C2638z3.a aVar2 = C2638z3.a.LN_DEFERRED_IDS;
            Set<String> setA = c2638z3B.a(aVar2, new HashSet());
            C2638z3.b().b(aVar2, (Set<String>) null);
            C2638z3 c2638z3B2 = C2638z3.b();
            C2638z3.a aVar3 = C2638z3.a.LN_DISPLAYED_IDS;
            Set<String> setA2 = c2638z3B2.a(aVar3, new HashSet());
            C2638z3.b().b(aVar3, (Set<String>) null);
            if (setA != null && !setA.isEmpty()) {
                Iterator<String> it = setA.iterator();
                while (it.hasNext()) {
                    b(it.next());
                }
            }
            if (setA2 == null || setA2.isEmpty()) {
                return;
            }
            Iterator<String> it2 = setA2.iterator();
            while (it2.hasNext()) {
                c(it2.next());
            }
        }
    }

    public void i() {
        if (!this.f23490a) {
            h();
        }
        if (this.f23491b) {
            return;
        }
        J1.e("LocalNotificationService start initialize for results");
        c();
        A1.b().a(this);
        C2537h2.d().e();
        this.f23491b = true;
    }

    @Override // com.medallia.digital.mobilesdk.A1.h
    public void onBackground() {
        J1.e("LocalNotificationService onBackground, isInitForResults:" + this.f23491b);
        if (this.f23491b) {
            d();
            if (C2541i0.a().c(A.a.LocalNotification) > 0) {
                J1.b("LocalNotification DB is not empty - handling BG notifications");
                C2638z3.b().b(C2638z3.a.BG_STARTED_TIMESTAMP, System.currentTimeMillis());
                C2638z3.b().b(C2638z3.a.IS_ON_DESTROY_CALLED, true);
                b();
            } else {
                J1.b("LocalNotification DB is empty");
            }
            C2537h2.d().a();
            this.f23491b = false;
        }
        this.f23490a = false;
    }

    @Override // com.medallia.digital.mobilesdk.A1.h
    public void onForeground() {
        J1.e("LocalNotificationService onForeground");
        h();
    }
}
