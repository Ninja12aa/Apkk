package J3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class B extends AbstractC0109l {
    public static final Parcelable.Creator<B> CREATOR = new H3.b(12);

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f3663a;

    /* renamed from: b, reason: collision with root package name */
    public final Double f3664b;

    /* renamed from: c, reason: collision with root package name */
    public final String f3665c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f3666d;

    /* renamed from: e, reason: collision with root package name */
    public final Integer f3667e;

    /* renamed from: f, reason: collision with root package name */
    public final L f3668f;

    /* renamed from: t, reason: collision with root package name */
    public final V f3669t;

    /* renamed from: u, reason: collision with root package name */
    public final C0103f f3670u;

    /* renamed from: v, reason: collision with root package name */
    public final Long f3671v;

    public B(byte[] bArr, Double d4, String str, ArrayList arrayList, Integer num, L l, String str2, C0103f c0103f, Long l8) {
        com.google.android.gms.common.internal.D.g(bArr);
        this.f3663a = bArr;
        this.f3664b = d4;
        com.google.android.gms.common.internal.D.g(str);
        this.f3665c = str;
        this.f3666d = arrayList;
        this.f3667e = num;
        this.f3668f = l;
        this.f3671v = l8;
        if (str2 != null) {
            try {
                this.f3669t = V.a(str2);
            } catch (U e9) {
                throw new IllegalArgumentException(e9);
            }
        } else {
            this.f3669t = null;
        }
        this.f3670u = c0103f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof B)) {
            return false;
        }
        B b9 = (B) obj;
        if (!Arrays.equals(this.f3663a, b9.f3663a) || !com.google.android.gms.common.internal.D.j(this.f3664b, b9.f3664b) || !com.google.android.gms.common.internal.D.j(this.f3665c, b9.f3665c)) {
            return false;
        }
        ArrayList arrayList = this.f3666d;
        ArrayList arrayList2 = b9.f3666d;
        return ((arrayList == null && arrayList2 == null) || (arrayList != null && arrayList2 != null && arrayList.containsAll(arrayList2) && arrayList2.containsAll(arrayList))) && com.google.android.gms.common.internal.D.j(this.f3667e, b9.f3667e) && com.google.android.gms.common.internal.D.j(this.f3668f, b9.f3668f) && com.google.android.gms.common.internal.D.j(this.f3669t, b9.f3669t) && com.google.android.gms.common.internal.D.j(this.f3670u, b9.f3670u) && com.google.android.gms.common.internal.D.j(this.f3671v, b9.f3671v);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f3663a)), this.f3664b, this.f3665c, this.f3666d, this.f3667e, this.f3668f, this.f3669t, this.f3670u, this.f3671v});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.F(parcel, 2, this.f3663a, false);
        p8.a.G(parcel, 3, this.f3664b);
        p8.a.L(parcel, 4, this.f3665c, false);
        p8.a.O(parcel, 5, this.f3666d, false);
        p8.a.I(parcel, 6, this.f3667e);
        p8.a.K(parcel, 7, this.f3668f, i9, false);
        V v9 = this.f3669t;
        p8.a.L(parcel, 8, v9 == null ? null : v9.f3700a, false);
        p8.a.K(parcel, 9, this.f3670u, i9, false);
        p8.a.J(parcel, 10, this.f3671v);
        p8.a.S(R8, parcel);
    }
}
