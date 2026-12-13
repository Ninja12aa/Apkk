package z3;

import android.os.Parcel;
import b5.m;
import v3.AbstractC1390a;

/* renamed from: z3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1554a extends AbstractC1390a {
    public static final e CREATOR = new e();

    /* renamed from: a, reason: collision with root package name */
    public final int f18018a;

    /* renamed from: b, reason: collision with root package name */
    public final int f18019b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f18020c;

    /* renamed from: d, reason: collision with root package name */
    public final int f18021d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f18022e;

    /* renamed from: f, reason: collision with root package name */
    public final String f18023f;

    /* renamed from: t, reason: collision with root package name */
    public final int f18024t;

    /* renamed from: u, reason: collision with root package name */
    public final Class f18025u;

    /* renamed from: v, reason: collision with root package name */
    public final String f18026v;

    /* renamed from: w, reason: collision with root package name */
    public h f18027w;

    /* renamed from: x, reason: collision with root package name */
    public final y3.a f18028x;

    public C1554a(int i9, int i10, boolean z8, int i11, boolean z9, String str, int i12, String str2, y3.b bVar) {
        this.f18018a = i9;
        this.f18019b = i10;
        this.f18020c = z8;
        this.f18021d = i11;
        this.f18022e = z9;
        this.f18023f = str;
        this.f18024t = i12;
        if (str2 == null) {
            this.f18025u = null;
            this.f18026v = null;
        } else {
            this.f18025u = d.class;
            this.f18026v = str2;
        }
        if (bVar == null) {
            this.f18028x = null;
            return;
        }
        y3.a aVar = bVar.f17835b;
        if (aVar == null) {
            throw new IllegalStateException("There was no converter wrapped in this ConverterWrapper.");
        }
        this.f18028x = aVar;
    }

    public static C1554a h(int i9, String str) {
        return new C1554a(7, true, 7, true, str, i9, null);
    }

    public final String toString() {
        m mVar = new m(this);
        mVar.s(Integer.valueOf(this.f18018a), "versionCode");
        mVar.s(Integer.valueOf(this.f18019b), "typeIn");
        mVar.s(Boolean.valueOf(this.f18020c), "typeInArray");
        mVar.s(Integer.valueOf(this.f18021d), "typeOut");
        mVar.s(Boolean.valueOf(this.f18022e), "typeOutArray");
        mVar.s(this.f18023f, "outputFieldName");
        mVar.s(Integer.valueOf(this.f18024t), "safeParcelFieldId");
        String str = this.f18026v;
        if (str == null) {
            str = null;
        }
        mVar.s(str, "concreteTypeName");
        Class cls = this.f18025u;
        if (cls != null) {
            mVar.s(cls.getCanonicalName(), "concreteType.class");
        }
        y3.a aVar = this.f18028x;
        if (aVar != null) {
            mVar.s(aVar.getClass().getCanonicalName(), "converterName");
        }
        return mVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f18018a);
        p8.a.Q(parcel, 2, 4);
        parcel.writeInt(this.f18019b);
        p8.a.Q(parcel, 3, 4);
        parcel.writeInt(this.f18020c ? 1 : 0);
        p8.a.Q(parcel, 4, 4);
        parcel.writeInt(this.f18021d);
        p8.a.Q(parcel, 5, 4);
        parcel.writeInt(this.f18022e ? 1 : 0);
        p8.a.L(parcel, 6, this.f18023f, false);
        p8.a.Q(parcel, 7, 4);
        parcel.writeInt(this.f18024t);
        y3.b bVar = null;
        String str = this.f18026v;
        if (str == null) {
            str = null;
        }
        p8.a.L(parcel, 8, str, false);
        y3.a aVar = this.f18028x;
        if (aVar != null) {
            if (!(aVar instanceof y3.a)) {
                throw new IllegalArgumentException("Unsupported safe parcelable field converter class.");
            }
            bVar = new y3.b(aVar);
        }
        p8.a.K(parcel, 9, bVar, i9, false);
        p8.a.S(R8, parcel);
    }

    public C1554a(int i9, boolean z8, int i10, boolean z9, String str, int i11, Class cls) {
        this.f18018a = 1;
        this.f18019b = i9;
        this.f18020c = z8;
        this.f18021d = i10;
        this.f18022e = z9;
        this.f18023f = str;
        this.f18024t = i11;
        this.f18025u = cls;
        if (cls == null) {
            this.f18026v = null;
        } else {
            this.f18026v = cls.getCanonicalName();
        }
        this.f18028x = null;
    }
}
