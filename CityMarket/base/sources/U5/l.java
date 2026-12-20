package U5;

import android.os.Parcel;
import android.os.Parcelable;
import p227o5.C3125b;
import p275r5.N;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class l extends p291s5.a {
    public static final Parcelable.Creator<l> CREATOR = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3125b f8329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final N f8330c;

    public l(int i10, C3125b c3125b, N n10) {
        this.f8328a = i10;
        this.f8329b = c3125b;
        this.f8330c = n10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 1, 4);
        parcel.writeInt(this.f8328a);
        p291s5.c.i(parcel, 2, this.f8329b, i10);
        p291s5.c.i(parcel, 3, this.f8330c, i10);
        p291s5.c.q(iP, parcel);
    }
}
