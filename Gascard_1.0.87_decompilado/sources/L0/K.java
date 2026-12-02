package L0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class K implements Parcelable {
    public static final Parcelable.Creator<K> CREATOR = new W2.F(8);

    /* renamed from: H, reason: collision with root package name */
    public int f1765H;

    /* renamed from: L, reason: collision with root package name */
    public int f1766L;

    /* renamed from: M, reason: collision with root package name */
    public int f1767M;

    /* renamed from: Q, reason: collision with root package name */
    public int[] f1768Q;

    /* renamed from: X, reason: collision with root package name */
    public int f1769X;

    /* renamed from: Y, reason: collision with root package name */
    public int[] f1770Y;

    /* renamed from: Z, reason: collision with root package name */
    public ArrayList f1771Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f1772a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f1773b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f1774c0;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f1765H);
        parcel.writeInt(this.f1766L);
        parcel.writeInt(this.f1767M);
        if (this.f1767M > 0) {
            parcel.writeIntArray(this.f1768Q);
        }
        parcel.writeInt(this.f1769X);
        if (this.f1769X > 0) {
            parcel.writeIntArray(this.f1770Y);
        }
        parcel.writeInt(this.f1772a0 ? 1 : 0);
        parcel.writeInt(this.f1773b0 ? 1 : 0);
        parcel.writeInt(this.f1774c0 ? 1 : 0);
        parcel.writeList(this.f1771Z);
    }
}
