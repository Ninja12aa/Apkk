package t1;

import android.os.Parcel;
import android.os.Parcelable;
import n2.C1483f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class z implements Parcelable {
    public static final Parcelable.Creator<z> CREATOR = new C1483f(11);

    /* renamed from: H, reason: collision with root package name */
    public final String f13017H;

    /* renamed from: L, reason: collision with root package name */
    public final Parcelable f13018L;

    public z(Parcelable parcelable) {
        this.f13017H = "image/png";
        this.f13018L = parcelable;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        G5.i.f("out", parcel);
        parcel.writeString(this.f13017H);
        parcel.writeParcelable(this.f13018L, i6);
    }

    public z(Parcel parcel) {
        this.f13017H = parcel.readString();
        this.f13018L = parcel.readParcelable(s.a().getClassLoader());
    }
}
