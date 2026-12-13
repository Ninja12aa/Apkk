package J3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class Q extends AbstractC1390a {
    public static final Parcelable.Creator<Q> CREATOR = new H3.b(4);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f3696a;

    public Q(boolean z8) {
        this.f3696a = Boolean.valueOf(z8).booleanValue();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Q) && this.f3696a == ((Q) obj).f3696a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f3696a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f3696a ? 1 : 0);
        p8.a.S(R8, parcel);
    }
}
