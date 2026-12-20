package p275r5;

import android.os.Parcel;
import android.os.Parcelable;
import p291s5.a;
import p291s5.c;

/* JADX INFO: renamed from: r5.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3255y extends a {
    public static final Parcelable.Creator<C3255y> CREATOR = new C3256z();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f35655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f35657e;

    public C3255y(int i10, String str, long j10, int i11, boolean z10) {
        this.f35653a = i10;
        this.f35654b = str;
        this.f35655c = j10;
        this.f35656d = i11;
        this.f35657e = z10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.o(parcel, 1, 4);
        parcel.writeInt(this.f35653a);
        c.j(parcel, 2, this.f35654b);
        c.o(parcel, 3, 8);
        parcel.writeLong(this.f35655c);
        c.o(parcel, 4, 4);
        parcel.writeInt(this.f35656d);
        c.o(parcel, 5, 4);
        parcel.writeInt(this.f35657e ? 1 : 0);
        c.q(iP, parcel);
    }
}
