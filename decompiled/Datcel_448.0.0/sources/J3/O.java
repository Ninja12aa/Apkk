package J3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class O extends AbstractC1390a {
    public static final Parcelable.Creator<O> CREATOR = new H3.b(23);

    /* renamed from: a, reason: collision with root package name */
    public final int f3692a;

    /* renamed from: b, reason: collision with root package name */
    public final short f3693b;

    /* renamed from: c, reason: collision with root package name */
    public final short f3694c;

    public O(int i9, short s5, short s9) {
        this.f3692a = i9;
        this.f3693b = s5;
        this.f3694c = s9;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof O)) {
            return false;
        }
        O o8 = (O) obj;
        return this.f3692a == o8.f3692a && this.f3693b == o8.f3693b && this.f3694c == o8.f3694c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3692a), Short.valueOf(this.f3693b), Short.valueOf(this.f3694c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f3692a);
        p8.a.Q(parcel, 2, 4);
        parcel.writeInt(this.f3693b);
        p8.a.Q(parcel, 3, 4);
        parcel.writeInt(this.f3694c);
        p8.a.S(R8, parcel);
    }
}
