package U5;

import android.os.Parcel;
import android.os.Parcelable;
import p275r5.L;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends p291s5.a {
    public static final Parcelable.Creator<j> CREATOR = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L f8327b;

    public j(int i10, L l9) {
        this.f8326a = i10;
        this.f8327b = l9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 1, 4);
        parcel.writeInt(this.f8326a);
        p291s5.c.i(parcel, 2, this.f8327b, i10);
        p291s5.c.q(iP, parcel);
    }
}
