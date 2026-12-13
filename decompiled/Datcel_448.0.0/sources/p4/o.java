package p4;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import s4.C1240d;
import v4.C1393b;

/* loaded from: classes.dex */
public final class o implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14931a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14932b;

    public /* synthetic */ o(Object obj, int i9) {
        this.f14931a = i9;
        this.f14932b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        switch (this.f14931a) {
            case 0:
                p pVar = (p) this.f14932b;
                pVar.f14935b.d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                pVar.a().post(new n(this, iBinder));
                break;
            case 1:
                t4.h hVar = (t4.h) this.f14932b;
                hVar.f16313b.d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                hVar.a().post(new C1240d(this, iBinder));
                break;
            default:
                v4.d dVar = (v4.d) this.f14932b;
                dVar.f17116b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                dVar.a().post(new C1393b(this, iBinder));
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.f14931a) {
            case 0:
                p pVar = (p) this.f14932b;
                pVar.f14935b.d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                pVar.a().post(new m(this, 1));
                break;
            case 1:
                t4.h hVar = (t4.h) this.f14932b;
                hVar.f16313b.d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                hVar.a().post(new t4.g(this, 1));
                break;
            default:
                v4.d dVar = (v4.d) this.f14932b;
                dVar.f17116b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                dVar.a().post(new v4.c(this, 0));
                break;
        }
    }
}
