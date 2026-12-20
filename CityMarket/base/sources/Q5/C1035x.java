package Q5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Q5.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1035x extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<C1035x> CREATOR = new e0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f6305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f6306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f6308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6311g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C1018f f6312h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C1018f f6313i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6314j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f6315k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List f6316l;

    public C1035x() {
        this.f6306b = 10.0f;
        this.f6307c = -16777216;
        this.f6308d = 0.0f;
        this.f6309e = true;
        this.f6310f = false;
        this.f6311g = false;
        this.f6312h = new C1017e();
        this.f6313i = new C1017e();
        this.f6314j = 0;
        this.f6315k = null;
        this.f6316l = new ArrayList();
        this.f6305a = new ArrayList();
    }

    public C1035x(List list, float f10, int i10, float f11, boolean z10, boolean z11, boolean z12, C1018f c1018f, C1018f c1018f2, int i11, List list2, List list3) {
        this.f6306b = 10.0f;
        this.f6307c = -16777216;
        this.f6308d = 0.0f;
        this.f6309e = true;
        this.f6310f = false;
        this.f6311g = false;
        this.f6312h = new C1017e();
        this.f6313i = new C1017e();
        this.f6314j = 0;
        this.f6315k = null;
        this.f6316l = new ArrayList();
        this.f6305a = list;
        this.f6306b = f10;
        this.f6307c = i10;
        this.f6308d = f11;
        this.f6309e = z10;
        this.f6310f = z11;
        this.f6311g = z12;
        if (c1018f != null) {
            this.f6312h = c1018f;
        }
        if (c1018f2 != null) {
            this.f6313i = c1018f2;
        }
        this.f6314j = i11;
        this.f6315k = list2;
        if (list3 != null) {
            this.f6316l = list3;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.n(parcel, 2, this.f6305a);
        float f10 = this.f6306b;
        p291s5.c.o(parcel, 3, 4);
        parcel.writeFloat(f10);
        int i11 = this.f6307c;
        p291s5.c.o(parcel, 4, 4);
        parcel.writeInt(i11);
        float f11 = this.f6308d;
        p291s5.c.o(parcel, 5, 4);
        parcel.writeFloat(f11);
        boolean z10 = this.f6309e;
        p291s5.c.o(parcel, 6, 4);
        parcel.writeInt(z10 ? 1 : 0);
        boolean z11 = this.f6310f;
        p291s5.c.o(parcel, 7, 4);
        parcel.writeInt(z11 ? 1 : 0);
        boolean z12 = this.f6311g;
        p291s5.c.o(parcel, 8, 4);
        parcel.writeInt(z12 ? 1 : 0);
        p291s5.c.i(parcel, 9, this.f6312h.t(), i10);
        p291s5.c.i(parcel, 10, this.f6313i.t(), i10);
        int i12 = this.f6314j;
        p291s5.c.o(parcel, 11, 4);
        parcel.writeInt(i12);
        p291s5.c.n(parcel, 12, this.f6315k);
        List<D> list = this.f6316l;
        ArrayList arrayList = new ArrayList(list.size());
        for (D d10 : list) {
            C.a aVar = new C.a(d10.f6208a);
            aVar.f6203a = this.f6306b;
            aVar.f6206d = this.f6309e;
            arrayList.add(new D(new C(aVar.f6203a, aVar.f6204b, aVar.f6205c, aVar.f6206d, aVar.f6207e), d10.f6209b));
        }
        p291s5.c.n(parcel, 13, arrayList);
        p291s5.c.q(iP, parcel);
    }
}
