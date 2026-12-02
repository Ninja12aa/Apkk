package X2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: X2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0649b extends AbstractC1868a {
    public static final Parcelable.Creator<C0649b> CREATOR = new W2.E(22);

    /* renamed from: H, reason: collision with root package name */
    public int f5092H;

    /* renamed from: L, reason: collision with root package name */
    public String f5093L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f5094M;

    /* renamed from: Q, reason: collision with root package name */
    public String f5095Q;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0649b) {
            C0649b c0649b = (C0649b) obj;
            if (v2.v.k(Integer.valueOf(this.f5092H), Integer.valueOf(c0649b.f5092H)) && v2.v.k(this.f5093L, c0649b.f5093L) && v2.v.k(Boolean.valueOf(this.f5094M), Boolean.valueOf(c0649b.f5094M)) && v2.v.k(this.f5095Q, c0649b.f5095Q)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5092H), this.f5093L, Boolean.valueOf(this.f5094M), this.f5095Q});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        int i7 = this.f5092H;
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(i7);
        AbstractC0332r8.g(parcel, 2, this.f5093L);
        boolean z3 = this.f5094M;
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeInt(z3 ? 1 : 0);
        AbstractC0332r8.g(parcel, 4, this.f5095Q);
        AbstractC0332r8.m(parcel, l4);
    }
}
