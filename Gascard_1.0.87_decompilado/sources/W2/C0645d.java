package W2;

import B.AbstractC0025m0;
import O2.AbstractC0332r8;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import java.util.Arrays;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: W2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0645d extends AbstractC1868a {
    public static final Parcelable.Creator<C0645d> CREATOR = new E(1);

    /* renamed from: H, reason: collision with root package name */
    public final int f4831H;

    /* renamed from: L, reason: collision with root package name */
    public final C0643b f4832L;

    /* renamed from: M, reason: collision with root package name */
    public final Float f4833M;

    public C0645d(int i6, C0643b c0643b, Float f2) {
        boolean z3;
        if (f2 != null && f2.floatValue() > 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i6 == 3) {
            r0 = c0643b != null && z3;
            i6 = 3;
        }
        v2.v.a("Invalid Cap: type=" + i6 + " bitmapDescriptor=" + c0643b + " bitmapRefWidth=" + f2, r0);
        this.f4831H = i6;
        this.f4832L = c0643b;
        this.f4833M = f2;
    }

    public final C0645d b() {
        boolean z3;
        boolean z4 = false;
        int i6 = this.f4831H;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        Log.w("d", "Unknown Cap type: " + i6);
                        return this;
                    }
                    C0643b c0643b = this.f4832L;
                    if (c0643b != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    v2.v.i("bitmapDescriptor must not be null", z3);
                    Float f2 = this.f4833M;
                    if (f2 != null) {
                        z4 = true;
                    }
                    v2.v.i("bitmapRefWidth must not be null", z4);
                    return new g(c0643b, f2.floatValue());
                }
                return new C0644c(1);
            }
            return new C0644c(2);
        }
        return new C0644c(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0645d)) {
            return false;
        }
        C0645d c0645d = (C0645d) obj;
        if (this.f4831H == c0645d.f4831H && v2.v.k(this.f4832L, c0645d.f4832L) && v2.v.k(this.f4833M, c0645d.f4833M)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4831H), this.f4832L, this.f4833M});
    }

    public String toString() {
        return AbstractC0025m0.n(new StringBuilder("[Cap: type="), this.f4831H, "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        IBinder asBinder;
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(this.f4831H);
        C0643b c0643b = this.f4832L;
        if (c0643b == null) {
            asBinder = null;
        } else {
            asBinder = c0643b.f4829a.asBinder();
        }
        AbstractC0332r8.d(parcel, 3, asBinder);
        AbstractC0332r8.c(parcel, 4, this.f4833M);
        AbstractC0332r8.m(parcel, l4);
    }
}
