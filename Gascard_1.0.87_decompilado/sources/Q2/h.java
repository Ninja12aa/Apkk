package Q2;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.barhopper.RecognitionOptions;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class h extends Binder implements c, IInterface {
    public h() {
        attachInterface(this, "com.google.android.gms.pay.internal.IPayServiceCallbacks");
    }

    public void e(Status status, int i6) {
        throw new UnsupportedOperationException();
    }

    @Override // Q2.c
    public void h(Status status) {
        throw new UnsupportedOperationException();
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i7) {
        if (i6 > 16777215) {
            if (super.onTransact(i6, parcel, parcel2, i7)) {
                return true;
            }
        } else {
            parcel.enforceInterface(getInterfaceDescriptor());
        }
        switch (i6) {
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            case 5:
                throw new UnsupportedOperationException();
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                throw new UnsupportedOperationException();
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                throw new UnsupportedOperationException();
            case 8:
                parcel.readInt();
                throw new UnsupportedOperationException();
            case 9:
                throw new UnsupportedOperationException();
            case 10:
                throw new UnsupportedOperationException();
            case 11:
                throw new UnsupportedOperationException();
            case 12:
                throw new UnsupportedOperationException();
            case 13:
                throw new UnsupportedOperationException();
            case 14:
                throw new UnsupportedOperationException();
            case 15:
                parcel.createByteArray();
                throw new UnsupportedOperationException();
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                throw new UnsupportedOperationException();
            case 17:
                parcel.readLong();
                throw new UnsupportedOperationException();
            case 18:
                h((Status) a.a(parcel, Status.CREATOR));
                return true;
            case 19:
                throw new UnsupportedOperationException();
            case 20:
                e((Status) a.a(parcel, Status.CREATOR), parcel.readInt());
                return true;
            case 21:
                throw new UnsupportedOperationException();
            case 22:
                throw new UnsupportedOperationException();
            default:
                return false;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
