package v2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import n2.C1483f;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: v2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1841c extends AbstractC1868a {
    public static final Parcelable.Creator<C1841c> CREATOR = new C1483f(15);

    /* renamed from: H, reason: collision with root package name */
    public final int f13735H;

    /* renamed from: L, reason: collision with root package name */
    public final String f13736L;

    public C1841c(int i6, String str) {
        this.f13735H = i6;
        this.f13736L = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1841c)) {
            return false;
        }
        C1841c c1841c = (C1841c) obj;
        if (c1841c.f13735H == this.f13735H && v.k(c1841c.f13736L, this.f13736L)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f13735H;
    }

    public final String toString() {
        return this.f13735H + ":" + this.f13736L;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f13735H);
        AbstractC0332r8.g(parcel, 2, this.f13736L);
        AbstractC0332r8.m(parcel, l4);
    }
}
