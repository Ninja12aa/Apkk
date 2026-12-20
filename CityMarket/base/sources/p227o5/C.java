package p227o5;

import B8.h;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.mlkit_common.z8;
import p291s5.a;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C extends a {
    public static final Parcelable.Creator<C> CREATOR = new D();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f33866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f33870e;

    public C(boolean z10, String str, int i10, int i11, long j10) {
        this.f33866a = z10;
        this.f33867b = str;
        this.f33868c = h.D(i10) - 1;
        this.f33869d = z8.i(i11) - 1;
        this.f33870e = j10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.o(parcel, 1, 4);
        parcel.writeInt(this.f33866a ? 1 : 0);
        c.j(parcel, 2, this.f33867b);
        c.o(parcel, 3, 4);
        parcel.writeInt(this.f33868c);
        c.o(parcel, 4, 4);
        parcel.writeInt(this.f33869d);
        c.o(parcel, 5, 8);
        parcel.writeLong(this.f33870e);
        c.q(iP, parcel);
    }
}
