package O2;

import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.c7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0182c7 extends AbstractC1868a {
    public static final Parcelable.Creator<C0182c7> CREATOR = new C0154a(6);

    /* renamed from: H, reason: collision with root package name */
    public String f2776H;

    /* renamed from: L, reason: collision with root package name */
    public String f2777L;

    /* renamed from: M, reason: collision with root package name */
    public int f2778M;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.g(parcel, 2, this.f2776H);
        AbstractC0332r8.g(parcel, 3, this.f2777L);
        int i7 = this.f2778M;
        AbstractC0332r8.k(parcel, 4, 4);
        parcel.writeInt(i7);
        AbstractC0332r8.m(parcel, l4);
    }
}
