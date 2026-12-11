package g3;

import android.os.Parcel;
import com.google.android.gms.internal.measurement.K2;
import com.google.android.gms.internal.measurement.L2;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: g3.g1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1367g1 extends K2 implements L {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f9578c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC1367g1(C1391o1 c1391o1, AtomicReference atomicReference) {
        super("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
        this.f9578c = atomicReference;
    }

    @Override // g3.L
    public final void A(List list) {
        AtomicReference atomicReference = this.f9578c;
        synchronized (atomicReference) {
            atomicReference.set(list);
            atomicReference.notifyAll();
        }
    }

    @Override // com.google.android.gms.internal.measurement.K2
    public final boolean d(int i5, Parcel parcel, Parcel parcel2) {
        if (i5 != 2) {
            return false;
        }
        ArrayList createTypedArrayList = parcel.createTypedArrayList(A1.CREATOR);
        L2.d(parcel);
        A(createTypedArrayList);
        return true;
    }
}
