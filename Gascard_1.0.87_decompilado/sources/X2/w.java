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
public final class w extends AbstractC1868a {
    public static final Parcelable.Creator<w> CREATOR = new u(2);

    /* renamed from: H, reason: collision with root package name */
    public int f5150H;

    /* renamed from: L, reason: collision with root package name */
    public String f5151L;

    /* renamed from: M, reason: collision with root package name */
    public Bitmap f5152M;

    /* renamed from: Q, reason: collision with root package name */
    public Bitmap f5153Q;

    /* renamed from: X, reason: collision with root package name */
    public String f5154X;

    /* renamed from: Y, reason: collision with root package name */
    public String f5155Y;

    /* renamed from: Z, reason: collision with root package name */
    public PendingIntent f5156Z;

    /* renamed from: a0, reason: collision with root package name */
    public x f5157a0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w) {
            w wVar = (w) obj;
            if (v2.v.k(Integer.valueOf(this.f5150H), Integer.valueOf(wVar.f5150H)) && v2.v.k(this.f5151L, wVar.f5151L) && v2.v.k(this.f5152M, wVar.f5152M) && v2.v.k(this.f5153Q, wVar.f5153Q) && v2.v.k(this.f5154X, wVar.f5154X) && v2.v.k(this.f5155Y, wVar.f5155Y) && v2.v.k(this.f5156Z, wVar.f5156Z) && v2.v.k(this.f5157a0, wVar.f5157a0)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5150H), this.f5151L, this.f5152M, this.f5153Q, this.f5154X, this.f5155Y, this.f5156Z, this.f5157a0});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        int i7 = this.f5150H;
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(i7);
        AbstractC0332r8.g(parcel, 2, this.f5151L);
        AbstractC0332r8.f(parcel, 3, this.f5152M, i6);
        AbstractC0332r8.f(parcel, 4, this.f5153Q, i6);
        AbstractC0332r8.g(parcel, 5, this.f5154X);
        AbstractC0332r8.g(parcel, 6, this.f5155Y);
        AbstractC0332r8.f(parcel, 7, this.f5156Z, i6);
        AbstractC0332r8.f(parcel, 8, this.f5157a0, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
