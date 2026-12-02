package X2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: X2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0655h extends AbstractC1868a {
    public static final Parcelable.Creator<C0655h> CREATOR = new W2.E(17);

    /* renamed from: H, reason: collision with root package name */
    public String f5112H;

    /* renamed from: L, reason: collision with root package name */
    public String f5113L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f5114M;

    /* renamed from: Q, reason: collision with root package name */
    public byte[] f5115Q;

    /* renamed from: X, reason: collision with root package name */
    public int f5116X;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0655h) {
            C0655h c0655h = (C0655h) obj;
            if (v2.v.k(this.f5112H, c0655h.f5112H) && v2.v.k(this.f5113L, c0655h.f5113L) && v2.v.k(Boolean.valueOf(this.f5114M), Boolean.valueOf(c0655h.f5114M)) && Arrays.equals(this.f5115Q, c0655h.f5115Q) && v2.v.k(Integer.valueOf(this.f5116X), Integer.valueOf(c0655h.f5116X))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5112H, this.f5113L, Boolean.valueOf(this.f5114M), Integer.valueOf(Arrays.hashCode(this.f5115Q)), Integer.valueOf(this.f5116X)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.g(parcel, 1, this.f5112H);
        AbstractC0332r8.g(parcel, 2, this.f5113L);
        boolean z3 = this.f5114M;
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeInt(z3 ? 1 : 0);
        AbstractC0332r8.b(parcel, 4, this.f5115Q);
        int i7 = this.f5116X;
        AbstractC0332r8.k(parcel, 5, 4);
        parcel.writeInt(i7);
        AbstractC0332r8.m(parcel, l4);
    }
}
