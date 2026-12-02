package c0;

import android.app.Notification;
import android.os.Build;
import android.os.Bundle;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: c0.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0746E {

    /* renamed from: a, reason: collision with root package name */
    public C0764m f6288a;

    /* renamed from: b, reason: collision with root package name */
    public CharSequence f6289b;

    /* renamed from: c, reason: collision with root package name */
    public CharSequence f6290c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6291d = false;

    /* JADX WARN: Removed duplicated region for block: B:31:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC0746E c(Notification notification) {
        AbstractC0746E abstractC0746E;
        Bundle bundle = notification.extras;
        if (bundle != null) {
            String string = bundle.getString("androidx.core.app.extra.COMPAT_TEMPLATE");
            int i6 = 1;
            if (string != null) {
                char c6 = 65535;
                switch (string.hashCode()) {
                    case -1915466044:
                        if (string.equals("androidx.core.app.NotificationCompat$ProgressStyle")) {
                            c6 = 0;
                            break;
                        }
                        break;
                    case -716705180:
                        if (string.equals("androidx.core.app.NotificationCompat$DecoratedCustomViewStyle")) {
                            c6 = 1;
                            break;
                        }
                        break;
                    case -171946061:
                        if (string.equals("androidx.core.app.NotificationCompat$BigPictureStyle")) {
                            c6 = 2;
                            break;
                        }
                        break;
                    case 714386739:
                        if (string.equals("androidx.core.app.NotificationCompat$CallStyle")) {
                            c6 = 3;
                            break;
                        }
                        break;
                    case 912942987:
                        if (string.equals("androidx.core.app.NotificationCompat$InboxStyle")) {
                            c6 = 4;
                            break;
                        }
                        break;
                    case 919595044:
                        if (string.equals("androidx.core.app.NotificationCompat$BigTextStyle")) {
                            c6 = 5;
                            break;
                        }
                        break;
                    case 2090799565:
                        if (string.equals("androidx.core.app.NotificationCompat$MessagingStyle")) {
                            c6 = 6;
                            break;
                        }
                        break;
                }
                switch (c6) {
                    case 0:
                        abstractC0746E = new C0745D();
                        break;
                    case 1:
                        abstractC0746E = new H0.a(i6);
                        break;
                    case 2:
                        abstractC0746E = new AbstractC0746E();
                        break;
                    case 3:
                        abstractC0746E = new AbstractC0746E();
                        break;
                    case 4:
                        abstractC0746E = new C0762k(1);
                        break;
                    case 5:
                        abstractC0746E = new C0762k(0);
                        break;
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        abstractC0746E = new z();
                        break;
                }
                if (abstractC0746E == null) {
                    if (!bundle.containsKey("android.selfDisplayName") && !bundle.containsKey("android.messagingStyleUser")) {
                        if (!bundle.containsKey("android.picture") && !bundle.containsKey("android.pictureIcon")) {
                            if (bundle.containsKey("android.bigText")) {
                                abstractC0746E = new C0762k(0);
                            } else if (bundle.containsKey("android.textLines")) {
                                abstractC0746E = new C0762k(1);
                            } else if (bundle.containsKey("android.callType")) {
                                abstractC0746E = new AbstractC0746E();
                            } else if (!bundle.containsKey("android.progressSegments") && !bundle.containsKey("android.progressPoints")) {
                                String string2 = bundle.getString("android.template");
                                if (string2 != null) {
                                    if (string2.equals(Notification.BigPictureStyle.class.getName())) {
                                        abstractC0746E = new AbstractC0746E();
                                    } else if (string2.equals(Notification.BigTextStyle.class.getName())) {
                                        abstractC0746E = new C0762k(0);
                                    } else if (string2.equals(Notification.InboxStyle.class.getName())) {
                                        abstractC0746E = new C0762k(1);
                                    } else if (Build.VERSION.SDK_INT >= 36 && string2.equals(Notification.ProgressStyle.class.getName())) {
                                        abstractC0746E = new C0745D();
                                    } else if (string2.equals(Notification.MessagingStyle.class.getName())) {
                                        abstractC0746E = new z();
                                    } else if (string2.equals(Notification.DecoratedCustomViewStyle.class.getName())) {
                                        abstractC0746E = new H0.a(i6);
                                    }
                                }
                                abstractC0746E = null;
                            } else {
                                abstractC0746E = new C0745D();
                            }
                        } else {
                            abstractC0746E = new AbstractC0746E();
                        }
                    } else {
                        abstractC0746E = new z();
                    }
                }
                if (abstractC0746E != null) {
                    try {
                        abstractC0746E.e(bundle);
                        return abstractC0746E;
                    } catch (ClassCastException unused) {
                        return null;
                    }
                }
            }
            abstractC0746E = null;
            if (abstractC0746E == null) {
            }
            if (abstractC0746E != null) {
            }
        }
        return null;
    }

    public void a(Bundle bundle) {
        if (this.f6291d) {
            bundle.putCharSequence("android.summaryText", this.f6290c);
        }
        CharSequence charSequence = this.f6289b;
        if (charSequence != null) {
            bundle.putCharSequence("android.title.big", charSequence);
        }
        String d6 = d();
        if (d6 != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", d6);
        }
    }

    public abstract void b(C0750I c0750i);

    public String d() {
        return null;
    }

    public void e(Bundle bundle) {
        if (bundle.containsKey("android.summaryText")) {
            this.f6290c = bundle.getCharSequence("android.summaryText");
            this.f6291d = true;
        }
        this.f6289b = bundle.getCharSequence("android.title.big");
    }
}
