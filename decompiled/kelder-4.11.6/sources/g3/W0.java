package g3;

import U2.C0184d;
import android.app.Service;
import android.content.Intent;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class W0 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9379S = 1;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ int f9380T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f9381U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f9382V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Cloneable f9383W;

    public /* synthetic */ W0(C0184d c0184d, int i5, X x6, Intent intent) {
        this.f9381U = c0184d;
        this.f9380T = i5;
        this.f9382V = x6;
        this.f9383W = intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9379S) {
            case 0:
                ((V0) ((RunnableC1348a0) this.f9381U).f9424W).a(this.f9380T, (IOException) this.f9382V, (byte[]) this.f9383W);
                break;
            default:
                Service service = (Service) ((C0184d) this.f9381U).f3142T;
                InterfaceC1399r1 interfaceC1399r1 = (InterfaceC1399r1) service;
                int i5 = this.f9380T;
                if (interfaceC1399r1.a(i5)) {
                    ((X) this.f9382V).f9403f0.b(Integer.valueOf(i5), "Local AppMeasurementService processed last upload request. StartId");
                    X x6 = C1396q0.r(service, null, null, null).f9713X;
                    C1396q0.i(x6);
                    x6.f9403f0.a("Completed wakeful intent.");
                    interfaceC1399r1.b((Intent) this.f9383W);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ W0(RunnableC1348a0 runnableC1348a0, int i5, IOException iOException, byte[] bArr, Map map) {
        this.f9381U = runnableC1348a0;
        this.f9380T = i5;
        this.f9382V = iOException;
        this.f9383W = bArr;
    }
}
