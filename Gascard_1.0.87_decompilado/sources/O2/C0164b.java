package O2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0164b extends AbstractC1868a {
    public static final Parcelable.Creator<C0164b> CREATOR = new C0154a(7);

    /* renamed from: H, reason: collision with root package name */
    public int f2756H;

    /* renamed from: L, reason: collision with root package name */
    public boolean f2757L;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0164b)) {
            return false;
        }
        C0164b c0164b = (C0164b) obj;
        if (this.f2756H == c0164b.f2756H && v2.v.k(Boolean.valueOf(this.f2757L), Boolean.valueOf(c0164b.f2757L))) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f2756H), Boolean.valueOf(this.f2757L)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        int i7 = this.f2756H;
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(i7);
        boolean z3 = this.f2757L;
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeInt(z3 ? 1 : 0);
        AbstractC0332r8.m(parcel, l4);
    }
}
