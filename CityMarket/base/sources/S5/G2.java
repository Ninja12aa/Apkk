package S5;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import p275r5.AbstractC3234c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class G2 extends AbstractC3234c {
    public G2(Context context, Looper looper, AbstractC3234c.a aVar, AbstractC3234c.b bVar) {
        super(context, looper, 93, aVar, bVar, null);
    }

    @Override // p275r5.AbstractC3234c
    @NonNull
    public final String A() {
        return "com.google.android.gms.measurement.START";
    }

    @Override // p275r5.AbstractC3234c, p5.a.f
    public final int l() {
        return 12451000;
    }

    @Override // p275r5.AbstractC3234c
    public final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC1219y2 ? (InterfaceC1219y2) iInterfaceQueryLocalInterface : new C1205w2(iBinder);
    }

    @Override // p275r5.AbstractC3234c
    @NonNull
    public final String z() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }
}
