package U2;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import e3.H;

/* loaded from: classes.dex */
public final class p extends G2.a {
    public static final Parcelable.Creator<p> CREATOR = new H(28);

    /* renamed from: S, reason: collision with root package name */
    public final LocationRequest f3170S;

    /* JADX WARN: Removed duplicated region for block: B:25:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p(com.google.android.gms.location.LocationRequest r12, java.util.ArrayList r13, boolean r14, boolean r15, boolean r16, boolean r17, long r18) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: U2.p.<init>(com.google.android.gms.location.LocationRequest, java.util.ArrayList, boolean, boolean, boolean, boolean, long):void");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            return F2.C.l(this.f3170S, ((p) obj).f3170S);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3170S.hashCode();
    }

    public final String toString() {
        return this.f3170S.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.g(parcel, 1, this.f3170S, i5);
        AbstractC0359z.m(parcel, l6);
    }
}
