package p238p0;

import android.app.Notification;
import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: NotificationCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class u extends B {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f34283e;

    public u() {
    }

    public u(w wVar) {
        g(wVar);
    }

    @Override // p238p0.B
    public final void b(C c10) {
        Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(c10.f34179b).setBigContentTitle(this.f34175b).bigText(this.f34283e);
        if (this.f34177d) {
            bigTextStyleBigText.setSummaryText(this.f34176c);
        }
    }

    @Override // p238p0.B
    public final void c(@NonNull Bundle bundle) {
        super.c(bundle);
        bundle.remove("android.bigText");
    }

    @Override // p238p0.B
    @NonNull
    public final String e() {
        return "androidx.core.app.NotificationCompat$BigTextStyle";
    }

    @Override // p238p0.B
    public final void f(@NonNull Bundle bundle) {
        super.f(bundle);
        this.f34283e = bundle.getCharSequence("android.bigText");
    }
}
