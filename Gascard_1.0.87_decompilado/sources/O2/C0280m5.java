package O2;

import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.m5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0280m5 extends AbstractC1868a {
    public static final Parcelable.Creator<C0280m5> CREATOR = new C0154a(2);

    /* renamed from: H, reason: collision with root package name */
    public String f3000H;

    /* renamed from: L, reason: collision with root package name */
    public String f3001L;

    /* renamed from: M, reason: collision with root package name */
    public String f3002M;

    /* renamed from: Q, reason: collision with root package name */
    public String f3003Q;

    /* renamed from: X, reason: collision with root package name */
    public String f3004X;

    /* renamed from: Y, reason: collision with root package name */
    public String f3005Y;

    /* renamed from: Z, reason: collision with root package name */
    public String f3006Z;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.g(parcel, 2, this.f3000H);
        AbstractC0332r8.g(parcel, 3, this.f3001L);
        AbstractC0332r8.g(parcel, 4, this.f3002M);
        AbstractC0332r8.g(parcel, 5, this.f3003Q);
        AbstractC0332r8.g(parcel, 6, this.f3004X);
        AbstractC0332r8.g(parcel, 7, this.f3005Y);
        AbstractC0332r8.g(parcel, 8, this.f3006Z);
        AbstractC0332r8.m(parcel, l4);
    }
}
