package X5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.wallet.wobs.CommonWalletObject;

/* JADX INFO: renamed from: X5.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1267g extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<C1267g> CREATOR = new O();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CommonWalletObject f9482c;

    public C1267g() {
        this.f9480a = 3;
    }

    public C1267g(int i10, String str, String str2, CommonWalletObject commonWalletObject) {
        this.f9480a = i10;
        this.f9481b = str2;
        if (i10 >= 3) {
            this.f9482c = commonWalletObject;
            return;
        }
        CommonWalletObject commonWalletObject2 = new Z5.j(new CommonWalletObject(), null).f10239a;
        commonWalletObject2.f19486a = str;
        this.f9482c = commonWalletObject2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 1, 4);
        parcel.writeInt(this.f9480a);
        p291s5.c.j(parcel, 3, this.f9481b);
        p291s5.c.i(parcel, 4, this.f9482c, i10);
        p291s5.c.q(iP, parcel);
    }
}
