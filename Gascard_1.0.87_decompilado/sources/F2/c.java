package F2;

import M2.o;
import V2.h;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f973a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ L4.a f974b;

    public c(L4.a aVar, Bundle bundle) {
        this.f974b = aVar;
        this.f973a = bundle;
    }

    @Override // F2.f
    public final int a() {
        return 1;
    }

    @Override // F2.f
    public final void b() {
        C1567k c1567k = (C1567k) this.f974b.f1918b;
        Bundle bundle = this.f973a;
        c1567k.getClass();
        try {
            Bundle bundle2 = new Bundle();
            V2.d.b(bundle, bundle2);
            h hVar = (h) c1567k.f12439M;
            Parcel o6 = hVar.o();
            o.c(o6, bundle2);
            hVar.r(o6, 2);
            V2.d.b(bundle2, bundle);
            Parcel n6 = hVar.n(hVar.o(), 8);
            a r6 = b.r(n6.readStrongBinder());
            n6.recycle();
            c1567k.f12440Q = (View) b.s(r6);
            ViewGroup viewGroup = (ViewGroup) c1567k.f12438L;
            viewGroup.removeAllViews();
            viewGroup.addView((View) c1567k.f12440Q);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }
}
