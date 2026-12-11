package k0;

import C0.C0058o;
import android.app.Notification;

/* loaded from: classes.dex */
public final class j extends K3.e {

    /* renamed from: T, reason: collision with root package name */
    public CharSequence f10415T;

    @Override // K3.e
    public final void q(C0058o c0058o) {
        new Notification.BigTextStyle((Notification.Builder) c0058o.f701T).setBigContentTitle(null).bigText(this.f10415T);
    }

    @Override // K3.e
    public final String u() {
        return "androidx.core.app.NotificationCompat$BigTextStyle";
    }
}
