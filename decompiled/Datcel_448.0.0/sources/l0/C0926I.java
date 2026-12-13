package l0;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: l0.I, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0926I implements Parcelable {
    public static final Parcelable.Creator<C0926I> CREATOR = new com.google.android.material.datepicker.n(10);

    /* renamed from: a, reason: collision with root package name */
    public String f13750a;

    /* renamed from: b, reason: collision with root package name */
    public int f13751b;

    public C0926I(String str, int i9) {
        this.f13750a = str;
        this.f13751b = i9;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeString(this.f13750a);
        parcel.writeInt(this.f13751b);
    }
}
