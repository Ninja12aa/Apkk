package v2;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import t2.InterfaceC1712h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class y extends I2.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC1844f f13834a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(AbstractC1844f abstractC1844f, Looper looper) {
        super(looper, 2);
        this.f13834a = abstractC1844f;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        t tVar;
        AbstractC1844f abstractC1844f = this.f13834a;
        if (abstractC1844f.f13779v.get() != message.arg1) {
            int i6 = message.what;
            if ((i6 == 2 || i6 == 1 || i6 == 7) && (tVar = (t) message.obj) != null) {
                synchronized (tVar) {
                    tVar.f13822a = null;
                }
                AbstractC1844f abstractC1844f2 = tVar.f13824c;
                synchronized (abstractC1844f2.f13768k) {
                    abstractC1844f2.f13768k.remove(tVar);
                }
                return;
            }
            return;
        }
        int i7 = message.what;
        if ((i7 != 1 && i7 != 7 && i7 != 4 && i7 != 5) || abstractC1844f.g()) {
            int i8 = message.what;
            if (i8 == 4) {
                abstractC1844f.f13776s = new s2.b(message.arg2, null, null);
                if (!abstractC1844f.f13777t && !TextUtils.isEmpty(abstractC1844f.r()) && !TextUtils.isEmpty(null)) {
                    try {
                        Class.forName(abstractC1844f.r());
                        if (!abstractC1844f.f13777t) {
                            abstractC1844f.x(3, null);
                            return;
                        }
                    } catch (ClassNotFoundException unused) {
                    }
                }
                s2.b bVar = abstractC1844f.f13776s;
                if (bVar == null) {
                    bVar = new s2.b(8, null, null);
                }
                abstractC1844f.f13767i.a(bVar);
                System.currentTimeMillis();
                return;
            }
            if (i8 == 5) {
                s2.b bVar2 = abstractC1844f.f13776s;
                if (bVar2 == null) {
                    bVar2 = new s2.b(8, null, null);
                }
                abstractC1844f.f13767i.a(bVar2);
                System.currentTimeMillis();
                return;
            }
            if (i8 == 3) {
                Object obj = message.obj;
                if (obj instanceof PendingIntent) {
                    pendingIntent2 = (PendingIntent) obj;
                } else {
                    pendingIntent2 = null;
                }
                abstractC1844f.f13767i.a(new s2.b(message.arg2, pendingIntent2, null));
                System.currentTimeMillis();
                return;
            }
            if (i8 == 6) {
                abstractC1844f.x(5, null);
                k kVar = abstractC1844f.f13771n;
                if (kVar != null) {
                    ((InterfaceC1712h) kVar.f13795a).c(message.arg2);
                }
                abstractC1844f.u();
                abstractC1844f.w(5, 1, null);
                return;
            }
            if (i8 == 2 && !abstractC1844f.a()) {
                t tVar2 = (t) message.obj;
                if (tVar2 != null) {
                    synchronized (tVar2) {
                        tVar2.f13822a = null;
                    }
                    AbstractC1844f abstractC1844f3 = tVar2.f13824c;
                    synchronized (abstractC1844f3.f13768k) {
                        abstractC1844f3.f13768k.remove(tVar2);
                    }
                    return;
                }
                return;
            }
            int i9 = message.what;
            if (i9 != 2 && i9 != 1 && i9 != 7) {
                StringBuilder sb = new StringBuilder(String.valueOf(i9).length() + 34);
                sb.append("Don't know how to handle message: ");
                sb.append(i9);
                Log.wtf("GmsClient", sb.toString(), new Exception());
                return;
            }
            t tVar3 = (t) message.obj;
            synchronized (tVar3) {
                try {
                    bool = tVar3.f13822a;
                    if (tVar3.f13823b) {
                        String obj2 = tVar3.toString();
                        StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                        sb2.append("Callback proxy ");
                        sb2.append(obj2);
                        sb2.append(" being reused. This is not safe.");
                        Log.w("GmsClient", sb2.toString());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (bool != null) {
                AbstractC1844f abstractC1844f4 = tVar3.f13827f;
                int i10 = tVar3.f13825d;
                if (i10 == 0) {
                    if (!tVar3.a()) {
                        abstractC1844f4.x(1, null);
                        tVar3.b(new s2.b(8, null, null));
                    }
                } else {
                    abstractC1844f4.x(1, null);
                    Bundle bundle = tVar3.f13826e;
                    if (bundle != null) {
                        pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
                    } else {
                        pendingIntent = null;
                    }
                    tVar3.b(new s2.b(i10, pendingIntent, null));
                }
            }
            synchronized (tVar3) {
                tVar3.f13823b = true;
            }
            synchronized (tVar3) {
                tVar3.f13822a = null;
            }
            AbstractC1844f abstractC1844f5 = tVar3.f13824c;
            synchronized (abstractC1844f5.f13768k) {
                abstractC1844f5.f13768k.remove(tVar3);
            }
            return;
        }
        t tVar4 = (t) message.obj;
        if (tVar4 != null) {
            synchronized (tVar4) {
                tVar4.f13822a = null;
            }
            AbstractC1844f abstractC1844f6 = tVar4.f13824c;
            synchronized (abstractC1844f6.f13768k) {
                abstractC1844f6.f13768k.remove(tVar4);
            }
        }
    }
}
