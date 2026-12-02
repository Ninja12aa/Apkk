package L2;

import O2.AbstractC0332r8;
import W2.F;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k extends AbstractC1868a {
    public static final Parcelable.Creator<k> CREATOR = new F(10);

    /* renamed from: H, reason: collision with root package name */
    public final LocationRequest f1895H;

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 com.google.android.gms.location.LocationRequest, still in use, count: 3, list:
          (r0v3 com.google.android.gms.location.LocationRequest) from 0x0152: MOVE (r32v1 com.google.android.gms.location.LocationRequest) = (r0v3 com.google.android.gms.location.LocationRequest) (LINE:339)
          (r0v3 com.google.android.gms.location.LocationRequest) from 0x014c: MOVE (r32v2 com.google.android.gms.location.LocationRequest) = (r0v3 com.google.android.gms.location.LocationRequest) (LINE:333)
          (r0v3 com.google.android.gms.location.LocationRequest) from 0x0143: MOVE (r32v4 com.google.android.gms.location.LocationRequest) = (r0v3 com.google.android.gms.location.LocationRequest) (LINE:324)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:80)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:56)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:447)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public k(com.google.android.gms.location.LocationRequest r32, java.util.ArrayList r33, boolean r34, boolean r35, boolean r36, boolean r37, long r38) {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: L2.k.<init>(com.google.android.gms.location.LocationRequest, java.util.ArrayList, boolean, boolean, boolean, boolean, long):void");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return v2.v.k(this.f1895H, ((k) obj).f1895H);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1895H.hashCode();
    }

    public final String toString() {
        return this.f1895H.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.f(parcel, 1, this.f1895H, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
