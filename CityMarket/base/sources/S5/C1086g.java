package S5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: S5.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1086g extends p291s5.a {
    public static final Parcelable.Creator<C1086g> CREATOR = new C1094h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7294c;

    public C1086g(long j10, int i10, long j11) {
        this.f7292a = j10;
        this.f7293b = i10;
        this.f7294c = j11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 1, 8);
        parcel.writeLong(this.f7292a);
        p291s5.c.o(parcel, 2, 4);
        parcel.writeInt(this.f7293b);
        p291s5.c.o(parcel, 3, 8);
        parcel.writeLong(this.f7294c);
        p291s5.c.q(iP, parcel);
    }
}
