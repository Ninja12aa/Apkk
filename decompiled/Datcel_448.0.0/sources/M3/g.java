package M3;

import J3.Y;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.A;
import u3.C1283b;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class g extends AbstractC1390a {
    public static final Parcelable.Creator<g> CREATOR = new Y(23);

    /* renamed from: a, reason: collision with root package name */
    public final int f4378a;

    /* renamed from: b, reason: collision with root package name */
    public final C1283b f4379b;

    /* renamed from: c, reason: collision with root package name */
    public final A f4380c;

    public g(int i9, C1283b c1283b, A a2) {
        this.f4378a = i9;
        this.f4379b = c1283b;
        this.f4380c = a2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f4378a);
        p8.a.K(parcel, 2, this.f4379b, i9, false);
        p8.a.K(parcel, 3, this.f4380c, i9, false);
        p8.a.S(R8, parcel);
    }
}
