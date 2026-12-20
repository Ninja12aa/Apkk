package p275r5;

import android.accounts.Account;
import android.content.AttributionSource;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Scope;
import com.huawei.hms.api.HuaweiApiClientImpl;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p227o5.C3125b;
import p227o5.C3127d;
import p227o5.C3129f;
import p243p5.e;
import p259q5.C3188d0;
import p259q5.RunnableC3186c0;
import p339v5.v;

/* JADX INFO: renamed from: r5.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3234c<T extends IInterface> {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final C3127d[] f35516D = new C3127d[0];

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f35517A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public volatile f0 f35518B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    @NonNull
    public final AtomicInteger f35519C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f35521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f35522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f35524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile String f35525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public o0 f35526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f35527h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AbstractC3240i f35528i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C3129f f35529j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Handler f35530k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f35531l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f35532m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public InterfaceC3243l f35533n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public InterfaceC0450c f35534o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public IInterface f35535p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList f35536q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public c0 f35537r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f35538s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final a f35539t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final b f35540u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f35541v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f35542w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public volatile String f35543x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public volatile p402z5.a f35544y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public C3125b f35545z;

    /* JADX INFO: renamed from: r5.c$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public interface a {
        void onConnected();

        void onConnectionSuspended(int i10);
    }

    /* JADX INFO: renamed from: r5.c$b */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public interface b {
        void l(@NonNull C3125b c3125b);
    }

    /* JADX INFO: renamed from: r5.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public interface InterfaceC0450c {
        void a(@NonNull C3125b c3125b);
    }

    /* JADX INFO: renamed from: r5.c$d */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public class d implements InterfaceC0450c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AbstractC3234c f35546a;

        public d(AbstractC3234c abstractC3234c) {
            Objects.requireNonNull(abstractC3234c);
            this.f35546a = abstractC3234c;
        }

        @Override // p275r5.AbstractC3234c.InterfaceC0450c
        public final void a(@NonNull C3125b c3125b) {
            boolean zV = c3125b.v();
            AbstractC3234c abstractC3234c = this.f35546a;
            if (zV) {
                abstractC3234c.o(null, abstractC3234c.x());
                return;
            }
            b bVar = abstractC3234c.f35540u;
            if (bVar != null) {
                bVar.l(c3125b);
            }
        }
    }

    public AbstractC3234c(@NonNull Context context, @NonNull Handler handler, @NonNull AbstractC3240i abstractC3240i, @NonNull C3129f c3129f, int i10, a aVar, b bVar) {
        this.f35525f = null;
        this.f35531l = new Object();
        this.f35532m = new Object();
        this.f35536q = new ArrayList();
        this.f35538s = 1;
        this.f35545z = null;
        this.f35517A = false;
        this.f35518B = null;
        this.f35519C = new AtomicInteger(0);
        C3247p.i(context, "Context must not be null");
        this.f35527h = context;
        C3247p.i(handler, "Handler must not be null");
        this.f35530k = handler;
        handler.getLooper();
        C3247p.i(abstractC3240i, "Supervisor must not be null");
        this.f35528i = abstractC3240i;
        C3247p.i(c3129f, "API availability must not be null");
        this.f35529j = c3129f;
        this.f35541v = i10;
        this.f35539t = aVar;
        this.f35540u = bVar;
        this.f35542w = null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC3234c(@NonNull Context context, @NonNull Looper looper, int i10, a aVar, b bVar, String str) {
        m0 m0VarA = AbstractC3240i.a(context);
        C3129f c3129f = C3129f.f33903b;
        C3247p.h(aVar);
        C3247p.h(bVar);
        this(context, looper, m0VarA, c3129f, i10, aVar, bVar, str);
    }

    public AbstractC3234c(@NonNull Context context, @NonNull Looper looper, @NonNull AbstractC3240i abstractC3240i, @NonNull C3129f c3129f, int i10, a aVar, b bVar, String str) {
        this.f35525f = null;
        this.f35531l = new Object();
        this.f35532m = new Object();
        this.f35536q = new ArrayList();
        this.f35538s = 1;
        this.f35545z = null;
        this.f35517A = false;
        this.f35518B = null;
        this.f35519C = new AtomicInteger(0);
        C3247p.i(context, "Context must not be null");
        this.f35527h = context;
        C3247p.i(looper, "Looper must not be null");
        C3247p.i(abstractC3240i, "Supervisor must not be null");
        this.f35528i = abstractC3240i;
        C3247p.i(c3129f, "API availability must not be null");
        this.f35529j = c3129f;
        this.f35530k = new Z(this, looper);
        this.f35541v = i10;
        this.f35539t = aVar;
        this.f35540u = bVar;
        this.f35542w = str;
    }

    @NonNull
    public abstract String A();

    public boolean B() {
        return l() >= 211700000;
    }

    public void C(int i10) {
        this.f35520a = i10;
        this.f35521b = System.currentTimeMillis();
    }

    public boolean D() {
        return this instanceof v;
    }

    public final /* synthetic */ boolean E(int i10, int i11, IInterface iInterface) {
        synchronized (this.f35531l) {
            try {
                if (this.f35538s != i10) {
                    return false;
                }
                F(i11, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void F(int i10, IInterface iInterface) {
        o0 o0Var;
        C3247p.b((i10 == 4) == (iInterface != null));
        synchronized (this.f35531l) {
            try {
                this.f35538s = i10;
                this.f35535p = iInterface;
                Bundle bundle = null;
                if (i10 == 1) {
                    c0 c0Var = this.f35537r;
                    if (c0Var != null) {
                        AbstractC3240i abstractC3240i = this.f35528i;
                        String str = this.f35526g.f35634a;
                        C3247p.h(str);
                        String str2 = this.f35526g.f35635b;
                        if (this.f35542w == null) {
                            this.f35527h.getClass();
                        }
                        boolean z10 = this.f35526g.f35636c;
                        abstractC3240i.getClass();
                        abstractC3240i.c(new j0(str, str2, 4225, z10), c0Var);
                        this.f35537r = null;
                    }
                } else if (i10 == 2 || i10 == 3) {
                    c0 c0Var2 = this.f35537r;
                    if (c0Var2 != null && (o0Var = this.f35526g) != null) {
                        String str3 = o0Var.f35634a;
                        String str4 = o0Var.f35635b;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 70 + String.valueOf(str4).length());
                        sb2.append("Calling connect() while still connected, missing disconnect() for ");
                        sb2.append(str3);
                        sb2.append(" on ");
                        sb2.append(str4);
                        Log.e("GmsClient", sb2.toString());
                        AbstractC3240i abstractC3240i2 = this.f35528i;
                        String str5 = this.f35526g.f35634a;
                        C3247p.h(str5);
                        String str6 = this.f35526g.f35635b;
                        if (this.f35542w == null) {
                            this.f35527h.getClass();
                        }
                        boolean z11 = this.f35526g.f35636c;
                        abstractC3240i2.getClass();
                        abstractC3240i2.c(new j0(str5, str6, 4225, z11), c0Var2);
                        this.f35519C.incrementAndGet();
                    }
                    c0 c0Var3 = new c0(this, this.f35519C.get());
                    this.f35537r = c0Var3;
                    o0 o0Var2 = new o0("com.google.android.gms", A(), false, 4225, B());
                    this.f35526g = o0Var2;
                    if (o0Var2.f35636c && l() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f35526g.f35634a)));
                    }
                    AbstractC3240i abstractC3240i3 = this.f35528i;
                    String str7 = this.f35526g.f35634a;
                    C3247p.h(str7);
                    String str8 = this.f35526g.f35635b;
                    String name = this.f35542w;
                    if (name == null) {
                        name = this.f35527h.getClass().getName();
                    }
                    C3125b c3125bB = abstractC3240i3.b(new j0(str7, str8, 4225, this.f35526g.f35636c), c0Var3, name, v());
                    if (!c3125bB.v()) {
                        o0 o0Var3 = this.f35526g;
                        String str9 = o0Var3.f35634a;
                        String str10 = o0Var3.f35635b;
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str9).length() + 34 + String.valueOf(str10).length());
                        sb3.append("unable to connect to service: ");
                        sb3.append(str9);
                        sb3.append(" on ");
                        sb3.append(str10);
                        Log.w("GmsClient", sb3.toString());
                        int i11 = c3125bB.f33888b;
                        if (i11 == -1) {
                            i11 = 16;
                        }
                        if (c3125bB.f33889c != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", c3125bB.f33889c);
                        }
                        int i12 = this.f35519C.get();
                        e0 e0Var = new e0(this, i11, bundle);
                        Handler handler = this.f35530k;
                        handler.sendMessage(handler.obtainMessage(7, i12, -1, e0Var));
                    }
                } else if (i10 == 4) {
                    C3247p.h(iInterface);
                    this.f35522c = System.currentTimeMillis();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(@NonNull C3188d0 c3188d0) {
        c3188d0.f35080a.f35095q.f35113n.post(new RunnableC3186c0(c3188d0));
    }

    public final void d(@NonNull String str) {
        this.f35525f = str;
        disconnect();
    }

    public final void disconnect() {
        this.f35519C.incrementAndGet();
        ArrayList arrayList = this.f35536q;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    a0 a0Var = (a0) arrayList.get(i10);
                    synchronized (a0Var) {
                        a0Var.f35511a = null;
                    }
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f35532m) {
            this.f35533n = null;
        }
        F(1, null);
    }

    public final void g(@NonNull String str, @NonNull PrintWriter printWriter) {
        int i10;
        IInterface iInterface;
        InterfaceC3243l interfaceC3243l;
        synchronized (this.f35531l) {
            i10 = this.f35538s;
            iInterface = this.f35535p;
        }
        synchronized (this.f35532m) {
            interfaceC3243l = this.f35533n;
        }
        printWriter.append((CharSequence) str).append("mConnectState=");
        if (i10 == 1) {
            printWriter.print("DISCONNECTED");
        } else if (i10 == 2) {
            printWriter.print("REMOTE_CONNECTING");
        } else if (i10 == 3) {
            printWriter.print("LOCAL_CONNECTING");
        } else if (i10 == 4) {
            printWriter.print("CONNECTED");
        } else if (i10 != 5) {
            printWriter.print(GrsBaseInfo.CountryCodeSource.UNKNOWN);
        } else {
            printWriter.print("DISCONNECTING");
        }
        printWriter.append(" mService=");
        if (iInterface == null) {
            printWriter.append("null");
        } else {
            printWriter.append((CharSequence) z()).append("@").append((CharSequence) Integer.toHexString(System.identityHashCode(iInterface.asBinder())));
        }
        printWriter.append(" mServiceBroker=");
        if (interfaceC3243l == null) {
            printWriter.println("null");
        } else {
            printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(interfaceC3243l.asBinder())));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.f35522c > 0) {
            PrintWriter printWriterAppend = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j10 = this.f35522c;
            String str2 = simpleDateFormat.format(new Date(j10));
            StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 1 + String.valueOf(str2).length());
            sb2.append(j10);
            sb2.append(" ");
            sb2.append(str2);
            printWriterAppend.println(sb2.toString());
        }
        if (this.f35521b > 0) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            int i11 = this.f35520a;
            if (i11 == 1) {
                printWriter.append("CAUSE_SERVICE_DISCONNECTED");
            } else if (i11 == 2) {
                printWriter.append("CAUSE_NETWORK_LOST");
            } else if (i11 != 3) {
                printWriter.append((CharSequence) String.valueOf(i11));
            } else {
                printWriter.append("CAUSE_DEAD_OBJECT_EXCEPTION");
            }
            PrintWriter printWriterAppend2 = printWriter.append(" lastSuspendedTime=");
            long j11 = this.f35521b;
            String str3 = simpleDateFormat.format(new Date(j11));
            StringBuilder sb3 = new StringBuilder(String.valueOf(j11).length() + 1 + String.valueOf(str3).length());
            sb3.append(j11);
            sb3.append(" ");
            sb3.append(str3);
            printWriterAppend2.println(sb3.toString());
        }
        if (this.f35524e > 0) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) e.a(this.f35523d));
            PrintWriter printWriterAppend3 = printWriter.append(" lastFailedTime=");
            long j12 = this.f35524e;
            String str4 = simpleDateFormat.format(new Date(j12));
            StringBuilder sb4 = new StringBuilder(String.valueOf(j12).length() + 1 + String.valueOf(str4).length());
            sb4.append(j12);
            sb4.append(" ");
            sb4.append(str4);
            printWriterAppend3.println(sb4.toString());
        }
    }

    @NonNull
    public final String h() {
        o0 o0Var;
        if (!isConnected() || (o0Var = this.f35526g) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return o0Var.f35635b;
    }

    public final boolean isConnected() {
        boolean z10;
        synchronized (this.f35531l) {
            z10 = this.f35538s == 4;
        }
        return z10;
    }

    public final boolean isConnecting() {
        boolean z10;
        synchronized (this.f35531l) {
            int i10 = this.f35538s;
            z10 = true;
            if (i10 != 2 && i10 != 3) {
                z10 = false;
            }
        }
        return z10;
    }

    public final void j(@NonNull InterfaceC0450c interfaceC0450c) {
        C3247p.i(interfaceC0450c, "Connection progress callbacks cannot be null.");
        this.f35534o = interfaceC0450c;
        F(2, null);
    }

    public final boolean k() {
        return true;
    }

    public int l() {
        return C3129f.f33902a;
    }

    public final C3127d[] m() {
        f0 f0Var = this.f35518B;
        if (f0Var == null) {
            return null;
        }
        return f0Var.f35574b;
    }

    public final String n() {
        return this.f35525f;
    }

    public final void o(InterfaceC3242k interfaceC3242k, @NonNull Set<Scope> set) {
        AttributionSource attributionSource;
        Bundle bundleW = w();
        String attributionTag = (Build.VERSION.SDK_INT < 31 || this.f35544y == null || (attributionSource = this.f35544y.f38251a) == null || attributionSource.getAttributionTag() == null) ? this.f35543x : attributionSource.getAttributionTag();
        String str = attributionTag;
        int i10 = this.f35541v;
        int i11 = C3129f.f33902a;
        Scope[] scopeArr = C3238g.f35577o;
        Bundle bundle = new Bundle();
        C3127d[] c3127dArr = C3238g.f35578p;
        C3238g c3238g = new C3238g(6, i10, i11, null, null, scopeArr, bundle, null, c3127dArr, c3127dArr, true, 0, false, str);
        c3238g.f35582d = this.f35527h.getPackageName();
        c3238g.f35585g = bundleW;
        if (set != null) {
            c3238g.f35584f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (q()) {
            Account accountT = t();
            if (accountT == null) {
                accountT = new Account(HuaweiApiClientImpl.DEFAULT_ACCOUNT, "com.google");
            }
            c3238g.f35586h = accountT;
            if (interfaceC3242k != null) {
                c3238g.f35583e = interfaceC3242k.asBinder();
            }
        } else if (this instanceof M5.v) {
            c3238g.f35586h = ((AbstractC3239h) this).f35594F;
        }
        c3238g.f35587i = f35516D;
        c3238g.f35588j = u();
        if (D()) {
            c3238g.f35591m = true;
        }
        try {
            synchronized (this.f35532m) {
                try {
                    InterfaceC3243l interfaceC3243l = this.f35533n;
                    if (interfaceC3243l != null) {
                        interfaceC3243l.S2(new b0(this, this.f35519C.get()), c3238g);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (DeadObjectException e10) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e10);
            int i12 = this.f35519C.get();
            Handler handler = this.f35530k;
            handler.sendMessage(handler.obtainMessage(6, i12, 3));
        } catch (RemoteException e11) {
            e = e11;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i13 = this.f35519C.get();
            d0 d0Var = new d0(this, 8, null, null);
            Handler handler2 = this.f35530k;
            handler2.sendMessage(handler2.obtainMessage(1, i13, -1, d0Var));
        } catch (SecurityException e12) {
            throw e12;
        } catch (RuntimeException e13) {
            e = e13;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i14 = this.f35519C.get();
            d0 d0Var2 = new d0(this, 8, null, null);
            Handler handler3 = this.f35530k;
            handler3.sendMessage(handler3.obtainMessage(1, i14, -1, d0Var2));
        }
    }

    @NonNull
    public final Intent p() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    public boolean q() {
        return false;
    }

    public final void r() {
        int iC = this.f35529j.c(this.f35527h, l());
        if (iC == 0) {
            j(new d(this));
            return;
        }
        F(1, null);
        this.f35534o = new d(this);
        int i10 = this.f35519C.get();
        Handler handler = this.f35530k;
        handler.sendMessage(handler.obtainMessage(3, i10, iC, null));
    }

    public abstract T s(@NonNull IBinder iBinder);

    public Account t() {
        return null;
    }

    @NonNull
    public C3127d[] u() {
        return f35516D;
    }

    public Executor v() {
        return null;
    }

    @NonNull
    public Bundle w() {
        return new Bundle();
    }

    @NonNull
    public Set<Scope> x() {
        return Collections.emptySet();
    }

    @NonNull
    public final T y() {
        T t10;
        synchronized (this.f35531l) {
            try {
                if (this.f35538s == 5) {
                    throw new DeadObjectException();
                }
                if (!isConnected()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                IInterface iInterface = this.f35535p;
                C3247p.i(iInterface, "Client is connected but service is null");
                t10 = (T) iInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        return t10;
    }

    @NonNull
    public abstract String z();
}
