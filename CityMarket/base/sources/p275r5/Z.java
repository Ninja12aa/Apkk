package p275r5;

import H5.p;
import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import java.util.Objects;
import p183l7.h;
import p227o5.C3125b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Z extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC3234c f35509a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(AbstractC3234c abstractC3234c, Looper looper) {
        super(looper);
        Objects.requireNonNull(abstractC3234c);
        this.f35509a = abstractC3234c;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Object obj;
        a0 a0Var;
        AbstractC3234c abstractC3234c = this.f35509a;
        if (abstractC3234c.f35519C.get() != message.arg1) {
            int i10 = message.what;
            if ((i10 == 2 || i10 == 1 || i10 == 7) && (a0Var = (a0) message.obj) != null) {
                synchronized (a0Var) {
                    a0Var.f35511a = null;
                }
                AbstractC3234c abstractC3234c2 = a0Var.f35513c;
                synchronized (abstractC3234c2.f35536q) {
                    abstractC3234c2.f35536q.remove(a0Var);
                }
                return;
            }
            return;
        }
        int i11 = message.what;
        if ((i11 == 1 || i11 == 7 || i11 == 4 || i11 == 5) && !abstractC3234c.isConnecting()) {
            a0 a0Var2 = (a0) message.obj;
            if (a0Var2 != null) {
                synchronized (a0Var2) {
                    a0Var2.f35511a = null;
                }
                AbstractC3234c abstractC3234c3 = a0Var2.f35513c;
                synchronized (abstractC3234c3.f35536q) {
                    abstractC3234c3.f35536q.remove(a0Var2);
                }
                return;
            }
            return;
        }
        int i12 = message.what;
        if (i12 == 4) {
            abstractC3234c.f35545z = new C3125b(message.arg2);
            if (!abstractC3234c.f35517A && !TextUtils.isEmpty(abstractC3234c.z()) && !TextUtils.isEmpty(null)) {
                try {
                    Class.forName(abstractC3234c.z());
                    if (!abstractC3234c.f35517A) {
                        abstractC3234c.F(3, null);
                        return;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            C3125b c3125b = abstractC3234c.f35545z;
            if (c3125b == null) {
                c3125b = new C3125b(8);
            }
            abstractC3234c.f35534o.a(c3125b);
            abstractC3234c.f35523d = c3125b.f33888b;
            abstractC3234c.f35524e = System.currentTimeMillis();
            return;
        }
        if (i12 == 5) {
            C3125b c3125b2 = abstractC3234c.f35545z;
            if (c3125b2 == null) {
                c3125b2 = new C3125b(8);
            }
            abstractC3234c.f35534o.a(c3125b2);
            abstractC3234c.f35523d = c3125b2.f33888b;
            abstractC3234c.f35524e = System.currentTimeMillis();
            return;
        }
        if (i12 == 3) {
            Object obj2 = message.obj;
            C3125b c3125b3 = new C3125b(message.arg2, obj2 instanceof PendingIntent ? (PendingIntent) obj2 : null);
            abstractC3234c.f35534o.a(c3125b3);
            abstractC3234c.f35523d = c3125b3.f33888b;
            abstractC3234c.f35524e = System.currentTimeMillis();
            return;
        }
        if (i12 == 6) {
            abstractC3234c.F(5, null);
            AbstractC3234c.a aVar = abstractC3234c.f35539t;
            if (aVar != null) {
                aVar.onConnectionSuspended(message.arg2);
            }
            abstractC3234c.C(message.arg2);
            abstractC3234c.E(5, 1, null);
            return;
        }
        if (i12 == 2 && !abstractC3234c.isConnected()) {
            a0 a0Var3 = (a0) message.obj;
            if (a0Var3 != null) {
                synchronized (a0Var3) {
                    a0Var3.f35511a = null;
                }
                AbstractC3234c abstractC3234c4 = a0Var3.f35513c;
                synchronized (abstractC3234c4.f35536q) {
                    abstractC3234c4.f35536q.remove(a0Var3);
                }
                return;
            }
            return;
        }
        int i13 = message.what;
        if (i13 != 2 && i13 != 1 && i13 != 7) {
            Log.wtf("GmsClient", h.i(new StringBuilder(String.valueOf(i13).length() + 34), "Don't know how to handle message: ", i13), new Exception());
            return;
        }
        a0 a0Var4 = (a0) message.obj;
        synchronized (a0Var4) {
            try {
                obj = a0Var4.f35511a;
                if (a0Var4.f35512b) {
                    String string = a0Var4.toString();
                    StringBuilder sb2 = new StringBuilder(string.length() + 47);
                    sb2.append("Callback proxy ");
                    sb2.append(string);
                    sb2.append(" being reused. This is not safe.");
                    Log.w("GmsClient", sb2.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != null) {
            a0Var4.a(obj);
        }
        synchronized (a0Var4) {
            a0Var4.f35512b = true;
        }
        synchronized (a0Var4) {
            a0Var4.f35511a = null;
        }
        AbstractC3234c abstractC3234c5 = a0Var4.f35513c;
        synchronized (abstractC3234c5.f35536q) {
            abstractC3234c5.f35536q.remove(a0Var4);
        }
    }
}
