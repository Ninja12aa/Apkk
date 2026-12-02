package c0;

import android.app.Notification;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class z extends AbstractC0746E {

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f6406e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f6407f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public O f6408g;

    /* renamed from: h, reason: collision with root package name */
    public CharSequence f6409h;

    /* renamed from: i, reason: collision with root package name */
    public Boolean f6410i;

    public z() {
    }

    @Override // c0.AbstractC0746E
    public final void a(Bundle bundle) {
        super.a(bundle);
        bundle.putCharSequence("android.selfDisplayName", this.f6408g.f6319a);
        bundle.putBundle("android.messagingStyleUser", this.f6408g.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.f6409h);
        if (this.f6409h != null && this.f6410i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.f6409h);
        }
        ArrayList arrayList = this.f6406e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", y.a(arrayList));
        }
        ArrayList arrayList2 = this.f6407f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", y.a(arrayList2));
        }
        Boolean bool = this.f6410i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    @Override // c0.AbstractC0746E
    public final void b(C0750I c0750i) {
        Notification.MessagingStyle b6;
        this.f6410i = Boolean.valueOf(f());
        if (Build.VERSION.SDK_INT >= 28) {
            O o6 = this.f6408g;
            o6.getClass();
            b6 = v.a(AbstractC0747F.u(o6));
        } else {
            b6 = t.b(this.f6408g.f6319a);
        }
        Iterator it = this.f6406e.iterator();
        while (it.hasNext()) {
            t.a(b6, ((y) it.next()).c());
        }
        if (Build.VERSION.SDK_INT >= 26) {
            Iterator it2 = this.f6407f.iterator();
            while (it2.hasNext()) {
                u.a(b6, ((y) it2.next()).c());
            }
        }
        if (this.f6410i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
            t.c(b6, this.f6409h);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            v.b(b6, this.f6410i.booleanValue());
        }
        b6.setBuilder(c0750i.f6293b);
    }

    @Override // c0.AbstractC0746E
    public final String d() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [c0.O, java.lang.Object] */
    @Override // c0.AbstractC0746E
    public final void e(Bundle bundle) {
        super.e(bundle);
        ArrayList arrayList = this.f6406e;
        arrayList.clear();
        if (bundle.containsKey("android.messagingStyleUser")) {
            this.f6408g = O.a(bundle.getBundle("android.messagingStyleUser"));
        } else {
            String string = bundle.getString("android.selfDisplayName");
            ?? obj = new Object();
            obj.f6319a = string;
            obj.f6320b = null;
            obj.f6321c = null;
            obj.f6322d = null;
            obj.f6323e = false;
            obj.f6324f = false;
            this.f6408g = obj;
        }
        CharSequence charSequence = bundle.getCharSequence("android.conversationTitle");
        this.f6409h = charSequence;
        if (charSequence == null) {
            this.f6409h = bundle.getCharSequence("android.hiddenConversationTitle");
        }
        Parcelable[] parcelableArray = bundle.getParcelableArray("android.messages");
        if (parcelableArray != null) {
            arrayList.addAll(y.b(parcelableArray));
        }
        Parcelable[] parcelableArray2 = bundle.getParcelableArray("android.messages.historic");
        if (parcelableArray2 != null) {
            this.f6407f.addAll(y.b(parcelableArray2));
        }
        if (bundle.containsKey("android.isGroupConversation")) {
            this.f6410i = Boolean.valueOf(bundle.getBoolean("android.isGroupConversation"));
        }
    }

    public final boolean f() {
        C0764m c0764m = this.f6288a;
        if (c0764m != null && c0764m.f6366a.getApplicationInfo().targetSdkVersion < 28 && this.f6410i == null) {
            if (this.f6409h == null) {
                return false;
            }
            return true;
        }
        Boolean bool = this.f6410i;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public z(O o6) {
        if (!TextUtils.isEmpty(o6.f6319a)) {
            this.f6408g = o6;
            return;
        }
        throw new IllegalArgumentException("User's name must not be empty.");
    }
}
