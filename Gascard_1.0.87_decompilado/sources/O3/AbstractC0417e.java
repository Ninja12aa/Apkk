package O3;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import c0.C0762k;
import c0.C0764m;
import com.google.android.libraries.barhopper.RecognitionOptions;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0417e {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicInteger f3223a = new AtomicInteger((int) SystemClock.elapsedRealtime());

    /* JADX WARN: Can't wrap try/catch for region: R(67:1|2|3|(1:5)|198|7|(3:174|175|(65:177|(58:179|(1:181)|10|(1:12)|13|(1:15)|16|(49:18|(1:159)|22|(1:24)|25|(1:27)(2:149|(1:154)(1:153))|(1:29)|30|(1:32)(5:137|(1:139)|140|(1:142)(1:148)|(1:144)(2:145|(1:147)))|33|(1:35)(6:116|(4:119|(2:126|127)(1:129)|128|117)|132|133|(1:135)|136)|36|(1:38)(1:115)|(1:40)|41|(32:111|112|(1:47)|48|(1:50)|51|(26:102|(1:106)|(1:55)|56|(22:97|(1:101)|(1:60)|61|(2:63|(1:65)(1:66))|(1:68)|69|(1:71)|72|(1:74)|75|(3:77|(1:80)|81)|82|(1:84)|85|(1:87)|88|(1:90)|91|(1:93)|94|95)|58|(0)|61|(0)|(0)|69|(0)|72|(0)|75|(0)|82|(0)|85|(0)|88|(0)|91|(0)|94|95)|53|(0)|56|(0)|58|(0)|61|(0)|(0)|69|(0)|72|(0)|75|(0)|82|(0)|85|(0)|88|(0)|91|(0)|94|95)|43|(32:107|108|(0)|48|(0)|51|(0)|53|(0)|56|(0)|58|(0)|61|(0)|(0)|69|(0)|72|(0)|75|(0)|82|(0)|85|(0)|88|(0)|91|(0)|94|95)|45|(0)|48|(0)|51|(0)|53|(0)|56|(0)|58|(0)|61|(0)|(0)|69|(0)|72|(0)|75|(0)|82|(0)|85|(0)|88|(0)|91|(0)|94|95)|160|(2:169|170)|(1:168)(1:167)|22|(0)|25|(0)(0)|(0)|30|(0)(0)|33|(0)(0)|36|(0)(0)|(0)|41|(0)|43|(0)|45|(0)|48|(0)|51|(0)|53|(0)|56|(0)|58|(0)|61|(0)|(0)|69|(0)|72|(0)|75|(0)|82|(0)|85|(0)|88|(0)|91|(0)|94|95)|182|(61:184|(1:186)|10|(0)|13|(0)|16|(0)|160|(1:162)|169|170|(1:165)|168|22|(0)|25|(0)(0)|(0)|30|(0)(0)|33|(0)(0)|36|(0)(0)|(0)|41|(0)|43|(0)|45|(0)|48|(0)|51|(0)|53|(0)|56|(0)|58|(0)|61|(0)|(0)|69|(0)|72|(0)|75|(0)|82|(0)|85|(0)|88|(0)|91|(0)|94|95)(1:194)|187|(3:189|(1:191)(1:193)|192)|10|(0)|13|(0)|16|(0)|160|(0)|169|170|(0)|168|22|(0)|25|(0)(0)|(0)|30|(0)(0)|33|(0)(0)|36|(0)(0)|(0)|41|(0)|43|(0)|45|(0)|48|(0)|51|(0)|53|(0)|56|(0)|58|(0)|61|(0)|(0)|69|(0)|72|(0)|75|(0)|82|(0)|85|(0)|88|(0)|91|(0)|94|95))|9|10|(0)|13|(0)|16|(0)|160|(0)|169|170|(0)|168|22|(0)|25|(0)(0)|(0)|30|(0)(0)|33|(0)(0)|36|(0)(0)|(0)|41|(0)|43|(0)|45|(0)|48|(0)|51|(0)|53|(0)|56|(0)|58|(0)|61|(0)|(0)|69|(0)|72|(0)|75|(0)|82|(0)|85|(0)|88|(0)|91|(0)|94|95) */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x015e, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x015f, code lost:
    
        android.util.Log.w("FirebaseMessaging", "Couldn't get own application info: " + r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0016, code lost:
    
        if (r2 != null) goto L11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0370  */
    /* JADX WARN: Type inference failed for: r14v29, types: [int] */
    /* JADX WARN: Type inference failed for: r14v35 */
    /* JADX WARN: Type inference failed for: r14v59 */
    /* JADX WARN: Type inference failed for: r14v60 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0421i a(FirebaseMessagingService firebaseMessagingService, Q3.c cVar) {
        Bundle bundle;
        String string;
        String packageName;
        PackageManager packageManager;
        String w6;
        String w7;
        String x6;
        int i6;
        int i7;
        String x7;
        Uri defaultUri;
        String x8;
        Uri uri;
        Intent launchIntentForPackage;
        PendingIntent activity;
        PendingIntent broadcast;
        String x9;
        Integer valueOf;
        String x10;
        Integer q6;
        Integer q7;
        Integer q8;
        Long v6;
        long[] y2;
        int[] s6;
        ?? r14;
        String x11;
        int i8;
        try {
            ApplicationInfo applicationInfo = firebaseMessagingService.getPackageManager().getApplicationInfo(firebaseMessagingService.getPackageName(), RecognitionOptions.ITF);
            if (applicationInfo != null) {
                bundle = applicationInfo.metaData;
            }
        } catch (PackageManager.NameNotFoundException e5) {
            Log.w("FirebaseMessaging", "Couldn't get own application info: " + e5);
        }
        bundle = Bundle.EMPTY;
        String x12 = cVar.x("gcm.n.android_channel_id");
        int i9 = 0;
        Integer num = null;
        if (Build.VERSION.SDK_INT >= 26) {
            if (firebaseMessagingService.getPackageManager().getApplicationInfo(firebaseMessagingService.getPackageName(), 0).targetSdkVersion >= 26) {
                NotificationManager notificationManager = (NotificationManager) firebaseMessagingService.getSystemService(NotificationManager.class);
                if (!TextUtils.isEmpty(x12)) {
                    if (notificationManager.getNotificationChannel(x12) == null) {
                        Log.w("FirebaseMessaging", "Notification Channel requested (" + x12 + ") has not been created by the app. Manifest configuration, or default, value will be used.");
                    }
                    packageName = firebaseMessagingService.getPackageName();
                    Resources resources = firebaseMessagingService.getResources();
                    packageManager = firebaseMessagingService.getPackageManager();
                    C0764m c0764m = new C0764m(firebaseMessagingService, x12);
                    w6 = cVar.w(resources, packageName, "gcm.n.title");
                    if (!TextUtils.isEmpty(w6)) {
                        c0764m.f6370e = C0764m.b(w6);
                    }
                    w7 = cVar.w(resources, packageName, "gcm.n.body");
                    if (!TextUtils.isEmpty(w7)) {
                        c0764m.f6371f = C0764m.b(w7);
                        C0762k c0762k = new C0762k(0);
                        c0762k.f6356f = C0764m.b(w7);
                        c0764m.f(c0762k);
                    }
                    x6 = cVar.x("gcm.n.icon");
                    if (!TextUtils.isEmpty(x6)) {
                        i7 = resources.getIdentifier(x6, "drawable", packageName);
                        if ((i7 == 0 || !b(resources, i7)) && ((i7 = resources.getIdentifier(x6, "mipmap", packageName)) == 0 || !b(resources, i7))) {
                            Log.w("FirebaseMessaging", "Icon resource " + x6 + " not found. Notification will use default icon.");
                        }
                        c0764m.f6363G.icon = i7;
                        x7 = cVar.x("gcm.n.sound2");
                        if (TextUtils.isEmpty(x7)) {
                            x7 = cVar.x("gcm.n.sound");
                        }
                        if (TextUtils.isEmpty(x7)) {
                            defaultUri = null;
                        } else if (!"default".equals(x7) && resources.getIdentifier(x7, "raw", packageName) != 0) {
                            defaultUri = Uri.parse("android.resource://" + packageName + "/raw/" + x7);
                        } else {
                            defaultUri = RingtoneManager.getDefaultUri(2);
                        }
                        if (defaultUri != null) {
                            c0764m.e(defaultUri);
                        }
                        x8 = cVar.x("gcm.n.click_action");
                        if (!TextUtils.isEmpty(x8)) {
                            launchIntentForPackage = new Intent(x8);
                            launchIntentForPackage.setPackage(packageName);
                            launchIntentForPackage.setFlags(268435456);
                        } else {
                            String x13 = cVar.x("gcm.n.link_android");
                            if (TextUtils.isEmpty(x13)) {
                                x13 = cVar.x("gcm.n.link");
                            }
                            if (!TextUtils.isEmpty(x13)) {
                                uri = Uri.parse(x13);
                            } else {
                                uri = null;
                            }
                            if (uri != null) {
                                launchIntentForPackage = new Intent("android.intent.action.VIEW");
                                launchIntentForPackage.setPackage(packageName);
                                launchIntentForPackage.setData(uri);
                            } else {
                                launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
                                if (launchIntentForPackage == null) {
                                    Log.w("FirebaseMessaging", "No activity found to launch app");
                                }
                            }
                        }
                        AtomicInteger atomicInteger = f3223a;
                        if (launchIntentForPackage == null) {
                            activity = null;
                        } else {
                            launchIntentForPackage.addFlags(67108864);
                            Bundle bundle2 = (Bundle) cVar.f3867L;
                            Bundle bundle3 = new Bundle(bundle2);
                            for (String str : bundle2.keySet()) {
                                if (str.startsWith("google.c.") || str.startsWith("gcm.n.") || str.startsWith("gcm.notification.")) {
                                    bundle3.remove(str);
                                }
                            }
                            launchIntentForPackage.putExtras(bundle3);
                            if (cVar.o("google.c.a.e")) {
                                launchIntentForPackage.putExtra("gcm.n.analytics_data", cVar.E());
                            }
                            activity = PendingIntent.getActivity(firebaseMessagingService, atomicInteger.incrementAndGet(), launchIntentForPackage, 1140850688);
                        }
                        c0764m.f6372g = activity;
                        if (!cVar.o("google.c.a.e")) {
                            broadcast = null;
                        } else {
                            broadcast = PendingIntent.getBroadcast(firebaseMessagingService, atomicInteger.incrementAndGet(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(firebaseMessagingService.getPackageName()).putExtra("wrapped_intent", new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(cVar.E())), 1140850688);
                        }
                        if (broadcast != null) {
                            c0764m.f6363G.deleteIntent = broadcast;
                        }
                        x9 = cVar.x("gcm.n.color");
                        if (!TextUtils.isEmpty(x9)) {
                            try {
                                valueOf = Integer.valueOf(Color.parseColor(x9));
                            } catch (IllegalArgumentException unused) {
                                Log.w("FirebaseMessaging", "Color is invalid: " + x9 + ". Notification will use default color.");
                            }
                            if (valueOf != null) {
                                c0764m.f6390z = valueOf.intValue();
                            }
                            c0764m.c(16, !cVar.o("gcm.n.sticky"));
                            c0764m.f6385u = cVar.o("gcm.n.local_only");
                            x10 = cVar.x("gcm.n.ticker");
                            if (x10 != null) {
                                c0764m.f6363G.tickerText = C0764m.b(x10);
                            }
                            q6 = cVar.q("gcm.n.notification_priority");
                            if (q6 != null) {
                                if (q6.intValue() < -2 || q6.intValue() > 2) {
                                    Log.w("FirebaseMessaging", "notificationPriority is invalid " + q6 + ". Skipping setting notificationPriority.");
                                }
                                if (q6 != null) {
                                    c0764m.f6375k = q6.intValue();
                                }
                                q7 = cVar.q("gcm.n.visibility");
                                if (q7 != null) {
                                    if (q7.intValue() < -1 || q7.intValue() > 1) {
                                        Log.w("NotificationParams", "visibility is invalid: " + q7 + ". Skipping setting visibility.");
                                    }
                                    if (q7 != null) {
                                        c0764m.f6357A = q7.intValue();
                                    }
                                    q8 = cVar.q("gcm.n.notification_count");
                                    if (q8 != null) {
                                        if (q8.intValue() < 0) {
                                            Log.w("FirebaseMessaging", "notificationCount is invalid: " + q8 + ". Skipping setting notificationCount.");
                                        } else {
                                            num = q8;
                                        }
                                    }
                                    if (num != null) {
                                        c0764m.j = num.intValue();
                                    }
                                    v6 = cVar.v();
                                    if (v6 != null) {
                                        c0764m.f6376l = true;
                                        c0764m.f6363G.when = v6.longValue();
                                    }
                                    y2 = cVar.y();
                                    if (y2 != null) {
                                        c0764m.f6363G.vibrate = y2;
                                    }
                                    s6 = cVar.s();
                                    if (s6 != null) {
                                        int i10 = s6[0];
                                        int i11 = s6[1];
                                        int i12 = s6[2];
                                        Notification notification = c0764m.f6363G;
                                        notification.ledARGB = i10;
                                        notification.ledOnMS = i11;
                                        notification.ledOffMS = i12;
                                        if (i11 != 0 && i12 != 0) {
                                            i9 = 1;
                                        }
                                        notification.flags = (notification.flags & (-2)) | i9;
                                    }
                                    boolean o6 = cVar.o("gcm.n.default_sound");
                                    boolean z3 = o6;
                                    if (cVar.o("gcm.n.default_vibrate_timings")) {
                                        z3 = (o6 ? 1 : 0) | 2;
                                    }
                                    r14 = z3;
                                    if (cVar.o("gcm.n.default_light_settings")) {
                                        r14 = (z3 ? 1 : 0) | 4;
                                    }
                                    Notification notification2 = c0764m.f6363G;
                                    notification2.defaults = r14;
                                    if ((r14 & 4) != 0) {
                                        notification2.flags |= 1;
                                    }
                                    x11 = cVar.x("gcm.n.tag");
                                    if (TextUtils.isEmpty(x11)) {
                                        x11 = "FCM-Notification:" + SystemClock.uptimeMillis();
                                    }
                                    return new C0421i(c0764m, x11);
                                }
                                q7 = null;
                                if (q7 != null) {
                                }
                                q8 = cVar.q("gcm.n.notification_count");
                                if (q8 != null) {
                                }
                                if (num != null) {
                                }
                                v6 = cVar.v();
                                if (v6 != null) {
                                }
                                y2 = cVar.y();
                                if (y2 != null) {
                                }
                                s6 = cVar.s();
                                if (s6 != null) {
                                }
                                boolean o62 = cVar.o("gcm.n.default_sound");
                                boolean z32 = o62;
                                if (cVar.o("gcm.n.default_vibrate_timings")) {
                                }
                                r14 = z32;
                                if (cVar.o("gcm.n.default_light_settings")) {
                                }
                                Notification notification22 = c0764m.f6363G;
                                notification22.defaults = r14;
                                if ((r14 & 4) != 0) {
                                }
                                x11 = cVar.x("gcm.n.tag");
                                if (TextUtils.isEmpty(x11)) {
                                }
                                return new C0421i(c0764m, x11);
                            }
                            q6 = null;
                            if (q6 != null) {
                            }
                            q7 = cVar.q("gcm.n.visibility");
                            if (q7 != null) {
                            }
                            q7 = null;
                            if (q7 != null) {
                            }
                            q8 = cVar.q("gcm.n.notification_count");
                            if (q8 != null) {
                            }
                            if (num != null) {
                            }
                            v6 = cVar.v();
                            if (v6 != null) {
                            }
                            y2 = cVar.y();
                            if (y2 != null) {
                            }
                            s6 = cVar.s();
                            if (s6 != null) {
                            }
                            boolean o622 = cVar.o("gcm.n.default_sound");
                            boolean z322 = o622;
                            if (cVar.o("gcm.n.default_vibrate_timings")) {
                            }
                            r14 = z322;
                            if (cVar.o("gcm.n.default_light_settings")) {
                            }
                            Notification notification222 = c0764m.f6363G;
                            notification222.defaults = r14;
                            if ((r14 & 4) != 0) {
                            }
                            x11 = cVar.x("gcm.n.tag");
                            if (TextUtils.isEmpty(x11)) {
                            }
                            return new C0421i(c0764m, x11);
                        }
                        i8 = bundle.getInt("com.google.firebase.messaging.default_notification_color", 0);
                        if (i8 != 0) {
                            try {
                                valueOf = Integer.valueOf(firebaseMessagingService.getColor(i8));
                            } catch (Resources.NotFoundException unused2) {
                                Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
                            }
                            if (valueOf != null) {
                            }
                            c0764m.c(16, !cVar.o("gcm.n.sticky"));
                            c0764m.f6385u = cVar.o("gcm.n.local_only");
                            x10 = cVar.x("gcm.n.ticker");
                            if (x10 != null) {
                            }
                            q6 = cVar.q("gcm.n.notification_priority");
                            if (q6 != null) {
                            }
                            q6 = null;
                            if (q6 != null) {
                            }
                            q7 = cVar.q("gcm.n.visibility");
                            if (q7 != null) {
                            }
                            q7 = null;
                            if (q7 != null) {
                            }
                            q8 = cVar.q("gcm.n.notification_count");
                            if (q8 != null) {
                            }
                            if (num != null) {
                            }
                            v6 = cVar.v();
                            if (v6 != null) {
                            }
                            y2 = cVar.y();
                            if (y2 != null) {
                            }
                            s6 = cVar.s();
                            if (s6 != null) {
                            }
                            boolean o6222 = cVar.o("gcm.n.default_sound");
                            boolean z3222 = o6222;
                            if (cVar.o("gcm.n.default_vibrate_timings")) {
                            }
                            r14 = z3222;
                            if (cVar.o("gcm.n.default_light_settings")) {
                            }
                            Notification notification2222 = c0764m.f6363G;
                            notification2222.defaults = r14;
                            if ((r14 & 4) != 0) {
                            }
                            x11 = cVar.x("gcm.n.tag");
                            if (TextUtils.isEmpty(x11)) {
                            }
                            return new C0421i(c0764m, x11);
                        }
                        valueOf = null;
                        if (valueOf != null) {
                        }
                        c0764m.c(16, !cVar.o("gcm.n.sticky"));
                        c0764m.f6385u = cVar.o("gcm.n.local_only");
                        x10 = cVar.x("gcm.n.ticker");
                        if (x10 != null) {
                        }
                        q6 = cVar.q("gcm.n.notification_priority");
                        if (q6 != null) {
                        }
                        q6 = null;
                        if (q6 != null) {
                        }
                        q7 = cVar.q("gcm.n.visibility");
                        if (q7 != null) {
                        }
                        q7 = null;
                        if (q7 != null) {
                        }
                        q8 = cVar.q("gcm.n.notification_count");
                        if (q8 != null) {
                        }
                        if (num != null) {
                        }
                        v6 = cVar.v();
                        if (v6 != null) {
                        }
                        y2 = cVar.y();
                        if (y2 != null) {
                        }
                        s6 = cVar.s();
                        if (s6 != null) {
                        }
                        boolean o62222 = cVar.o("gcm.n.default_sound");
                        boolean z32222 = o62222;
                        if (cVar.o("gcm.n.default_vibrate_timings")) {
                        }
                        r14 = z32222;
                        if (cVar.o("gcm.n.default_light_settings")) {
                        }
                        Notification notification22222 = c0764m.f6363G;
                        notification22222.defaults = r14;
                        if ((r14 & 4) != 0) {
                        }
                        x11 = cVar.x("gcm.n.tag");
                        if (TextUtils.isEmpty(x11)) {
                        }
                        return new C0421i(c0764m, x11);
                    }
                    i6 = bundle.getInt("com.google.firebase.messaging.default_notification_icon", 0);
                    if (i6 != 0 || !b(resources, i6)) {
                        i6 = packageManager.getApplicationInfo(packageName, 0).icon;
                    }
                    if (i6 == 0 && b(resources, i6)) {
                        i7 = i6;
                    } else {
                        i7 = 17301651;
                    }
                    c0764m.f6363G.icon = i7;
                    x7 = cVar.x("gcm.n.sound2");
                    if (TextUtils.isEmpty(x7)) {
                    }
                    if (TextUtils.isEmpty(x7)) {
                    }
                    if (defaultUri != null) {
                    }
                    x8 = cVar.x("gcm.n.click_action");
                    if (!TextUtils.isEmpty(x8)) {
                    }
                    AtomicInteger atomicInteger2 = f3223a;
                    if (launchIntentForPackage == null) {
                    }
                    c0764m.f6372g = activity;
                    if (!cVar.o("google.c.a.e")) {
                    }
                    if (broadcast != null) {
                    }
                    x9 = cVar.x("gcm.n.color");
                    if (!TextUtils.isEmpty(x9)) {
                    }
                    i8 = bundle.getInt("com.google.firebase.messaging.default_notification_color", 0);
                    if (i8 != 0) {
                    }
                    valueOf = null;
                    if (valueOf != null) {
                    }
                    c0764m.c(16, !cVar.o("gcm.n.sticky"));
                    c0764m.f6385u = cVar.o("gcm.n.local_only");
                    x10 = cVar.x("gcm.n.ticker");
                    if (x10 != null) {
                    }
                    q6 = cVar.q("gcm.n.notification_priority");
                    if (q6 != null) {
                    }
                    q6 = null;
                    if (q6 != null) {
                    }
                    q7 = cVar.q("gcm.n.visibility");
                    if (q7 != null) {
                    }
                    q7 = null;
                    if (q7 != null) {
                    }
                    q8 = cVar.q("gcm.n.notification_count");
                    if (q8 != null) {
                    }
                    if (num != null) {
                    }
                    v6 = cVar.v();
                    if (v6 != null) {
                    }
                    y2 = cVar.y();
                    if (y2 != null) {
                    }
                    s6 = cVar.s();
                    if (s6 != null) {
                    }
                    boolean o622222 = cVar.o("gcm.n.default_sound");
                    boolean z322222 = o622222;
                    if (cVar.o("gcm.n.default_vibrate_timings")) {
                    }
                    r14 = z322222;
                    if (cVar.o("gcm.n.default_light_settings")) {
                    }
                    Notification notification222222 = c0764m.f6363G;
                    notification222222.defaults = r14;
                    if ((r14 & 4) != 0) {
                    }
                    x11 = cVar.x("gcm.n.tag");
                    if (TextUtils.isEmpty(x11)) {
                    }
                    return new C0421i(c0764m, x11);
                }
                x12 = bundle.getString("com.google.firebase.messaging.default_notification_channel_id");
                if (!TextUtils.isEmpty(x12)) {
                    if (notificationManager.getNotificationChannel(x12) == null) {
                        Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                    }
                    packageName = firebaseMessagingService.getPackageName();
                    Resources resources2 = firebaseMessagingService.getResources();
                    packageManager = firebaseMessagingService.getPackageManager();
                    C0764m c0764m2 = new C0764m(firebaseMessagingService, x12);
                    w6 = cVar.w(resources2, packageName, "gcm.n.title");
                    if (!TextUtils.isEmpty(w6)) {
                    }
                    w7 = cVar.w(resources2, packageName, "gcm.n.body");
                    if (!TextUtils.isEmpty(w7)) {
                    }
                    x6 = cVar.x("gcm.n.icon");
                    if (!TextUtils.isEmpty(x6)) {
                    }
                    i6 = bundle.getInt("com.google.firebase.messaging.default_notification_icon", 0);
                    if (i6 != 0) {
                    }
                    i6 = packageManager.getApplicationInfo(packageName, 0).icon;
                    if (i6 == 0) {
                    }
                    i7 = 17301651;
                    c0764m2.f6363G.icon = i7;
                    x7 = cVar.x("gcm.n.sound2");
                    if (TextUtils.isEmpty(x7)) {
                    }
                    if (TextUtils.isEmpty(x7)) {
                    }
                    if (defaultUri != null) {
                    }
                    x8 = cVar.x("gcm.n.click_action");
                    if (!TextUtils.isEmpty(x8)) {
                    }
                    AtomicInteger atomicInteger22 = f3223a;
                    if (launchIntentForPackage == null) {
                    }
                    c0764m2.f6372g = activity;
                    if (!cVar.o("google.c.a.e")) {
                    }
                    if (broadcast != null) {
                    }
                    x9 = cVar.x("gcm.n.color");
                    if (!TextUtils.isEmpty(x9)) {
                    }
                    i8 = bundle.getInt("com.google.firebase.messaging.default_notification_color", 0);
                    if (i8 != 0) {
                    }
                    valueOf = null;
                    if (valueOf != null) {
                    }
                    c0764m2.c(16, !cVar.o("gcm.n.sticky"));
                    c0764m2.f6385u = cVar.o("gcm.n.local_only");
                    x10 = cVar.x("gcm.n.ticker");
                    if (x10 != null) {
                    }
                    q6 = cVar.q("gcm.n.notification_priority");
                    if (q6 != null) {
                    }
                    q6 = null;
                    if (q6 != null) {
                    }
                    q7 = cVar.q("gcm.n.visibility");
                    if (q7 != null) {
                    }
                    q7 = null;
                    if (q7 != null) {
                    }
                    q8 = cVar.q("gcm.n.notification_count");
                    if (q8 != null) {
                    }
                    if (num != null) {
                    }
                    v6 = cVar.v();
                    if (v6 != null) {
                    }
                    y2 = cVar.y();
                    if (y2 != null) {
                    }
                    s6 = cVar.s();
                    if (s6 != null) {
                    }
                    boolean o6222222 = cVar.o("gcm.n.default_sound");
                    boolean z3222222 = o6222222;
                    if (cVar.o("gcm.n.default_vibrate_timings")) {
                    }
                    r14 = z3222222;
                    if (cVar.o("gcm.n.default_light_settings")) {
                    }
                    Notification notification2222222 = c0764m2.f6363G;
                    notification2222222.defaults = r14;
                    if ((r14 & 4) != 0) {
                    }
                    x11 = cVar.x("gcm.n.tag");
                    if (TextUtils.isEmpty(x11)) {
                    }
                    return new C0421i(c0764m2, x11);
                }
                Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                x12 = "fcm_fallback_notification_channel";
                if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                    int identifier = firebaseMessagingService.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", firebaseMessagingService.getPackageName());
                    if (identifier == 0) {
                        Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                        string = "Misc";
                    } else {
                        string = firebaseMessagingService.getString(identifier);
                    }
                    notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", string, 3));
                }
                packageName = firebaseMessagingService.getPackageName();
                Resources resources22 = firebaseMessagingService.getResources();
                packageManager = firebaseMessagingService.getPackageManager();
                C0764m c0764m22 = new C0764m(firebaseMessagingService, x12);
                w6 = cVar.w(resources22, packageName, "gcm.n.title");
                if (!TextUtils.isEmpty(w6)) {
                }
                w7 = cVar.w(resources22, packageName, "gcm.n.body");
                if (!TextUtils.isEmpty(w7)) {
                }
                x6 = cVar.x("gcm.n.icon");
                if (!TextUtils.isEmpty(x6)) {
                }
                i6 = bundle.getInt("com.google.firebase.messaging.default_notification_icon", 0);
                if (i6 != 0) {
                }
                i6 = packageManager.getApplicationInfo(packageName, 0).icon;
                if (i6 == 0) {
                }
                i7 = 17301651;
                c0764m22.f6363G.icon = i7;
                x7 = cVar.x("gcm.n.sound2");
                if (TextUtils.isEmpty(x7)) {
                }
                if (TextUtils.isEmpty(x7)) {
                }
                if (defaultUri != null) {
                }
                x8 = cVar.x("gcm.n.click_action");
                if (!TextUtils.isEmpty(x8)) {
                }
                AtomicInteger atomicInteger222 = f3223a;
                if (launchIntentForPackage == null) {
                }
                c0764m22.f6372g = activity;
                if (!cVar.o("google.c.a.e")) {
                }
                if (broadcast != null) {
                }
                x9 = cVar.x("gcm.n.color");
                if (!TextUtils.isEmpty(x9)) {
                }
                i8 = bundle.getInt("com.google.firebase.messaging.default_notification_color", 0);
                if (i8 != 0) {
                }
                valueOf = null;
                if (valueOf != null) {
                }
                c0764m22.c(16, !cVar.o("gcm.n.sticky"));
                c0764m22.f6385u = cVar.o("gcm.n.local_only");
                x10 = cVar.x("gcm.n.ticker");
                if (x10 != null) {
                }
                q6 = cVar.q("gcm.n.notification_priority");
                if (q6 != null) {
                }
                q6 = null;
                if (q6 != null) {
                }
                q7 = cVar.q("gcm.n.visibility");
                if (q7 != null) {
                }
                q7 = null;
                if (q7 != null) {
                }
                q8 = cVar.q("gcm.n.notification_count");
                if (q8 != null) {
                }
                if (num != null) {
                }
                v6 = cVar.v();
                if (v6 != null) {
                }
                y2 = cVar.y();
                if (y2 != null) {
                }
                s6 = cVar.s();
                if (s6 != null) {
                }
                boolean o62222222 = cVar.o("gcm.n.default_sound");
                boolean z32222222 = o62222222;
                if (cVar.o("gcm.n.default_vibrate_timings")) {
                }
                r14 = z32222222;
                if (cVar.o("gcm.n.default_light_settings")) {
                }
                Notification notification22222222 = c0764m22.f6363G;
                notification22222222.defaults = r14;
                if ((r14 & 4) != 0) {
                }
                x11 = cVar.x("gcm.n.tag");
                if (TextUtils.isEmpty(x11)) {
                }
                return new C0421i(c0764m22, x11);
            }
        }
        x12 = null;
        packageName = firebaseMessagingService.getPackageName();
        Resources resources222 = firebaseMessagingService.getResources();
        packageManager = firebaseMessagingService.getPackageManager();
        C0764m c0764m222 = new C0764m(firebaseMessagingService, x12);
        w6 = cVar.w(resources222, packageName, "gcm.n.title");
        if (!TextUtils.isEmpty(w6)) {
        }
        w7 = cVar.w(resources222, packageName, "gcm.n.body");
        if (!TextUtils.isEmpty(w7)) {
        }
        x6 = cVar.x("gcm.n.icon");
        if (!TextUtils.isEmpty(x6)) {
        }
        i6 = bundle.getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (i6 != 0) {
        }
        i6 = packageManager.getApplicationInfo(packageName, 0).icon;
        if (i6 == 0) {
        }
        i7 = 17301651;
        c0764m222.f6363G.icon = i7;
        x7 = cVar.x("gcm.n.sound2");
        if (TextUtils.isEmpty(x7)) {
        }
        if (TextUtils.isEmpty(x7)) {
        }
        if (defaultUri != null) {
        }
        x8 = cVar.x("gcm.n.click_action");
        if (!TextUtils.isEmpty(x8)) {
        }
        AtomicInteger atomicInteger2222 = f3223a;
        if (launchIntentForPackage == null) {
        }
        c0764m222.f6372g = activity;
        if (!cVar.o("google.c.a.e")) {
        }
        if (broadcast != null) {
        }
        x9 = cVar.x("gcm.n.color");
        if (!TextUtils.isEmpty(x9)) {
        }
        i8 = bundle.getInt("com.google.firebase.messaging.default_notification_color", 0);
        if (i8 != 0) {
        }
        valueOf = null;
        if (valueOf != null) {
        }
        c0764m222.c(16, !cVar.o("gcm.n.sticky"));
        c0764m222.f6385u = cVar.o("gcm.n.local_only");
        x10 = cVar.x("gcm.n.ticker");
        if (x10 != null) {
        }
        q6 = cVar.q("gcm.n.notification_priority");
        if (q6 != null) {
        }
        q6 = null;
        if (q6 != null) {
        }
        q7 = cVar.q("gcm.n.visibility");
        if (q7 != null) {
        }
        q7 = null;
        if (q7 != null) {
        }
        q8 = cVar.q("gcm.n.notification_count");
        if (q8 != null) {
        }
        if (num != null) {
        }
        v6 = cVar.v();
        if (v6 != null) {
        }
        y2 = cVar.y();
        if (y2 != null) {
        }
        s6 = cVar.s();
        if (s6 != null) {
        }
        boolean o622222222 = cVar.o("gcm.n.default_sound");
        boolean z322222222 = o622222222;
        if (cVar.o("gcm.n.default_vibrate_timings")) {
        }
        r14 = z322222222;
        if (cVar.o("gcm.n.default_light_settings")) {
        }
        Notification notification222222222 = c0764m222.f6363G;
        notification222222222.defaults = r14;
        if ((r14 & 4) != 0) {
        }
        x11 = cVar.x("gcm.n.tag");
        if (TextUtils.isEmpty(x11)) {
        }
        return new C0421i(c0764m222, x11);
    }

    public static boolean b(Resources resources, int i6) {
        if (Build.VERSION.SDK_INT != 26) {
            return true;
        }
        try {
            if (!(resources.getDrawable(i6, null) instanceof AdaptiveIconDrawable)) {
                return true;
            }
            Log.e("FirebaseMessaging", "Adaptive icons cannot be used in notifications. Ignoring icon id: " + i6);
            return false;
        } catch (Resources.NotFoundException unused) {
            Log.e("FirebaseMessaging", "Couldn't find resource " + i6 + ", treating it as an invalid icon");
            return false;
        }
    }
}
