package o3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.D;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class b extends AbstractC1390a {
    public static final Parcelable.Creator<b> CREATOR = new com.google.android.material.datepicker.n(24);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f14567a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14568b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14569c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f14570d;

    /* renamed from: e, reason: collision with root package name */
    public final String f14571e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f14572f;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f14573t;

    public b(boolean z8, String str, String str2, boolean z9, String str3, ArrayList arrayList, boolean z10) {
        boolean z11 = true;
        if (z9 && z10) {
            z11 = false;
        }
        D.a("filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.", z11);
        this.f14567a = z8;
        if (z8) {
            D.h(str, "serverClientId must be provided if Google ID tokens are requested");
        }
        this.f14568b = str;
        this.f14569c = str2;
        this.f14570d = z9;
        ArrayList arrayList2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            arrayList2 = new ArrayList(arrayList);
            Collections.sort(arrayList2);
        }
        this.f14572f = arrayList2;
        this.f14571e = str3;
        this.f14573t = z10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f14567a == bVar.f14567a && D.j(this.f14568b, bVar.f14568b) && D.j(this.f14569c, bVar.f14569c) && this.f14570d == bVar.f14570d && D.j(this.f14571e, bVar.f14571e) && D.j(this.f14572f, bVar.f14572f) && this.f14573t == bVar.f14573t;
    }

    public final int hashCode() {
        Boolean valueOf = Boolean.valueOf(this.f14567a);
        Boolean valueOf2 = Boolean.valueOf(this.f14570d);
        Boolean valueOf3 = Boolean.valueOf(this.f14573t);
        return Arrays.hashCode(new Object[]{valueOf, this.f14568b, this.f14569c, valueOf2, this.f14571e, this.f14572f, valueOf3});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f14567a ? 1 : 0);
        p8.a.L(parcel, 2, this.f14568b, false);
        p8.a.L(parcel, 3, this.f14569c, false);
        p8.a.Q(parcel, 4, 4);
        parcel.writeInt(this.f14570d ? 1 : 0);
        p8.a.L(parcel, 5, this.f14571e, false);
        p8.a.M(parcel, 6, this.f14572f);
        p8.a.Q(parcel, 7, 4);
        parcel.writeInt(this.f14573t ? 1 : 0);
        p8.a.S(R8, parcel);
    }
}
