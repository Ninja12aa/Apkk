package X2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: X2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0650c extends AbstractC1868a {
    public static final Parcelable.Creator<C0650c> CREATOR = new W2.E(12);

    /* renamed from: H, reason: collision with root package name */
    public boolean f5096H;

    /* renamed from: L, reason: collision with root package name */
    public int[] f5097L;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0650c) {
            C0650c c0650c = (C0650c) obj;
            if (v2.v.k(Boolean.valueOf(this.f5096H), Boolean.valueOf(c0650c.f5096H)) && Arrays.equals(this.f5097L, c0650c.f5097L)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f5096H), Integer.valueOf(Arrays.hashCode(this.f5097L))});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        boolean z3 = this.f5096H;
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(z3 ? 1 : 0);
        AbstractC0332r8.e(parcel, 2, this.f5097L);
        AbstractC0332r8.m(parcel, l4);
    }
}
