package G5;

import android.os.BadParcelableException;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import p259q5.C3220u;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.4.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f extends b implements IInterface {
    public f() {
        super("com.google.android.gms.cloudmessaging.internal.IRegisterCallback");
    }

    @Override // G5.b
    public final boolean l(int i10, Parcel parcel) {
        if (i10 != 1) {
            return false;
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        int i11 = c.f2413a;
        Status statusCreateFromParcel = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
        String string = parcel.readString();
        p243p5.c cVarCreateFromParcel = parcel.readInt() != 0 ? p243p5.c.CREATOR.createFromParcel(parcel) : null;
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(p183l7.h.i(new StringBuilder(String.valueOf(iDataAvail).length() + 45), "Parcel data not fully consumed, unread size: ", iDataAvail));
        }
        C3220u.a(statusCreateFromParcel, string, ((h) this).f2414e);
        return true;
    }
}
