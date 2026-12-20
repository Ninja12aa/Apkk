package X5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: renamed from: X5.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1266f extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<C1266f> CREATOR = new M();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f9462e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f9463f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f9464g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f9465h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Deprecated
    public final String f9466i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f9467j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f9468k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f9469l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Z5.f f9470m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f9471n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Deprecated
    public final String f9472o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Deprecated
    public final String f9473p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList f9474q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f9475r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ArrayList f9476s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ArrayList f9477t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ArrayList f9478u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Z5.c f9479v;

    public C1266f() {
        this.f9469l = new ArrayList();
        this.f9471n = new ArrayList();
        this.f9474q = new ArrayList();
        this.f9476s = new ArrayList();
        this.f9477t = new ArrayList();
        this.f9478u = new ArrayList();
    }

    public C1266f(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i10, ArrayList arrayList, Z5.f fVar, ArrayList arrayList2, String str11, String str12, ArrayList arrayList3, boolean z10, ArrayList arrayList4, ArrayList arrayList5, ArrayList arrayList6, Z5.c cVar) {
        this.f9458a = str;
        this.f9459b = str2;
        this.f9460c = str3;
        this.f9461d = str4;
        this.f9462e = str5;
        this.f9463f = str6;
        this.f9464g = str7;
        this.f9465h = str8;
        this.f9466i = str9;
        this.f9467j = str10;
        this.f9468k = i10;
        this.f9469l = arrayList;
        this.f9470m = fVar;
        this.f9471n = arrayList2;
        this.f9472o = str11;
        this.f9473p = str12;
        this.f9474q = arrayList3;
        this.f9475r = z10;
        this.f9476s = arrayList4;
        this.f9477t = arrayList5;
        this.f9478u = arrayList6;
        this.f9479v = cVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.j(parcel, 2, this.f9458a);
        p291s5.c.j(parcel, 3, this.f9459b);
        p291s5.c.j(parcel, 4, this.f9460c);
        p291s5.c.j(parcel, 5, this.f9461d);
        p291s5.c.j(parcel, 6, this.f9462e);
        p291s5.c.j(parcel, 7, this.f9463f);
        p291s5.c.j(parcel, 8, this.f9464g);
        p291s5.c.j(parcel, 9, this.f9465h);
        p291s5.c.j(parcel, 10, this.f9466i);
        p291s5.c.j(parcel, 11, this.f9467j);
        p291s5.c.o(parcel, 12, 4);
        parcel.writeInt(this.f9468k);
        p291s5.c.n(parcel, 13, this.f9469l);
        p291s5.c.i(parcel, 14, this.f9470m, i10);
        p291s5.c.n(parcel, 15, this.f9471n);
        p291s5.c.j(parcel, 16, this.f9472o);
        p291s5.c.j(parcel, 17, this.f9473p);
        p291s5.c.n(parcel, 18, this.f9474q);
        p291s5.c.o(parcel, 19, 4);
        parcel.writeInt(this.f9475r ? 1 : 0);
        p291s5.c.n(parcel, 20, this.f9476s);
        p291s5.c.n(parcel, 21, this.f9477t);
        p291s5.c.n(parcel, 22, this.f9478u);
        p291s5.c.i(parcel, 23, this.f9479v, i10);
        p291s5.c.q(iP, parcel);
    }
}
