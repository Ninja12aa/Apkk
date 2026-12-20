package Q5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class E extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<E> CREATOR = new N();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f6212c;

    public E(int i10, int i11, byte[] bArr) {
        this.f6210a = i10;
        this.f6211b = i11;
        this.f6212c = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 2, 4);
        parcel.writeInt(this.f6210a);
        p291s5.c.o(parcel, 3, 4);
        parcel.writeInt(this.f6211b);
        p291s5.c.b(parcel, 4, this.f6212c);
        p291s5.c.q(iP, parcel);
    }
}
