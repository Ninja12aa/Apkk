package O2;

import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class U8 extends AbstractC1868a {
    public static final Parcelable.Creator<U8> CREATOR = new C0154a(22);

    /* renamed from: H, reason: collision with root package name */
    public final String f2654H;

    /* renamed from: L, reason: collision with root package name */
    public final String f2655L;

    /* renamed from: M, reason: collision with root package name */
    public final String f2656M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f2657Q;

    /* renamed from: X, reason: collision with root package name */
    public final String f2658X;

    /* renamed from: Y, reason: collision with root package name */
    public final String f2659Y;

    /* renamed from: Z, reason: collision with root package name */
    public final String f2660Z;

    public U8(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f2654H = str;
        this.f2655L = str2;
        this.f2656M = str3;
        this.f2657Q = str4;
        this.f2658X = str5;
        this.f2659Y = str6;
        this.f2660Z = str7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.g(parcel, 1, this.f2654H);
        AbstractC0332r8.g(parcel, 2, this.f2655L);
        AbstractC0332r8.g(parcel, 3, this.f2656M);
        AbstractC0332r8.g(parcel, 4, this.f2657Q);
        AbstractC0332r8.g(parcel, 5, this.f2658X);
        AbstractC0332r8.g(parcel, 6, this.f2659Y);
        AbstractC0332r8.g(parcel, 7, this.f2660Z);
        AbstractC0332r8.m(parcel, l4);
    }
}
