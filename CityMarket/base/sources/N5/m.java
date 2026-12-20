package N5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class m extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<m> CREATOR = new t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f5047f;

    public m(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.f5042a = z10;
        this.f5043b = z11;
        this.f5044c = z12;
        this.f5045d = z13;
        this.f5046e = z14;
        this.f5047f = z15;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 1, 4);
        parcel.writeInt(this.f5042a ? 1 : 0);
        p291s5.c.o(parcel, 2, 4);
        parcel.writeInt(this.f5043b ? 1 : 0);
        p291s5.c.o(parcel, 3, 4);
        parcel.writeInt(this.f5044c ? 1 : 0);
        p291s5.c.o(parcel, 4, 4);
        parcel.writeInt(this.f5045d ? 1 : 0);
        p291s5.c.o(parcel, 5, 4);
        parcel.writeInt(this.f5046e ? 1 : 0);
        p291s5.c.o(parcel, 6, 4);
        parcel.writeInt(this.f5047f ? 1 : 0);
        p291s5.c.q(iP, parcel);
    }
}
