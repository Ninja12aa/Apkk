package Z5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<d> CREATOR = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f10224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f10225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f10226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10227f;

    public d() {
        this.f10227f = -1;
        this.f10222a = -1;
        this.f10224c = -1.0d;
    }

    public d(int i10, String str, double d10, String str2, long j10, int i11) {
        this.f10222a = i10;
        this.f10223b = str;
        this.f10224c = d10;
        this.f10225d = str2;
        this.f10226e = j10;
        this.f10227f = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 2, 4);
        parcel.writeInt(this.f10222a);
        p291s5.c.j(parcel, 3, this.f10223b);
        p291s5.c.o(parcel, 4, 8);
        parcel.writeDouble(this.f10224c);
        p291s5.c.j(parcel, 5, this.f10225d);
        p291s5.c.o(parcel, 6, 8);
        parcel.writeLong(this.f10226e);
        p291s5.c.o(parcel, 7, 4);
        parcel.writeInt(this.f10227f);
        p291s5.c.q(iP, parcel);
    }
}
