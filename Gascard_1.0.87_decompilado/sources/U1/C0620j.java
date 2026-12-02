package U1;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: U1.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0620j implements Parcelable {
    public static final Parcelable.Creator<C0620j> CREATOR = new C0612b(1);

    /* renamed from: H, reason: collision with root package name */
    public String f4351H;

    /* renamed from: L, reason: collision with root package name */
    public String f4352L;

    /* renamed from: M, reason: collision with root package name */
    public String f4353M;

    /* renamed from: Q, reason: collision with root package name */
    public long f4354Q;

    /* renamed from: X, reason: collision with root package name */
    public long f4355X;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        G5.i.f("dest", parcel);
        parcel.writeString(this.f4351H);
        parcel.writeString(this.f4352L);
        parcel.writeString(this.f4353M);
        parcel.writeLong(this.f4354Q);
        parcel.writeLong(this.f4355X);
    }
}
