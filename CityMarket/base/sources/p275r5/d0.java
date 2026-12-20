package p275r5;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import androidx.datastore.preferences.protobuf.C1443e;
import java.util.Objects;
import p227o5.C3125b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class d0 extends P {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IBinder f35551g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AbstractC3234c f35552h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(AbstractC3234c abstractC3234c, int i10, IBinder iBinder, Bundle bundle) {
        super(abstractC3234c, i10, bundle);
        Objects.requireNonNull(abstractC3234c);
        this.f35552h = abstractC3234c;
        this.f35551g = iBinder;
    }

    @Override // p275r5.P
    public final boolean b() {
        IBinder iBinder = this.f35551g;
        try {
            C3247p.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            AbstractC3234c abstractC3234c = this.f35552h;
            if (!abstractC3234c.z().equals(interfaceDescriptor)) {
                String strZ = abstractC3234c.z();
                Log.w("GmsClient", C1443e.o(new StringBuilder(strZ.length() + 34 + String.valueOf(interfaceDescriptor).length()), "service descriptor mismatch: ", strZ, " vs. ", interfaceDescriptor));
                return false;
            }
            IInterface iInterfaceS = abstractC3234c.s(iBinder);
            if (iInterfaceS == null || !(abstractC3234c.E(2, 4, iInterfaceS) || abstractC3234c.E(3, 4, iInterfaceS))) {
                return false;
            }
            abstractC3234c.f35545z = null;
            AbstractC3234c.a aVar = abstractC3234c.f35539t;
            if (aVar == null) {
                return true;
            }
            aVar.onConnected();
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // p275r5.P
    public final void c(C3125b c3125b) {
        AbstractC3234c abstractC3234c = this.f35552h;
        AbstractC3234c.b bVar = abstractC3234c.f35540u;
        if (bVar != null) {
            bVar.l(c3125b);
        }
        abstractC3234c.f35523d = c3125b.f33888b;
        abstractC3234c.f35524e = System.currentTimeMillis();
    }
}
