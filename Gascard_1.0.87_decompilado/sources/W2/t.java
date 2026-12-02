package W2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class t extends AbstractC1868a {
    public static final Parcelable.Creator<t> CREATOR = new E(9);

    /* renamed from: H, reason: collision with root package name */
    public final List f4899H;

    /* renamed from: L, reason: collision with root package name */
    public float f4900L;

    /* renamed from: M, reason: collision with root package name */
    public int f4901M;

    /* renamed from: Q, reason: collision with root package name */
    public float f4902Q;

    /* renamed from: X, reason: collision with root package name */
    public boolean f4903X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f4904Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f4905Z;

    /* renamed from: a0, reason: collision with root package name */
    public C0645d f4906a0;

    /* renamed from: b0, reason: collision with root package name */
    public C0645d f4907b0;

    /* renamed from: c0, reason: collision with root package name */
    public int f4908c0;

    /* renamed from: d0, reason: collision with root package name */
    public List f4909d0;

    /* renamed from: e0, reason: collision with root package name */
    public final List f4910e0;

    public t() {
        this.f4900L = 10.0f;
        this.f4901M = -16777216;
        this.f4902Q = 0.0f;
        this.f4903X = true;
        this.f4904Y = false;
        this.f4905Z = false;
        this.f4906a0 = new C0644c(0);
        this.f4907b0 = new C0644c(0);
        this.f4908c0 = 0;
        this.f4909d0 = null;
        this.f4910e0 = new ArrayList();
        this.f4899H = new ArrayList();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.j(parcel, 2, this.f4899H);
        float f2 = this.f4900L;
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeFloat(f2);
        int i7 = this.f4901M;
        AbstractC0332r8.k(parcel, 4, 4);
        parcel.writeInt(i7);
        float f6 = this.f4902Q;
        AbstractC0332r8.k(parcel, 5, 4);
        parcel.writeFloat(f6);
        boolean z3 = this.f4903X;
        AbstractC0332r8.k(parcel, 6, 4);
        parcel.writeInt(z3 ? 1 : 0);
        boolean z4 = this.f4904Y;
        AbstractC0332r8.k(parcel, 7, 4);
        parcel.writeInt(z4 ? 1 : 0);
        boolean z6 = this.f4905Z;
        AbstractC0332r8.k(parcel, 8, 4);
        parcel.writeInt(z6 ? 1 : 0);
        AbstractC0332r8.f(parcel, 9, this.f4906a0.b(), i6);
        AbstractC0332r8.f(parcel, 10, this.f4907b0.b(), i6);
        int i8 = this.f4908c0;
        AbstractC0332r8.k(parcel, 11, 4);
        parcel.writeInt(i8);
        AbstractC0332r8.j(parcel, 12, this.f4909d0);
        List<x> list = this.f4910e0;
        ArrayList arrayList = new ArrayList(list.size());
        for (x xVar : list) {
            w wVar = xVar.f4917H;
            float f7 = wVar.f4912H;
            Pair pair = new Pair(Integer.valueOf(wVar.f4913L), Integer.valueOf(wVar.f4914M));
            arrayList.add(new x(new w(this.f4900L, ((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), this.f4903X, wVar.f4916X), xVar.f4918L));
        }
        AbstractC0332r8.j(parcel, 13, arrayList);
        AbstractC0332r8.m(parcel, l4);
    }

    public t(ArrayList arrayList, float f2, int i6, float f6, boolean z3, boolean z4, boolean z6, C0645d c0645d, C0645d c0645d2, int i7, ArrayList arrayList2, ArrayList arrayList3) {
        this.f4900L = 10.0f;
        this.f4901M = -16777216;
        this.f4902Q = 0.0f;
        this.f4903X = true;
        this.f4904Y = false;
        this.f4905Z = false;
        this.f4906a0 = new C0644c(0);
        this.f4907b0 = new C0644c(0);
        this.f4908c0 = 0;
        this.f4909d0 = null;
        this.f4910e0 = new ArrayList();
        this.f4899H = arrayList;
        this.f4900L = f2;
        this.f4901M = i6;
        this.f4902Q = f6;
        this.f4903X = z3;
        this.f4904Y = z4;
        this.f4905Z = z6;
        if (c0645d != null) {
            this.f4906a0 = c0645d;
        }
        if (c0645d2 != null) {
            this.f4907b0 = c0645d2;
        }
        this.f4908c0 = i7;
        this.f4909d0 = arrayList2;
        if (arrayList3 != null) {
            this.f4910e0 = arrayList3;
        }
    }
}
