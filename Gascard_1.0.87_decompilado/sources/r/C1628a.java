package r;

import android.content.ComponentName;
import android.content.Context;
import android.os.RemoteException;
import b.C0729b;
import b.InterfaceC0731d;
import io.sentry.util.q;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: r.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1628a extends AbstractServiceConnectionC1630c {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f12482b;

    public C1628a(Context context) {
        this.f12482b = context;
    }

    @Override // r.AbstractServiceConnectionC1630c
    public final void a(ComponentName componentName, q qVar) {
        try {
            ((C0729b) ((InterfaceC0731d) qVar.f10417L)).k();
        } catch (RemoteException unused) {
        }
        this.f12482b.unbindService(this);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
