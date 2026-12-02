package O2;

import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class P8 extends AbstractC1868a {
    public static final Parcelable.Creator<P8> CREATOR = new C0154a(17);

    /* renamed from: H, reason: collision with root package name */
    public final String f2561H;

    /* renamed from: L, reason: collision with root package name */
    public final String f2562L;

    /* renamed from: M, reason: collision with root package name */
    public final String f2563M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f2564Q;

    /* renamed from: X, reason: collision with root package name */
    public final String f2565X;

    /* renamed from: Y, reason: collision with root package name */
    public final O8 f2566Y;

    /* renamed from: Z, reason: collision with root package name */
    public final O8 f2567Z;

    public P8(String str, String str2, String str3, String str4, String str5, O8 o8, O8 o82) {
        this.f2561H = str;
        this.f2562L = str2;
        this.f2563M = str3;
        this.f2564Q = str4;
        this.f2565X = str5;
        this.f2566Y = o8;
        this.f2567Z = o82;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.g(parcel, 1, this.f2561H);
        AbstractC0332r8.g(parcel, 2, this.f2562L);
        AbstractC0332r8.g(parcel, 3, this.f2563M);
        AbstractC0332r8.g(parcel, 4, this.f2564Q);
        AbstractC0332r8.g(parcel, 5, this.f2565X);
        AbstractC0332r8.f(parcel, 6, this.f2566Y, i6);
        AbstractC0332r8.f(parcel, 7, this.f2567Z, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
