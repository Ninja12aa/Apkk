package p323u5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p291s5.a;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class e extends a {

    @NonNull
    public static final Parcelable.Creator<e> CREATOR = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f36526b;

    public e(int i10) {
        this(i10, false);
    }

    public e(int i10, boolean z10) {
        this.f36525a = i10;
        this.f36526b = z10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.o(parcel, 1, 4);
        parcel.writeInt(this.f36525a);
        c.o(parcel, 2, 4);
        parcel.writeInt(this.f36526b ? 1 : 0);
        c.q(iP, parcel);
    }
}
