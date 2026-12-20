package O5;

import P5.InterfaceC1008c;
import Q5.C1037z;
import android.content.Context;
import android.os.RemoteException;
import android.view.ViewGroup;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.MapsInitializer;
import java.util.ArrayList;
import p227o5.C3130g;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class p extends A5.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ViewGroup f5498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f5499f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public A5.d f5500g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final GoogleMapOptions f5501h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f5502i = new ArrayList();

    public p(ViewGroup viewGroup, Context context, GoogleMapOptions googleMapOptions) {
        this.f5498e = viewGroup;
        this.f5499f = context;
        this.f5501h = googleMapOptions;
    }

    @Override // A5.a
    public final void a(A5.d dVar) {
        this.f5500g = dVar;
        if (dVar == null || this.f123a != null) {
            return;
        }
        try {
            try {
                Context context = this.f5499f;
                boolean z10 = MapsInitializer.f19438a;
                synchronized (MapsInitializer.class) {
                    MapsInitializer.a(context, null, null);
                }
                InterfaceC1008c interfaceC1008cV2 = P5.u.a(context, null).V2(A5.c.U3(context), this.f5501h);
                if (interfaceC1008cV2 == null) {
                    return;
                }
                this.f5500g.a(new o(this.f5498e, interfaceC1008cV2));
                ArrayList<f> arrayList = this.f5502i;
                for (f fVar : arrayList) {
                    o oVar = this.f123a;
                    oVar.getClass();
                    try {
                        oVar.f5496b.K1(new n(oVar, fVar));
                    } catch (RemoteException e10) {
                        throw new C1037z(e10);
                    }
                }
                arrayList.clear();
            } catch (C3130g unused) {
            }
        } catch (RemoteException e11) {
            throw new C1037z(e11);
        }
    }
}
