package o3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.D;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class i extends AbstractC1390a {
    public static final Parcelable.Creator<i> CREATOR = new com.google.android.material.datepicker.n(22);

    /* renamed from: a, reason: collision with root package name */
    public final int f14588a;

    public i(int i9) {
        this.f14588a = i9;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return D.j(Integer.valueOf(this.f14588a), Integer.valueOf(((i) obj).f14588a));
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f14588a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f14588a);
        p8.a.S(R8, parcel);
    }
}
