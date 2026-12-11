package a1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class J implements Parcelable {
    public static final Parcelable.Creator<J> CREATOR = new U2.x(14);

    /* renamed from: S, reason: collision with root package name */
    public int f5137S;

    /* renamed from: T, reason: collision with root package name */
    public int f5138T;

    /* renamed from: U, reason: collision with root package name */
    public int f5139U;

    /* renamed from: V, reason: collision with root package name */
    public int[] f5140V;

    /* renamed from: W, reason: collision with root package name */
    public int f5141W;

    /* renamed from: X, reason: collision with root package name */
    public int[] f5142X;

    /* renamed from: Y, reason: collision with root package name */
    public ArrayList f5143Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f5144Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f5145a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f5146b0;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f5137S);
        parcel.writeInt(this.f5138T);
        parcel.writeInt(this.f5139U);
        if (this.f5139U > 0) {
            parcel.writeIntArray(this.f5140V);
        }
        parcel.writeInt(this.f5141W);
        if (this.f5141W > 0) {
            parcel.writeIntArray(this.f5142X);
        }
        parcel.writeInt(this.f5144Z ? 1 : 0);
        parcel.writeInt(this.f5145a0 ? 1 : 0);
        parcel.writeInt(this.f5146b0 ? 1 : 0);
        parcel.writeList(this.f5143Y);
    }
}
