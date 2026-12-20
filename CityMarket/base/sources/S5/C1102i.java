package S5;

import android.os.Parcel;
import android.os.Parcelable;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1102i extends p291s5.a {
    public static final Parcelable.Creator<C1102i> CREATOR = new C1110j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f7366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f7367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u6 f7368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f7369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f7371f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C f7372g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f7373h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C f7374i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f7375j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C f7376k;

    public C1102i(C1102i c1102i) {
        C3247p.h(c1102i);
        this.f7366a = c1102i.f7366a;
        this.f7367b = c1102i.f7367b;
        this.f7368c = c1102i.f7368c;
        this.f7369d = c1102i.f7369d;
        this.f7370e = c1102i.f7370e;
        this.f7371f = c1102i.f7371f;
        this.f7372g = c1102i.f7372g;
        this.f7373h = c1102i.f7373h;
        this.f7374i = c1102i.f7374i;
        this.f7375j = c1102i.f7375j;
        this.f7376k = c1102i.f7376k;
    }

    public C1102i(String str, String str2, u6 u6Var, long j10, boolean z10, String str3, C c10, long j11, C c11, long j12, C c12) {
        this.f7366a = str;
        this.f7367b = str2;
        this.f7368c = u6Var;
        this.f7369d = j10;
        this.f7370e = z10;
        this.f7371f = str3;
        this.f7372g = c10;
        this.f7373h = j11;
        this.f7374i = c11;
        this.f7375j = j12;
        this.f7376k = c12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.j(parcel, 2, this.f7366a);
        p291s5.c.j(parcel, 3, this.f7367b);
        p291s5.c.i(parcel, 4, this.f7368c, i10);
        long j10 = this.f7369d;
        p291s5.c.o(parcel, 5, 8);
        parcel.writeLong(j10);
        boolean z10 = this.f7370e;
        p291s5.c.o(parcel, 6, 4);
        parcel.writeInt(z10 ? 1 : 0);
        p291s5.c.j(parcel, 7, this.f7371f);
        p291s5.c.i(parcel, 8, this.f7372g, i10);
        long j11 = this.f7373h;
        p291s5.c.o(parcel, 9, 8);
        parcel.writeLong(j11);
        p291s5.c.i(parcel, 10, this.f7374i, i10);
        p291s5.c.o(parcel, 11, 8);
        parcel.writeLong(this.f7375j);
        p291s5.c.i(parcel, 12, this.f7376k, i10);
        p291s5.c.q(iP, parcel);
    }
}
