package I;

import android.app.Notification;
import android.os.Parcel;
import d.C0643a;
import d.InterfaceC0645c;

/* loaded from: classes.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public final String f2895a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2896b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2897c;

    /* renamed from: d, reason: collision with root package name */
    public final Notification f2898d;

    public O(String str, int i9, String str2, Notification notification) {
        this.f2895a = str;
        this.f2896b = i9;
        this.f2897c = str2;
        this.f2898d = notification;
    }

    public final void a(InterfaceC0645c interfaceC0645c) {
        String str = this.f2895a;
        int i9 = this.f2896b;
        String str2 = this.f2897c;
        C0643a c0643a = (C0643a) interfaceC0645c;
        c0643a.getClass();
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC0645c.f11419i);
            obtain.writeString(str);
            obtain.writeInt(i9);
            obtain.writeString(str2);
            Notification notification = this.f2898d;
            if (notification != null) {
                obtain.writeInt(1);
                notification.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            c0643a.f11417a.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotifyTask[packageName:");
        sb.append(this.f2895a);
        sb.append(", id:");
        sb.append(this.f2896b);
        sb.append(", tag:");
        return B2.v.n(sb, this.f2897c, "]");
    }
}
