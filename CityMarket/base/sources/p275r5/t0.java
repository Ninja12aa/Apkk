package p275r5;

import H5.n;
import H5.o;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t0 extends n implements IInterface {
    public t0() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // H5.n
    public final boolean l(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 == 1) {
            int i11 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) o.a(parcel, Bundle.CREATOR);
            o.c(parcel);
            b0 b0Var = (b0) this;
            C3247p.i(b0Var.f35514e, "onPostInitComplete can be called only once per call to getRemoteService");
            AbstractC3234c abstractC3234c = b0Var.f35514e;
            abstractC3234c.getClass();
            d0 d0Var = new d0(abstractC3234c, i11, strongBinder, bundle);
            Handler handler = abstractC3234c.f35530k;
            handler.sendMessage(handler.obtainMessage(1, b0Var.f35515f, -1, d0Var));
            b0Var.f35514e = null;
        } else if (i10 == 2) {
            parcel.readInt();
            o.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i10 != 3) {
                return false;
            }
            int i12 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            f0 f0Var = (f0) o.a(parcel, f0.CREATOR);
            o.c(parcel);
            b0 b0Var2 = (b0) this;
            AbstractC3234c abstractC3234c2 = b0Var2.f35514e;
            C3247p.i(abstractC3234c2, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            C3247p.h(f0Var);
            abstractC3234c2.f35518B = f0Var;
            if (abstractC3234c2.D()) {
                C3237f c3237f = f0Var.f35576d;
                C3248q c3248qA = C3248q.a();
                r rVar = c3237f == null ? null : c3237f.f35567a;
                synchronized (c3248qA) {
                    try {
                        if (rVar == null) {
                            rVar = C3248q.f35638c;
                        } else {
                            r rVar2 = c3248qA.f35639a;
                            if (rVar2 == null || rVar2.f35640a < rVar.f35640a) {
                            }
                        }
                        c3248qA.f35639a = rVar;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            Bundle bundle2 = f0Var.f35573a;
            C3247p.i(b0Var2.f35514e, "onPostInitComplete can be called only once per call to getRemoteService");
            AbstractC3234c abstractC3234c3 = b0Var2.f35514e;
            abstractC3234c3.getClass();
            d0 d0Var2 = new d0(abstractC3234c3, i12, strongBinder2, bundle2);
            Handler handler2 = abstractC3234c3.f35530k;
            handler2.sendMessage(handler2.obtainMessage(1, b0Var2.f35515f, -1, d0Var2));
            b0Var2.f35514e = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
