package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l0 implements Parcelable {
    public static final Parcelable.Creator<l0> CREATOR = new U2.x(22);

    /* renamed from: S, reason: collision with root package name */
    public ArrayList f5999S;

    /* renamed from: T, reason: collision with root package name */
    public ArrayList f6000T;

    /* renamed from: U, reason: collision with root package name */
    public C0645b[] f6001U;

    /* renamed from: V, reason: collision with root package name */
    public int f6002V;

    /* renamed from: W, reason: collision with root package name */
    public String f6003W;

    /* renamed from: X, reason: collision with root package name */
    public ArrayList f6004X;

    /* renamed from: Y, reason: collision with root package name */
    public ArrayList f6005Y;

    /* renamed from: Z, reason: collision with root package name */
    public ArrayList f6006Z;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeStringList(this.f5999S);
        parcel.writeStringList(this.f6000T);
        parcel.writeTypedArray(this.f6001U, i5);
        parcel.writeInt(this.f6002V);
        parcel.writeString(this.f6003W);
        parcel.writeStringList(this.f6004X);
        parcel.writeTypedList(this.f6005Y);
        parcel.writeTypedList(this.f6006Z);
    }
}
