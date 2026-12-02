package B0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Z implements Parcelable {
    public static final Parcelable.Creator<Z> CREATOR = new W2.F(4);

    /* renamed from: H, reason: collision with root package name */
    public ArrayList f480H;

    /* renamed from: L, reason: collision with root package name */
    public ArrayList f481L;

    /* renamed from: M, reason: collision with root package name */
    public C0039b[] f482M;

    /* renamed from: Q, reason: collision with root package name */
    public int f483Q;

    /* renamed from: X, reason: collision with root package name */
    public String f484X;

    /* renamed from: Y, reason: collision with root package name */
    public ArrayList f485Y;

    /* renamed from: Z, reason: collision with root package name */
    public ArrayList f486Z;

    /* renamed from: a0, reason: collision with root package name */
    public ArrayList f487a0;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeStringList(this.f480H);
        parcel.writeStringList(this.f481L);
        parcel.writeTypedArray(this.f482M, i6);
        parcel.writeInt(this.f483Q);
        parcel.writeString(this.f484X);
        parcel.writeStringList(this.f485Y);
        parcel.writeTypedList(this.f486Z);
        parcel.writeTypedList(this.f487a0);
    }
}
