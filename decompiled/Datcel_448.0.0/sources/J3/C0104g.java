package J3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v3.AbstractC1390a;

/* renamed from: J3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0104g extends AbstractC1390a {
    public static final Parcelable.Creator<C0104g> CREATOR = new H3.b(24);

    /* renamed from: a, reason: collision with root package name */
    public final N f3727a;

    /* renamed from: b, reason: collision with root package name */
    public final W f3728b;

    /* renamed from: c, reason: collision with root package name */
    public final C0105h f3729c;

    /* renamed from: d, reason: collision with root package name */
    public final X f3730d;

    public C0104g(N n2, W w9, C0105h c0105h, X x8) {
        this.f3727a = n2;
        this.f3728b = w9;
        this.f3729c = c0105h;
        this.f3730d = x8;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0104g)) {
            return false;
        }
        C0104g c0104g = (C0104g) obj;
        return com.google.android.gms.common.internal.D.j(this.f3727a, c0104g.f3727a) && com.google.android.gms.common.internal.D.j(this.f3728b, c0104g.f3728b) && com.google.android.gms.common.internal.D.j(this.f3729c, c0104g.f3729c) && com.google.android.gms.common.internal.D.j(this.f3730d, c0104g.f3730d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3727a, this.f3728b, this.f3729c, this.f3730d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.K(parcel, 1, this.f3727a, i9, false);
        p8.a.K(parcel, 2, this.f3728b, i9, false);
        p8.a.K(parcel, 3, this.f3729c, i9, false);
        p8.a.K(parcel, 4, this.f3730d, i9, false);
        p8.a.S(R8, parcel);
    }
}
