package J3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.fido.zzao;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class L extends AbstractC1390a {
    public static final Parcelable.Creator<L> CREATOR = new H3.b(18);

    /* renamed from: a, reason: collision with root package name */
    public final J f3688a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3689b;

    static {
        new L("supported", null);
        new L("not-supported", null);
    }

    public L(String str, String str2) {
        com.google.android.gms.common.internal.D.g(str);
        try {
            this.f3688a = J.a(str);
            this.f3689b = str2;
        } catch (K e9) {
            throw new IllegalArgumentException(e9);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof L)) {
            return false;
        }
        L l = (L) obj;
        return zzao.zza(this.f3688a, l.f3688a) && zzao.zza(this.f3689b, l.f3689b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3688a, this.f3689b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 2, this.f3688a.f3687a, false);
        p8.a.L(parcel, 3, this.f3689b, false);
        p8.a.S(R8, parcel);
    }
}
