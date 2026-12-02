package z2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import n2.C1483f;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: z2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1943c extends AbstractC1868a {
    public static final Parcelable.Creator<C1943c> CREATOR = new C1483f(26);

    /* renamed from: H, reason: collision with root package name */
    public final int f14216H;

    /* renamed from: L, reason: collision with root package name */
    public final boolean f14217L;

    public C1943c(int i6, boolean z3) {
        this.f14216H = i6;
        this.f14217L = z3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f14216H);
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(this.f14217L ? 1 : 0);
        AbstractC0332r8.m(parcel, l4);
    }
}
