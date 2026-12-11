package F2;

import B.AbstractC0020i;
import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import java.util.Objects;

/* loaded from: classes.dex */
public final class F extends R2.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC0129e f1496a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(AbstractC0129e abstractC0129e, Looper looper) {
        super(looper, 2);
        Objects.requireNonNull(abstractC0129e);
        this.f1496a = abstractC0129e;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        x xVar;
        AbstractC0129e abstractC0129e = this.f1496a;
        if (abstractC0129e.f1555x.get() != message.arg1) {
            int i5 = message.what;
            if ((i5 == 2 || i5 == 1 || i5 == 7) && (xVar = (x) message.obj) != null) {
                synchronized (xVar) {
                    xVar.f1625a = null;
                }
                AbstractC0129e abstractC0129e2 = xVar.f1627c;
                synchronized (abstractC0129e2.f1543l) {
                    abstractC0129e2.f1543l.remove(xVar);
                }
                return;
            }
            return;
        }
        int i6 = message.what;
        if ((i6 == 1 || i6 == 7 || i6 == 4 || i6 == 5) && !abstractC0129e.s()) {
            x xVar2 = (x) message.obj;
            if (xVar2 != null) {
                synchronized (xVar2) {
                    xVar2.f1625a = null;
                }
                AbstractC0129e abstractC0129e3 = xVar2.f1627c;
                synchronized (abstractC0129e3.f1543l) {
                    abstractC0129e3.f1543l.remove(xVar2);
                }
                return;
            }
            return;
        }
        int i7 = message.what;
        if (i7 == 4) {
            abstractC0129e.f1552u = new C2.b(message.arg2, null, null);
            if (!abstractC0129e.f1553v && !TextUtils.isEmpty(abstractC0129e.o()) && !TextUtils.isEmpty(null)) {
                try {
                    Class.forName(abstractC0129e.o());
                    if (!abstractC0129e.f1553v) {
                        abstractC0129e.w(3, null);
                        return;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            C2.b bVar = abstractC0129e.f1552u;
            if (bVar == null) {
                bVar = new C2.b(8, null, null);
            }
            abstractC0129e.j.a(bVar);
            System.currentTimeMillis();
            return;
        }
        if (i7 == 5) {
            C2.b bVar2 = abstractC0129e.f1552u;
            if (bVar2 == null) {
                bVar2 = new C2.b(8, null, null);
            }
            abstractC0129e.j.a(bVar2);
            System.currentTimeMillis();
            return;
        }
        if (i7 == 3) {
            Object obj = message.obj;
            abstractC0129e.j.a(new C2.b(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null));
            System.currentTimeMillis();
            return;
        }
        if (i7 == 6) {
            abstractC0129e.w(5, null);
            InterfaceC0126b interfaceC0126b = abstractC0129e.f1546o;
            if (interfaceC0126b != null) {
                interfaceC0126b.d(message.arg2);
            }
            abstractC0129e.t();
            abstractC0129e.v(5, 1, null);
            return;
        }
        if (i7 == 2 && !abstractC0129e.r()) {
            x xVar3 = (x) message.obj;
            if (xVar3 != null) {
                synchronized (xVar3) {
                    xVar3.f1625a = null;
                }
                AbstractC0129e abstractC0129e4 = xVar3.f1627c;
                synchronized (abstractC0129e4.f1543l) {
                    abstractC0129e4.f1543l.remove(xVar3);
                }
                return;
            }
            return;
        }
        int i8 = message.what;
        if (i8 != 2 && i8 != 1 && i8 != 7) {
            Log.wtf("GmsClient", AbstractC0020i.l(new StringBuilder(String.valueOf(i8).length() + 34), "Don't know how to handle message: ", i8), new Exception());
            return;
        }
        x xVar4 = (x) message.obj;
        synchronized (xVar4) {
            try {
                bool = xVar4.f1625a;
                if (xVar4.f1626b) {
                    String obj2 = xVar4.toString();
                    StringBuilder sb = new StringBuilder(obj2.length() + 47);
                    sb.append("Callback proxy ");
                    sb.append(obj2);
                    sb.append(" being reused. This is not safe.");
                    Log.w("GmsClient", sb.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bool != null) {
            AbstractC0129e abstractC0129e5 = xVar4.f1630f;
            int i9 = xVar4.f1628d;
            if (i9 != 0) {
                abstractC0129e5.w(1, null);
                Bundle bundle = xVar4.f1629e;
                xVar4.b(new C2.b(i9, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!xVar4.a()) {
                abstractC0129e5.w(1, null);
                xVar4.b(new C2.b(8, null, null));
            }
        }
        synchronized (xVar4) {
            xVar4.f1626b = true;
        }
        synchronized (xVar4) {
            xVar4.f1625a = null;
        }
        AbstractC0129e abstractC0129e6 = xVar4.f1627c;
        synchronized (abstractC0129e6.f1543l) {
            abstractC0129e6.f1543l.remove(xVar4);
        }
    }
}
