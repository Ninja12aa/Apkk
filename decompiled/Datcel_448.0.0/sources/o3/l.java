package o3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.D;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class l extends AbstractC1390a {
    public static final Parcelable.Creator<l> CREATOR = new s(0);

    /* renamed from: a, reason: collision with root package name */
    public final p f14596a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14597b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14598c;

    public l(p pVar, String str, int i9) {
        D.g(pVar);
        this.f14596a = pVar;
        this.f14597b = str;
        this.f14598c = i9;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return D.j(this.f14596a, lVar.f14596a) && D.j(this.f14597b, lVar.f14597b) && this.f14598c == lVar.f14598c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f14596a, this.f14597b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.K(parcel, 1, this.f14596a, i9, false);
        p8.a.L(parcel, 2, this.f14597b, false);
        p8.a.Q(parcel, 3, 4);
        parcel.writeInt(this.f14598c);
        p8.a.S(R8, parcel);
    }
}
