package o3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class e extends AbstractC1390a {
    public static final Parcelable.Creator<e> CREATOR = new com.google.android.material.datepicker.n(27);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f14579a;

    public e(boolean z8) {
        this.f14579a = z8;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof e) && this.f14579a == ((e) obj).f14579a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f14579a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f14579a ? 1 : 0);
        p8.a.S(R8, parcel);
    }
}
