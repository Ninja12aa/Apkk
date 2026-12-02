package H2;

import B.AbstractC0025m0;
import O2.AbstractC0243i8;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.auth.AbstractC0792e;
import com.google.android.gms.internal.auth.C0784a;
import com.google.android.gms.internal.auth.I0;
import io.sentry.util.q;
import u0.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class c extends Binder implements IInterface {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1418e;

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int i6 = this.f1418e;
        return this;
    }

    public abstract boolean n(int i6, Parcel parcel, Parcel parcel2);

    public abstract boolean o(int i6, Parcel parcel, Parcel parcel2);

    @Override // android.os.Binder
    public boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i7) {
        switch (this.f1418e) {
            case 0:
                if (i6 > 16777215) {
                    if (super.onTransact(i6, parcel, parcel2, i7)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                return o(i6, parcel, parcel2);
            case 1:
                if (i6 > 16777215) {
                    if (super.onTransact(i6, parcel, parcel2, i7)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                return n(i6, parcel, parcel2);
            case 2:
                if (i6 > 16777215) {
                    if (super.onTransact(i6, parcel, parcel2, i7)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                return p(i6, parcel, parcel2);
            case 3:
                if (i6 > 16777215) {
                    if (super.onTransact(i6, parcel, parcel2, i7)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                return q(parcel, i6);
            case 4:
                if (i6 > 16777215) {
                    if (super.onTransact(i6, parcel, parcel2, i7)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                return p(i6, parcel, parcel2);
            case 5:
            default:
                return super.onTransact(i6, parcel, parcel2, i7);
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                if (i6 > 16777215) {
                    if (super.onTransact(i6, parcel, parcel2, i7)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                I0 i02 = (I0) this;
                if (i6 != 2) {
                    return false;
                }
                Status status = (Status) AbstractC0792e.a(parcel, Status.CREATOR);
                Bundle bundle = (Bundle) AbstractC0792e.a(parcel, Bundle.CREATOR);
                int dataAvail = parcel.dataAvail();
                if (dataAvail <= 0) {
                    q qVar = C0784a.f6585k;
                    if (AbstractC0243i8.b(status, bundle, i02.f6567f)) {
                        return true;
                    }
                    C0784a.f6586l.c("The task is already complete.", new Object[0]);
                    return true;
                }
                throw new BadParcelableException(AbstractC0025m0.i(dataAvail, "Parcel data not fully consumed, unread size: "));
        }
    }

    public boolean p(int i6, Parcel parcel, Parcel parcel2) {
        return false;
    }

    public abstract boolean q(Parcel parcel, int i6);

    public c(String str, int i6) {
        this.f1418e = i6;
        switch (i6) {
            case 1:
                attachInterface(this, str);
                return;
            case 2:
                attachInterface(this, str);
                return;
            case 3:
                attachInterface(this, str);
                return;
            case 4:
                attachInterface(this, str);
                return;
            default:
                attachInterface(this, str);
                return;
        }
    }
}
