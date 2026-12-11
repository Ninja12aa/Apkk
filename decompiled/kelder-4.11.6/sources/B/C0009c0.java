package B;

import D.C0091l;
import D.C0094m0;
import D.C0102q0;
import D.InterfaceC0086i0;
import D.InterfaceC0088j0;
import D.InterfaceC0105s0;
import D.InterfaceC0107t0;
import D.InterfaceC0110v;
import D.P0;
import D.Q0;
import D.RunnableC0092l0;
import D.V0;
import D.Y0;
import D.a1;
import X2.AbstractC0294o;
import X2.AbstractC0329u;
import X2.F2;
import X2.K3;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Spannable;
import android.text.SpannableString;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Pair;
import android.util.Size;
import android.util.SparseIntArray;
import android.view.Surface;
import com.facebook.appevents.AppEventsLoggerImpl;
import com.google.android.gms.common.api.Status;
import com.google.common.util.concurrent.ListenableFuture;
import io.flutter.Build;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import k3.AbstractC1497j;
import k3.C1498k;
import k3.InterfaceC1489b;
import k3.InterfaceC1491d;
import mx.kelder.R;
import n.AbstractC1609m;
import t1.C1740a;
import u.AbstractC1781v;
import u.C1773m;

/* renamed from: B.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0009c0 implements H.c, InterfaceC1489b, InterfaceC0088j0, InterfaceC0107t0, InterfaceC1491d, H0.n, E2.i {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f191S;

    /* renamed from: T, reason: collision with root package name */
    public Object f192T;

    /* renamed from: U, reason: collision with root package name */
    public Object f193U;

    public /* synthetic */ C0009c0(int i5, Object obj, Object obj2) {
        this.f191S = i5;
        this.f192T = obj;
        this.f193U = obj2;
    }

    public void A(boolean z2, Status status) {
        HashMap hashMap;
        HashMap hashMap2;
        Map map = (Map) this.f192T;
        synchronized (map) {
            hashMap = new HashMap(map);
        }
        Map map2 = (Map) this.f193U;
        synchronized (map2) {
            hashMap2 = new HashMap(map2);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z2 || ((Boolean) entry.getValue()).booleanValue()) {
                entry.getKey().getClass();
                throw new ClassCastException();
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z2 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((C1498k) entry2.getKey()).c(new D2.d(status));
            }
        }
    }

    @Override // D.InterfaceC0107t0
    public void a(Executor executor, InterfaceC0105s0 interfaceC0105s0) {
        synchronized (((HashMap) this.f193U)) {
            C0094m0 c0094m0 = (C0094m0) ((HashMap) this.f193U).get(interfaceC0105s0);
            if (c0094m0 != null) {
                c0094m0.f1143a.set(false);
            }
            C0094m0 c0094m02 = new C0094m0((G.e) executor, interfaceC0105s0);
            ((HashMap) this.f193U).put(interfaceC0105s0, c0094m02);
            AbstractC0329u.d().execute(new RunnableC0092l0(this, c0094m0, c0094m02, 0));
        }
    }

    @Override // D.InterfaceC0088j0
    public InterfaceC0021i0 acquireLatestImage() {
        return m(((C0010d) this.f192T).acquireLatestImage());
    }

    @Override // H0.n
    public Object b() {
        return (H0.y) this.f192T;
    }

    @Override // D.InterfaceC0107t0
    public ListenableFuture c() {
        return K3.a(new J(3, this));
    }

    @Override // D.InterfaceC0088j0
    public void close() {
        ((C0010d) this.f192T).close();
    }

    @Override // D.InterfaceC0088j0
    public int d() {
        return ((C0010d) this.f192T).d();
    }

    @Override // D.InterfaceC0088j0
    public void e() {
        ((C0010d) this.f192T).e();
    }

    @Override // H0.n
    public boolean f(CharSequence charSequence, int i5, int i6, H0.v vVar) {
        if ((vVar.f1820c & 4) > 0) {
            return true;
        }
        if (((H0.y) this.f192T) == null) {
            this.f192T = new H0.y(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((I3.a) this.f193U).getClass();
        ((H0.y) this.f192T).setSpan(new H0.w(vVar), i5, i6, 33);
        return true;
    }

    @Override // k3.InterfaceC1489b
    public Object g(AbstractC1497j abstractC1497j) {
        B2.c cVar = (B2.c) this.f192T;
        cVar.getClass();
        if (!abstractC1497j.k()) {
            return abstractC1497j;
        }
        Bundle bundle = (Bundle) abstractC1497j.i();
        return (bundle == null || !bundle.containsKey("google.messenger")) ? abstractC1497j : cVar.a((Bundle) this.f193U).l(B2.i.f343U, B2.e.f338V);
    }

    @Override // D.InterfaceC0088j0
    public int getHeight() {
        return ((C0010d) this.f192T).getHeight();
    }

    @Override // D.InterfaceC0088j0
    public Surface getSurface() {
        return ((C0010d) this.f192T).getSurface();
    }

    @Override // D.InterfaceC0088j0
    public int getWidth() {
        return ((C0010d) this.f192T).getWidth();
    }

    @Override // D.InterfaceC0088j0
    public int h() {
        return ((C0010d) this.f192T).h();
    }

    @Override // D.InterfaceC0088j0
    public void i(InterfaceC0086i0 interfaceC0086i0, Executor executor) {
        ((C0010d) this.f192T).i(new A.f(4, this, interfaceC0086i0), executor);
    }

    @Override // D.InterfaceC0088j0
    public InterfaceC0021i0 j() {
        return m(((C0010d) this.f192T).j());
    }

    @Override // D.InterfaceC0107t0
    public void k(InterfaceC0105s0 interfaceC0105s0) {
        synchronized (((HashMap) this.f193U)) {
            try {
                C0094m0 c0094m0 = (C0094m0) ((HashMap) this.f193U).remove(interfaceC0105s0);
                if (c0094m0 != null) {
                    c0094m0.f1143a.set(false);
                    AbstractC0329u.d().execute(new RunnableC0008c(13, this, c0094m0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void l(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.f192T).add(AbstractC1781v.f(new StringBuilder(length + 1 + valueOf.length()), str, "=", valueOf));
    }

    public v0 m(InterfaceC0021i0 interfaceC0021i0) {
        V0 v02;
        if (interfaceC0021i0 == null) {
            return null;
        }
        if (((C.p) this.f193U) == null) {
            v02 = V0.f1005b;
        } else {
            C.p pVar = (C.p) this.f193U;
            Pair pair = new Pair(pVar.f457h, pVar.f458i.get(0));
            V0 v03 = V0.f1005b;
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put((String) pair.first, pair.second);
            v02 = new V0(arrayMap);
        }
        this.f193U = null;
        return new v0(interfaceC0021i0, new Size(interfaceC0021i0.getWidth(), interfaceC0021i0.getHeight()), new I.c(new Q.h((InterfaceC0110v) null, v02, interfaceC0021i0.g().c())));
    }

    public P0 n() {
        P0 p0 = new P0();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) this.f193U).entrySet()) {
            Y0 y02 = (Y0) entry.getValue();
            if (y02.f1034e) {
                p0.a(y02.f1030a);
                arrayList.add((String) entry.getKey());
            }
        }
        B5.a.b("UseCaseAttachState", "All use case: " + arrayList + " for camera: " + ((String) this.f192T));
        return p0;
    }

    public Collection o() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) this.f193U).entrySet()) {
            if (((Y0) entry.getValue()).f1034e) {
                arrayList.add(((Y0) entry.getValue()).f1030a);
            }
        }
        return Collections.unmodifiableCollection(arrayList);
    }

    @Override // k3.InterfaceC1491d
    public void onComplete(AbstractC1497j abstractC1497j) {
        ((Map) ((C0009c0) this.f193U).f193U).remove((C1498k) this.f192T);
    }

    @Override // H.c
    public void onSuccess(Object obj) {
        switch (this.f191S) {
            case 1:
                v0.e.g(((androidx.concurrent.futures.k) this.f192T).b(null), null);
                break;
            case 2:
                ((v0.a) this.f192T).accept(new C0025m(0, (Surface) this.f193U));
                break;
            case 6:
                break;
            case 8:
                ((C.t) this.f193U).f474T.I();
                break;
            case 25:
                M.o oVar = (M.o) obj;
                oVar.getClass();
                M.f fVar = (M.f) ((B0) this.f193U).f63T;
                if (!fVar.f2391W.get()) {
                    RunnableC0008c runnableC0008c = new RunnableC0008c(21, fVar, oVar);
                    Objects.requireNonNull(oVar);
                    fVar.b(runnableC0008c, new A.b(11, oVar));
                    break;
                } else {
                    oVar.close();
                    break;
                }
            default:
                M.o oVar2 = (M.o) obj;
                oVar2.getClass();
                N.e eVar = (N.e) ((C.l) this.f193U).f430T;
                if (!eVar.f2498Y.get()) {
                    RunnableC0008c runnableC0008c2 = new RunnableC0008c(25, eVar, oVar2);
                    Objects.requireNonNull(oVar2);
                    eVar.b(runnableC0008c2, new A.b(11, oVar2));
                    break;
                } else {
                    oVar2.close();
                    break;
                }
        }
    }

    public Collection p() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) this.f193U).entrySet()) {
            if (((Y0) entry.getValue()).f1034e) {
                arrayList.add(((Y0) entry.getValue()).f1031b);
            }
        }
        return Collections.unmodifiableCollection(arrayList);
    }

    @Override // H.c
    public void q(Throwable th) {
        switch (this.f191S) {
            case 1:
                if (!(th instanceof C0)) {
                    v0.e.g(((androidx.concurrent.futures.k) this.f192T).b(null), null);
                    break;
                } else {
                    v0.e.g(((androidx.concurrent.futures.n) this.f193U).cancel(false), null);
                    break;
                }
            case 2:
                v0.e.g(th instanceof C0, "Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th);
                ((v0.a) this.f192T).accept(new C0025m(1, (Surface) this.f193U));
                break;
            case 6:
                AbstractC0294o.a();
                C.l lVar = (C.l) this.f193U;
                if (((C.p) this.f192T) == ((C.p) lVar.f430T)) {
                    B5.a.h("CaptureNode", "request aborted, id=" + ((C.p) lVar.f430T).f450a);
                    C0009c0 c0009c0 = (C0009c0) lVar.f433W;
                    if (c0009c0 != null) {
                        c0009c0.f193U = null;
                    }
                    lVar.f430T = null;
                    break;
                }
                break;
            case 8:
                C0009c0 c0009c02 = (C0009c0) this.f192T;
                if (!((C.r) c0009c02.f193U).f468g) {
                    int a3 = ((D.O) ((ArrayList) c0009c02.f192T).get(0)).a();
                    boolean z2 = th instanceof C0015f0;
                    C.t tVar = (C.t) this.f193U;
                    if (z2) {
                        C.l lVar2 = tVar.f475U;
                        C.e eVar = new C.e(a3, (C0015f0) th);
                        lVar2.getClass();
                        AbstractC0294o.a();
                        ((C.a) lVar2.f429S).f403i.accept(eVar);
                    } else {
                        C.l lVar3 = tVar.f475U;
                        C.e eVar2 = new C.e(a3, new C0015f0("Failed to submit capture request", th));
                        lVar3.getClass();
                        AbstractC0294o.a();
                        ((C.a) lVar3.f429S).f403i.accept(eVar2);
                    }
                    tVar.f474T.I();
                    break;
                }
                break;
            case 25:
                int i5 = ((M.n) this.f192T).f2434f;
                if (i5 != 2 || !(th instanceof CancellationException)) {
                    B5.a.i("SurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + F2.a(i5), th);
                    break;
                } else {
                    B5.a.b("SurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                    break;
                }
                break;
            default:
                int i6 = ((M.n) this.f192T).f2434f;
                if (i6 != 2 || !(th instanceof CancellationException)) {
                    B5.a.i("DualSurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + F2.a(i6), th);
                    break;
                } else {
                    B5.a.b("DualSurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                    break;
                }
        }
    }

    public LinkedHashSet r() {
        LinkedHashSet linkedHashSet;
        synchronized (this.f192T) {
            linkedHashSet = new LinkedHashSet(((LinkedHashMap) this.f193U).values());
        }
        return linkedHashSet;
    }

    public String s(String str) {
        String str2 = (String) this.f193U;
        Resources resources = (Resources) this.f192T;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public void t(C1773m c1773m) {
        synchronized (this.f192T) {
            try {
                c1773m.getClass();
                for (String str : new LinkedHashSet(c1773m.f12050f)) {
                    B5.a.b("CameraRepository", "Added camera: " + str);
                    ((LinkedHashMap) this.f193U).put(str, c1773m.a(str));
                }
            } catch (C0034w e6) {
                throw new k0(e6);
            }
        }
    }

    public String toString() {
        switch (this.f191S) {
            case 0:
                return "OutputFileOptions{mFile=" + ((File) this.f192T) + ", mContentResolver=null, mSaveCollection=null, mContentValues=null, mOutputStream=null, mMetadata=" + ((C0007b0) this.f193U) + "}";
            case LTE_CA_VALUE:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.f193U.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.f192T;
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    sb.append((String) arrayList.get(i5));
                    if (i5 < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public boolean u(String str) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f193U;
        if (linkedHashMap.containsKey(str)) {
            return ((Y0) linkedHashMap.get(str)).f1034e;
        }
        return false;
    }

    @Override // E2.i
    public void v(Object obj, Object obj2) {
        J2.e eVar = new J2.e((J2.f) this.f192T, (C1498k) obj2);
        J2.d dVar = (J2.d) ((J2.g) obj).n();
        J2.a aVar = (J2.a) this.f193U;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(dVar.f2991e);
        R2.c.c(obtain, eVar);
        R2.c.b(obtain, aVar);
        obtain.writeStrongBinder(null);
        dVar.d(obtain, 2);
    }

    public void w(int i5) {
        if (S1.a.b(this)) {
            return;
        }
        C1740a c1740a = (C1740a) this.f192T;
        CountDownLatch countDownLatch = (CountDownLatch) this.f193U;
        try {
            try {
                if (i5 == 0) {
                    try {
                        String string = c1740a.b().f6653a.getString("install_referrer");
                        if (string != null) {
                            if (!a5.o.c(string, "fb")) {
                                if (a5.o.c(string, "facebook")) {
                                }
                            }
                            AppEventsLoggerImpl.installReferrerCallback$lambda$0(string);
                        }
                        H1.w.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
                    } catch (RemoteException unused) {
                        if (countDownLatch == null) {
                            return;
                        }
                    }
                } else if (i5 == 2) {
                    H1.w.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
                }
                try {
                    c1740a.a();
                } catch (Exception unused2) {
                }
                if (countDownLatch == null) {
                    return;
                }
                countDownLatch.countDown();
            } catch (Throwable th) {
                S1.a.a(this, th);
            }
        } catch (Throwable th2) {
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
            throw th2;
        }
    }

    public void x(E1.c cVar, boolean z2) {
        PendingIntent pendingIntent;
        E1.a aVar = cVar.f1251d;
        String str = aVar.f1245a;
        String str2 = aVar.f1246b;
        Context context = (Context) this.f192T;
        int identifier = context.getResources().getIdentifier(str, str2, context.getPackageName());
        if (identifier == 0) {
            Context context2 = (Context) this.f192T;
            context2.getResources().getIdentifier("ic_launcher.png", "mipmap", context2.getPackageName());
        }
        k0.k kVar = (k0.k) this.f193U;
        String str3 = cVar.f1248a;
        kVar.getClass();
        kVar.f10420e = k0.k.b(str3);
        kVar.f10433s.icon = identifier;
        kVar.f10421f = k0.k.b(cVar.f1249b);
        Context context3 = (Context) this.f192T;
        Intent launchIntentForPackage = context3.getPackageManager().getLaunchIntentForPackage(context3.getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.setPackage(null);
            launchIntentForPackage.setFlags(270532608);
            pendingIntent = PendingIntent.getActivity(context3, 0, launchIntentForPackage, 201326592);
        } else {
            pendingIntent = null;
        }
        kVar.f10422g = pendingIntent;
        kVar.c(2, cVar.f1254g);
        this.f193U = kVar;
        Integer num = cVar.f1255h;
        if (num != null) {
            kVar.f10429o = num.intValue();
            this.f193U = kVar;
        }
        if (z2) {
            Context context4 = (Context) this.f192T;
            k0.r rVar = new k0.r(context4);
            Notification a3 = ((k0.k) this.f193U).a();
            Bundle bundle = a3.extras;
            if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
                rVar.f10454a.notify(null, 75415, a3);
                return;
            }
            k0.n nVar = new k0.n(context4.getPackageName(), 75415, a3);
            synchronized (k0.r.f10452e) {
                try {
                    if (k0.r.f10453f == null) {
                        k0.r.f10453f = new k0.q(context4.getApplicationContext());
                    }
                    k0.r.f10453f.f10446b.obtainMessage(0, nVar).sendToTarget();
                } catch (Throwable th) {
                    throw th;
                }
            }
            rVar.f10454a.cancel(null, 75415);
        }
    }

    public void y(String str, Q0 q0, a1 a1Var, C0091l c0091l, List list) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f193U;
        if (linkedHashMap.containsKey(str)) {
            Y0 y02 = new Y0(q0, a1Var, c0091l, list);
            Y0 y03 = (Y0) linkedHashMap.get(str);
            y02.f1034e = y03.f1034e;
            y02.f1035f = y03.f1035f;
            linkedHashMap.put(str, y02);
        }
    }

    public int z(Context context, D2.c cVar) {
        int i5;
        int i6;
        F2.C.h(context);
        F2.C.h(cVar);
        int a3 = cVar.a();
        SparseIntArray sparseIntArray = (SparseIntArray) this.f192T;
        synchronized (sparseIntArray) {
            i5 = sparseIntArray.get(a3, -1);
        }
        if (i5 != -1) {
            return i5;
        }
        SparseIntArray sparseIntArray2 = (SparseIntArray) this.f192T;
        synchronized (sparseIntArray2) {
            i6 = 0;
            int i7 = 0;
            while (true) {
                try {
                    if (i7 >= sparseIntArray2.size()) {
                        i6 = -1;
                        break;
                    }
                    int keyAt = sparseIntArray2.keyAt(i7);
                    if (keyAt > a3 && sparseIntArray2.get(keyAt) == 0) {
                        break;
                    }
                    i7++;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (i6 == -1) {
                i6 = ((C2.f) this.f193U).c(context, a3);
            }
            sparseIntArray2.put(a3, i6);
        }
        return i6;
    }

    public /* synthetic */ C0009c0(int i5, Object obj, Object obj2, boolean z2) {
        this.f191S = i5;
        this.f193U = obj;
        this.f192T = obj2;
    }

    public C0009c0(C0102q0 c0102q0, E2.g gVar) {
        this.f191S = 16;
        Objects.requireNonNull(c0102q0);
        this.f193U = c0102q0;
        this.f192T = gVar;
    }

    public C0009c0(C0009c0 c0009c0, C1498k c1498k) {
        this.f191S = 18;
        this.f192T = c1498k;
        Objects.requireNonNull(c0009c0);
        this.f193U = c0009c0;
    }

    public C0009c0(Context context) {
        this.f191S = 20;
        F2.C.h(context);
        Resources resources = context.getResources();
        this.f192T = resources;
        this.f193U = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    public C0009c0(IBinder iBinder) {
        this.f191S = 3;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.f192T = new Messenger(iBinder);
            this.f193U = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.f193U = new B2.h(iBinder);
            this.f192T = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public /* synthetic */ C0009c0(Object obj) {
        this.f191S = 19;
        F2.C.h(obj);
        this.f193U = obj;
        this.f192T = new ArrayList();
    }

    public C0009c0(String str, H2.d dVar, W2.u uVar) {
        this.f191S = 12;
        this.f193U = str;
        this.f192T = dVar;
    }

    public C0009c0(Context context, E1.c cVar) {
        this.f191S = 13;
        this.f192T = context;
        k0.k kVar = new k0.k(context, "geolocator_channel_01");
        kVar.j = 1;
        this.f193U = kVar;
        x(cVar, false);
    }

    public C0009c0(int i5) {
        this.f191S = i5;
        switch (i5) {
            case 10:
                this.f192T = new androidx.lifecycle.E();
                this.f193U = new HashMap();
                break;
            case 15:
                this.f192T = Collections.synchronizedMap(new WeakHashMap());
                this.f193U = Collections.synchronizedMap(new WeakHashMap());
                break;
            case Build.API_LEVELS.API_21 /* 21 */:
                C2.f fVar = C2.f.f819e;
                this.f192T = new SparseIntArray();
                this.f193U = fVar;
                break;
            case Build.API_LEVELS.API_28 /* 28 */:
                break;
            default:
                this.f192T = new Object();
                this.f193U = new LinkedHashMap();
                new HashSet();
                break;
        }
    }

    public C0009c0(String str) {
        this.f191S = 11;
        this.f193U = new LinkedHashMap();
        this.f192T = str;
    }

    public C0009c0(C1740a c1740a, N1.y yVar, CountDownLatch countDownLatch) {
        this.f191S = 27;
        this.f192T = c1740a;
        this.f193U = countDownLatch;
    }

    public C0009c0(C0010d c0010d) {
        this.f191S = 7;
        this.f192T = c0010d;
    }

    public C0009c0(AbstractC1609m abstractC1609m) {
        this.f191S = 23;
        this.f192T = abstractC1609m;
        J0.i iVar = new J0.i(abstractC1609m);
        this.f193U = iVar;
        abstractC1609m.addTextChangedListener(iVar);
        if (J0.a.f2136b == null) {
            synchronized (J0.a.f2135a) {
                try {
                    if (J0.a.f2136b == null) {
                        J0.a aVar = new J0.a();
                        try {
                            J0.a.f2137c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, J0.a.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        J0.a.f2136b = aVar;
                    }
                } finally {
                }
            }
        }
        abstractC1609m.setEditableFactory(J0.a.f2136b);
    }
}
