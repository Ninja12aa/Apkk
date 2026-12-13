package o3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.D;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class j extends AbstractC1390a {
    public static final Parcelable.Creator<j> CREATOR = new com.google.android.material.datepicker.n(23);

    /* renamed from: a, reason: collision with root package name */
    public final String f14589a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14590b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14591c;

    /* renamed from: d, reason: collision with root package name */
    public final String f14592d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f14593e;

    /* renamed from: f, reason: collision with root package name */
    public final int f14594f;

    public j(String str, String str2, String str3, String str4, boolean z8, int i9) {
        D.g(str);
        this.f14589a = str;
        this.f14590b = str2;
        this.f14591c = str3;
        this.f14592d = str4;
        this.f14593e = z8;
        this.f14594f = i9;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return D.j(this.f14589a, jVar.f14589a) && D.j(this.f14592d, jVar.f14592d) && D.j(this.f14590b, jVar.f14590b) && D.j(Boolean.valueOf(this.f14593e), Boolean.valueOf(jVar.f14593e)) && this.f14594f == jVar.f14594f;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f14589a, this.f14590b, this.f14592d, Boolean.valueOf(this.f14593e), Integer.valueOf(this.f14594f)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 1, this.f14589a, false);
        p8.a.L(parcel, 2, this.f14590b, false);
        p8.a.L(parcel, 3, this.f14591c, false);
        p8.a.L(parcel, 4, this.f14592d, false);
        p8.a.Q(parcel, 5, 4);
        parcel.writeInt(this.f14593e ? 1 : 0);
        p8.a.Q(parcel, 6, 4);
        parcel.writeInt(this.f14594f);
        p8.a.S(R8, parcel);
    }
}
