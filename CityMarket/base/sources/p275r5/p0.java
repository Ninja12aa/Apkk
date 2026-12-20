package p275r5;

import H5.a;
import H5.o;
import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class p0 extends a implements InterfaceC3242k {
    public p0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // p275r5.InterfaceC3242k
    public final Account zzb() {
        Parcel parcelL = l(2, M3());
        Account account = (Account) o.a(parcelL, Account.CREATOR);
        parcelL.recycle();
        return account;
    }
}
