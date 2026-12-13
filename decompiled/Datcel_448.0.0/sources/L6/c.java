package L6;

import J2.C0081h;
import J2.InterfaceC0080g;
import Y6.i;
import Z6.t;
import android.content.Intent;
import dev.fluttercommunity.plus.share.SharePlusPendingIntent;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class c implements t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4345a = 0;

    /* renamed from: b, reason: collision with root package name */
    public i f4346b;

    /* renamed from: c, reason: collision with root package name */
    public Object f4347c;

    public /* synthetic */ c() {
    }

    @Override // Z6.t
    public final boolean onActivityResult(int i9, int i10, Intent intent) {
        i iVar;
        InterfaceC0080g interfaceC0080g;
        switch (this.f4345a) {
            case 0:
                if (i9 != 22643) {
                    return false;
                }
                String str = SharePlusPendingIntent.f11497a;
                if (((AtomicBoolean) this.f4347c).compareAndSet(false, true) && (iVar = this.f4346b) != null) {
                    iVar.c(str);
                    this.f4346b = null;
                }
                return true;
            default:
                InterfaceC0080g interfaceC0080g2 = (InterfaceC0080g) ((C0081h) this.f4347c).f3557a.get(Integer.valueOf(i9));
                if (interfaceC0080g2 != null) {
                    interfaceC0080g2.a(intent, i10);
                    return true;
                }
                synchronized (C0081h.f3555b) {
                    interfaceC0080g = (InterfaceC0080g) C0081h.f3556c.get(Integer.valueOf(i9));
                }
                if (interfaceC0080g == null) {
                    return false;
                }
                interfaceC0080g.a(intent, i10);
                return true;
        }
    }

    public c(C0081h c0081h) {
        this.f4347c = c0081h;
    }
}
