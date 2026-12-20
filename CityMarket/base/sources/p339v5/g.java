package p339v5;

import F5.b;
import F5.c;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import p323u5.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g extends b implements h {
    public g() {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks");
    }

    @Override // F5.b
    public final boolean T3(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 == 1) {
            Status status = (Status) c.a(parcel, Status.CREATOR);
            p323u5.b bVar = (p323u5.b) c.a(parcel, p323u5.b.CREATOR);
            c.d(parcel);
            E(status, bVar);
        } else {
            if (i10 != 2) {
                if (i10 == 3) {
                    c.d(parcel);
                    throw new UnsupportedOperationException();
                }
                if (i10 != 4) {
                    return false;
                }
                c.d(parcel);
                throw new UnsupportedOperationException();
            }
            Status status2 = (Status) c.a(parcel, Status.CREATOR);
            e eVar = (e) c.a(parcel, e.CREATOR);
            c.d(parcel);
            j0(status2, eVar);
        }
        return true;
    }
}
