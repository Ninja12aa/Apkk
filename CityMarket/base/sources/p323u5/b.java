package p323u5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p291s5.a;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class b extends a {

    @NonNull
    public static final Parcelable.Creator<b> CREATOR = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f36518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36519b;

    public b(boolean z10, int i10) {
        this.f36518a = z10;
        this.f36519b = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.o(parcel, 1, 4);
        parcel.writeInt(this.f36518a ? 1 : 0);
        c.o(parcel, 2, 4);
        parcel.writeInt(this.f36519b);
        c.q(iP, parcel);
    }
}
