package o3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.D;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class p extends AbstractC1390a {
    public static final Parcelable.Creator<p> CREATOR = new s(3);

    /* renamed from: a, reason: collision with root package name */
    public final String f14609a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14610b;

    public p(String str, String str2) {
        D.h(str, "Account identifier cannot be null");
        String trim = str.trim();
        D.e(trim, "Account identifier cannot be empty");
        this.f14609a = trim;
        D.d(str2);
        this.f14610b = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return D.j(this.f14609a, pVar.f14609a) && D.j(this.f14610b, pVar.f14610b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f14609a, this.f14610b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 1, this.f14609a, false);
        p8.a.L(parcel, 2, this.f14610b, false);
        p8.a.S(R8, parcel);
    }
}
