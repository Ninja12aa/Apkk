package L0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class I implements Parcelable {
    public static final Parcelable.Creator<I> CREATOR = new W2.F(7);

    /* renamed from: H, reason: collision with root package name */
    public int f1760H;

    /* renamed from: L, reason: collision with root package name */
    public int f1761L;

    /* renamed from: M, reason: collision with root package name */
    public int[] f1762M;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f1763Q;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f1760H + ", mGapDir=" + this.f1761L + ", mHasUnwantedGapAfter=" + this.f1763Q + ", mGapPerSpan=" + Arrays.toString(this.f1762M) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f1760H);
        parcel.writeInt(this.f1761L);
        parcel.writeInt(this.f1763Q ? 1 : 0);
        int[] iArr = this.f1762M;
        if (iArr != null && iArr.length > 0) {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f1762M);
        } else {
            parcel.writeInt(0);
        }
    }
}
