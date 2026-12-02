package v2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: v2.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ServiceConnectionC1831A implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final int f13704a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC1844f f13705b;

    public ServiceConnectionC1831A(AbstractC1844f abstractC1844f, int i6) {
        this.f13705b = abstractC1844f;
        this.f13704a = i6;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        u uVar;
        int i6;
        int i7;
        AbstractC1844f abstractC1844f = this.f13705b;
        if (iBinder == null) {
            synchronized (abstractC1844f.f13764f) {
                i6 = abstractC1844f.f13770m;
            }
            if (i6 == 3) {
                abstractC1844f.f13777t = true;
                i7 = 5;
            } else {
                i7 = 4;
            }
            y yVar = abstractC1844f.f13763e;
            yVar.sendMessage(yVar.obtainMessage(i7, abstractC1844f.f13779v.get(), 16));
            return;
        }
        synchronized (abstractC1844f.f13765g) {
            try {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                if (queryLocalInterface != null && (queryLocalInterface instanceof u)) {
                    uVar = (u) queryLocalInterface;
                } else {
                    uVar = new u(iBinder);
                }
                abstractC1844f.f13766h = uVar;
            } catch (Throwable th) {
                throw th;
            }
        }
        AbstractC1844f abstractC1844f2 = this.f13705b;
        int i8 = this.f13704a;
        abstractC1844f2.getClass();
        C1833C c1833c = new C1833C(abstractC1844f2, 0, null);
        y yVar2 = abstractC1844f2.f13763e;
        yVar2.sendMessage(yVar2.obtainMessage(7, i8, -1, c1833c));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC1844f abstractC1844f = this.f13705b;
        synchronized (abstractC1844f.f13765g) {
            abstractC1844f.f13766h = null;
        }
        AbstractC1844f abstractC1844f2 = this.f13705b;
        int i6 = this.f13704a;
        y yVar = abstractC1844f2.f13763e;
        yVar.sendMessage(yVar.obtainMessage(6, i6, 1));
    }
}
