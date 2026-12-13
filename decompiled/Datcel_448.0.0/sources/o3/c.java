package o3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.D;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class c extends AbstractC1390a {
    public static final Parcelable.Creator<c> CREATOR = new com.google.android.material.datepicker.n(25);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f14574a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14575b;

    public c(String str, boolean z8) {
        if (z8) {
            D.g(str);
        }
        this.f14574a = z8;
        this.f14575b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f14574a == cVar.f14574a && D.j(this.f14575b, cVar.f14575b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f14574a), this.f14575b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f14574a ? 1 : 0);
        p8.a.L(parcel, 2, this.f14575b, false);
        p8.a.S(R8, parcel);
    }
}
