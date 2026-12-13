package J3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v3.AbstractC1390a;

/* renamed from: J3.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0120x extends AbstractC1390a {
    public static final Parcelable.Creator<C0120x> CREATOR = new H3.b(9);

    /* renamed from: a, reason: collision with root package name */
    public final String f3761a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3762b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f3763c;

    /* renamed from: d, reason: collision with root package name */
    public final C0107j f3764d;

    /* renamed from: e, reason: collision with root package name */
    public final C0106i f3765e;

    /* renamed from: f, reason: collision with root package name */
    public final C0108k f3766f;

    /* renamed from: t, reason: collision with root package name */
    public final C0104g f3767t;

    /* renamed from: u, reason: collision with root package name */
    public final String f3768u;

    public C0120x(String str, String str2, byte[] bArr, C0107j c0107j, C0106i c0106i, C0108k c0108k, C0104g c0104g, String str3) {
        boolean z8 = true;
        if ((c0107j == null || c0106i != null || c0108k != null) && ((c0107j != null || c0106i == null || c0108k != null) && (c0107j != null || c0106i != null || c0108k == null))) {
            z8 = false;
        }
        com.google.android.gms.common.internal.D.b(z8);
        this.f3761a = str;
        this.f3762b = str2;
        this.f3763c = bArr;
        this.f3764d = c0107j;
        this.f3765e = c0106i;
        this.f3766f = c0108k;
        this.f3767t = c0104g;
        this.f3768u = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0120x)) {
            return false;
        }
        C0120x c0120x = (C0120x) obj;
        return com.google.android.gms.common.internal.D.j(this.f3761a, c0120x.f3761a) && com.google.android.gms.common.internal.D.j(this.f3762b, c0120x.f3762b) && Arrays.equals(this.f3763c, c0120x.f3763c) && com.google.android.gms.common.internal.D.j(this.f3764d, c0120x.f3764d) && com.google.android.gms.common.internal.D.j(this.f3765e, c0120x.f3765e) && com.google.android.gms.common.internal.D.j(this.f3766f, c0120x.f3766f) && com.google.android.gms.common.internal.D.j(this.f3767t, c0120x.f3767t) && com.google.android.gms.common.internal.D.j(this.f3768u, c0120x.f3768u);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3761a, this.f3762b, this.f3763c, this.f3765e, this.f3764d, this.f3766f, this.f3767t, this.f3768u});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 1, this.f3761a, false);
        p8.a.L(parcel, 2, this.f3762b, false);
        p8.a.F(parcel, 3, this.f3763c, false);
        p8.a.K(parcel, 4, this.f3764d, i9, false);
        p8.a.K(parcel, 5, this.f3765e, i9, false);
        p8.a.K(parcel, 6, this.f3766f, i9, false);
        p8.a.K(parcel, 7, this.f3767t, i9, false);
        p8.a.L(parcel, 8, this.f3768u, false);
        p8.a.S(R8, parcel);
    }
}
