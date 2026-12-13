package J3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v3.AbstractC1390a;

/* renamed from: J3.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0119w extends AbstractC1390a {
    public static final Parcelable.Creator<C0119w> CREATOR = new H3.b(5);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f3760a;

    public C0119w(boolean z8) {
        this.f3760a = z8;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0119w) {
            return this.f3760a == ((C0119w) obj).f3760a;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f3760a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f3760a ? 1 : 0);
        p8.a.S(R8, parcel);
    }
}
