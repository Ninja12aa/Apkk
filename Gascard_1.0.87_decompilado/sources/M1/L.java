package M1;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class L implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final Context f2010a;

    /* renamed from: b, reason: collision with root package name */
    public final G0.a f2011b;

    /* renamed from: c, reason: collision with root package name */
    public K f2012c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2013d;

    /* renamed from: e, reason: collision with root package name */
    public Messenger f2014e;

    /* renamed from: f, reason: collision with root package name */
    public final int f2015f;

    /* renamed from: g, reason: collision with root package name */
    public final int f2016g;

    /* renamed from: h, reason: collision with root package name */
    public final String f2017h;

    /* renamed from: i, reason: collision with root package name */
    public final int f2018i;
    public final String j;

    public L(Context context, int i6, int i7, int i8, String str, String str2) {
        G5.i.f("applicationId", str);
        Context applicationContext = context.getApplicationContext();
        this.f2010a = applicationContext != null ? applicationContext : context;
        this.f2015f = i6;
        this.f2016g = i7;
        this.f2017h = str;
        this.f2018i = i8;
        this.j = str2;
        this.f2011b = new G0.a(this);
    }

    public final void a(Bundle bundle) {
        if (this.f2013d) {
            this.f2013d = false;
            K k6 = this.f2012c;
            if (k6 != null) {
                k6.c(bundle);
            }
        }
    }

    public abstract void b(Bundle bundle);

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002f A[Catch: all -> 0x0042, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:9:0x0008, B:16:0x002f, B:21:0x0038, B:27:0x0026, B:24:0x0016), top: B:2:0x0001, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c() {
        int i6;
        synchronized (this) {
            boolean z3 = false;
            if (this.f2013d) {
                return false;
            }
            int i7 = this.f2018i;
            J j = J.f2006a;
            if (!R1.a.b(J.class)) {
                try {
                    i6 = J.f2006a.g(J.f2007b, new int[]{i7}).f1110H;
                } catch (Throwable th) {
                    R1.a.a(th, J.class);
                }
                if (i6 != -1) {
                    return false;
                }
                Intent d6 = J.d(this.f2010a);
                if (d6 != null) {
                    z3 = true;
                    this.f2013d = true;
                    this.f2010a.bindService(d6, this, 1);
                }
                return z3;
            }
            i6 = 0;
            if (i6 != -1) {
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        G5.i.f("name", componentName);
        G5.i.f("service", iBinder);
        this.f2014e = new Messenger(iBinder);
        Bundle bundle = new Bundle();
        bundle.putString("com.facebook.platform.extra.APPLICATION_ID", this.f2017h);
        String str = this.j;
        if (str != null) {
            bundle.putString("com.facebook.platform.extra.NONCE", str);
        }
        b(bundle);
        Message obtain = Message.obtain((Handler) null, this.f2015f);
        obtain.arg1 = this.f2018i;
        obtain.setData(bundle);
        obtain.replyTo = new Messenger(this.f2011b);
        try {
            Messenger messenger = this.f2014e;
            if (messenger != null) {
                messenger.send(obtain);
            }
        } catch (RemoteException unused) {
            a(null);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        G5.i.f("name", componentName);
        this.f2014e = null;
        try {
            this.f2010a.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        a(null);
    }
}
