package d;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: d.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1269c extends Binder implements InterfaceC1268b {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f8439d = 0;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1270d f8440c;

    public BinderC1269c(C1270d c1270d) {
        this.f8440c = c1270d;
        attachInterface(this, InterfaceC1268b.f8438b);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i5, Parcel parcel, Parcel parcel2, int i6) {
        String str = InterfaceC1268b.f8438b;
        if (i5 >= 1 && i5 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i5 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i5 != 1) {
            return super.onTransact(i5, parcel, parcel2, i6);
        }
        this.f8440c.a(parcel.readInt(), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
