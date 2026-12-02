package d;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: d.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0900c extends Binder implements InterfaceC0899b {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f7111f = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0901d f7112e;

    public BinderC0900c(C0901d c0901d) {
        this.f7112e = c0901d;
        attachInterface(this, InterfaceC0899b.f7110d);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i7) {
        Object obj;
        String str = InterfaceC0899b.f7110d;
        if (i6 >= 1 && i6 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i6 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i6 != 1) {
            return super.onTransact(i6, parcel, parcel2, i7);
        }
        int readInt = parcel.readInt();
        Parcelable.Creator creator = Bundle.CREATOR;
        if (parcel.readInt() != 0) {
            obj = creator.createFromParcel(parcel);
        } else {
            obj = null;
        }
        this.f7112e.a(readInt, (Bundle) obj);
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
