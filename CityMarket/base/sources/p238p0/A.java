package p238p0;

import C0.e;
import android.app.Notification;
import android.app.Person;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.medallia.digital.mobilesdk.S0;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: NotificationCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class A extends B {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f34163e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f34164f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public H f34165g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f34166h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f34167i;

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class a {
        private a() {
        }

        public static Notification.MessagingStyle a(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
            return messagingStyle.addMessage(message);
        }

        public static Notification.MessagingStyle b(CharSequence charSequence) {
            return new Notification.MessagingStyle(charSequence);
        }

        public static Notification.MessagingStyle c(Notification.MessagingStyle messagingStyle, CharSequence charSequence) {
            return messagingStyle.setConversationTitle(charSequence);
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class b {
        private b() {
        }

        public static Notification.MessagingStyle a(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
            return messagingStyle.addHistoricMessage(message);
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class c {
        private c() {
        }

        public static Notification.MessagingStyle a(Person person) {
            return new Notification.MessagingStyle(person);
        }

        public static Notification.MessagingStyle b(Notification.MessagingStyle messagingStyle, boolean z10) {
            return messagingStyle.setGroupConversation(z10);
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CharSequence f34168a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f34169b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final H f34170c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Bundle f34171d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f34172e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Uri f34173f;

        /* JADX INFO: compiled from: NotificationCompat.java */
        public static class a {
            private a() {
            }

            public static Notification.MessagingStyle.Message a(CharSequence charSequence, long j10, CharSequence charSequence2) {
                return new Notification.MessagingStyle.Message(charSequence, j10, charSequence2);
            }

            public static Notification.MessagingStyle.Message b(Notification.MessagingStyle.Message message, String str, Uri uri) {
                return message.setData(str, uri);
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        public static class b {
            private b() {
            }

            public static Parcelable a(Person person) {
                return person;
            }

            public static Notification.MessagingStyle.Message b(CharSequence charSequence, long j10, Person person) {
                return new Notification.MessagingStyle.Message(charSequence, j10, person);
            }
        }

        @Deprecated
        public d(CharSequence charSequence, long j10, CharSequence charSequence2) {
            H.b bVar = new H.b();
            bVar.f34211a = charSequence2;
            this(charSequence, j10, new H(bVar));
        }

        public d(CharSequence charSequence, long j10, H h10) {
            this.f34171d = new Bundle();
            this.f34168a = charSequence;
            this.f34169b = j10;
            this.f34170c = h10;
        }

        @NonNull
        public static Bundle[] a(@NonNull ArrayList arrayList) {
            Bundle[] bundleArr = new Bundle[arrayList.size()];
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                d dVar = (d) arrayList.get(i10);
                dVar.getClass();
                Bundle bundle = new Bundle();
                CharSequence charSequence = dVar.f34168a;
                if (charSequence != null) {
                    bundle.putCharSequence("text", charSequence);
                }
                bundle.putLong(CrashHianalyticsData.TIME, dVar.f34169b);
                H h10 = dVar.f34170c;
                if (h10 != null) {
                    bundle.putCharSequence("sender", h10.f34205a);
                    if (Build.VERSION.SDK_INT >= 28) {
                        bundle.putParcelable("sender_person", b.a(H.a.b(h10)));
                    } else {
                        bundle.putBundle("person", h10.b());
                    }
                }
                String str = dVar.f34172e;
                if (str != null) {
                    bundle.putString(S0.f24292a, str);
                }
                Uri uri = dVar.f34173f;
                if (uri != null) {
                    bundle.putParcelable("uri", uri);
                }
                Bundle bundle2 = dVar.f34171d;
                if (bundle2 != null) {
                    bundle.putBundle("extras", bundle2);
                }
                bundleArr[i10] = bundle;
            }
            return bundleArr;
        }

        @NonNull
        public static ArrayList b(@NonNull Parcelable[] parcelableArr) {
            H h10;
            ArrayList arrayList = new ArrayList(parcelableArr.length);
            for (Parcelable parcelable : parcelableArr) {
                if (parcelable instanceof Bundle) {
                    Bundle bundle = (Bundle) parcelable;
                    d dVar = null;
                    try {
                        if (bundle.containsKey("text") && bundle.containsKey(CrashHianalyticsData.TIME)) {
                            if (bundle.containsKey("person")) {
                                h10 = H.a(bundle.getBundle("person"));
                            } else if (bundle.containsKey("sender_person") && Build.VERSION.SDK_INT >= 28) {
                                h10 = H.a.a(e.e(bundle.getParcelable("sender_person")));
                            } else if (bundle.containsKey("sender")) {
                                H.b bVar = new H.b();
                                bVar.f34211a = bundle.getCharSequence("sender");
                                h10 = new H(bVar);
                            } else {
                                h10 = null;
                            }
                            d dVar2 = new d(bundle.getCharSequence("text"), bundle.getLong(CrashHianalyticsData.TIME), h10);
                            if (bundle.containsKey(S0.f24292a) && bundle.containsKey("uri")) {
                                String string = bundle.getString(S0.f24292a);
                                Uri uri = (Uri) bundle.getParcelable("uri");
                                dVar2.f34172e = string;
                                dVar2.f34173f = uri;
                            }
                            if (bundle.containsKey("extras")) {
                                dVar2.f34171d.putAll(bundle.getBundle("extras"));
                            }
                            dVar = dVar2;
                        }
                    } catch (ClassCastException unused) {
                    }
                    if (dVar != null) {
                        arrayList.add(dVar);
                    }
                }
            }
            return arrayList;
        }

        @NonNull
        public final Notification.MessagingStyle.Message c() {
            Notification.MessagingStyle.Message messageA;
            int i10 = Build.VERSION.SDK_INT;
            long j10 = this.f34169b;
            CharSequence charSequence = this.f34168a;
            H h10 = this.f34170c;
            if (i10 >= 28) {
                messageA = b.b(charSequence, j10, h10 != null ? H.a.b(h10) : null);
            } else {
                messageA = a.a(charSequence, j10, h10 != null ? h10.f34205a : null);
            }
            String str = this.f34172e;
            if (str != null) {
                a.b(messageA, str, this.f34173f);
            }
            return messageA;
        }
    }

    public A() {
    }

    @Deprecated
    public A(@NonNull CharSequence charSequence) {
        H.b bVar = new H.b();
        bVar.f34211a = charSequence;
        this.f34165g = new H(bVar);
    }

    public A(@NonNull H h10) {
        if (TextUtils.isEmpty(h10.f34205a)) {
            throw new IllegalArgumentException("User's name must not be empty.");
        }
        this.f34165g = h10;
    }

    @Override // p238p0.B
    public final void a(@NonNull Bundle bundle) {
        super.a(bundle);
        bundle.putCharSequence("android.selfDisplayName", this.f34165g.f34205a);
        bundle.putBundle("android.messagingStyleUser", this.f34165g.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.f34166h);
        if (this.f34166h != null && this.f34167i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.f34166h);
        }
        ArrayList arrayList = this.f34163e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", d.a(arrayList));
        }
        ArrayList arrayList2 = this.f34164f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", d.a(arrayList2));
        }
        Boolean bool = this.f34167i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    @Override // p238p0.B
    public final void b(C c10) {
        Notification.MessagingStyle messagingStyleB;
        this.f34167i = Boolean.valueOf(h());
        if (Build.VERSION.SDK_INT >= 28) {
            H h10 = this.f34165g;
            h10.getClass();
            messagingStyleB = c.a(H.a.b(h10));
        } else {
            messagingStyleB = a.b(this.f34165g.f34205a);
        }
        Iterator it = this.f34163e.iterator();
        while (it.hasNext()) {
            a.a(messagingStyleB, ((d) it.next()).c());
        }
        Iterator it2 = this.f34164f.iterator();
        while (it2.hasNext()) {
            b.a(messagingStyleB, ((d) it2.next()).c());
        }
        if (this.f34167i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
            a.c(messagingStyleB, this.f34166h);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            c.b(messagingStyleB, this.f34167i.booleanValue());
        }
        messagingStyleB.setBuilder(c10.f34179b);
    }

    @Override // p238p0.B
    public final void c(@NonNull Bundle bundle) {
        super.c(bundle);
        bundle.remove("android.messagingStyleUser");
        bundle.remove("android.selfDisplayName");
        bundle.remove("android.conversationTitle");
        bundle.remove("android.hiddenConversationTitle");
        bundle.remove("android.messages");
        bundle.remove("android.messages.historic");
        bundle.remove("android.isGroupConversation");
    }

    @Override // p238p0.B
    @NonNull
    public final String e() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    @Override // p238p0.B
    public final void f(@NonNull Bundle bundle) {
        super.f(bundle);
        ArrayList arrayList = this.f34163e;
        arrayList.clear();
        if (bundle.containsKey("android.messagingStyleUser")) {
            this.f34165g = H.a(bundle.getBundle("android.messagingStyleUser"));
        } else {
            H.b bVar = new H.b();
            bVar.f34211a = bundle.getString("android.selfDisplayName");
            this.f34165g = new H(bVar);
        }
        CharSequence charSequence = bundle.getCharSequence("android.conversationTitle");
        this.f34166h = charSequence;
        if (charSequence == null) {
            this.f34166h = bundle.getCharSequence("android.hiddenConversationTitle");
        }
        Parcelable[] parcelableArray = bundle.getParcelableArray("android.messages");
        if (parcelableArray != null) {
            arrayList.addAll(d.b(parcelableArray));
        }
        Parcelable[] parcelableArray2 = bundle.getParcelableArray("android.messages.historic");
        if (parcelableArray2 != null) {
            this.f34164f.addAll(d.b(parcelableArray2));
        }
        if (bundle.containsKey("android.isGroupConversation")) {
            this.f34167i = Boolean.valueOf(bundle.getBoolean("android.isGroupConversation"));
        }
    }

    public final boolean h() {
        w wVar = this.f34174a;
        if (wVar != null && wVar.f34315a.getApplicationInfo().targetSdkVersion < 28 && this.f34167i == null) {
            return this.f34166h != null;
        }
        Boolean bool = this.f34167i;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
