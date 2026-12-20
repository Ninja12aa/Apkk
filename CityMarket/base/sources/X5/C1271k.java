package X5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: X5.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1271k extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<C1271k> CREATOR = new t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9505b;

    private C1271k() {
    }

    public C1271k(int i10, String str) {
        this.f9504a = i10;
        this.f9505b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 2, 4);
        parcel.writeInt(this.f9504a);
        p291s5.c.j(parcel, 3, this.f9505b);
        p291s5.c.q(iP, parcel);
    }
}
