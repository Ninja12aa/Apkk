package g3;

import android.os.Parcel;
import com.google.android.gms.internal.measurement.K2;
import com.google.android.gms.internal.measurement.L2;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: g3.h1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1370h1 extends K2 implements N {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f9592c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1391o1 f9593d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC1370h1(C1391o1 c1391o1, AtomicReference atomicReference) {
        super("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
        this.f9592c = atomicReference;
        this.f9593d = c1391o1;
    }

    @Override // g3.N
    public final void I(F1 f12) {
        AtomicReference atomicReference = this.f9592c;
        synchronized (atomicReference) {
            X x6 = ((C1396q0) this.f9593d.f2277S).f9713X;
            C1396q0.i(x6);
            x6.f9403f0.b(Integer.valueOf(f12.f9059S.size()), "[sgtm] Got upload batches from service. count");
            atomicReference.set(f12);
            atomicReference.notifyAll();
        }
    }

    @Override // com.google.android.gms.internal.measurement.K2
    public final boolean d(int i5, Parcel parcel, Parcel parcel2) {
        if (i5 != 2) {
            return false;
        }
        F1 f12 = (F1) L2.a(parcel, F1.CREATOR);
        L2.d(parcel);
        I(f12);
        return true;
    }
}
