package X5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class q extends p291s5.a {
    public static final Parcelable.Creator<q> CREATOR = new E();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f9520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f9521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f9522g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f9523h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f9524i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f9525j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f9526k;

    public q() {
    }

    public q(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z10, String str10) {
        this.f9516a = str;
        this.f9517b = str2;
        this.f9518c = str3;
        this.f9519d = str4;
        this.f9520e = str5;
        this.f9521f = str6;
        this.f9522g = str7;
        this.f9523h = str8;
        this.f9524i = str9;
        this.f9525j = z10;
        this.f9526k = str10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.j(parcel, 2, this.f9516a);
        p291s5.c.j(parcel, 3, this.f9517b);
        p291s5.c.j(parcel, 4, this.f9518c);
        p291s5.c.j(parcel, 5, this.f9519d);
        p291s5.c.j(parcel, 6, this.f9520e);
        p291s5.c.j(parcel, 7, this.f9521f);
        p291s5.c.j(parcel, 8, this.f9522g);
        p291s5.c.j(parcel, 9, this.f9523h);
        p291s5.c.j(parcel, 10, this.f9524i);
        p291s5.c.o(parcel, 11, 4);
        parcel.writeInt(this.f9525j ? 1 : 0);
        p291s5.c.j(parcel, 12, this.f9526k);
        p291s5.c.q(iP, parcel);
    }
}
