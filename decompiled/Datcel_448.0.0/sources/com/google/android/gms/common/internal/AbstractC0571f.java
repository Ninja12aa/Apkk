package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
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
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.tika.utils.StringUtils;
import u3.C1283b;
import u3.C1285d;
import u3.C1287f;

/* renamed from: com.google.android.gms.common.internal.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0571f {
    public static final int CONNECT_STATE_CONNECTED = 4;
    public static final int CONNECT_STATE_DISCONNECTED = 1;
    public static final int CONNECT_STATE_DISCONNECTING = 5;
    public static final String DEFAULT_ACCOUNT = "<<default account>>";
    public static final String KEY_PENDING_INTENT = "pendingIntent";
    private volatile String zzA;
    private volatile D3.a zzB;
    private C1283b zzC;
    private boolean zzD;
    private volatile L zzE;
    Q zza;
    final Handler zzb;
    protected InterfaceC0569d zzc;
    protected AtomicInteger zzd;
    private int zzf;
    private long zzg;
    private long zzh;
    private int zzi;
    private long zzj;
    private volatile String zzk;
    private final Context zzl;
    private final Looper zzm;
    private final AbstractC0577l zzn;
    private final u3.g zzo;
    private final Object zzp;
    private final Object zzq;
    private InterfaceC0580o zzr;
    private IInterface zzs;
    private final ArrayList zzt;
    private I zzu;
    private int zzv;
    private final InterfaceC0567b zzw;
    private final InterfaceC0568c zzx;
    private final int zzy;
    private final String zzz;
    private static final C1285d[] zze = new C1285d[0];
    public static final String[] GOOGLE_PLUS_REQUIRED_FEATURES = {"service_esmobile", "service_googleme"};

    public AbstractC0571f(Context context, Looper looper, P p9, int i9, C0583s c0583s, C0583s c0583s2, String str) {
        C1287f c1287f = C1287f.f16542d;
        this.zzk = null;
        this.zzp = new Object();
        this.zzq = new Object();
        this.zzt = new ArrayList();
        this.zzv = 1;
        this.zzC = null;
        this.zzD = false;
        this.zzE = null;
        this.zzd = new AtomicInteger(0);
        D.h(context, "Context must not be null");
        this.zzl = context;
        D.h(looper, "Looper must not be null");
        this.zzm = looper;
        D.h(p9, "Supervisor must not be null");
        this.zzn = p9;
        this.zzo = c1287f;
        this.zzb = new G(this, looper);
        this.zzy = i9;
        this.zzw = c0583s;
        this.zzx = c0583s2;
        this.zzz = str;
    }

    public final void a(int i9, IInterface iInterface) {
        Q q4;
        D.b((i9 == 4) == (iInterface != null));
        synchronized (this.zzp) {
            try {
                this.zzv = i9;
                this.zzs = iInterface;
                Bundle bundle = null;
                if (i9 == 1) {
                    I i10 = this.zzu;
                    if (i10 != null) {
                        AbstractC0577l abstractC0577l = this.zzn;
                        String str = this.zza.f10141a;
                        D.g(str);
                        String str2 = this.zza.f10142b;
                        zza();
                        boolean z8 = this.zza.f10143c;
                        abstractC0577l.getClass();
                        abstractC0577l.c(new M(str, str2, z8), i10);
                        this.zzu = null;
                    }
                } else if (i9 == 2 || i9 == 3) {
                    I i11 = this.zzu;
                    if (i11 != null && (q4 = this.zza) != null) {
                        String str3 = q4.f10141a;
                        String str4 = q4.f10142b;
                        StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 70 + String.valueOf(str4).length());
                        sb.append("Calling connect() while still connected, missing disconnect() for ");
                        sb.append(str3);
                        sb.append(" on ");
                        sb.append(str4);
                        Log.e("GmsClient", sb.toString());
                        AbstractC0577l abstractC0577l2 = this.zzn;
                        String str5 = this.zza.f10141a;
                        D.g(str5);
                        String str6 = this.zza.f10142b;
                        zza();
                        boolean z9 = this.zza.f10143c;
                        abstractC0577l2.getClass();
                        abstractC0577l2.c(new M(str5, str6, z9), i11);
                        this.zzd.incrementAndGet();
                    }
                    I i12 = new I(this, this.zzd.get());
                    this.zzu = i12;
                    Q q5 = (this.zzv != 3 || getLocalStartServiceAction() == null) ? new Q(getStartServicePackage(), getStartServiceAction(), getUseDynamicLookup()) : new Q(getContext().getPackageName(), getLocalStartServiceAction(), false);
                    this.zza = q5;
                    if (q5.f10143c && getMinApkVersion() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.zza.f10141a)));
                    }
                    AbstractC0577l abstractC0577l3 = this.zzn;
                    String str7 = this.zza.f10141a;
                    D.g(str7);
                    C1283b b9 = abstractC0577l3.b(new M(str7, this.zza.f10142b, this.zza.f10143c), i12, zza(), getBindServiceExecutor());
                    if (!b9.h()) {
                        Q q9 = this.zza;
                        String str8 = q9.f10141a;
                        String str9 = q9.f10142b;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str8).length() + 34 + String.valueOf(str9).length());
                        sb2.append("unable to connect to service: ");
                        sb2.append(str8);
                        sb2.append(" on ");
                        sb2.append(str9);
                        Log.w("GmsClient", sb2.toString());
                        int i13 = b9.f16532b;
                        if (i13 == -1) {
                            i13 = 16;
                        }
                        if (b9.f16533c != null) {
                            bundle = new Bundle();
                            bundle.putParcelable(KEY_PENDING_INTENT, b9.f16533c);
                        }
                        zzb(i13, bundle, this.zzd.get());
                    }
                } else if (i9 == 4) {
                    D.g(iInterface);
                    onConnectedLocked(iInterface);
                }
            } finally {
            }
        }
    }

    public void checkAvailabilityAndConnect() {
        int c3 = this.zzo.c(this.zzl, getMinApkVersion());
        if (c3 == 0) {
            connect(new C0583s(this));
        } else {
            a(1, null);
            triggerNotAvailable(new C0583s(this), c3, null);
        }
    }

    public final void checkConnected() {
        if (!isConnected()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    public void connect(InterfaceC0569d interfaceC0569d) {
        D.h(interfaceC0569d, "Connection progress callbacks cannot be null.");
        this.zzc = interfaceC0569d;
        a(2, null);
    }

    public abstract IInterface createServiceInterface(IBinder iBinder);

    public void disconnect() {
        this.zzd.incrementAndGet();
        ArrayList arrayList = this.zzt;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    B b9 = (B) arrayList.get(i9);
                    synchronized (b9) {
                        b9.f10099a = null;
                    }
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.zzq) {
            this.zzr = null;
        }
        a(1, null);
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i9;
        IInterface iInterface;
        InterfaceC0580o interfaceC0580o;
        long j9;
        synchronized (this.zzp) {
            i9 = this.zzv;
            iInterface = this.zzs;
        }
        synchronized (this.zzq) {
            interfaceC0580o = this.zzr;
        }
        printWriter.append((CharSequence) str).append("mConnectState=");
        if (i9 == 1) {
            printWriter.print("DISCONNECTED");
        } else if (i9 == 2) {
            printWriter.print("REMOTE_CONNECTING");
        } else if (i9 == 3) {
            printWriter.print("LOCAL_CONNECTING");
        } else if (i9 == 4) {
            printWriter.print("CONNECTED");
        } else if (i9 != 5) {
            printWriter.print("UNKNOWN");
        } else {
            printWriter.print("DISCONNECTING");
        }
        printWriter.append(" mService=");
        if (iInterface == null) {
            printWriter.append("null");
        } else {
            printWriter.append((CharSequence) getServiceDescriptor()).append("@").append((CharSequence) Integer.toHexString(System.identityHashCode(iInterface.asBinder())));
        }
        printWriter.append(" mServiceBroker=");
        if (interfaceC0580o == null) {
            printWriter.println("null");
        } else {
            printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(interfaceC0580o.asBinder())));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.zzh > 0) {
            PrintWriter append = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j10 = this.zzh;
            String format = simpleDateFormat.format(new Date(j10));
            j9 = 0;
            StringBuilder sb = new StringBuilder(String.valueOf(j10).length() + 1 + String.valueOf(format).length());
            sb.append(j10);
            sb.append(StringUtils.SPACE);
            sb.append(format);
            append.println(sb.toString());
        } else {
            j9 = 0;
        }
        if (this.zzg > j9) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            int i10 = this.zzf;
            if (i10 == 1) {
                printWriter.append("CAUSE_SERVICE_DISCONNECTED");
            } else if (i10 == 2) {
                printWriter.append("CAUSE_NETWORK_LOST");
            } else if (i10 != 3) {
                printWriter.append((CharSequence) String.valueOf(i10));
            } else {
                printWriter.append("CAUSE_DEAD_OBJECT_EXCEPTION");
            }
            PrintWriter append2 = printWriter.append(" lastSuspendedTime=");
            long j11 = this.zzg;
            String format2 = simpleDateFormat.format(new Date(j11));
            StringBuilder sb2 = new StringBuilder(String.valueOf(j11).length() + 1 + String.valueOf(format2).length());
            sb2.append(j11);
            sb2.append(StringUtils.SPACE);
            sb2.append(format2);
            append2.println(sb2.toString());
        }
        if (this.zzj > j9) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) B2.x.o(this.zzi));
            PrintWriter append3 = printWriter.append(" lastFailedTime=");
            long j12 = this.zzj;
            String format3 = simpleDateFormat.format(new Date(j12));
            StringBuilder sb3 = new StringBuilder(String.valueOf(j12).length() + 1 + String.valueOf(format3).length());
            sb3.append(j12);
            sb3.append(StringUtils.SPACE);
            sb3.append(format3);
            append3.println(sb3.toString());
        }
    }

    public boolean enableLocalFallback() {
        return false;
    }

    public abstract Account getAccount();

    public C1285d[] getApiFeatures() {
        return zze;
    }

    public D3.a getAttributionSourceWrapper() {
        return this.zzB;
    }

    public final C1285d[] getAvailableFeatures() {
        L l = this.zzE;
        if (l == null) {
            return null;
        }
        return l.f10120b;
    }

    public abstract Executor getBindServiceExecutor();

    public Bundle getConnectionHint() {
        return null;
    }

    public final Context getContext() {
        return this.zzl;
    }

    public String getEndpointPackageName() {
        Q q4;
        if (!isConnected() || (q4 = this.zza) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return q4.f10142b;
    }

    public int getGCoreServiceId() {
        return this.zzy;
    }

    public Bundle getGetServiceRequestExtraArgs() {
        return new Bundle();
    }

    public String getLastDisconnectMessage() {
        return this.zzk;
    }

    public String getLocalStartServiceAction() {
        return null;
    }

    public final Looper getLooper() {
        return this.zzm;
    }

    public abstract int getMinApkVersion();

    public void getRemoteService(InterfaceC0578m interfaceC0578m, Set<Scope> set) {
        String attributionTag;
        String attributionTag2;
        Bundle getServiceRequestExtraArgs = getGetServiceRequestExtraArgs();
        if (Build.VERSION.SDK_INT < 31) {
            attributionTag2 = this.zzA;
        } else if (this.zzB == null) {
            attributionTag2 = this.zzA;
        } else {
            AttributionSource attributionSource = this.zzB.f1426a;
            if (attributionSource == null) {
                attributionTag2 = this.zzA;
            } else {
                attributionTag = attributionSource.getAttributionTag();
                attributionTag2 = attributionTag == null ? this.zzA : attributionSource.getAttributionTag();
            }
        }
        String str = attributionTag2;
        int i9 = this.zzy;
        int i10 = u3.g.f16543a;
        Scope[] scopeArr = C0575j.f10161B;
        Bundle bundle = new Bundle();
        C1285d[] c1285dArr = C0575j.f10162C;
        C0575j c0575j = new C0575j(6, i9, i10, null, null, scopeArr, bundle, null, c1285dArr, c1285dArr, true, 0, false, str);
        c0575j.f10167d = this.zzl.getPackageName();
        c0575j.f10170t = getServiceRequestExtraArgs;
        if (set != null) {
            c0575j.f10169f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (requiresSignIn()) {
            Account account = getAccount();
            if (account == null) {
                account = new Account(DEFAULT_ACCOUNT, "com.google");
            }
            c0575j.f10171u = account;
            if (interfaceC0578m != null) {
                c0575j.f10168e = interfaceC0578m.asBinder();
            }
        } else if (requiresAccount()) {
            c0575j.f10171u = getAccount();
        }
        c0575j.f10172v = zze;
        c0575j.f10173w = getApiFeatures();
        if (usesClientTelemetry()) {
            c0575j.f10176z = true;
        }
        try {
            synchronized (this.zzq) {
                try {
                    InterfaceC0580o interfaceC0580o = this.zzr;
                    if (interfaceC0580o != null) {
                        ((C) interfaceC0580o).d(new H(this, this.zzd.get()), c0575j);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } finally {
                }
            }
        } catch (DeadObjectException e9) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e9);
            triggerConnectionSuspended(3);
        } catch (RemoteException e10) {
            e = e10;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            onPostInitHandler(8, null, null, this.zzd.get());
        } catch (SecurityException e11) {
            throw e11;
        } catch (RuntimeException e12) {
            e = e12;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            onPostInitHandler(8, null, null, this.zzd.get());
        }
    }

    public abstract Set getScopes();

    public final IInterface getService() {
        IInterface iInterface;
        synchronized (this.zzp) {
            try {
                if (this.zzv == 5) {
                    throw new DeadObjectException();
                }
                checkConnected();
                IInterface iInterface2 = this.zzs;
                D.h(iInterface2, "Client is connected but service is null");
                iInterface = iInterface2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public IBinder getServiceBrokerBinder() {
        synchronized (this.zzq) {
            try {
                InterfaceC0580o interfaceC0580o = this.zzr;
                if (interfaceC0580o == null) {
                    return null;
                }
                return interfaceC0580o.asBinder();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract String getServiceDescriptor();

    public Intent getSignInIntent() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    public abstract String getStartServiceAction();

    public String getStartServicePackage() {
        return "com.google.android.gms";
    }

    public C0574i getTelemetryConfiguration() {
        L l = this.zzE;
        if (l == null) {
            return null;
        }
        return l.f10122d;
    }

    public boolean getUseDynamicLookup() {
        return getMinApkVersion() >= 211700000;
    }

    public boolean hasConnectionInfo() {
        return this.zzE != null;
    }

    public boolean isConnected() {
        boolean z8;
        synchronized (this.zzp) {
            z8 = this.zzv == 4;
        }
        return z8;
    }

    public boolean isConnecting() {
        boolean z8;
        synchronized (this.zzp) {
            int i9 = this.zzv;
            z8 = true;
            if (i9 != 2 && i9 != 3) {
                z8 = false;
            }
        }
        return z8;
    }

    public void onConnectedLocked(IInterface iInterface) {
        this.zzh = System.currentTimeMillis();
    }

    public void onConnectionFailed(C1283b c1283b) {
        this.zzi = c1283b.f16532b;
        this.zzj = System.currentTimeMillis();
    }

    public void onConnectionSuspended(int i9) {
        this.zzf = i9;
        this.zzg = System.currentTimeMillis();
    }

    public void onPostInitHandler(int i9, IBinder iBinder, Bundle bundle, int i10) {
        J j9 = new J(this, i9, iBinder, bundle);
        Handler handler = this.zzb;
        handler.sendMessage(handler.obtainMessage(1, i10, -1, j9));
    }

    public void onUserSignOut(InterfaceC0570e interfaceC0570e) {
        Y6.f fVar = (Y6.f) interfaceC0570e;
        fVar.getClass();
        ((com.google.android.gms.common.api.internal.A) fVar.f8065b).f9996q.f10056A.post(new C6.c(fVar));
    }

    public boolean providesSignIn() {
        return false;
    }

    public boolean requiresAccount() {
        return false;
    }

    public boolean requiresGooglePlayServices() {
        return true;
    }

    public boolean requiresSignIn() {
        return false;
    }

    public void setAttributionSourceWrapper(D3.a aVar) {
        this.zzB = aVar;
    }

    public void setAttributionTag(String str) {
        this.zzA = str;
    }

    public void triggerConnectionSuspended(int i9) {
        int i10 = this.zzd.get();
        Handler handler = this.zzb;
        handler.sendMessage(handler.obtainMessage(6, i10, i9));
    }

    public void triggerNotAvailable(InterfaceC0569d interfaceC0569d, int i9, PendingIntent pendingIntent) {
        D.h(interfaceC0569d, "Connection progress callbacks cannot be null.");
        this.zzc = interfaceC0569d;
        int i10 = this.zzd.get();
        Handler handler = this.zzb;
        handler.sendMessage(handler.obtainMessage(3, i10, i9, pendingIntent));
    }

    public boolean usesClientTelemetry() {
        return false;
    }

    public final String zza() {
        String str = this.zzz;
        return str == null ? this.zzl.getClass().getName() : str;
    }

    public final void zzb(int i9, Bundle bundle, int i10) {
        K k2 = new K(this, i9, bundle);
        Handler handler = this.zzb;
        handler.sendMessage(handler.obtainMessage(7, i10, -1, k2));
    }

    public final void zzc(L l) {
        this.zzE = l;
        if (usesClientTelemetry()) {
            C0574i c0574i = l.f10122d;
            C0583s b9 = C0583s.b();
            C0584t c0584t = c0574i == null ? null : c0574i.f10155a;
            synchronized (b9) {
                if (c0584t == null) {
                    b9.f10194a = C0583s.f10193c;
                    return;
                }
                C0584t c0584t2 = (C0584t) b9.f10194a;
                if (c0584t2 == null || c0584t2.f10195a < c0584t.f10195a) {
                    b9.f10194a = c0584t;
                }
            }
        }
    }

    public final /* synthetic */ void zzd(int i9, IInterface iInterface) {
        a(i9, null);
    }

    public final /* synthetic */ boolean zze(int i9, int i10, IInterface iInterface) {
        synchronized (this.zzp) {
            try {
                if (this.zzv != i9) {
                    return false;
                }
                a(i10, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final /* synthetic */ void zzf(int i9) {
        int i10;
        int i11;
        synchronized (this.zzp) {
            i10 = this.zzv;
        }
        if (i10 == 3) {
            this.zzD = true;
            i11 = 5;
        } else {
            i11 = 4;
        }
        Handler handler = this.zzb;
        handler.sendMessage(handler.obtainMessage(i11, this.zzd.get(), 16));
    }

    public final /* synthetic */ boolean zzg() {
        if (this.zzD || TextUtils.isEmpty(getServiceDescriptor()) || TextUtils.isEmpty(getLocalStartServiceAction())) {
            return false;
        }
        try {
            Class.forName(getServiceDescriptor());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public final /* synthetic */ Object zzh() {
        return this.zzq;
    }

    public final /* synthetic */ void zzi(InterfaceC0580o interfaceC0580o) {
        this.zzr = interfaceC0580o;
    }

    public final /* synthetic */ ArrayList zzj() {
        return this.zzt;
    }

    public final /* synthetic */ InterfaceC0567b zzk() {
        return this.zzw;
    }

    public final /* synthetic */ InterfaceC0568c zzl() {
        return this.zzx;
    }

    public final /* synthetic */ C1283b zzm() {
        return this.zzC;
    }

    public final /* synthetic */ void zzn(C1283b c1283b) {
        this.zzC = c1283b;
    }

    public final /* synthetic */ boolean zzo() {
        return this.zzD;
    }

    public void disconnect(String str) {
        this.zzk = str;
        disconnect();
    }
}
