package J3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class P extends AbstractC1390a {
    public static final Parcelable.Creator<P> CREATOR = new H3.b(3);

    /* renamed from: a, reason: collision with root package name */
    public final long f3695a;

    public P(long j9) {
        this.f3695a = Long.valueOf(j9).longValue();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof P) && this.f3695a == ((P) obj).f3695a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f3695a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 8);
        parcel.writeLong(this.f3695a);
        p8.a.S(R8, parcel);
    }
}
