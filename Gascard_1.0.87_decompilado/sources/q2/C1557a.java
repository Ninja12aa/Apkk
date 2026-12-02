package q2;

import O2.AbstractC0332r8;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import n2.C1483f;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: q2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1557a extends AbstractC1868a {
    public static final Parcelable.Creator<C1557a> CREATOR = new C1483f(2);

    /* renamed from: H, reason: collision with root package name */
    public final int f12409H;

    /* renamed from: L, reason: collision with root package name */
    public final int f12410L;

    /* renamed from: M, reason: collision with root package name */
    public final Bundle f12411M;

    public C1557a(int i6, int i7, Bundle bundle) {
        this.f12409H = i6;
        this.f12410L = i7;
        this.f12411M = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f12409H);
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(this.f12410L);
        AbstractC0332r8.a(parcel, 3, this.f12411M);
        AbstractC0332r8.m(parcel, l4);
    }
}
