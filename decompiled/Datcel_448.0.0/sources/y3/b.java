package y3;

import android.os.Parcel;
import android.os.Parcelable;
import o3.s;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class b extends AbstractC1390a {
    public static final Parcelable.Creator<b> CREATOR = new s(23);

    /* renamed from: a, reason: collision with root package name */
    public final int f17834a;

    /* renamed from: b, reason: collision with root package name */
    public final a f17835b;

    public b(int i9, a aVar) {
        this.f17834a = i9;
        this.f17835b = aVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f17834a);
        p8.a.K(parcel, 2, this.f17835b, i9, false);
        p8.a.S(R8, parcel);
    }

    public b(a aVar) {
        this.f17834a = 1;
        this.f17835b = aVar;
    }
}
