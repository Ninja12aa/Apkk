package M5;

import X5.C1269i;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.huawei.hms.api.ConnectionResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q extends c implements r {
    public q() {
        super("com.google.android.gms.wallet.internal.IWalletServiceCallbacks");
    }

    @Override // M5.c
    public final boolean l(int i10, Parcel parcel) {
        switch (i10) {
            case 1:
                parcel.readInt();
                d.b(parcel);
                return true;
            case 2:
                parcel.readInt();
                d.b(parcel);
                return true;
            case 3:
                parcel.readInt();
                int i11 = d.f4657a;
                parcel.readInt();
                d.b(parcel);
                return true;
            case 4:
                parcel.readInt();
                d.b(parcel);
                return true;
            case 5:
            default:
                return false;
            case 6:
                parcel.readInt();
                int i12 = d.f4657a;
                parcel.readInt();
                d.b(parcel);
                return true;
            case 7:
                d.b(parcel);
                return true;
            case 8:
                d.b(parcel);
                return true;
            case 9:
                parcel.readInt();
                d.b(parcel);
                return true;
            case 10:
                d.b(parcel);
                return true;
            case 11:
                d.b(parcel);
                return true;
            case 12:
                d.b(parcel);
                return true;
            case 13:
                d.b(parcel);
                return true;
            case 14:
                Status status = (Status) d.a(parcel, Status.CREATOR);
                C1269i c1269i = (C1269i) d.a(parcel, C1269i.CREATOR);
                d.b(parcel);
                e0(status, c1269i);
                return true;
            case 15:
                d.b(parcel);
                return true;
            case 16:
                d.b(parcel);
                return true;
            case 17:
                d.b(parcel);
                return true;
            case 18:
                parcel.readInt();
                d.b(parcel);
                return true;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                d.b(parcel);
                return true;
            case 20:
                d.b(parcel);
                return true;
        }
    }
}
