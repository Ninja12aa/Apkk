package E5;

import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import p259q5.C3220u;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-api-phone@@17.5.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i extends a implements IInterface {
    public i() {
        super("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverResultCallback");
    }

    @Override // E5.a
    public final boolean l(int i10, Parcel parcel) {
        if (i10 != 1) {
            return false;
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        int i11 = f.f1667a;
        C3220u.a(parcel.readInt() == 0 ? null : creator.createFromParcel(parcel), null, ((c) this).f1662e);
        return true;
    }
}
