package v2;

import O2.AbstractC0332r8;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import n2.C1483f;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: v2.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1834D extends AbstractC1868a {
    public static final Parcelable.Creator<C1834D> CREATOR = new C1483f(21);

    /* renamed from: H, reason: collision with root package name */
    public Bundle f13709H;

    /* renamed from: L, reason: collision with root package name */
    public s2.d[] f13710L;

    /* renamed from: M, reason: collision with root package name */
    public int f13711M;

    /* renamed from: Q, reason: collision with root package name */
    public C1842d f13712Q;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.a(parcel, 1, this.f13709H);
        AbstractC0332r8.i(parcel, 2, this.f13710L, i6);
        int i7 = this.f13711M;
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeInt(i7);
        AbstractC0332r8.f(parcel, 4, this.f13712Q, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
