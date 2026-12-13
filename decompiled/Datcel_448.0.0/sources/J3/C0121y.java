package J3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: J3.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0121y extends AbstractC0109l {
    public static final Parcelable.Creator<C0121y> CREATOR = new H3.b(8);

    /* renamed from: a, reason: collision with root package name */
    public final C f3769a;

    /* renamed from: b, reason: collision with root package name */
    public final F f3770b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f3771c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f3772d;

    /* renamed from: e, reason: collision with root package name */
    public final Double f3773e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f3774f;

    /* renamed from: t, reason: collision with root package name */
    public final C0110m f3775t;

    /* renamed from: u, reason: collision with root package name */
    public final Integer f3776u;

    /* renamed from: v, reason: collision with root package name */
    public final L f3777v;

    /* renamed from: w, reason: collision with root package name */
    public final EnumC0102e f3778w;

    /* renamed from: x, reason: collision with root package name */
    public final C0103f f3779x;

    public C0121y(C c3, F f9, byte[] bArr, ArrayList arrayList, Double d4, ArrayList arrayList2, C0110m c0110m, Integer num, L l, String str, C0103f c0103f) {
        com.google.android.gms.common.internal.D.g(c3);
        this.f3769a = c3;
        com.google.android.gms.common.internal.D.g(f9);
        this.f3770b = f9;
        com.google.android.gms.common.internal.D.g(bArr);
        this.f3771c = bArr;
        com.google.android.gms.common.internal.D.g(arrayList);
        this.f3772d = arrayList;
        this.f3773e = d4;
        this.f3774f = arrayList2;
        this.f3775t = c0110m;
        this.f3776u = num;
        this.f3777v = l;
        if (str != null) {
            try {
                this.f3778w = EnumC0102e.a(str);
            } catch (C0101d e9) {
                throw new IllegalArgumentException(e9);
            }
        } else {
            this.f3778w = null;
        }
        this.f3779x = c0103f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0121y)) {
            return false;
        }
        C0121y c0121y = (C0121y) obj;
        if (!com.google.android.gms.common.internal.D.j(this.f3769a, c0121y.f3769a) || !com.google.android.gms.common.internal.D.j(this.f3770b, c0121y.f3770b) || !Arrays.equals(this.f3771c, c0121y.f3771c) || !com.google.android.gms.common.internal.D.j(this.f3773e, c0121y.f3773e)) {
            return false;
        }
        ArrayList arrayList = this.f3772d;
        ArrayList arrayList2 = c0121y.f3772d;
        if (!arrayList.containsAll(arrayList2) || !arrayList2.containsAll(arrayList)) {
            return false;
        }
        ArrayList arrayList3 = this.f3774f;
        ArrayList arrayList4 = c0121y.f3774f;
        return ((arrayList3 == null && arrayList4 == null) || (arrayList3 != null && arrayList4 != null && arrayList3.containsAll(arrayList4) && arrayList4.containsAll(arrayList3))) && com.google.android.gms.common.internal.D.j(this.f3775t, c0121y.f3775t) && com.google.android.gms.common.internal.D.j(this.f3776u, c0121y.f3776u) && com.google.android.gms.common.internal.D.j(this.f3777v, c0121y.f3777v) && com.google.android.gms.common.internal.D.j(this.f3778w, c0121y.f3778w) && com.google.android.gms.common.internal.D.j(this.f3779x, c0121y.f3779x);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3769a, this.f3770b, Integer.valueOf(Arrays.hashCode(this.f3771c)), this.f3772d, this.f3773e, this.f3774f, this.f3775t, this.f3776u, this.f3777v, this.f3778w, this.f3779x});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.K(parcel, 2, this.f3769a, i9, false);
        p8.a.K(parcel, 3, this.f3770b, i9, false);
        p8.a.F(parcel, 4, this.f3771c, false);
        p8.a.O(parcel, 5, this.f3772d, false);
        p8.a.G(parcel, 6, this.f3773e);
        p8.a.O(parcel, 7, this.f3774f, false);
        p8.a.K(parcel, 8, this.f3775t, i9, false);
        p8.a.I(parcel, 9, this.f3776u);
        p8.a.K(parcel, 10, this.f3777v, i9, false);
        EnumC0102e enumC0102e = this.f3778w;
        p8.a.L(parcel, 11, enumC0102e == null ? null : enumC0102e.f3716a, false);
        p8.a.K(parcel, 12, this.f3779x, i9, false);
        p8.a.S(R8, parcel);
    }
}
