package X5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.identity.intents.model.UserAddress;

/* JADX INFO: renamed from: X5.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1263c extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<C1263c> CREATOR = new H();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final UserAddress f9450e;

    private C1263c() {
    }

    public C1263c(String str, String str2, String str3, int i10, UserAddress userAddress) {
        this.f9446a = str;
        this.f9447b = str2;
        this.f9448c = str3;
        this.f9449d = i10;
        this.f9450e = userAddress;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.j(parcel, 1, this.f9446a);
        p291s5.c.j(parcel, 2, this.f9447b);
        p291s5.c.j(parcel, 3, this.f9448c);
        p291s5.c.o(parcel, 4, 4);
        parcel.writeInt(this.f9449d);
        p291s5.c.i(parcel, 5, this.f9450e, i10);
        p291s5.c.q(iP, parcel);
    }
}
