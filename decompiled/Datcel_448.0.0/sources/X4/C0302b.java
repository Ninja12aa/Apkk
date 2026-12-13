package X4;

import android.os.Parcel;
import android.os.Parcelable;
import v3.AbstractC1390a;

/* renamed from: X4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0302b extends AbstractC1390a {
    public static final Parcelable.Creator<C0302b> CREATOR = new I(9);

    /* renamed from: a, reason: collision with root package name */
    public final String f7534a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7535b;

    /* renamed from: c, reason: collision with root package name */
    public final String f7536c;

    /* renamed from: d, reason: collision with root package name */
    public final String f7537d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f7538e;

    /* renamed from: f, reason: collision with root package name */
    public final String f7539f;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f7540t;

    /* renamed from: u, reason: collision with root package name */
    public String f7541u;

    /* renamed from: v, reason: collision with root package name */
    public int f7542v;

    /* renamed from: w, reason: collision with root package name */
    public final String f7543w;

    /* renamed from: x, reason: collision with root package name */
    public final String f7544x;

    public C0302b(D.e eVar) {
        this.f7534a = (String) eVar.f1207c;
        this.f7535b = (String) eVar.f1208d;
        this.f7536c = null;
        this.f7537d = (String) eVar.f1209e;
        this.f7538e = eVar.f1205a;
        this.f7539f = (String) eVar.f1210f;
        this.f7540t = eVar.f1206b;
        this.f7543w = (String) eVar.f1211g;
        this.f7544x = (String) eVar.f1212h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 1, this.f7534a, false);
        p8.a.L(parcel, 2, this.f7535b, false);
        p8.a.L(parcel, 3, this.f7536c, false);
        p8.a.L(parcel, 4, this.f7537d, false);
        p8.a.Q(parcel, 5, 4);
        parcel.writeInt(this.f7538e ? 1 : 0);
        p8.a.L(parcel, 6, this.f7539f, false);
        p8.a.Q(parcel, 7, 4);
        parcel.writeInt(this.f7540t ? 1 : 0);
        p8.a.L(parcel, 8, this.f7541u, false);
        int i10 = this.f7542v;
        p8.a.Q(parcel, 9, 4);
        parcel.writeInt(i10);
        p8.a.L(parcel, 10, this.f7543w, false);
        p8.a.L(parcel, 11, this.f7544x, false);
        p8.a.S(R8, parcel);
    }

    public C0302b(String str, String str2, String str3, String str4, boolean z8, String str5, boolean z9, String str6, int i9, String str7, String str8) {
        this.f7534a = str;
        this.f7535b = str2;
        this.f7536c = str3;
        this.f7537d = str4;
        this.f7538e = z8;
        this.f7539f = str5;
        this.f7540t = z9;
        this.f7541u = str6;
        this.f7542v = i9;
        this.f7543w = str7;
        this.f7544x = str8;
    }
}
