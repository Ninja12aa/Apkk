package p227o5;

import A5.b;
import A5.c;
import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p291s5.a;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class A extends a {
    public static final Parcelable.Creator<A> CREATOR = new B();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f33860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f33861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f33862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f33863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f33864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f33865g;

    public A(String str, boolean z10, boolean z11, IBinder iBinder, boolean z12, boolean z13, boolean z14) {
        this.f33859a = str;
        this.f33860b = z10;
        this.f33861c = z11;
        this.f33862d = (Context) c.T3(b.a.M3(iBinder));
        this.f33863e = z12;
        this.f33864f = z13;
        this.f33865g = z14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.j(parcel, 1, this.f33859a);
        p291s5.c.o(parcel, 2, 4);
        parcel.writeInt(this.f33860b ? 1 : 0);
        p291s5.c.o(parcel, 3, 4);
        parcel.writeInt(this.f33861c ? 1 : 0);
        p291s5.c.e(parcel, 4, c.U3(this.f33862d));
        p291s5.c.o(parcel, 5, 4);
        parcel.writeInt(this.f33863e ? 1 : 0);
        p291s5.c.o(parcel, 6, 4);
        parcel.writeInt(this.f33864f ? 1 : 0);
        p291s5.c.o(parcel, 8, 4);
        parcel.writeInt(this.f33865g ? 1 : 0);
        p291s5.c.q(iP, parcel);
    }
}
