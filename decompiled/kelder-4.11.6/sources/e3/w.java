package e3;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class w extends G2.a {
    public static final Parcelable.Creator<w> CREATOR = new b3.j(21);

    /* renamed from: S, reason: collision with root package name */
    public final ArrayList f8718S;

    /* renamed from: T, reason: collision with root package name */
    public float f8719T;

    /* renamed from: U, reason: collision with root package name */
    public int f8720U;

    /* renamed from: V, reason: collision with root package name */
    public float f8721V;

    /* renamed from: W, reason: collision with root package name */
    public boolean f8722W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f8723X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f8724Y;

    /* renamed from: Z, reason: collision with root package name */
    public C1310e f8725Z;

    /* renamed from: a0, reason: collision with root package name */
    public C1310e f8726a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f8727b0;

    /* renamed from: c0, reason: collision with root package name */
    public List f8728c0;

    /* renamed from: d0, reason: collision with root package name */
    public final ArrayList f8729d0;

    public w() {
        this.f8719T = 10.0f;
        this.f8720U = -16777216;
        this.f8721V = 0.0f;
        this.f8722W = true;
        this.f8723X = false;
        this.f8724Y = false;
        this.f8725Z = new C1309d(0);
        this.f8726a0 = new C1309d(0);
        this.f8727b0 = 0;
        this.f8728c0 = null;
        this.f8729d0 = new ArrayList();
        this.f8718S = new ArrayList();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.j(parcel, 2, this.f8718S);
        float f6 = this.f8719T;
        AbstractC0359z.k(parcel, 3, 4);
        parcel.writeFloat(f6);
        int i6 = this.f8720U;
        AbstractC0359z.k(parcel, 4, 4);
        parcel.writeInt(i6);
        float f7 = this.f8721V;
        AbstractC0359z.k(parcel, 5, 4);
        parcel.writeFloat(f7);
        boolean z2 = this.f8722W;
        AbstractC0359z.k(parcel, 6, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z6 = this.f8723X;
        AbstractC0359z.k(parcel, 7, 4);
        parcel.writeInt(z6 ? 1 : 0);
        boolean z7 = this.f8724Y;
        AbstractC0359z.k(parcel, 8, 4);
        parcel.writeInt(z7 ? 1 : 0);
        AbstractC0359z.g(parcel, 9, this.f8725Z.a(), i5);
        AbstractC0359z.g(parcel, 10, this.f8726a0.a(), i5);
        int i7 = this.f8727b0;
        AbstractC0359z.k(parcel, 11, 4);
        parcel.writeInt(i7);
        AbstractC0359z.j(parcel, 12, this.f8728c0);
        ArrayList<C1304A> arrayList = this.f8729d0;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (C1304A c1304a : arrayList) {
            z zVar = c1304a.f8620S;
            float f8 = zVar.f8731S;
            Pair pair = new Pair(Integer.valueOf(zVar.f8732T), Integer.valueOf(zVar.f8733U));
            arrayList2.add(new C1304A(new z(this.f8719T, ((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), this.f8722W, zVar.f8735W), c1304a.f8621T));
        }
        AbstractC0359z.j(parcel, 13, arrayList2);
        AbstractC0359z.m(parcel, l6);
    }

    public w(ArrayList arrayList, float f6, int i5, float f7, boolean z2, boolean z6, boolean z7, C1310e c1310e, C1310e c1310e2, int i6, ArrayList arrayList2, ArrayList arrayList3) {
        this.f8719T = 10.0f;
        this.f8720U = -16777216;
        this.f8721V = 0.0f;
        this.f8722W = true;
        this.f8723X = false;
        this.f8724Y = false;
        this.f8725Z = new C1309d(0);
        this.f8726a0 = new C1309d(0);
        this.f8727b0 = 0;
        this.f8728c0 = null;
        this.f8729d0 = new ArrayList();
        this.f8718S = arrayList;
        this.f8719T = f6;
        this.f8720U = i5;
        this.f8721V = f7;
        this.f8722W = z2;
        this.f8723X = z6;
        this.f8724Y = z7;
        if (c1310e != null) {
            this.f8725Z = c1310e;
        }
        if (c1310e2 != null) {
            this.f8726a0 = c1310e2;
        }
        this.f8727b0 = i6;
        this.f8728c0 = arrayList2;
        if (arrayList3 != null) {
            this.f8729d0 = arrayList3;
        }
    }
}
