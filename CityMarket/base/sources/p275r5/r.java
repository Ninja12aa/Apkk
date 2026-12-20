package p275r5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p291s5.a;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class r extends a {

    @NonNull
    public static final Parcelable.Creator<r> CREATOR = new X();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f35641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f35644e;

    public r(int i10, boolean z10, boolean z11, int i11, int i12) {
        this.f35640a = i10;
        this.f35641b = z10;
        this.f35642c = z11;
        this.f35643d = i11;
        this.f35644e = i12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.o(parcel, 1, 4);
        parcel.writeInt(this.f35640a);
        c.o(parcel, 2, 4);
        parcel.writeInt(this.f35641b ? 1 : 0);
        c.o(parcel, 3, 4);
        parcel.writeInt(this.f35642c ? 1 : 0);
        c.o(parcel, 4, 4);
        parcel.writeInt(this.f35643d);
        c.o(parcel, 5, 4);
        parcel.writeInt(this.f35644e);
        c.q(iP, parcel);
    }
}
