package v2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import t2.InterfaceC1712h;
import t2.InterfaceC1713i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: v2.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1832B extends t {

    /* renamed from: g, reason: collision with root package name */
    public final IBinder f13706g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AbstractC1844f f13707h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1832B(AbstractC1844f abstractC1844f, int i6, IBinder iBinder, Bundle bundle) {
        super(abstractC1844f, i6, bundle);
        this.f13707h = abstractC1844f;
        this.f13706g = iBinder;
    }

    @Override // v2.t
    public final boolean a() {
        IBinder iBinder = this.f13706g;
        try {
            v.g(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            AbstractC1844f abstractC1844f = this.f13707h;
            if (!abstractC1844f.r().equals(interfaceDescriptor)) {
                String r6 = abstractC1844f.r();
                StringBuilder sb = new StringBuilder(r6.length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(r6);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface n6 = abstractC1844f.n(iBinder);
            if (n6 == null || (!abstractC1844f.w(2, 4, n6) && !abstractC1844f.w(3, 4, n6))) {
                return false;
            }
            abstractC1844f.f13776s = null;
            k kVar = abstractC1844f.f13771n;
            if (kVar != null) {
                ((InterfaceC1712h) kVar.f13795a).f();
                return true;
            }
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // v2.t
    public final void b(s2.b bVar) {
        k kVar = this.f13707h.f13772o;
        if (kVar != null) {
            ((InterfaceC1713i) kVar.f13795a).k(bVar);
        }
        System.currentTimeMillis();
    }
}
