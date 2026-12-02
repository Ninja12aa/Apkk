package n1;

import M1.C0153z;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import c0.C0757f;
import c0.C0764m;
import c0.N;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1477a {

    /* renamed from: a, reason: collision with root package name */
    public final Context f12108a;

    /* renamed from: b, reason: collision with root package name */
    public C0764m f12109b;

    public C1477a(Context context, C0757f c0757f) {
        this.f12108a = context;
        C0764m c0764m = new C0764m(context, "geolocator_channel_01");
        c0764m.f6375k = 1;
        this.f12109b = c0764m;
        b(c0757f, false);
    }

    public final void a(String str) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 26) {
            N n6 = new N(this.f12108a);
            NotificationChannel notificationChannel = new NotificationChannel("geolocator_channel_01", str, 0);
            notificationChannel.setLockscreenVisibility(0);
            if (i6 >= 26) {
                n6.f6318b.createNotificationChannel(notificationChannel);
            }
        }
    }

    public final void b(C0757f c0757f, boolean z3) {
        PendingIntent pendingIntent;
        C0153z c0153z = (C0153z) c0757f.f6340g;
        String str = c0153z.f2105a;
        String str2 = c0153z.f2106b;
        Context context = this.f12108a;
        int identifier = context.getResources().getIdentifier(str, str2, context.getPackageName());
        if (identifier == 0) {
            context.getResources().getIdentifier("ic_launcher.png", "mipmap", context.getPackageName());
        }
        C0764m c0764m = this.f12109b;
        String str3 = (String) c0757f.f6337d;
        c0764m.getClass();
        c0764m.f6370e = C0764m.b(str3);
        c0764m.f6363G.icon = identifier;
        c0764m.f6371f = C0764m.b((String) c0757f.f6338e);
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.setPackage(null);
            launchIntentForPackage.setFlags(270532608);
            pendingIntent = PendingIntent.getActivity(context, 0, launchIntentForPackage, 201326592);
        } else {
            pendingIntent = null;
        }
        c0764m.f6372g = pendingIntent;
        c0764m.c(2, c0757f.f6336c);
        this.f12109b = c0764m;
        Integer num = (Integer) c0757f.f6341h;
        if (num != null) {
            c0764m.f6390z = num.intValue();
            this.f12109b = c0764m;
        }
        if (z3) {
            new N(context).b(null, 75415, this.f12109b.a());
        }
    }
}
