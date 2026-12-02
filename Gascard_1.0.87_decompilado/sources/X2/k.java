package X2;

import O2.AbstractC0332r8;
import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k extends AbstractC1868a {
    public static final Parcelable.Creator<k> CREATOR = new W2.E(20);

    /* renamed from: H, reason: collision with root package name */
    public int f5121H;

    /* renamed from: L, reason: collision with root package name */
    public String f5122L;

    /* renamed from: M, reason: collision with root package name */
    public Bitmap f5123M;

    /* renamed from: Q, reason: collision with root package name */
    public String f5124Q;

    /* renamed from: X, reason: collision with root package name */
    public String f5125X;

    /* renamed from: Y, reason: collision with root package name */
    public String f5126Y;

    /* renamed from: Z, reason: collision with root package name */
    public Bitmap f5127Z;

    /* renamed from: a0, reason: collision with root package name */
    public PendingIntent f5128a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f5129b0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (v2.v.k(Integer.valueOf(this.f5121H), Integer.valueOf(kVar.f5121H)) && v2.v.k(this.f5122L, kVar.f5122L) && v2.v.k(this.f5123M, kVar.f5123M) && v2.v.k(this.f5124Q, kVar.f5124Q) && v2.v.k(this.f5125X, kVar.f5125X) && v2.v.k(this.f5126Y, kVar.f5126Y) && v2.v.k(this.f5127Z, kVar.f5127Z) && v2.v.k(this.f5128a0, kVar.f5128a0) && v2.v.k(Integer.valueOf(this.f5129b0), Integer.valueOf(kVar.f5129b0))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5121H), this.f5122L, this.f5123M, this.f5124Q, this.f5125X, this.f5126Y, this.f5127Z, this.f5128a0, Integer.valueOf(this.f5129b0)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        int i7 = this.f5121H;
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(i7);
        AbstractC0332r8.g(parcel, 2, this.f5122L);
        AbstractC0332r8.f(parcel, 3, this.f5123M, i6);
        AbstractC0332r8.g(parcel, 4, this.f5124Q);
        AbstractC0332r8.g(parcel, 5, this.f5125X);
        AbstractC0332r8.f(parcel, 6, this.f5127Z, i6);
        AbstractC0332r8.f(parcel, 7, this.f5128a0, i6);
        AbstractC0332r8.g(parcel, 8, this.f5126Y);
        int i8 = this.f5129b0;
        AbstractC0332r8.k(parcel, 9, 4);
        parcel.writeInt(i8);
        AbstractC0332r8.m(parcel, l4);
    }
}
