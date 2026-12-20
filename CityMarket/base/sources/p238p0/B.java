package p238p0;

import android.app.Notification;
import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: NotificationCompat.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w f34174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CharSequence f34175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f34176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f34177d = false;

    /* JADX WARN: Code duplicated, block: B:42:0x0080  */
    /* JADX WARN: Code duplicated, block: B:66:0x00de  */
    public static B d(@NonNull Notification notification) {
        B a10;
        Bundle bundle = notification.extras;
        if (bundle == null) {
            return null;
        }
        String string = bundle.getString("androidx.core.app.extra.COMPAT_TEMPLATE");
        if (string != null) {
            switch (string) {
                case "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle":
                    a10 = new y();
                    break;
                case "androidx.core.app.NotificationCompat$BigPictureStyle":
                    a10 = new t();
                    break;
                case "androidx.core.app.NotificationCompat$CallStyle":
                    a10 = new x();
                    break;
                case "androidx.core.app.NotificationCompat$InboxStyle":
                    a10 = new z();
                    break;
                case "androidx.core.app.NotificationCompat$BigTextStyle":
                    a10 = new u();
                    break;
                case "androidx.core.app.NotificationCompat$MessagingStyle":
                    a10 = new A();
                    break;
                default:
                    a10 = null;
                    break;
            }
        } else {
            a10 = null;
        }
        if (a10 == null) {
            if (bundle.containsKey("android.selfDisplayName") || bundle.containsKey("android.messagingStyleUser")) {
                a10 = new A();
            } else if (bundle.containsKey("android.picture") || bundle.containsKey("android.pictureIcon")) {
                a10 = new t();
            } else if (bundle.containsKey("android.bigText")) {
                a10 = new u();
            } else if (bundle.containsKey("android.textLines")) {
                a10 = new z();
            } else if (bundle.containsKey("android.callType")) {
                a10 = new x();
            } else {
                String string2 = bundle.getString("android.template");
                if (string2 == null) {
                    a10 = null;
                } else if (string2.equals(Notification.BigPictureStyle.class.getName())) {
                    a10 = new t();
                } else if (string2.equals(Notification.BigTextStyle.class.getName())) {
                    a10 = new u();
                } else if (string2.equals(Notification.InboxStyle.class.getName())) {
                    a10 = new z();
                } else if (string2.equals(Notification.MessagingStyle.class.getName())) {
                    a10 = new A();
                } else if (string2.equals(Notification.DecoratedCustomViewStyle.class.getName())) {
                    a10 = new y();
                } else {
                    a10 = null;
                }
            }
        }
        if (a10 == null) {
            return null;
        }
        try {
            a10.f(bundle);
            return a10;
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public void a(@NonNull Bundle bundle) {
        if (this.f34177d) {
            bundle.putCharSequence("android.summaryText", this.f34176c);
        }
        CharSequence charSequence = this.f34175b;
        if (charSequence != null) {
            bundle.putCharSequence("android.title.big", charSequence);
        }
        String strE = e();
        if (strE != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", strE);
        }
    }

    public void b(C c10) {
    }

    public void c(@NonNull Bundle bundle) {
        bundle.remove("android.summaryText");
        bundle.remove("android.title.big");
        bundle.remove("androidx.core.app.extra.COMPAT_TEMPLATE");
    }

    public String e() {
        return null;
    }

    public void f(@NonNull Bundle bundle) {
        if (bundle.containsKey("android.summaryText")) {
            this.f34176c = bundle.getCharSequence("android.summaryText");
            this.f34177d = true;
        }
        this.f34175b = bundle.getCharSequence("android.title.big");
    }

    public final void g(w wVar) {
        if (this.f34174a != wVar) {
            this.f34174a = wVar;
            if (wVar != null) {
                wVar.h(this);
            }
        }
    }
}
