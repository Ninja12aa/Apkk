package v2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class z extends H2.c {

    /* renamed from: f, reason: collision with root package name */
    public AbstractC1844f f13835f;

    /* renamed from: g, reason: collision with root package name */
    public final int f13836g;

    public z(AbstractC1844f abstractC1844f, int i6) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", 2);
        this.f13835f = abstractC1844f;
        this.f13836g = i6;
    }

    @Override // H2.c
    public final boolean p(int i6, Parcel parcel, Parcel parcel2) {
        l lVar;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return false;
                }
                int readInt = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                C1834D c1834d = (C1834D) K2.h.a(parcel, C1834D.CREATOR);
                K2.h.c(parcel);
                AbstractC1844f abstractC1844f = this.f13835f;
                v.h("onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService", abstractC1844f);
                v.g(c1834d);
                abstractC1844f.f13778u = c1834d;
                if (abstractC1844f.v()) {
                    C1842d c1842d = c1834d.f13712Q;
                    k b6 = k.b();
                    if (c1842d == null) {
                        lVar = null;
                    } else {
                        lVar = c1842d.f13737H;
                    }
                    synchronized (b6) {
                        if (lVar == null) {
                            lVar = k.f13794c;
                        } else {
                            l lVar2 = (l) b6.f13795a;
                            if (lVar2 != null) {
                                if (lVar2.f13796H < lVar.f13796H) {
                                }
                            }
                        }
                        b6.f13795a = lVar;
                    }
                }
                Bundle bundle = c1834d.f13709H;
                v.h("onPostInitComplete can be called only once per call to getRemoteService", this.f13835f);
                AbstractC1844f abstractC1844f2 = this.f13835f;
                int i7 = this.f13836g;
                abstractC1844f2.getClass();
                C1832B c1832b = new C1832B(abstractC1844f2, readInt, readStrongBinder, bundle);
                y yVar = abstractC1844f2.f13763e;
                yVar.sendMessage(yVar.obtainMessage(1, i7, -1, c1832b));
                this.f13835f = null;
            } else {
                parcel.readInt();
                K2.h.c(parcel);
                Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
            }
        } else {
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            Bundle bundle2 = (Bundle) K2.h.a(parcel, Bundle.CREATOR);
            K2.h.c(parcel);
            v.h("onPostInitComplete can be called only once per call to getRemoteService", this.f13835f);
            AbstractC1844f abstractC1844f3 = this.f13835f;
            int i8 = this.f13836g;
            abstractC1844f3.getClass();
            C1832B c1832b2 = new C1832B(abstractC1844f3, readInt2, readStrongBinder2, bundle2);
            y yVar2 = abstractC1844f3.f13763e;
            yVar2.sendMessage(yVar2.obtainMessage(1, i8, -1, c1832b2));
            this.f13835f = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
