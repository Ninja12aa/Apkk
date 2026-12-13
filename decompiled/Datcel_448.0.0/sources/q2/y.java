package q2;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class y implements Parcelable {
    public static final Parcelable.Creator<y> CREATOR = new o3.s(10);

    /* renamed from: a, reason: collision with root package name */
    public final String f15585a;

    /* renamed from: b, reason: collision with root package name */
    public final Parcelable f15586b;

    public y(Parcelable parcelable) {
        this.f15585a = "image/png";
        this.f15586b = parcelable;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i9) {
        kotlin.jvm.internal.k.f(out, "out");
        out.writeString(this.f15585a);
        out.writeParcelable(this.f15586b, i9);
    }

    public y(Parcel parcel) {
        this.f15585a = parcel.readString();
        this.f15586b = parcel.readParcelable(s.a().getClassLoader());
    }
}
