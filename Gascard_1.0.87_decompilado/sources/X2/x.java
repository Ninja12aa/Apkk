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
public final class x extends AbstractC1868a {
    public static final Parcelable.Creator<x> CREATOR = new u(3);

    /* renamed from: H, reason: collision with root package name */
    public String f5158H;

    /* renamed from: L, reason: collision with root package name */
    public String f5159L;

    /* renamed from: M, reason: collision with root package name */
    public String f5160M;

    /* renamed from: Q, reason: collision with root package name */
    public PendingIntent f5161Q;

    /* renamed from: X, reason: collision with root package name */
    public String f5162X;

    /* renamed from: Y, reason: collision with root package name */
    public PendingIntent f5163Y;

    /* renamed from: Z, reason: collision with root package name */
    public Bitmap f5164Z;

    /* renamed from: a0, reason: collision with root package name */
    public Bitmap[] f5165a0;

    /* renamed from: b0, reason: collision with root package name */
    public C0649b f5166b0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof x) {
            x xVar = (x) obj;
            if (v2.v.k(this.f5158H, xVar.f5158H) && v2.v.k(this.f5159L, xVar.f5159L) && v2.v.k(this.f5160M, xVar.f5160M) && v2.v.k(this.f5161Q, xVar.f5161Q) && v2.v.k(this.f5162X, xVar.f5162X) && v2.v.k(this.f5163Y, xVar.f5163Y) && v2.v.k(this.f5164Z, xVar.f5164Z) && Arrays.equals(this.f5165a0, xVar.f5165a0) && v2.v.k(this.f5166b0, xVar.f5166b0)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5158H, this.f5159L, this.f5160M, this.f5161Q, this.f5162X, this.f5163Y, this.f5164Z, Integer.valueOf(Arrays.hashCode(this.f5165a0)), this.f5166b0});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.g(parcel, 1, this.f5158H);
        AbstractC0332r8.g(parcel, 2, this.f5159L);
        AbstractC0332r8.g(parcel, 3, this.f5160M);
        AbstractC0332r8.f(parcel, 4, this.f5161Q, i6);
        AbstractC0332r8.g(parcel, 5, this.f5162X);
        AbstractC0332r8.f(parcel, 6, this.f5163Y, i6);
        AbstractC0332r8.f(parcel, 7, this.f5164Z, i6);
        AbstractC0332r8.i(parcel, 8, this.f5165a0, i6);
        AbstractC0332r8.f(parcel, 9, this.f5166b0, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
