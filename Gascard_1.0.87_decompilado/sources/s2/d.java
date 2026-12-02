package s2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import n2.C1483f;
import v2.v;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d extends AbstractC1868a {
    public static final Parcelable.Creator<d> CREATOR = new C1483f(5);

    /* renamed from: H, reason: collision with root package name */
    public final String f12772H;

    /* renamed from: L, reason: collision with root package name */
    public final int f12773L;

    /* renamed from: M, reason: collision with root package name */
    public final long f12774M;

    /* renamed from: Q, reason: collision with root package name */
    public final boolean f12775Q;

    public d(String str, int i6, long j, boolean z3) {
        this.f12772H = str;
        this.f12773L = i6;
        this.f12774M = j;
        this.f12775Q = z3;
    }

    public final long b() {
        long j = this.f12774M;
        if (j == -1) {
            return this.f12773L;
        }
        return j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (v.k(this.f12772H, dVar.f12772H) && b() == dVar.b() && this.f12775Q == dVar.f12775Q) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f12772H, Long.valueOf(b()), Boolean.valueOf(this.f12775Q)});
    }

    public final String toString() {
        io.sentry.util.q qVar = new io.sentry.util.q(this);
        qVar.n("name", this.f12772H);
        qVar.n("version", Long.valueOf(b()));
        qVar.n("is_fully_rolled_out", Boolean.valueOf(this.f12775Q));
        return qVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.g(parcel, 1, this.f12772H);
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(this.f12773L);
        long b6 = b();
        AbstractC0332r8.k(parcel, 3, 8);
        parcel.writeLong(b6);
        AbstractC0332r8.k(parcel, 4, 4);
        parcel.writeInt(this.f12775Q ? 1 : 0);
        AbstractC0332r8.m(parcel, l4);
    }

    public d(String str, long j) {
        this(str, -1, j, false);
    }
}
