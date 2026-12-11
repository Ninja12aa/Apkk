package a1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class I implements Parcelable {
    public static final Parcelable.Creator<I> CREATOR = new U2.x(13);

    /* renamed from: S, reason: collision with root package name */
    public int f5133S;

    /* renamed from: T, reason: collision with root package name */
    public int f5134T;

    /* renamed from: U, reason: collision with root package name */
    public int[] f5135U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f5136V;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f5133S + ", mGapDir=" + this.f5134T + ", mHasUnwantedGapAfter=" + this.f5136V + ", mGapPerSpan=" + Arrays.toString(this.f5135U) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f5133S);
        parcel.writeInt(this.f5134T);
        parcel.writeInt(this.f5136V ? 1 : 0);
        int[] iArr = this.f5135U;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f5135U);
        }
    }
}
