package J3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v3.AbstractC1390a;

/* renamed from: J3.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0105h extends AbstractC1390a {
    public static final Parcelable.Creator<C0105h> CREATOR = new H3.b(26);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f3731a;

    public C0105h(boolean z8) {
        this.f3731a = z8;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0105h) && this.f3731a == ((C0105h) obj).f3731a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f3731a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f3731a ? 1 : 0);
        p8.a.S(R8, parcel);
    }
}
