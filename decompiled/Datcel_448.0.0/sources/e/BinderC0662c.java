package e;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: e.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0662c extends Binder implements InterfaceC0661b {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f11501b = 0;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0663d f11502a;

    public BinderC0662c(C0663d c0663d) {
        this.f11502a = c0663d;
        attachInterface(this, InterfaceC0661b.f11500j);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) {
        String str = InterfaceC0661b.f11500j;
        if (i9 >= 1 && i9 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i9 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i9 != 1) {
            return super.onTransact(i9, parcel, parcel2, i10);
        }
        this.f11502a.a(parcel.readInt(), (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null));
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
