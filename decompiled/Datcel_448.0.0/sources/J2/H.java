package J2;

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

/* loaded from: classes.dex */
public abstract class H implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final Context f3485a;

    /* renamed from: b, reason: collision with root package name */
    public final F f3486b;

    /* renamed from: c, reason: collision with root package name */
    public G f3487c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f3488d;

    /* renamed from: e, reason: collision with root package name */
    public Messenger f3489e;

    /* renamed from: f, reason: collision with root package name */
    public final int f3490f;

    /* renamed from: t, reason: collision with root package name */
    public final int f3491t;

    /* renamed from: u, reason: collision with root package name */
    public final String f3492u;

    /* renamed from: v, reason: collision with root package name */
    public final int f3493v;

    /* renamed from: w, reason: collision with root package name */
    public final String f3494w;

    public H(Context context, int i9, int i10, int i11, String applicationId, String str) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(applicationId, "applicationId");
        Context applicationContext = context.getApplicationContext();
        this.f3485a = applicationContext != null ? applicationContext : context;
        this.f3490f = i9;
        this.f3491t = i10;
        this.f3492u = applicationId;
        this.f3493v = i11;
        this.f3494w = str;
        this.f3486b = new F(this);
    }

    public final void a(Bundle bundle) {
        if (this.f3488d) {
            this.f3488d = false;
            G g2 = this.f3487c;
            if (g2 != null) {
                g2.e(bundle);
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
        int i9;
        synchronized (this) {
            boolean z8 = false;
            if (this.f3488d) {
                return false;
            }
            int i10 = this.f3493v;
            E e9 = E.f3479a;
            if (!O2.a.b(E.class)) {
                try {
                    i9 = E.f3479a.g(E.f3480b, new int[]{i10}).f3478a;
                } catch (Throwable th) {
                    O2.a.a(th, E.class);
                }
                if (i9 != -1) {
                    return false;
                }
                Intent d4 = E.d(this.f3485a);
                if (d4 != null) {
                    z8 = true;
                    this.f3488d = true;
                    this.f3485a.bindService(d4, this, 1);
                }
                return z8;
            }
            i9 = 0;
            if (i9 != -1) {
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName name, IBinder service) {
        kotlin.jvm.internal.k.f(name, "name");
        kotlin.jvm.internal.k.f(service, "service");
        this.f3489e = new Messenger(service);
        Bundle bundle = new Bundle();
        bundle.putString("com.facebook.platform.extra.APPLICATION_ID", this.f3492u);
        String str = this.f3494w;
        if (str != null) {
            bundle.putString("com.facebook.platform.extra.NONCE", str);
        }
        b(bundle);
        Message obtain = Message.obtain((Handler) null, this.f3490f);
        obtain.arg1 = this.f3493v;
        obtain.setData(bundle);
        obtain.replyTo = new Messenger(this.f3486b);
        try {
            Messenger messenger = this.f3489e;
            if (messenger != null) {
                messenger.send(obtain);
            }
        } catch (RemoteException unused) {
            a(null);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName name) {
        kotlin.jvm.internal.k.f(name, "name");
        this.f3489e = null;
        try {
            this.f3485a.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        a(null);
    }
}
