package J3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v3.AbstractC1390a;

/* renamed from: J3.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0118v extends AbstractC1390a {
    public static final Parcelable.Creator<C0118v> CREATOR = new Y(10);

    /* renamed from: a, reason: collision with root package name */
    public final String f3759a;

    public C0118v(String str) {
        com.google.android.gms.common.internal.D.g(str);
        this.f3759a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0118v) {
            return this.f3759a.equals(((C0118v) obj).f3759a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3759a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 2, this.f3759a, false);
        p8.a.S(R8, parcel);
    }
}
