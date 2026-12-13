package y3;

import android.os.Parcel;
import android.os.Parcelable;
import o3.s;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class c extends AbstractC1390a {
    public static final Parcelable.Creator<c> CREATOR = new s(25);

    /* renamed from: a, reason: collision with root package name */
    public final int f17836a;

    /* renamed from: b, reason: collision with root package name */
    public final String f17837b;

    /* renamed from: c, reason: collision with root package name */
    public final int f17838c;

    public c(int i9, String str, int i10) {
        this.f17836a = i9;
        this.f17837b = str;
        this.f17838c = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f17836a);
        p8.a.L(parcel, 2, this.f17837b, false);
        p8.a.Q(parcel, 3, 4);
        parcel.writeInt(this.f17838c);
        p8.a.S(R8, parcel);
    }

    public c(String str, int i9) {
        this.f17836a = 1;
        this.f17837b = str;
        this.f17838c = i9;
    }
}
