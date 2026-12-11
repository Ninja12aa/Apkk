package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: androidx.fragment.app.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0654f0 implements Parcelable {
    public static final Parcelable.Creator<C0654f0> CREATOR = new U2.x(21);

    /* renamed from: S, reason: collision with root package name */
    public String f5941S;

    /* renamed from: T, reason: collision with root package name */
    public int f5942T;

    public C0654f0(String str, int i5) {
        this.f5941S = str;
        this.f5942T = i5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f5941S);
        parcel.writeInt(this.f5942T);
    }
}
