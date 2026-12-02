package X2;

import O2.AbstractC0332r8;
import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: X2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0653f extends AbstractC1868a {
    public static final Parcelable.Creator<C0653f> CREATOR = new W2.E(15);

    /* renamed from: H, reason: collision with root package name */
    public final C0654g f5101H;

    /* renamed from: L, reason: collision with root package name */
    public final String f5102L;

    /* renamed from: M, reason: collision with root package name */
    public final String f5103M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f5104Q;

    /* renamed from: X, reason: collision with root package name */
    public final Bitmap f5105X;

    /* renamed from: Y, reason: collision with root package name */
    public final String f5106Y;

    /* renamed from: Z, reason: collision with root package name */
    public final PendingIntent f5107Z;

    /* renamed from: a0, reason: collision with root package name */
    public final String f5108a0;

    /* renamed from: b0, reason: collision with root package name */
    public final Bitmap f5109b0;

    /* renamed from: c0, reason: collision with root package name */
    public final int f5110c0;

    public C0653f(C0654g c0654g, String str, String str2, String str3, Bitmap bitmap, String str4, PendingIntent pendingIntent, String str5, Bitmap bitmap2, int i6) {
        this.f5101H = c0654g;
        this.f5102L = str;
        this.f5103M = str2;
        this.f5104Q = str3;
        this.f5105X = bitmap;
        this.f5106Y = str4;
        this.f5107Z = pendingIntent;
        this.f5108a0 = str5;
        this.f5109b0 = bitmap2;
        this.f5110c0 = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0653f) {
            C0653f c0653f = (C0653f) obj;
            if (v2.v.k(this.f5101H, c0653f.f5101H) && v2.v.k(this.f5102L, c0653f.f5102L) && v2.v.k(this.f5103M, c0653f.f5103M) && v2.v.k(this.f5104Q, c0653f.f5104Q) && v2.v.k(this.f5105X, c0653f.f5105X) && v2.v.k(this.f5106Y, c0653f.f5106Y) && v2.v.k(this.f5107Z, c0653f.f5107Z) && v2.v.k(this.f5108a0, c0653f.f5108a0) && v2.v.k(this.f5109b0, c0653f.f5109b0) && v2.v.k(Integer.valueOf(this.f5110c0), Integer.valueOf(c0653f.f5110c0))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5101H, this.f5102L, this.f5103M, this.f5104Q, this.f5105X, this.f5106Y, this.f5107Z, this.f5108a0, this.f5109b0, Integer.valueOf(this.f5110c0)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.f(parcel, 1, this.f5101H, i6);
        AbstractC0332r8.g(parcel, 2, this.f5102L);
        AbstractC0332r8.g(parcel, 3, this.f5103M);
        AbstractC0332r8.g(parcel, 4, this.f5104Q);
        AbstractC0332r8.f(parcel, 5, this.f5105X, i6);
        AbstractC0332r8.g(parcel, 6, this.f5106Y);
        AbstractC0332r8.f(parcel, 7, this.f5107Z, i6);
        AbstractC0332r8.g(parcel, 8, this.f5108a0);
        AbstractC0332r8.f(parcel, 9, this.f5109b0, i6);
        AbstractC0332r8.k(parcel, 10, 4);
        parcel.writeInt(this.f5110c0);
        AbstractC0332r8.m(parcel, l4);
    }
}
