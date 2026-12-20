package p275r5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p291s5.a;
import p291s5.c;

/* JADX INFO: renamed from: r5.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class C3245n extends a {

    @NonNull
    public static final Parcelable.Creator<C3245n> CREATOR = new K();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f35626d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f35627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f35628f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f35629g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f35630h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f35631i;

    @Deprecated
    public C3245n(int i10, int i11, int i12, long j10, long j11, String str, String str2, int i13) {
        this(i10, i11, i12, j10, j11, str, str2, i13, -1);
    }

    public C3245n(int i10, int i11, int i12, long j10, long j11, String str, String str2, int i13, int i14) {
        this.f35623a = i10;
        this.f35624b = i11;
        this.f35625c = i12;
        this.f35626d = j10;
        this.f35627e = j11;
        this.f35628f = str;
        this.f35629g = str2;
        this.f35630h = i13;
        this.f35631i = i14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.o(parcel, 1, 4);
        parcel.writeInt(this.f35623a);
        c.o(parcel, 2, 4);
        parcel.writeInt(this.f35624b);
        c.o(parcel, 3, 4);
        parcel.writeInt(this.f35625c);
        c.o(parcel, 4, 8);
        parcel.writeLong(this.f35626d);
        c.o(parcel, 5, 8);
        parcel.writeLong(this.f35627e);
        c.j(parcel, 6, this.f35628f);
        c.j(parcel, 7, this.f35629g);
        c.o(parcel, 8, 4);
        parcel.writeInt(this.f35630h);
        c.o(parcel, 9, 4);
        parcel.writeInt(this.f35631i);
        c.q(iP, parcel);
    }
}
