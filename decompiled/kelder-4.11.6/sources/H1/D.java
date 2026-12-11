package H1;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class D implements Parcelable {
    public static final Parcelable.Creator<D> CREATOR = new e3.H(21);

    /* renamed from: S, reason: collision with root package name */
    public final String f1829S;

    /* renamed from: T, reason: collision with root package name */
    public final Parcelable f1830T;

    public D(Parcelable parcelable) {
        this.f1829S = "image/png";
        this.f1830T = parcelable;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i5) {
        kotlin.jvm.internal.l.f(out, "out");
        out.writeString(this.f1829S);
        out.writeParcelable(this.f1830T, i5);
    }

    public D(Parcel parcel) {
        this.f1829S = parcel.readString();
        this.f1830T = parcel.readParcelable(w.a().getClassLoader());
    }
}
