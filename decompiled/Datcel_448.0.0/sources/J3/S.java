package J3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class S extends AbstractC1390a {
    public static final Parcelable.Creator<S> CREATOR = new H3.b(6);

    /* renamed from: a, reason: collision with root package name */
    public final String f3697a;

    public S(String str) {
        com.google.android.gms.common.internal.D.g(str);
        this.f3697a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof S) {
            return this.f3697a.equals(((S) obj).f3697a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3697a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 1, this.f3697a, false);
        p8.a.S(R8, parcel);
    }
}
