package O2;

import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Q8 extends AbstractC1868a {
    public static final Parcelable.Creator<Q8> CREATOR = new C0154a(18);

    /* renamed from: H, reason: collision with root package name */
    public final U8 f2573H;

    /* renamed from: L, reason: collision with root package name */
    public final String f2574L;

    /* renamed from: M, reason: collision with root package name */
    public final String f2575M;

    /* renamed from: Q, reason: collision with root package name */
    public final V8[] f2576Q;

    /* renamed from: X, reason: collision with root package name */
    public final S8[] f2577X;

    /* renamed from: Y, reason: collision with root package name */
    public final String[] f2578Y;

    /* renamed from: Z, reason: collision with root package name */
    public final N8[] f2579Z;

    public Q8(U8 u8, String str, String str2, V8[] v8Arr, S8[] s8Arr, String[] strArr, N8[] n8Arr) {
        this.f2573H = u8;
        this.f2574L = str;
        this.f2575M = str2;
        this.f2576Q = v8Arr;
        this.f2577X = s8Arr;
        this.f2578Y = strArr;
        this.f2579Z = n8Arr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.f(parcel, 1, this.f2573H, i6);
        AbstractC0332r8.g(parcel, 2, this.f2574L);
        AbstractC0332r8.g(parcel, 3, this.f2575M);
        AbstractC0332r8.i(parcel, 4, this.f2576Q, i6);
        AbstractC0332r8.i(parcel, 5, this.f2577X, i6);
        AbstractC0332r8.h(parcel, 6, this.f2578Y);
        AbstractC0332r8.i(parcel, 7, this.f2579Z, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
