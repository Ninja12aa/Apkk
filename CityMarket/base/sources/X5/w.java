package X5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class w extends p291s5.a {
    public static final Parcelable.Creator<w> CREATOR = new x();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9531d;

    public w(String str, String str2, int i10, int i11) {
        this.f9528a = str;
        this.f9529b = str2;
        this.f9530c = i10;
        this.f9531d = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.j(parcel, 2, this.f9528a);
        p291s5.c.j(parcel, 3, this.f9529b);
        p291s5.c.o(parcel, 4, 4);
        parcel.writeInt(this.f9530c);
        p291s5.c.o(parcel, 5, 4);
        parcel.writeInt(this.f9531d);
        p291s5.c.q(iP, parcel);
    }
}
