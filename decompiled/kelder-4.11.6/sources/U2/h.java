package U2;

import E2.InterfaceC0124e;
import X2.AbstractC0270k;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import k3.C1498k;

/* loaded from: classes.dex */
public final class h extends R2.b implements InterfaceC0124e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Boolean f3149d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1498k f3150e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Boolean bool, C1498k c1498k) {
        super("com.google.android.gms.common.api.internal.IStatusCallback", 0);
        this.f3149d = bool;
        this.f3150e = c1498k;
    }

    @Override // R2.b
    public final boolean J(int i5, Parcel parcel, Parcel parcel2) {
        if (i5 != 1) {
            return false;
        }
        Status status = (Status) R2.c.a(parcel, Status.CREATOR);
        R2.c.d(parcel);
        x(status);
        return true;
    }

    @Override // E2.InterfaceC0124e
    public final void x(Status status) {
        AbstractC0270k.a(status, this.f3149d, this.f3150e);
    }
}
