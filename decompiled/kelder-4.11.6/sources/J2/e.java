package J2;

import F2.C;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import k3.C1498k;

/* loaded from: classes.dex */
public final class e extends R2.b implements c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1498k f2163d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, C1498k c1498k) {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks", 0);
        this.f2163d = c1498k;
    }

    @Override // R2.b
    public final boolean J(int i5, Parcel parcel, Parcel parcel2) {
        if (i5 == 1) {
            R2.c.d(parcel);
            throw new UnsupportedOperationException();
        }
        if (i5 == 2) {
            Status status = (Status) R2.c.a(parcel, Status.CREATOR);
            I2.c cVar = (I2.c) R2.c.a(parcel, I2.c.CREATOR);
            R2.c.d(parcel);
            u(status, cVar);
            return true;
        }
        if (i5 == 3) {
            R2.c.d(parcel);
            throw new UnsupportedOperationException();
        }
        if (i5 != 4) {
            return false;
        }
        R2.c.d(parcel);
        throw new UnsupportedOperationException();
    }

    @Override // J2.c
    public final void u(Status status, I2.c cVar) {
        C1498k c1498k = this.f2163d;
        if (status.f6718S <= 0) {
            c1498k.f10495a.p(cVar);
        } else {
            c1498k.c(C.m(status));
        }
    }
}
