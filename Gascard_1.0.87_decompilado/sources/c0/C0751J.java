package c0;

import B.AbstractC0025m0;
import android.app.Notification;
import android.os.Parcel;
import c.C0739a;
import c.InterfaceC0741c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: c0.J, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0751J {

    /* renamed from: a, reason: collision with root package name */
    public final String f6297a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6298b;

    /* renamed from: c, reason: collision with root package name */
    public final String f6299c;

    /* renamed from: d, reason: collision with root package name */
    public final Notification f6300d;

    public C0751J(String str, int i6, String str2, Notification notification) {
        this.f6297a = str;
        this.f6298b = i6;
        this.f6299c = str2;
        this.f6300d = notification;
    }

    public final void a(InterfaceC0741c interfaceC0741c) {
        String str = this.f6297a;
        int i6 = this.f6298b;
        String str2 = this.f6299c;
        C0739a c0739a = (C0739a) interfaceC0741c;
        c0739a.getClass();
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC0741c.f6274c);
            obtain.writeString(str);
            obtain.writeInt(i6);
            obtain.writeString(str2);
            Notification notification = this.f6300d;
            if (notification != null) {
                obtain.writeInt(1);
                notification.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            c0739a.f6272e.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotifyTask[packageName:");
        sb.append(this.f6297a);
        sb.append(", id:");
        sb.append(this.f6298b);
        sb.append(", tag:");
        return AbstractC0025m0.o(sb, this.f6299c, "]");
    }
}
