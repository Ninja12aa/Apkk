package W2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class r extends AbstractC1868a {
    public static final Parcelable.Creator<r> CREATOR = new F(0);

    /* renamed from: H, reason: collision with root package name */
    public final List f4887H;

    /* renamed from: L, reason: collision with root package name */
    public final ArrayList f4888L;

    /* renamed from: M, reason: collision with root package name */
    public float f4889M;

    /* renamed from: Q, reason: collision with root package name */
    public int f4890Q;

    /* renamed from: X, reason: collision with root package name */
    public int f4891X;

    /* renamed from: Y, reason: collision with root package name */
    public float f4892Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f4893Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f4894a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f4895b0;

    /* renamed from: c0, reason: collision with root package name */
    public final int f4896c0;

    /* renamed from: d0, reason: collision with root package name */
    public final List f4897d0;

    public r() {
        this.f4889M = 10.0f;
        this.f4890Q = -16777216;
        this.f4891X = 0;
        this.f4892Y = 0.0f;
        this.f4893Z = true;
        this.f4894a0 = false;
        this.f4895b0 = false;
        this.f4896c0 = 0;
        this.f4897d0 = null;
        this.f4887H = new ArrayList();
        this.f4888L = new ArrayList();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.j(parcel, 2, this.f4887H);
        ArrayList arrayList = this.f4888L;
        if (arrayList != null) {
            int l6 = AbstractC0332r8.l(parcel, 3);
            parcel.writeList(arrayList);
            AbstractC0332r8.m(parcel, l6);
        }
        float f2 = this.f4889M;
        AbstractC0332r8.k(parcel, 4, 4);
        parcel.writeFloat(f2);
        int i7 = this.f4890Q;
        AbstractC0332r8.k(parcel, 5, 4);
        parcel.writeInt(i7);
        int i8 = this.f4891X;
        AbstractC0332r8.k(parcel, 6, 4);
        parcel.writeInt(i8);
        float f6 = this.f4892Y;
        AbstractC0332r8.k(parcel, 7, 4);
        parcel.writeFloat(f6);
        boolean z3 = this.f4893Z;
        AbstractC0332r8.k(parcel, 8, 4);
        parcel.writeInt(z3 ? 1 : 0);
        boolean z4 = this.f4894a0;
        AbstractC0332r8.k(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        boolean z6 = this.f4895b0;
        AbstractC0332r8.k(parcel, 10, 4);
        parcel.writeInt(z6 ? 1 : 0);
        AbstractC0332r8.k(parcel, 11, 4);
        parcel.writeInt(this.f4896c0);
        AbstractC0332r8.j(parcel, 12, this.f4897d0);
        AbstractC0332r8.m(parcel, l4);
    }

    public r(ArrayList arrayList, ArrayList arrayList2, float f2, int i6, int i7, float f6, boolean z3, boolean z4, boolean z6, int i8, ArrayList arrayList3) {
        this.f4887H = arrayList;
        this.f4888L = arrayList2;
        this.f4889M = f2;
        this.f4890Q = i6;
        this.f4891X = i7;
        this.f4892Y = f6;
        this.f4893Z = z3;
        this.f4894a0 = z4;
        this.f4895b0 = z6;
        this.f4896c0 = i8;
        this.f4897d0 = arrayList3;
    }
}
