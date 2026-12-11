package e3;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class u extends G2.a {
    public static final Parcelable.Creator<u> CREATOR = new H(0);

    /* renamed from: S, reason: collision with root package name */
    public final ArrayList f8706S;

    /* renamed from: T, reason: collision with root package name */
    public final ArrayList f8707T;

    /* renamed from: U, reason: collision with root package name */
    public float f8708U;

    /* renamed from: V, reason: collision with root package name */
    public int f8709V;

    /* renamed from: W, reason: collision with root package name */
    public int f8710W;

    /* renamed from: X, reason: collision with root package name */
    public float f8711X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f8712Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f8713Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f8714a0;

    /* renamed from: b0, reason: collision with root package name */
    public final int f8715b0;

    /* renamed from: c0, reason: collision with root package name */
    public final ArrayList f8716c0;

    public u() {
        this.f8708U = 10.0f;
        this.f8709V = -16777216;
        this.f8710W = 0;
        this.f8711X = 0.0f;
        this.f8712Y = true;
        this.f8713Z = false;
        this.f8714a0 = false;
        this.f8715b0 = 0;
        this.f8716c0 = null;
        this.f8706S = new ArrayList();
        this.f8707T = new ArrayList();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.j(parcel, 2, this.f8706S);
        ArrayList arrayList = this.f8707T;
        if (arrayList != null) {
            int l7 = AbstractC0359z.l(parcel, 3);
            parcel.writeList(arrayList);
            AbstractC0359z.m(parcel, l7);
        }
        float f6 = this.f8708U;
        AbstractC0359z.k(parcel, 4, 4);
        parcel.writeFloat(f6);
        int i6 = this.f8709V;
        AbstractC0359z.k(parcel, 5, 4);
        parcel.writeInt(i6);
        int i7 = this.f8710W;
        AbstractC0359z.k(parcel, 6, 4);
        parcel.writeInt(i7);
        float f7 = this.f8711X;
        AbstractC0359z.k(parcel, 7, 4);
        parcel.writeFloat(f7);
        boolean z2 = this.f8712Y;
        AbstractC0359z.k(parcel, 8, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z6 = this.f8713Z;
        AbstractC0359z.k(parcel, 9, 4);
        parcel.writeInt(z6 ? 1 : 0);
        boolean z7 = this.f8714a0;
        AbstractC0359z.k(parcel, 10, 4);
        parcel.writeInt(z7 ? 1 : 0);
        AbstractC0359z.k(parcel, 11, 4);
        parcel.writeInt(this.f8715b0);
        AbstractC0359z.j(parcel, 12, this.f8716c0);
        AbstractC0359z.m(parcel, l6);
    }

    public u(ArrayList arrayList, ArrayList arrayList2, float f6, int i5, int i6, float f7, boolean z2, boolean z6, boolean z7, int i7, ArrayList arrayList3) {
        this.f8706S = arrayList;
        this.f8707T = arrayList2;
        this.f8708U = f6;
        this.f8709V = i5;
        this.f8710W = i6;
        this.f8711X = f7;
        this.f8712Y = z2;
        this.f8713Z = z6;
        this.f8714a0 = z7;
        this.f8715b0 = i7;
        this.f8716c0 = arrayList3;
    }
}
