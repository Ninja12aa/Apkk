package L0;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: L0.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0125l implements Parcelable {
    public static final Parcelable.Creator<C0125l> CREATOR = new W2.F(6);

    /* renamed from: H, reason: collision with root package name */
    public int f1842H;

    /* renamed from: L, reason: collision with root package name */
    public int f1843L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f1844M;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f1842H);
        parcel.writeInt(this.f1843L);
        parcel.writeInt(this.f1844M ? 1 : 0);
    }
}
