package I;

import android.app.Notification;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class E extends J {

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f2873e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f2874f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public U f2875g;

    /* renamed from: h, reason: collision with root package name */
    public CharSequence f2876h;

    /* renamed from: i, reason: collision with root package name */
    public Boolean f2877i;

    public E() {
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0193 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x019d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static E e(Notification notification) {
        J j9;
        int i9 = 0;
        Bundle bundle = notification.extras;
        if (bundle != null) {
            String string = bundle.getString("androidx.core.app.extra.COMPAT_TEMPLATE");
            if (string != null) {
                switch (string) {
                    case "androidx.core.app.NotificationCompat$ProgressStyle":
                        j9 = new I();
                        break;
                    case "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle":
                        j9 = new x(i9);
                        break;
                    case "androidx.core.app.NotificationCompat$BigPictureStyle":
                        j9 = new C0065n();
                        break;
                    case "androidx.core.app.NotificationCompat$CallStyle":
                        j9 = new C0072v();
                        break;
                    case "androidx.core.app.NotificationCompat$InboxStyle":
                        j9 = new C0066o(1);
                        break;
                    case "androidx.core.app.NotificationCompat$BigTextStyle":
                        j9 = new C0066o(0);
                        break;
                    case "androidx.core.app.NotificationCompat$MessagingStyle":
                        j9 = new E();
                        break;
                }
                if (j9 == null) {
                    if (bundle.containsKey("android.selfDisplayName") || bundle.containsKey("android.messagingStyleUser")) {
                        j9 = new E();
                    } else if (bundle.containsKey("android.picture") || bundle.containsKey("android.pictureIcon")) {
                        j9 = new C0065n();
                    } else if (bundle.containsKey("android.bigText")) {
                        j9 = new C0066o(0);
                    } else if (bundle.containsKey("android.textLines")) {
                        j9 = new C0066o(1);
                    } else if (bundle.containsKey("android.callType")) {
                        j9 = new C0072v();
                    } else if (bundle.containsKey("android.progressSegments") || bundle.containsKey("android.progressPoints")) {
                        j9 = new I();
                    } else {
                        String string2 = bundle.getString("android.template");
                        if (string2 != null) {
                            if (string2.equals(Notification.BigPictureStyle.class.getName())) {
                                j9 = new C0065n();
                            } else if (string2.equals(Notification.BigTextStyle.class.getName())) {
                                j9 = new C0066o(0);
                            } else if (string2.equals(Notification.InboxStyle.class.getName())) {
                                j9 = new C0066o(1);
                            } else if (Build.VERSION.SDK_INT >= 36 && string2.equals(D6.q.b().getName())) {
                                j9 = new I();
                            } else if (string2.equals(Notification.MessagingStyle.class.getName())) {
                                j9 = new E();
                            } else if (string2.equals(Notification.DecoratedCustomViewStyle.class.getName())) {
                                j9 = new x(i9);
                            }
                        }
                        j9 = null;
                    }
                }
                if (j9 != null) {
                    try {
                        j9.d(bundle);
                    } catch (ClassCastException unused) {
                    }
                    if (j9 instanceof E) {
                        return null;
                    }
                    return (E) j9;
                }
            }
            j9 = null;
            if (j9 == null) {
            }
            if (j9 != null) {
            }
        }
        j9 = null;
        if (j9 instanceof E) {
        }
    }

    @Override // I.J
    public final void a(Bundle bundle) {
        super.a(bundle);
        bundle.putCharSequence("android.selfDisplayName", this.f2875g.f2917a);
        bundle.putBundle("android.messagingStyleUser", this.f2875g.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.f2876h);
        if (this.f2876h != null && this.f2877i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.f2876h);
        }
        ArrayList arrayList = this.f2873e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", D.a(arrayList));
        }
        ArrayList arrayList2 = this.f2874f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", D.a(arrayList2));
        }
        Boolean bool = this.f2877i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    @Override // I.J
    public final void b(H1.E e9) {
        Notification.MessagingStyle b9;
        this.f2877i = Boolean.valueOf(f());
        if (Build.VERSION.SDK_INT >= 28) {
            U u6 = this.f2875g;
            u6.getClass();
            b9 = A.a(L.d(u6));
        } else {
            b9 = y.b(this.f2875g.f2917a);
        }
        Iterator it = this.f2873e.iterator();
        while (it.hasNext()) {
            y.a(b9, ((D) it.next()).c());
        }
        if (Build.VERSION.SDK_INT >= 26) {
            Iterator it2 = this.f2874f.iterator();
            while (it2.hasNext()) {
                z.a(b9, ((D) it2.next()).c());
            }
        }
        if (this.f2877i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
            y.c(b9, this.f2876h);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            A.b(b9, this.f2877i.booleanValue());
        }
        b9.setBuilder((Notification.Builder) e9.f2521d);
    }

    @Override // I.J
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    @Override // I.J
    public final void d(Bundle bundle) {
        super.d(bundle);
        ArrayList arrayList = this.f2873e;
        arrayList.clear();
        if (bundle.containsKey("android.messagingStyleUser")) {
            this.f2875g = U.a(bundle.getBundle("android.messagingStyleUser"));
        } else {
            String string = bundle.getString("android.selfDisplayName");
            U u6 = new U();
            u6.f2917a = string;
            u6.f2918b = null;
            u6.f2919c = null;
            u6.f2920d = null;
            u6.f2921e = false;
            u6.f2922f = false;
            this.f2875g = u6;
        }
        CharSequence charSequence = bundle.getCharSequence("android.conversationTitle");
        this.f2876h = charSequence;
        if (charSequence == null) {
            this.f2876h = bundle.getCharSequence("android.hiddenConversationTitle");
        }
        Parcelable[] parcelableArray = bundle.getParcelableArray("android.messages");
        if (parcelableArray != null) {
            arrayList.addAll(D.b(parcelableArray));
        }
        Parcelable[] parcelableArray2 = bundle.getParcelableArray("android.messages.historic");
        if (parcelableArray2 != null) {
            this.f2874f.addAll(D.b(parcelableArray2));
        }
        if (bundle.containsKey("android.isGroupConversation")) {
            this.f2877i = Boolean.valueOf(bundle.getBoolean("android.isGroupConversation"));
        }
    }

    public final boolean f() {
        C0068q c0068q = this.f2891a;
        if (c0068q != null && c0068q.f2980a.getApplicationInfo().targetSdkVersion < 28 && this.f2877i == null) {
            return this.f2876h != null;
        }
        Boolean bool = this.f2877i;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public E(U u6) {
        if (!TextUtils.isEmpty(u6.f2917a)) {
            this.f2875g = u6;
            return;
        }
        throw new IllegalArgumentException("User's name must not be empty.");
    }
}
