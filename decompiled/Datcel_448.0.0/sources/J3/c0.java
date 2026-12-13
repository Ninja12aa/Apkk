package J3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class c0 extends AbstractC1390a {
    public static final Parcelable.Creator<c0> CREATOR = new H3.b(2);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f3714a;

    public c0(boolean z8) {
        this.f3714a = Boolean.valueOf(z8).booleanValue();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof c0) && this.f3714a == ((c0) obj).f3714a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f3714a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f3714a ? 1 : 0);
        p8.a.S(R8, parcel);
    }
}
