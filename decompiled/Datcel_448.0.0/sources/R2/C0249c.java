package R2;

import android.content.ComponentName;
import android.os.RemoteException;
import c.C0452b;
import c.InterfaceC0454d;
import java.util.concurrent.locks.ReentrantLock;
import o4.AbstractC1032b;
import o4.C1035e;
import u.AbstractServiceConnectionC1275c;

/* renamed from: R2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0249c extends AbstractServiceConnectionC1275c {

    /* renamed from: b, reason: collision with root package name */
    public static l5.g f5730b;

    /* renamed from: c, reason: collision with root package name */
    public static C1035e f5731c;

    /* renamed from: d, reason: collision with root package name */
    public static final ReentrantLock f5732d = new ReentrantLock();

    @Override // u.AbstractServiceConnectionC1275c
    public final void a(ComponentName name, l5.g gVar) {
        kotlin.jvm.internal.k.f(name, "name");
        try {
            ((C0452b) ((InterfaceC0454d) gVar.f14178b)).g();
        } catch (RemoteException unused) {
        }
        f5730b = gVar;
        AbstractC1032b.K();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        kotlin.jvm.internal.k.f(componentName, "componentName");
    }
}
