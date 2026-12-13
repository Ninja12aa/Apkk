package u;

import android.content.ComponentName;
import android.content.Context;
import android.os.RemoteException;
import c.C0452b;
import c.InterfaceC0454d;
import l5.g;

/* renamed from: u.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1273a extends AbstractServiceConnectionC1275c {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f16326b;

    public C1273a(Context context) {
        this.f16326b = context;
    }

    @Override // u.AbstractServiceConnectionC1275c
    public final void a(ComponentName componentName, g gVar) {
        try {
            ((C0452b) ((InterfaceC0454d) gVar.f14178b)).g();
        } catch (RemoteException unused) {
        }
        this.f16326b.unbindService(this);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
