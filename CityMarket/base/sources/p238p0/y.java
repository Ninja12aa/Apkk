package p238p0;

import android.app.Notification;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: NotificationCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class y extends B {

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class a {
        private a() {
        }

        public static Notification.Style a() {
            return new Notification.DecoratedCustomViewStyle();
        }
    }

    @Override // p238p0.B
    public final void b(C c10) {
        c10.f34179b.setStyle(a.a());
    }

    @Override // p238p0.B
    @NonNull
    public final String e() {
        return "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle";
    }
}
