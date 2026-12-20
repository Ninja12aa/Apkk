package S5;

import android.os.Parcel;
import android.os.Parcelable;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C extends p291s5.a {
    public static final Parcelable.Creator<C> CREATOR = new D();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1223z f6772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f6774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f6775e;

    public C(C c10, long j10, long j11) {
        C3247p.h(c10);
        this.f6771a = c10.f6771a;
        this.f6772b = c10.f6772b;
        this.f6773c = c10.f6773c;
        this.f6774d = j10;
        this.f6775e = j11;
    }

    public C(String str, C1223z c1223z, String str2, long j10, long j11) {
        this.f6771a = str;
        this.f6772b = c1223z;
        this.f6773c = str2;
        this.f6774d = j10;
        this.f6775e = j11;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f6772b);
        String str = this.f6773c;
        int length = String.valueOf(str).length();
        String str2 = this.f6771a;
        StringBuilder sb2 = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + strValueOf.length());
        Dc.a.q(sb2, "origin=", str, ",name=", str2);
        return p246p8.a.h(",params=", strValueOf, sb2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.j(parcel, 2, this.f6771a);
        p291s5.c.i(parcel, 3, this.f6772b, i10);
        p291s5.c.j(parcel, 4, this.f6773c);
        p291s5.c.o(parcel, 5, 8);
        parcel.writeLong(this.f6774d);
        p291s5.c.o(parcel, 6, 8);
        parcel.writeLong(this.f6775e);
        p291s5.c.q(iP, parcel);
    }
}
