package J3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class b0 extends AbstractC1390a {
    public static final Parcelable.Creator<b0> CREATOR = new Y(8);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f3711a;

    public b0(boolean z8) {
        this.f3711a = Boolean.valueOf(z8).booleanValue();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof b0) && this.f3711a == ((b0) obj).f3711a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f3711a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f3711a ? 1 : 0);
        p8.a.S(R8, parcel);
    }
}
