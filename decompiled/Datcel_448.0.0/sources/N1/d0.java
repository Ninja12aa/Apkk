package N1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class d0 implements Parcelable {
    public static final Parcelable.Creator<d0> CREATOR = new J3.Y(25);

    /* renamed from: a, reason: collision with root package name */
    public int f4539a;

    /* renamed from: b, reason: collision with root package name */
    public int f4540b;

    /* renamed from: c, reason: collision with root package name */
    public int[] f4541c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f4542d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f4539a + ", mGapDir=" + this.f4540b + ", mHasUnwantedGapAfter=" + this.f4542d + ", mGapPerSpan=" + Arrays.toString(this.f4541c) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeInt(this.f4539a);
        parcel.writeInt(this.f4540b);
        parcel.writeInt(this.f4542d ? 1 : 0);
        int[] iArr = this.f4541c;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f4541c);
        }
    }
}
