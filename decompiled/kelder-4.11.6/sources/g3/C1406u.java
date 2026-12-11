package g3;

import B.AbstractC0020i;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: g3.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1406u extends G2.a {
    public static final Parcelable.Creator<C1406u> CREATOR = new C1409v(0);

    /* renamed from: S, reason: collision with root package name */
    public final String f9773S;

    /* renamed from: T, reason: collision with root package name */
    public final C1403t f9774T;

    /* renamed from: U, reason: collision with root package name */
    public final String f9775U;

    /* renamed from: V, reason: collision with root package name */
    public final long f9776V;

    /* renamed from: W, reason: collision with root package name */
    public final long f9777W;

    public C1406u(C1406u c1406u, long j, long j6) {
        F2.C.h(c1406u);
        this.f9773S = c1406u.f9773S;
        this.f9774T = c1406u.f9774T;
        this.f9775U = c1406u.f9775U;
        this.f9776V = j;
        this.f9777W = j6;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f9774T);
        String str = this.f9775U;
        int length = String.valueOf(str).length();
        String str2 = this.f9773S;
        StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + valueOf.length());
        sb.append("origin=");
        sb.append(str);
        sb.append(",name=");
        sb.append(str2);
        return AbstractC0020i.m(sb, ",params=", valueOf);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        C1409v.a(this, parcel, i5);
    }

    public C1406u(String str, C1403t c1403t, String str2, long j, long j6) {
        this.f9773S = str;
        this.f9774T = c1403t;
        this.f9775U = str2;
        this.f9776V = j;
        this.f9777W = j6;
    }
}
