package k0;

import B.AbstractC0020i;
import android.app.Notification;
import android.os.Parcel;
import c.C0705a;
import c.InterfaceC0707c;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final String f10435a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10436b;

    /* renamed from: c, reason: collision with root package name */
    public final Notification f10437c;

    public n(String str, int i5, Notification notification) {
        this.f10435a = str;
        this.f10436b = i5;
        this.f10437c = notification;
    }

    public final void a(InterfaceC0707c interfaceC0707c) {
        String str = this.f10435a;
        int i5 = this.f10436b;
        Notification notification = this.f10437c;
        C0705a c0705a = (C0705a) interfaceC0707c;
        c0705a.getClass();
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC0707c.f6401a);
            obtain.writeString(str);
            obtain.writeInt(i5);
            obtain.writeString(null);
            obtain.writeTypedObject(notification, 0);
            c0705a.f6399c.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotifyTask[packageName:");
        sb.append(this.f10435a);
        sb.append(", id:");
        return AbstractC0020i.k(sb, this.f10436b, ", tag:null]");
    }
}
