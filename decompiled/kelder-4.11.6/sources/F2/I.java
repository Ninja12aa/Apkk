package F2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.util.Objects;

/* loaded from: classes.dex */
public final class I extends x {

    /* renamed from: g, reason: collision with root package name */
    public final IBinder f1501g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AbstractC0129e f1502h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(AbstractC0129e abstractC0129e, int i5, IBinder iBinder, Bundle bundle) {
        super(abstractC0129e, i5, bundle);
        Objects.requireNonNull(abstractC0129e);
        this.f1502h = abstractC0129e;
        this.f1501g = iBinder;
    }

    @Override // F2.x
    public final boolean a() {
        IBinder iBinder = this.f1501g;
        try {
            C.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            AbstractC0129e abstractC0129e = this.f1502h;
            if (!abstractC0129e.o().equals(interfaceDescriptor)) {
                String o6 = abstractC0129e.o();
                StringBuilder sb = new StringBuilder(o6.length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(o6);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface d4 = abstractC0129e.d(iBinder);
            if (d4 == null || !(abstractC0129e.v(2, 4, d4) || abstractC0129e.v(3, 4, d4))) {
                return false;
            }
            abstractC0129e.f1552u = null;
            InterfaceC0126b interfaceC0126b = abstractC0129e.f1546o;
            if (interfaceC0126b == null) {
                return true;
            }
            interfaceC0126b.f();
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // F2.x
    public final void b(C2.b bVar) {
        InterfaceC0127c interfaceC0127c = this.f1502h.f1547p;
        if (interfaceC0127c != null) {
            interfaceC0127c.e(bVar);
        }
        System.currentTimeMillis();
    }
}
