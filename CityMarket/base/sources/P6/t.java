package P6;

import K6.C0879a;
import K6.C0880b;
import W5.C1246k;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.3.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t extends m implements IInterface {
    public t() {
        super("com.google.android.play.core.integrity.protocol.IIntegrityServiceCallback");
    }

    @Override // P6.m
    public final boolean l(int i10, Parcel parcel) {
        if (i10 != 2) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        int i11 = n.f5945a;
        Bundle bundle = (Bundle) (parcel.readInt() == 0 ? null : (Parcelable) creator.createFromParcel(parcel));
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(Dc.a.k(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
        K6.j jVar = (K6.j) this;
        f fVar = jVar.f4212g.f4216d;
        C1246k c1246k = jVar.f4211f;
        synchronized (fVar.f5931f) {
            fVar.f5930e.remove(c1246k);
        }
        fVar.a().post(new z(fVar));
        jVar.f4210e.a("onRequestIntegrityToken", new Object[0]);
        ((K6.t) jVar.f4212g.f4215c).getClass();
        int i12 = bundle.getInt("error");
        C0879a c0879a = i12 == 0 ? null : new C0879a(i12, null);
        if (c0879a != null) {
            jVar.f4211f.c(c0879a);
            return true;
        }
        String string = bundle.getString("token");
        if (string == null) {
            jVar.f4211f.c(new C0879a(-100, null));
            return true;
        }
        K6.i iVar = new K6.i(jVar, jVar.f4212g.f4214b, bundle.getLong("request.token.sid"));
        C1246k c1246k2 = jVar.f4211f;
        new C0880b();
        c1246k2.d(new K6.q(string, iVar));
        return true;
    }
}
