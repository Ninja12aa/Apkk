package p259q5;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.datastore.preferences.protobuf.C1443e;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import p227o5.C3125b;
import p227o5.C3128e;
import p227o5.C3132i;
import p243p5.a;
import p243p5.h;
import p243p5.o;
import p275r5.C3236e;
import p275r5.C3247p;
import p275r5.I;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class T extends h implements InterfaceC3206m0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lock f34994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I f34995c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f34997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f34998f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Looper f34999g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f35001i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Q f35004l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C3128e f35005m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C3204l0 f35006n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Map f35007o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C3236e f35009q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Map f35010r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final a.AbstractC0435a f35011s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ArrayList f35013u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Integer f35014v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final G0 f35016x;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InterfaceC3208n0 f34996d = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedList f35000h = new LinkedList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f35002j = 120000;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f35003k = 5000;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Set f35008p = new HashSet();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C3203l f35012t = new C3203l();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final HashSet f35015w = null;

    public T(Context context, Lock lock, Looper looper, C3236e c3236e, C3128e c3128e, a.AbstractC0435a abstractC0435a, Map map, List list, List list2, Map map2, int i10, int i11, ArrayList arrayList) {
        this.f35014v = null;
        P p10 = new P(this);
        this.f34998f = context;
        this.f34994b = lock;
        this.f34995c = new I(looper, p10);
        this.f34999g = looper;
        this.f35004l = new Q(this, looper);
        this.f35005m = c3128e;
        this.f34997e = i10;
        if (i10 >= 0) {
            this.f35014v = Integer.valueOf(i11);
        }
        this.f35010r = map;
        this.f35007o = map2;
        this.f35013u = arrayList;
        this.f35016x = new G0();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h.b bVar = (h.b) it.next();
            I i12 = this.f34995c;
            i12.getClass();
            C3247p.h(bVar);
            synchronized (i12.f35487i) {
                try {
                    ArrayList arrayList2 = i12.f35480b;
                    if (arrayList2.contains(bVar)) {
                        String strValueOf = String.valueOf(bVar);
                        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 62);
                        sb2.append("registerConnectionCallbacks(): listener ");
                        sb2.append(strValueOf);
                        sb2.append(" is already registered");
                        Log.w("GmsClientEvents", sb2.toString());
                    } else {
                        arrayList2.add(bVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (i12.f35479a.isConnected()) {
                F5.h hVar = i12.f35486h;
                hVar.sendMessage(hVar.obtainMessage(1, bVar));
            }
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            h.c cVar = (h.c) it2.next();
            I i13 = this.f34995c;
            i13.getClass();
            C3247p.h(cVar);
            synchronized (i13.f35487i) {
                try {
                    ArrayList arrayList3 = i13.f35482d;
                    if (arrayList3.contains(cVar)) {
                        String strValueOf2 = String.valueOf(cVar);
                        StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 67);
                        sb3.append("registerConnectionFailedListener(): listener ");
                        sb3.append(strValueOf2);
                        sb3.append(" is already registered");
                        Log.w("GmsClientEvents", sb3.toString());
                    } else {
                        arrayList3.add(cVar);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f35009q = c3236e;
        this.f35011s = abstractC0435a;
    }

    public static int k(Collection collection, boolean z10) {
        Iterator it = collection.iterator();
        boolean zQ = false;
        while (it.hasNext()) {
            zQ |= ((a.f) it.next()).q();
        }
        return zQ ? 1 : 3;
    }

    @Override // p259q5.InterfaceC3206m0
    public final void a(C3125b c3125b) {
        C3128e c3128e = this.f35005m;
        Context context = this.f34998f;
        int i10 = c3125b.f33888b;
        c3128e.getClass();
        AtomicBoolean atomicBoolean = C3132i.f33906a;
        if (!(i10 == 18 ? true : i10 == 1 ? C3132i.c(context) : false)) {
            j();
        }
        if (this.f35001i) {
            return;
        }
        I i11 = this.f34995c;
        F5.h hVar = i11.f35486h;
        if (Looper.myLooper() != hVar.getLooper()) {
            throw new IllegalStateException("onConnectionFailure must only be called on the Handler thread");
        }
        hVar.removeMessages(1);
        synchronized (i11.f35487i) {
            try {
                ArrayList arrayList = i11.f35482d;
                ArrayList<h.c> arrayList2 = new ArrayList(arrayList);
                AtomicInteger atomicInteger = i11.f35484f;
                int i12 = atomicInteger.get();
                for (h.c cVar : arrayList2) {
                    if (i11.f35483e && atomicInteger.get() == i12) {
                        if (arrayList.contains(cVar)) {
                            cVar.l(c3125b);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        i11.f35483e = false;
        i11.f35484f.incrementAndGet();
    }

    @Override // p259q5.InterfaceC3206m0
    public final void b(Bundle bundle) {
        while (true) {
            LinkedList linkedList = this.f35000h;
            if (linkedList.isEmpty()) {
                break;
            } else {
                d((com.google.android.gms.common.api.internal.a) linkedList.remove());
            }
        }
        I i10 = this.f34995c;
        F5.h hVar = i10.f35486h;
        if (Looper.myLooper() != hVar.getLooper()) {
            throw new IllegalStateException("onConnectionSuccess must only be called on the Handler thread");
        }
        synchronized (i10.f35487i) {
            try {
                C3247p.k(!i10.f35485g);
                hVar.removeMessages(1);
                i10.f35485g = true;
                ArrayList arrayList = i10.f35481c;
                C3247p.k(arrayList.isEmpty());
                ArrayList<h.b> arrayList2 = new ArrayList(i10.f35480b);
                AtomicInteger atomicInteger = i10.f35484f;
                int i11 = atomicInteger.get();
                for (h.b bVar : arrayList2) {
                    if (!i10.f35483e || !i10.f35479a.isConnected() || atomicInteger.get() != i11) {
                        break;
                        break;
                        break;
                    } else if (!arrayList.contains(bVar)) {
                        bVar.M3(bundle);
                    }
                }
                arrayList.clear();
                i10.f35485g = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p243p5.h
    public final C3125b blockingConnect() {
        C3247p.j("blockingConnect must not be called on the UI thread", Looper.myLooper() != Looper.getMainLooper());
        Lock lock = this.f34994b;
        lock.lock();
        try {
            if (this.f34997e >= 0) {
                C3247p.j("Sign-in mode should have been set explicitly by auto-manage.", this.f35014v != null);
            } else {
                Integer num = this.f35014v;
                if (num == null) {
                    this.f35014v = Integer.valueOf(k(this.f35007o.values(), false));
                } else if (num.intValue() == 2) {
                    throw new IllegalStateException("Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
                }
            }
            Integer num2 = this.f35014v;
            C3247p.h(num2);
            m(num2.intValue());
            this.f34995c.f35483e = true;
            InterfaceC3208n0 interfaceC3208n0 = this.f34996d;
            C3247p.h(interfaceC3208n0);
            C3125b c3125bF = interfaceC3208n0.f();
            lock.unlock();
            return c3125bF;
        } catch (Throwable th) {
            this.f34994b.unlock();
            throw th;
        }
    }

    @Override // p259q5.InterfaceC3206m0
    public final void c(int i10, boolean z10) {
        if (i10 == 1) {
            if (!z10 && !this.f35001i) {
                this.f35001i = true;
                if (this.f35006n == null) {
                    try {
                        C3128e c3128e = this.f35005m;
                        Context applicationContext = this.f34998f.getApplicationContext();
                        S s10 = new S(this);
                        c3128e.getClass();
                        this.f35006n = C3128e.i(applicationContext, s10);
                    } catch (SecurityException unused) {
                    }
                }
                Q q10 = this.f35004l;
                q10.sendMessageDelayed(q10.obtainMessage(1), this.f35002j);
                q10.sendMessageDelayed(q10.obtainMessage(2), this.f35003k);
            }
            i10 = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) this.f35016x.f34935a.toArray(new BasePendingResult[0])) {
            basePendingResult.d(G0.f34934c);
        }
        I i11 = this.f34995c;
        F5.h hVar = i11.f35486h;
        if (Looper.myLooper() != hVar.getLooper()) {
            throw new IllegalStateException("onUnintentionalDisconnection must only be called on the Handler thread");
        }
        hVar.removeMessages(1);
        synchronized (i11.f35487i) {
            try {
                i11.f35485g = true;
                ArrayList arrayList = i11.f35480b;
                ArrayList<h.b> arrayList2 = new ArrayList(arrayList);
                AtomicInteger atomicInteger = i11.f35484f;
                int i12 = atomicInteger.get();
                for (h.b bVar : arrayList2) {
                    if (!i11.f35483e || atomicInteger.get() != i12) {
                        break;
                        break;
                    } else if (arrayList.contains(bVar)) {
                        bVar.onConnectionSuspended(i10);
                    }
                }
                i11.f35481c.clear();
                i11.f35485g = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        i11.f35483e = false;
        i11.f35484f.incrementAndGet();
        if (i10 == 2) {
            n();
        }
    }

    @Override // p243p5.h
    public final void connect() {
        Lock lock = this.f34994b;
        lock.lock();
        try {
            int i10 = 2;
            boolean z10 = false;
            if (this.f34997e >= 0) {
                C3247p.j("Sign-in mode should have been set explicitly by auto-manage.", this.f35014v != null);
            } else {
                Integer num = this.f35014v;
                if (num == null) {
                    this.f35014v = Integer.valueOf(k(this.f35007o.values(), false));
                } else if (num.intValue() == 2) {
                    throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
                }
            }
            Integer num2 = this.f35014v;
            C3247p.h(num2);
            int iIntValue = num2.intValue();
            lock.lock();
            try {
                if (iIntValue != 3 && iIntValue != 1) {
                    if (iIntValue != 2) {
                        i10 = iIntValue;
                    }
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 22);
                    sb2.append("Illegal sign-in mode: ");
                    sb2.append(i10);
                    C3247p.a(sb2.toString(), z10);
                    m(i10);
                    n();
                    lock.unlock();
                    return;
                }
                i10 = iIntValue;
                StringBuilder sb3 = new StringBuilder(String.valueOf(i10).length() + 22);
                sb3.append("Illegal sign-in mode: ");
                sb3.append(i10);
                C3247p.a(sb3.toString(), z10);
                m(i10);
                n();
                lock.unlock();
                return;
            } finally {
                lock.unlock();
            }
            z10 = true;
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    @Override // p243p5.h
    public final <A extends a.b, T extends com.google.android.gms.common.api.internal.a<? extends o, A>> T d(@NonNull T t10) {
        Map map = this.f35007o;
        a<?> aVar = t10.f17137l;
        boolean zContainsKey = map.containsKey(t10.f17136k);
        String str = aVar != null ? aVar.f34406c : "the API";
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 65);
        sb2.append("GoogleApiClient is not configured to use ");
        sb2.append(str);
        sb2.append(" required for this call.");
        C3247p.a(sb2.toString(), zContainsKey);
        Lock lock = this.f34994b;
        lock.lock();
        try {
            InterfaceC3208n0 interfaceC3208n0 = this.f34996d;
            if (interfaceC3208n0 == null) {
                throw new IllegalStateException("GoogleApiClient is not connected yet.");
            }
            if (!this.f35001i) {
                T t11 = (T) interfaceC3208n0.b(t10);
                this.f34994b.unlock();
                return t11;
            }
            LinkedList linkedList = this.f35000h;
            linkedList.add(t10);
            while (!linkedList.isEmpty()) {
                com.google.android.gms.common.api.internal.a aVar2 = (com.google.android.gms.common.api.internal.a) linkedList.remove();
                G0 g10 = this.f35016x;
                g10.f34935a.add(aVar2);
                aVar2.f17131e.set(g10.f34936b);
                aVar2.k(Status.f17119f);
            }
            lock.unlock();
            return t10;
        } catch (Throwable th) {
            this.f34994b.unlock();
            throw th;
        }
    }

    @Override // p243p5.h
    public final void disconnect() {
        this.f34994b.lock();
        try {
            this.f35016x.a();
            InterfaceC3208n0 interfaceC3208n0 = this.f34996d;
            if (interfaceC3208n0 != null) {
                interfaceC3208n0.d();
            }
            Set set = this.f35012t.f35133a;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((C3201k) it.next()).f35130b = null;
            }
            set.clear();
            LinkedList<com.google.android.gms.common.api.internal.a> linkedList = this.f35000h;
            for (com.google.android.gms.common.api.internal.a aVar : linkedList) {
                aVar.f17131e.set(null);
                aVar.b();
            }
            linkedList.clear();
            if (this.f34996d != null) {
                j();
                I i10 = this.f34995c;
                i10.f35483e = false;
                i10.f35484f.incrementAndGet();
            }
        } finally {
            this.f34994b.unlock();
        }
    }

    @Override // p243p5.h
    @NonNull
    public final a.f e(@NonNull a.g gVar) {
        a.f fVar = (a.f) this.f35007o.get(gVar);
        C3247p.i(fVar, "Appropriate Api was not requested.");
        return fVar;
    }

    @Override // p243p5.h
    public final Looper f() {
        return this.f34999g;
    }

    @Override // p243p5.h
    public final boolean g() {
        InterfaceC3208n0 interfaceC3208n0 = this.f34996d;
        return interfaceC3208n0 != null && interfaceC3208n0.g();
    }

    public final C3125b h(@NonNull TimeUnit timeUnit) {
        C3247p.j("blockingConnect must not be called on the UI thread", Looper.myLooper() != Looper.getMainLooper());
        C3247p.i(timeUnit, "TimeUnit must not be null");
        Lock lock = this.f34994b;
        lock.lock();
        try {
            Integer num = this.f35014v;
            if (num == null) {
                this.f35014v = Integer.valueOf(k(this.f35007o.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.f35014v;
            C3247p.h(num2);
            m(num2.intValue());
            this.f34995c.f35483e = true;
            InterfaceC3208n0 interfaceC3208n0 = this.f34996d;
            C3247p.h(interfaceC3208n0);
            C3125b c3125bC = interfaceC3208n0.c(timeUnit);
            lock.unlock();
            return c3125bC;
        } catch (Throwable th) {
            this.f34994b.unlock();
            throw th;
        }
    }

    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mContext=").println(this.f34998f);
        printWriter.append((CharSequence) str).append("mResuming=").print(this.f35001i);
        printWriter.append(" mWorkQueue.size()=").print(this.f35000h.size());
        printWriter.append(" mUnconsumedApiCalls.size()=").println(this.f35016x.f34935a.size());
        InterfaceC3208n0 interfaceC3208n0 = this.f34996d;
        if (interfaceC3208n0 != null) {
            interfaceC3208n0.e(str, fileDescriptor, printWriter, strArr);
        }
    }

    public final boolean j() {
        if (!this.f35001i) {
            return false;
        }
        this.f35001i = false;
        Q q10 = this.f35004l;
        q10.removeMessages(2);
        q10.removeMessages(1);
        C3204l0 c3204l0 = this.f35006n;
        if (c3204l0 != null) {
            c3204l0.a();
            this.f35006n = null;
        }
        return true;
    }

    public final /* synthetic */ void l() {
        this.f34994b.lock();
        try {
            if (this.f35001i) {
                n();
            }
        } finally {
            this.f34994b.unlock();
        }
    }

    public final void m(int i10) {
        String str;
        Integer num = this.f35014v;
        if (num == null) {
            this.f35014v = Integer.valueOf(i10);
        } else if (num.intValue() != i10) {
            int iIntValue = this.f35014v.intValue();
            String str2 = "SIGN_IN_MODE_REQUIRED";
            if (iIntValue == 1) {
                str = "SIGN_IN_MODE_REQUIRED";
            } else if (iIntValue != 2) {
                str = iIntValue != 3 ? GrsBaseInfo.CountryCodeSource.UNKNOWN : "SIGN_IN_MODE_NONE";
            } else {
                str = "SIGN_IN_MODE_OPTIONAL";
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    str2 = i10 != 3 ? GrsBaseInfo.CountryCodeSource.UNKNOWN : "SIGN_IN_MODE_NONE";
                } else {
                    str2 = "SIGN_IN_MODE_OPTIONAL";
                }
            }
            throw new IllegalStateException(C1443e.o(new StringBuilder(str.length() + str2.length() + 51), "Cannot use sign-in mode: ", str2, ". Mode was already set to ", str));
        }
        if (this.f34996d != null) {
            return;
        }
        Map map = this.f35007o;
        Iterator it = map.values().iterator();
        boolean zQ = false;
        while (it.hasNext()) {
            zQ |= ((a.f) it.next()).q();
        }
        int iIntValue2 = this.f35014v.intValue();
        if (iIntValue2 != 1) {
            if (iIntValue2 == 2 && zQ) {
                this.f34996d = X0.i(this.f34998f, this, this.f34994b, this.f34999g, this.f35005m, map, this.f35009q, this.f35010r, this.f35011s, this.f35013u);
                return;
            }
        } else if (!zQ) {
            throw new IllegalStateException("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
        }
        this.f34996d = new X(this.f34998f, this, this.f34994b, this.f34999g, this.f35005m, map, this.f35009q, this.f35010r, this.f35011s, this.f35013u, this);
    }

    public final void n() {
        this.f34995c.f35483e = true;
        InterfaceC3208n0 interfaceC3208n0 = this.f34996d;
        C3247p.h(interfaceC3208n0);
        interfaceC3208n0.a();
    }
}
