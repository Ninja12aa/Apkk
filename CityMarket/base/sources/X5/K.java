package X5;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
import com.google.android.gms.wallet.FullWallet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class K implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        String strG = null;
        String strG2 = null;
        w wVar = null;
        String strG3 = null;
        q qVar = null;
        q qVar2 = null;
        String[] strArrH = null;
        UserAddress userAddress = null;
        UserAddress userAddress2 = null;
        C1265e[] c1265eArr = null;
        C1271k c1271k = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    strG = p291s5.b.g(parcel, i10);
                    break;
                case 3:
                    strG2 = p291s5.b.g(parcel, i10);
                    break;
                case 4:
                    wVar = (w) p291s5.b.f(parcel, i10, w.CREATOR);
                    break;
                case 5:
                    strG3 = p291s5.b.g(parcel, i10);
                    break;
                case 6:
                    qVar = (q) p291s5.b.f(parcel, i10, q.CREATOR);
                    break;
                case 7:
                    qVar2 = (q) p291s5.b.f(parcel, i10, q.CREATOR);
                    break;
                case '\b':
                    strArrH = p291s5.b.h(parcel, i10);
                    break;
                case '\t':
                    userAddress = (UserAddress) p291s5.b.f(parcel, i10, UserAddress.CREATOR);
                    break;
                case '\n':
                    userAddress2 = (UserAddress) p291s5.b.f(parcel, i10, UserAddress.CREATOR);
                    break;
                case 11:
                    c1265eArr = (C1265e[]) p291s5.b.j(parcel, i10, C1265e.CREATOR);
                    break;
                case '\f':
                    c1271k = (C1271k) p291s5.b.f(parcel, i10, C1271k.CREATOR);
                    break;
                default:
                    p291s5.b.w(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new FullWallet(strG, strG2, wVar, strG3, qVar, qVar2, strArrH, userAddress, userAddress2, c1265eArr, c1271k);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new FullWallet[i10];
    }
}
