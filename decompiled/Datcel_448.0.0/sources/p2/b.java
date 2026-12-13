package p2;

import B2.v;
import C0.C0030x;
import C4.k;
import C4.m;
import D0.n;
import D4.j;
import D4.q;
import E.f;
import E0.E;
import E0.x;
import H1.H;
import I.RunnableC0054c;
import J5.A;
import J5.B;
import L0.i;
import L0.w;
import O6.C;
import O6.D;
import O6.z;
import Z6.o;
import Z6.p;
import Z6.r;
import a1.C0355g;
import a1.I;
import a1.s;
import a3.InterfaceC0361b;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.text.Selection;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import b2.C0432k;
import d3.InterfaceC0653b;
import e2.l;
import e3.C0680a;
import g5.C0764g;
import g5.C0771n;
import h2.C0779a;
import i4.e;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService;
import j5.AbstractC0876n;
import j5.C0864b;
import j5.C0874l;
import j5.ThreadFactoryC0866d;
import java.net.URL;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.Signature;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import k6.g;
import k6.h;
import o5.c;
import org.apache.tika.pipes.PipesConfigBase;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.StringUtils;
import q.f1;
import r2.AbstractC1192f;
import r2.AbstractC1198l;
import v0.AbstractC1341D;
import v0.C1371n;
import v0.C1372o;
import w0.C1406e;
import w0.C1411j;
import w0.InterfaceC1408g;
import x0.C1435b;
import x1.d;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class b implements d, InterfaceC0361b, p {

    /* renamed from: e, reason: collision with root package name */
    public static b f14909e;

    /* renamed from: f, reason: collision with root package name */
    public static b f14910f;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14911a;

    /* renamed from: b, reason: collision with root package name */
    public Object f14912b;

    /* renamed from: c, reason: collision with root package name */
    public Object f14913c;

    /* renamed from: d, reason: collision with root package name */
    public Object f14914d;

    public /* synthetic */ b(int i9, boolean z8) {
        this.f14911a = i9;
    }

    public static int o(int i9, int i10, Z5.a aVar) {
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            if (aVar.d(i9 + i12)) {
                i11 |= 1 << ((i10 - i12) - 1);
            }
        }
        return i11;
    }

    public static b q() {
        if (f14909e == null) {
            b bVar = new b(0, false);
            bVar.f14912b = b.class.getSimpleName();
            bVar.f14913c = new LinkedBlockingDeque();
            RunnableC0054c runnableC0054c = new RunnableC0054c(bVar);
            bVar.f14914d = new ThreadPoolExecutor(1, 100, 15L, TimeUnit.SECONDS, new ArrayBlockingQueue(100), new RejectedExecutionHandlerC1059a(bVar));
            new Thread(runnableC0054c).start();
            f14909e = bVar;
        }
        return f14909e;
    }

    public static b v() {
        if (f14910f == null) {
            e eVar = new e(18);
            N6.a aVar = new N6.a();
            aVar.f4765a = 0;
            ExecutorService newCachedThreadPool = Executors.newCachedThreadPool(aVar);
            FlutterJNI flutterJNI = new FlutterJNI();
            T6.e eVar2 = new T6.e();
            eVar2.f6536a = false;
            eVar2.f6540e = flutterJNI;
            eVar2.f6541f = newCachedThreadPool;
            b bVar = new b(14, false);
            bVar.f14912b = eVar2;
            bVar.f14913c = eVar;
            bVar.f14914d = newCachedThreadPool;
            f14910f = bVar;
        }
        return f14910f;
    }

    public void A(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController;
        if (!((HashSet) this.f14912b).remove(mediaCodec) || (loudnessCodecController = (LoudnessCodecController) this.f14914d) == null) {
            return;
        }
        loudnessCodecController.removeMediaCodec(mediaCodec);
    }

    public void B(int i9) {
        LoudnessCodecController create;
        boolean addMediaCodec;
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) this.f14914d;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
            this.f14914d = null;
        }
        create = LoudnessCodecController.create(i9, B4.a.f437a, new i(this));
        this.f14914d = create;
        Iterator it = ((HashSet) this.f14912b).iterator();
        while (it.hasNext()) {
            addMediaCodec = create.addMediaCodec((MediaCodec) it.next());
            if (!addMediaCodec) {
                it.remove();
            }
        }
    }

    public void C(String str) {
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f14912b = str;
    }

    public void D(C.e eVar, int i9, int i10) {
        int i11 = eVar.f501Q;
        int i12 = eVar.f502R;
        eVar.f501Q = 0;
        eVar.f502R = 0;
        eVar.y(i9);
        eVar.v(i10);
        if (i11 < 0) {
            eVar.f501Q = 0;
        } else {
            eVar.f501Q = i11;
        }
        if (i12 < 0) {
            eVar.f502R = 0;
        } else {
            eVar.f502R = i12;
        }
        ((C.e) this.f14914d).E();
    }

    public void E(final long j9, final n nVar) {
        if (((P6.b) this.f14914d) != null) {
            Log.e("FLTFireBGExecutor", "Background isolate already started.");
            return;
        }
        final T6.e eVar = (T6.e) v().f14912b;
        final Handler handler = new Handler(Looper.getMainLooper());
        handler.post(new Runnable() { // from class: i7.a
            @Override // java.lang.Runnable
            public final void run() {
                p2.b bVar = p2.b.this;
                bVar.getClass();
                Context context = E2.e.f2049a;
                T6.e eVar2 = eVar;
                eVar2.d(context);
                Context context2 = E2.e.f2049a;
                z zVar = new z(bVar, eVar2, nVar, j9);
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    throw new IllegalStateException("ensureInitializationComplete must be called on the main thread");
                }
                if (eVar2.f6537b == null) {
                    throw new IllegalStateException("ensureInitializationComplete must be called after startInitialization");
                }
                boolean z8 = eVar2.f6536a;
                Handler handler2 = handler;
                if (z8) {
                    handler2.post(zVar);
                } else {
                    eVar2.f6541f.execute(new T6.b(eVar2, context2, handler2, zVar, 0));
                }
            }
        });
    }

    public b F(C0764g c0764g) {
        c z8 = c0764g.z();
        b bVar = this;
        while (z8 != null) {
            C0874l c0874l = (C0874l) bVar.f14914d;
            b bVar2 = new b(z8, bVar, c0874l.f13400a.containsKey(z8) ? (C0874l) c0874l.f13400a.get(z8) : new C0874l(), 27);
            c0764g = c0764g.C();
            z8 = c0764g.z();
            bVar = bVar2;
        }
        return bVar;
    }

    public void G() {
        b bVar = (b) this.f14913c;
        if (bVar != null) {
            C0874l c0874l = (C0874l) this.f14914d;
            boolean z8 = c0874l.f13401b == null && c0874l.f13400a.isEmpty();
            C0874l c0874l2 = (C0874l) bVar.f14914d;
            HashMap hashMap = c0874l2.f13400a;
            c cVar = (c) this.f14912b;
            boolean containsKey = hashMap.containsKey(cVar);
            HashMap hashMap2 = c0874l2.f13400a;
            if (z8 && containsKey) {
                hashMap2.remove(cVar);
                bVar.G();
            } else {
                if (z8 || containsKey) {
                    return;
                }
                hashMap2.put(cVar, c0874l);
                bVar.G();
            }
        }
    }

    @Override // x1.d
    public int a(long j9) {
        long[] jArr = (long[]) this.f14914d;
        int a2 = AbstractC1527v.a(jArr, j9, false);
        if (a2 < jArr.length) {
            return a2;
        }
        return -1;
    }

    @Override // x1.d
    public long b(int i9) {
        AbstractC1506a.c(i9 >= 0);
        long[] jArr = (long[]) this.f14914d;
        AbstractC1506a.c(i9 < jArr.length);
        return jArr[i9];
    }

    @Override // x1.d
    public List c(long j9) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i9 = 0;
        while (true) {
            List list = (List) this.f14912b;
            if (i9 >= list.size()) {
                break;
            }
            int i10 = i9 * 2;
            long[] jArr = (long[]) this.f14913c;
            if (jArr[i10] <= j9 && j9 < jArr[i10 + 1]) {
                G1.c cVar = (G1.c) list.get(i9);
                C1435b c1435b = cVar.f2399a;
                if (c1435b.f17407e == -3.4028235E38f) {
                    arrayList2.add(cVar);
                } else {
                    arrayList.add(c1435b);
                }
            }
            i9++;
        }
        Collections.sort(arrayList2, new F0.a(2));
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            C1435b c1435b2 = ((G1.c) arrayList2.get(i11)).f2399a;
            arrayList.add(new C1435b(c1435b2.f17403a, c1435b2.f17404b, c1435b2.f17405c, c1435b2.f17406d, (-1) - i11, 1, c1435b2.f17409g, c1435b2.f17410h, c1435b2.f17411i, c1435b2.f17414n, c1435b2.f17415o, c1435b2.f17412j, c1435b2.f17413k, c1435b2.l, c1435b2.m, c1435b2.f17416p, c1435b2.f17417q, c1435b2.f17418r));
        }
        return arrayList;
    }

    @Override // x1.d
    public int d() {
        return ((long[]) this.f14914d).length;
    }

    public void e(Runnable runnable) {
        Log.e((String) this.f14912b, runnable.getClass().getSimpleName());
        try {
            ((LinkedBlockingDeque) this.f14913c).put(runnable);
        } catch (InterruptedException e9) {
            e9.printStackTrace();
        }
    }

    public D4.p f() {
        n nVar;
        q qVar = (q) this.f14912b;
        if (qVar == null || (nVar = (n) this.f14913c) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (qVar.f1490b != ((P4.a) nVar.f1314b).f5316a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        j jVar = j.f1461p;
        j jVar2 = qVar.f1493e;
        if (jVar2 != jVar && ((Integer) this.f14914d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (jVar2 == jVar && ((Integer) this.f14914d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (jVar2 == jVar) {
            P4.a.a(new byte[0]);
        } else if (jVar2 == j.f1460o) {
            P4.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f14914d).intValue()).array());
        } else {
            if (jVar2 != j.f1459n) {
                throw new IllegalStateException("Unknown AesGcmParameters.Variant: " + ((q) this.f14912b).f1493e);
            }
            P4.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f14914d).intValue()).array());
        }
        return new D4.p();
    }

    public H4.a g() {
        n nVar;
        H4.c cVar = (H4.c) this.f14912b;
        if (cVar == null || (nVar = (n) this.f14913c) == null) {
            throw new IllegalArgumentException("Cannot build without parameters and/or key material");
        }
        if (cVar.f2846b != ((P4.a) nVar.f1314b).f5316a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        H4.b bVar = H4.b.f2844d;
        H4.b bVar2 = cVar.f2847c;
        if (bVar2 != bVar && ((Integer) this.f14914d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (bVar2 == bVar && ((Integer) this.f14914d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (bVar2 == bVar) {
            P4.a.a(new byte[0]);
        } else if (bVar2 == H4.b.f2843c) {
            P4.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f14914d).intValue()).array());
        } else {
            if (bVar2 != H4.b.f2842b) {
                throw new IllegalStateException("Unknown AesSivParameters.Variant: " + ((H4.c) this.f14912b).f2847c);
            }
            P4.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f14914d).intValue()).array());
        }
        return new H4.a();
    }

    @Override // w7.a
    public Object get() {
        switch (this.f14911a) {
            case 21:
                return new Y2.p(new Y7.b(18), new C0355g(17), (InterfaceC0653b) ((k) this.f14912b).get(), (e3.i) ((f1) this.f14913c).get(), (e3.j) ((B) this.f14914d).get());
            default:
                return new e3.c((Context) ((H0.c) this.f14912b).f2484a, (f3.d) ((w7.a) this.f14913c).get(), (C0680a) ((Y7.b) this.f14914d).get());
        }
    }

    public J4.a h() {
        n nVar;
        P4.a a2;
        J4.e eVar = (J4.e) this.f14912b;
        if (eVar == null || (nVar = (n) this.f14913c) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (eVar.f3801b != ((P4.a) nVar.f1314b).f5316a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        J4.d dVar = J4.d.f3791f;
        J4.d dVar2 = eVar.f3803d;
        if (dVar2 != dVar && ((Integer) this.f14914d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (dVar2 == dVar && ((Integer) this.f14914d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (dVar2 == dVar) {
            a2 = P4.a.a(new byte[0]);
        } else if (dVar2 == J4.d.f3790e || dVar2 == J4.d.f3789d) {
            a2 = P4.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f14914d).intValue()).array());
        } else {
            if (dVar2 != J4.d.f3788c) {
                throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: " + ((J4.e) this.f14912b).f3803d);
            }
            a2 = P4.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f14914d).intValue()).array());
        }
        return new J4.a((J4.e) this.f14912b, a2);
    }

    public J4.j i() {
        n nVar;
        P4.a a2;
        J4.k kVar = (J4.k) this.f14912b;
        if (kVar == null || (nVar = (n) this.f14913c) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (kVar.f3811b != ((P4.a) nVar.f1314b).f5316a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        J4.d dVar = J4.d.f3798o;
        J4.d dVar2 = kVar.f3813d;
        if (dVar2 != dVar && ((Integer) this.f14914d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (dVar2 == dVar && ((Integer) this.f14914d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (dVar2 == dVar) {
            a2 = P4.a.a(new byte[0]);
        } else if (dVar2 == J4.d.f3797n || dVar2 == J4.d.m) {
            a2 = P4.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f14914d).intValue()).array());
        } else {
            if (dVar2 != J4.d.l) {
                throw new IllegalStateException("Unknown HmacParameters.Variant: " + ((J4.k) this.f14912b).f3813d);
            }
            a2 = P4.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f14914d).intValue()).array());
        }
        return new J4.j((J4.k) this.f14912b, a2);
    }

    public Y2.i j() {
        String str = ((String) this.f14912b) == null ? " backendName" : StringUtils.EMPTY;
        if (((V2.d) this.f14914d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new Y2.i((String) this.f14912b, (byte[]) this.f14913c, (V2.d) this.f14914d);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public void k(s sVar, H h9) {
        int i9 = 0;
        while (true) {
            I[] iArr = (I[]) this.f14913c;
            if (i9 >= iArr.length) {
                return;
            }
            h9.a();
            h9.b();
            I w9 = sVar.w(h9.f2547d, 3);
            C1372o c1372o = (C1372o) ((List) this.f14912b).get(i9);
            String str = c1372o.f16970n;
            AbstractC1506a.b("Invalid closed caption MIME type provided: " + str, "application/cea-608".equals(str) || "application/cea-708".equals(str));
            String str2 = c1372o.f16959a;
            if (str2 == null) {
                h9.b();
                str2 = h9.f2548e;
            }
            C1371n c1371n = new C1371n();
            c1371n.f16920a = str2;
            c1371n.l = AbstractC1341D.n("video/mp2t");
            c1371n.m = AbstractC1341D.n(str);
            c1371n.f16924e = c1372o.f16963e;
            c1371n.f16923d = c1372o.f16962d;
            c1371n.f16915J = c1372o.f16954K;
            c1371n.f16933p = c1372o.f16973q;
            v.p(c1371n, w9);
            iArr[i9] = w9;
            i9++;
        }
    }

    public String l(int i9, StringBuilder sb) {
        String str = null;
        while (true) {
            h m = m(i9, str);
            String a2 = k6.j.a(m.f13709c);
            if (a2 != null) {
                sb.append(a2);
            }
            String valueOf = m.f13711e ? String.valueOf(m.f13710d) : null;
            int i10 = m.f240b;
            if (i9 == i10) {
                return sb.toString();
            }
            i9 = i10;
            str = valueOf;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:151:0x0220, code lost:
    
        if (r5 <= r6.f8176b) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0223, code lost:
    
        if (r3 >= r5) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0229, code lost:
    
        if (r6.d(r3) == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0245, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0248, code lost:
    
        r1.f1282b += 3;
        r1.f1283c = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0253, code lost:
    
        r3 = new D2.p(null, false, 11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0231, code lost:
    
        if (w(r1.f1282b) == false) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0233, code lost:
    
        r3 = r1.f1282b;
        r5 = r3 + 5;
        r6 = r6.f8176b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0239, code lost:
    
        if (r5 >= r6) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x023b, code lost:
    
        r1.f1282b = r3 + 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0242, code lost:
    
        r1.f1283c = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0240, code lost:
    
        r1.f1282b = r6;
     */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0307 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x033b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0349  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h m(int i9, String str) {
        boolean d4;
        boolean z8;
        D2.p pVar;
        boolean z9;
        k6.i iVar;
        D2.p pVar2;
        int o8;
        int o9;
        int o10;
        char c3;
        g gVar;
        g gVar2;
        int i10;
        int o11;
        int o12;
        char c9;
        g gVar3;
        g gVar4;
        StringBuilder sb = (StringBuilder) this.f14914d;
        sb.setLength(0);
        if (str != null) {
            sb.append(str);
        }
        D0.j jVar = (D0.j) this.f14913c;
        jVar.f1282b = i9;
        do {
            int i11 = jVar.f1282b;
            int i12 = jVar.f1283c;
            Z5.a aVar = (Z5.a) this.f14912b;
            int i13 = 16;
            if (i12 == 2) {
                while (true) {
                    int i14 = jVar.f1282b;
                    if (i14 + 5 <= aVar.f8176b && (((o11 = o(i14, 5, aVar)) >= 5 && o11 < 16) || (i14 + 6 <= aVar.f8176b && (o12 = o(i14, 6, aVar)) >= 16 && o12 < 63))) {
                        int i15 = jVar.f1282b;
                        int o13 = o(i15, 5, aVar);
                        if (o13 == 15) {
                            gVar4 = new g('$', i15 + 5);
                        } else {
                            if (o13 < 5 || o13 >= 15) {
                                int o14 = o(i15, 6, aVar);
                                if (o14 < 32 || o14 >= 58) {
                                    switch (o14) {
                                        case 58:
                                            c9 = '*';
                                            break;
                                        case 59:
                                            c9 = ',';
                                            break;
                                        case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                                            c9 = '-';
                                            break;
                                        case 61:
                                            c9 = '.';
                                            break;
                                        case 62:
                                            c9 = '/';
                                            break;
                                        default:
                                            throw new IllegalStateException("Decoding invalid alphanumeric value: ".concat(String.valueOf(o14)));
                                    }
                                    gVar3 = new g(c9, i15 + 6);
                                } else {
                                    gVar3 = new g((char) (o14 + 33), i15 + 6);
                                }
                            } else {
                                gVar3 = new g((char) (o13 + 43), i15 + 5);
                            }
                            gVar4 = gVar3;
                        }
                        int i16 = gVar4.f240b;
                        jVar.f1282b = i16;
                        char c10 = gVar4.f13708c;
                        if (c10 == '$') {
                            pVar = new D2.p(new h(i16, sb.toString()), true, 11);
                        } else {
                            sb.append(c10);
                        }
                    }
                }
                int i17 = jVar.f1282b;
                int i18 = i17 + 3;
                if (i18 <= aVar.f8176b) {
                    while (i17 < i18) {
                        if (!aVar.d(i17)) {
                            i17++;
                        }
                    }
                    jVar.f1282b += 3;
                    jVar.f1283c = 1;
                    pVar = new D2.p(null, false, 11);
                    z9 = pVar.f1424b;
                }
                if (w(jVar.f1282b)) {
                    int i19 = jVar.f1282b;
                    int i20 = i19 + 5;
                    int i21 = aVar.f8176b;
                    if (i20 < i21) {
                        jVar.f1282b = i19 + 5;
                    } else {
                        jVar.f1282b = i21;
                    }
                    jVar.f1283c = 3;
                }
                pVar = new D2.p(null, false, 11);
                z9 = pVar.f1424b;
            } else if (i12 == 3) {
                while (true) {
                    int i22 = jVar.f1282b;
                    if (i22 + 5 <= aVar.f8176b && (((o8 = o(i22, 5, aVar)) >= 5 && o8 < i13) || (i22 + 7 <= aVar.f8176b && (((o9 = o(i22, 7, aVar)) >= 64 && o9 < 116) || (i22 + 8 <= aVar.f8176b && (o10 = o(i22, 8, aVar)) >= 232 && o10 < 253))))) {
                        int i23 = jVar.f1282b;
                        int o15 = o(i23, 5, aVar);
                        if (o15 == 15) {
                            gVar2 = new g('$', i23 + 5);
                        } else {
                            if (o15 < 5 || o15 >= 15) {
                                int o16 = o(i23, 7, aVar);
                                if (o16 >= 64 && o16 < 90) {
                                    gVar = new g((char) (o16 + 1), i23 + 7);
                                } else if (o16 < 90 || o16 >= 116) {
                                    switch (o(i23, 8, aVar)) {
                                        case 232:
                                            c3 = '!';
                                            break;
                                        case 233:
                                            c3 = '\"';
                                            break;
                                        case 234:
                                            c3 = '%';
                                            break;
                                        case 235:
                                            c3 = '&';
                                            break;
                                        case 236:
                                            c3 = '\'';
                                            break;
                                        case 237:
                                            c3 = '(';
                                            break;
                                        case 238:
                                            c3 = ')';
                                            break;
                                        case 239:
                                            c3 = '*';
                                            break;
                                        case 240:
                                            c3 = '+';
                                            break;
                                        case 241:
                                            c3 = ',';
                                            break;
                                        case 242:
                                            c3 = '-';
                                            break;
                                        case 243:
                                            c3 = '.';
                                            break;
                                        case 244:
                                            c3 = '/';
                                            break;
                                        case 245:
                                            c3 = ':';
                                            break;
                                        case 246:
                                            c3 = ';';
                                            break;
                                        case 247:
                                            c3 = '<';
                                            break;
                                        case 248:
                                            c3 = '=';
                                            break;
                                        case 249:
                                            c3 = '>';
                                            break;
                                        case 250:
                                            c3 = '?';
                                            break;
                                        case 251:
                                            c3 = '_';
                                            break;
                                        case 252:
                                            c3 = ' ';
                                            break;
                                        default:
                                            throw V5.e.a();
                                    }
                                    gVar = new g(c3, i23 + 8);
                                } else {
                                    gVar = new g((char) (o16 + 7), i23 + 7);
                                }
                            } else {
                                gVar = new g((char) (o15 + 43), i23 + 5);
                            }
                            gVar2 = gVar;
                        }
                        int i24 = gVar2.f240b;
                        jVar.f1282b = i24;
                        char c11 = gVar2.f13708c;
                        if (c11 == '$') {
                            pVar2 = new D2.p(new h(i24, sb.toString()), true, 11);
                        } else {
                            sb.append(c11);
                            i13 = 16;
                        }
                    }
                }
                pVar = pVar2;
                z9 = pVar.f1424b;
            } else {
                while (true) {
                    int i25 = jVar.f1282b;
                    int i26 = i25 + 7;
                    int i27 = aVar.f8176b;
                    if (i26 > i27) {
                        if (i25 + 4 > i27) {
                            d4 = false;
                            if (d4) {
                                int i28 = jVar.f1282b;
                                int i29 = i28 + 7;
                                if (i29 > aVar.f8176b) {
                                    int o17 = o(i28, 4, aVar);
                                    iVar = o17 == 0 ? new k6.i(aVar.f8176b, 10, 10) : new k6.i(aVar.f8176b, o17 - 1, 10);
                                } else {
                                    int o18 = o(i28, 7, aVar) - 8;
                                    iVar = new k6.i(i29, o18 / 11, o18 % 11);
                                }
                                int i30 = iVar.f240b;
                                jVar.f1282b = i30;
                                int i31 = iVar.f13712c;
                                boolean z10 = i31 == 10;
                                int i32 = iVar.f13713d;
                                if (z10) {
                                    pVar = new D2.p(i32 == 10 ? new h(i30, sb.toString()) : new h(i30, sb.toString(), i32), true, 11);
                                } else {
                                    sb.append(i31);
                                    if (i32 == 10) {
                                        pVar = new D2.p(new h(jVar.f1282b, sb.toString()), true, 11);
                                    } else {
                                        sb.append(i32);
                                    }
                                }
                            } else {
                                int i33 = jVar.f1282b;
                                if (i33 + 1 <= aVar.f8176b) {
                                    for (int i34 = 0; i34 < 4; i34++) {
                                        int i35 = i34 + i33;
                                        if (i35 >= aVar.f8176b) {
                                            jVar.f1283c = 2;
                                            jVar.f1282b += 4;
                                        } else if (!aVar.d(i35)) {
                                        }
                                    }
                                    jVar.f1283c = 2;
                                    jVar.f1282b += 4;
                                }
                                z8 = false;
                                pVar = new D2.p(null, z8, 11);
                            }
                        }
                        d4 = true;
                        if (d4) {
                        }
                    } else {
                        int i36 = i25;
                        while (true) {
                            int i37 = i25 + 3;
                            if (i36 >= i37) {
                                d4 = aVar.d(i37);
                            } else if (!aVar.d(i36)) {
                                i36++;
                            }
                        }
                        d4 = true;
                        if (d4) {
                        }
                    }
                    i10 = jVar.f1282b;
                    if (i11 == i10 && !z9) {
                    }
                    h hVar = (h) pVar.f1425c;
                    return (hVar == null && hVar.f13711e) ? new h(i10, sb.toString(), hVar.f13710d) : new h(i10, sb.toString());
                }
                z8 = false;
                z9 = pVar.f1424b;
                i10 = jVar.f1282b;
                if (i11 == i10) {
                    h hVar2 = (h) pVar.f1425c;
                    if (hVar2 == null) {
                    }
                }
            }
            z8 = false;
            i10 = jVar.f1282b;
            if (i11 == i10) {
            }
        } while (!z9);
        h hVar22 = (h) pVar.f1425c;
        if (hVar22 == null) {
        }
    }

    public void n(Intent intent, CountDownLatch countDownLatch) {
        if (((P6.b) this.f14914d) == null) {
            Log.i("FLTFireBGExecutor", "A background message could not be handled in Dart as no onBackgroundMessage handler has been registered.");
            return;
        }
        c8.a aVar = countDownLatch != null ? new c8.a(countDownLatch, 2) : null;
        byte[] byteArrayExtra = intent.getByteArrayExtra("notification");
        if (byteArrayExtra == null) {
            Log.e("FLTFireBGExecutor", "RemoteMessage byte array not found in Intent.");
            return;
        }
        Parcel obtain = Parcel.obtain();
        try {
            obtain.unmarshall(byteArrayExtra, 0, byteArrayExtra.length);
            obtain.setDataPosition(0);
            HashMap t5 = P7.i.t(A.CREATOR.createFromParcel(obtain));
            r rVar = (r) this.f14913c;
            C0779a c0779a = new C0779a();
            c0779a.put("userCallbackHandle", Long.valueOf(E2.e.f2049a.getSharedPreferences("io.flutter.firebase.messaging.callback", 0).getLong("user_callback_handle", 0L)));
            c0779a.put("message", t5);
            rVar.a("MessagingBackground#onMessage", c0779a, aVar);
        } finally {
            obtain.recycle();
        }
    }

    @Override // Z6.p
    public void onMethodCall(o oVar, Z6.q qVar) {
        if (!oVar.f8214a.equals("MessagingBackground#initialized")) {
            ((Y6.i) qVar).b();
            return;
        }
        ((AtomicBoolean) this.f14912b).set(true);
        List list = FlutterFirebaseMessagingBackgroundService.f12865u;
        Log.i("FLTFireMsgService", "FlutterFirebaseMessagingBackgroundService started!");
        List list2 = FlutterFirebaseMessagingBackgroundService.f12865u;
        synchronized (list2) {
            try {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    FlutterFirebaseMessagingBackgroundService.f12866v.n((Intent) it.next(), null);
                }
                FlutterFirebaseMessagingBackgroundService.f12865u.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        ((Y6.i) qVar).c(Boolean.TRUE);
    }

    public void p(w wVar, boolean z8) {
        if (z8) {
            ((C0771n) wVar.f4274b).b(this, wVar.f4273a);
        }
        for (Object obj : ((C0874l) this.f14914d).f13400a.entrySet().toArray()) {
            Map.Entry entry = (Map.Entry) obj;
            new b((c) entry.getKey(), this, (C0874l) entry.getValue(), 27).p(wVar, true);
        }
    }

    public C0764g r() {
        c cVar = (c) this.f14912b;
        b bVar = (b) this.f14913c;
        if (bVar == null) {
            return cVar != null ? new C0764g(cVar) : C0764g.f12192d;
        }
        AbstractC0876n.c(cVar != null);
        return bVar.r().v(cVar);
    }

    public List s(byte[] bArr) {
        List list = (List) ((ConcurrentHashMap) this.f14912b).get(new m(bArr));
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public boolean t(KeyEvent keyEvent) {
        if (((HashSet) this.f14913c).remove(keyEvent)) {
            return false;
        }
        C[] cArr = (C[]) this.f14912b;
        if (cArr.length <= 0) {
            y(keyEvent);
            return true;
        }
        O6.B b9 = new O6.B(this, keyEvent);
        for (C c3 : cArr) {
            c3.F(keyEvent, new D2.p(b9));
        }
        return true;
    }

    public String toString() {
        switch (this.f14911a) {
            case 27:
                c cVar = (c) this.f14912b;
                StringBuilder l = h.e.l(StringUtils.EMPTY, cVar == null ? "<anon>" : cVar.f14664a, "\n");
                l.append(((C0874l) this.f14914d).a("\t"));
                return l.toString();
            default:
                return super.toString();
        }
    }

    public void u(Throwable th) {
        String str = th instanceof OutOfMemoryError ? "Firebase Database encountered an OutOfMemoryError. You may need to reduce the amount of data you are syncing to the client (e.g. by using queries or syncing a deeper path). See https://firebase.google.com/docs/database/ios/structure-data#best_practices_for_data_structure and https://firebase.google.com/docs/database/android/retrieve-data#filtering_data" : th instanceof NoClassDefFoundError ? "A symbol that the Firebase Database SDK depends on failed to load. This usually indicates that your project includes an incompatible version of another Firebase dependency. If updating your dependencies to the latest version does not resolve this issue, please file a report at https://github.com/firebase/firebase-android-sdk" : th instanceof b5.d ? StringUtils.EMPTY : "Uncaught exception in Firebase Database runloop (21.0.0). If you are not already on the latest version of the Firebase SDKs, try updating your dependencies. Should this problem persist, please file a report at https://github.com/firebase/firebase-android-sdk";
        ((s3.k) this.f14913c).z(str, th);
        new Handler(((Context) ((s3.k) this.f14914d).f16021b).getMainLooper()).post(new RunnableC0054c(18, str, th));
        ((C0864b) this.f14912b).shutdownNow();
    }

    public boolean w(int i9) {
        int i10;
        int i11 = i9 + 1;
        Z5.a aVar = (Z5.a) this.f14912b;
        if (i11 > aVar.f8176b) {
            return false;
        }
        for (int i12 = 0; i12 < 5 && (i10 = i12 + i9) < aVar.f8176b; i12++) {
            if (i12 == 2) {
                if (!aVar.d(i9 + 2)) {
                    return false;
                }
            } else if (aVar.d(i10)) {
                return false;
            }
        }
        return true;
    }

    public boolean x(f fVar, C.d dVar, boolean z8) {
        int[] iArr = dVar.f516c0;
        int i9 = iArr[0];
        D.b bVar = (D.b) this.f14913c;
        bVar.f1194a = i9;
        bVar.f1195b = iArr[1];
        bVar.f1196c = dVar.l();
        bVar.f1197d = dVar.i();
        bVar.f1202i = false;
        bVar.f1203j = z8;
        boolean z9 = bVar.f1194a == 3;
        boolean z10 = bVar.f1195b == 3;
        boolean z11 = z9 && dVar.f497L > 0.0f;
        boolean z12 = z10 && dVar.f497L > 0.0f;
        int[] iArr2 = dVar.l;
        if (z11 && iArr2[0] == 4) {
            bVar.f1194a = 1;
        }
        if (z12 && iArr2[1] == 4) {
            bVar.f1195b = 1;
        }
        fVar.d(dVar, bVar);
        dVar.y(bVar.f1198e);
        dVar.v(bVar.f1199f);
        dVar.f534w = bVar.f1201h;
        int i10 = bVar.f1200g;
        dVar.P = i10;
        dVar.f534w = i10 > 0;
        bVar.f1203j = false;
        return bVar.f1202i;
    }

    public void y(KeyEvent keyEvent) {
        InputConnection inputConnection;
        D d4 = (D) this.f14914d;
        if (d4 != null) {
            io.flutter.plugin.editing.i iVar = ((O6.v) d4).f5173z;
            boolean z8 = false;
            if (iVar.f12749b.isAcceptingText() && (inputConnection = iVar.f12757j) != null) {
                if (inputConnection instanceof io.flutter.plugin.editing.c) {
                    io.flutter.plugin.editing.c cVar = (io.flutter.plugin.editing.c) inputConnection;
                    if (keyEvent.getAction() == 0) {
                        if (keyEvent.getKeyCode() == 21) {
                            z8 = cVar.d(true, keyEvent.isShiftPressed());
                        } else if (keyEvent.getKeyCode() == 22) {
                            z8 = cVar.d(false, keyEvent.isShiftPressed());
                        } else if (keyEvent.getKeyCode() == 19) {
                            z8 = cVar.e(true, keyEvent.isShiftPressed());
                        } else if (keyEvent.getKeyCode() == 20) {
                            z8 = cVar.e(false, keyEvent.isShiftPressed());
                        } else {
                            if (keyEvent.getKeyCode() == 66 || keyEvent.getKeyCode() == 160) {
                                EditorInfo editorInfo = cVar.f12715e;
                                if ((editorInfo.inputType & 131072) == 0) {
                                    cVar.performEditorAction(editorInfo.imeOptions & 255);
                                    z8 = true;
                                }
                            }
                            io.flutter.plugin.editing.f fVar = cVar.f12714d;
                            int selectionStart = Selection.getSelectionStart(fVar);
                            int selectionEnd = Selection.getSelectionEnd(fVar);
                            int unicodeChar = keyEvent.getUnicodeChar();
                            if (selectionStart >= 0 && selectionEnd >= 0 && unicodeChar != 0) {
                                int min = Math.min(selectionStart, selectionEnd);
                                int max = Math.max(selectionStart, selectionEnd);
                                cVar.beginBatchEdit();
                                if (min != max) {
                                    fVar.delete(min, max);
                                }
                                fVar.insert(min, (CharSequence) String.valueOf((char) unicodeChar));
                                int i9 = min + 1;
                                cVar.setSelection(i9, i9);
                                cVar.endBatchEdit();
                                z8 = true;
                            }
                        }
                    }
                } else {
                    z8 = inputConnection.sendKeyEvent(keyEvent);
                }
            }
            if (z8) {
                return;
            }
            HashSet hashSet = (HashSet) this.f14913c;
            hashSet.add(keyEvent);
            ((O6.v) d4).getRootView().dispatchKeyEvent(keyEvent);
            if (hashSet.remove(keyEvent)) {
                Log.w("KeyboardManager", "A redispatched key event was consumed before reaching KeyboardManager");
            }
        }
    }

    public void z(Activity activity, C0432k c0432k) {
        kotlin.jvm.internal.k.f(activity, "activity");
        ReentrantLock reentrantLock = (ReentrantLock) this.f14913c;
        reentrantLock.lock();
        WeakHashMap weakHashMap = (WeakHashMap) this.f14914d;
        try {
            if (c0432k.equals((C0432k) weakHashMap.get(activity))) {
                return;
            }
            reentrantLock.unlock();
            Iterator it = ((l) ((Y6.f) this.f14912b).f8065b).f11534b.iterator();
            while (it.hasNext()) {
                e2.k kVar = (e2.k) it.next();
                if (kVar.f11528a.equals(activity)) {
                    kVar.f11530c = c0432k;
                    kVar.f11529b.accept(c0432k);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, int i9) {
        this.f14911a = i9;
        this.f14912b = obj;
        this.f14913c = obj2;
        this.f14914d = obj3;
    }

    public b(ArrayList arrayList) {
        this.f14911a = 7;
        this.f14912b = Collections.unmodifiableList(new ArrayList(arrayList));
        this.f14913c = new long[arrayList.size() * 2];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            G1.c cVar = (G1.c) arrayList.get(i9);
            int i10 = i9 * 2;
            long[] jArr = (long[]) this.f14913c;
            jArr[i10] = cVar.f2400b;
            jArr[i10 + 1] = cVar.f2401c;
        }
        long[] jArr2 = (long[]) this.f14913c;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f14914d = copyOf;
        Arrays.sort(copyOf);
    }

    public b(Z5.a aVar) {
        this.f14911a = 28;
        D0.j jVar = new D0.j(7);
        jVar.f1282b = 0;
        jVar.f1283c = 1;
        this.f14913c = jVar;
        this.f14914d = new StringBuilder();
        this.f14912b = aVar;
    }

    public b(int i9, List list) {
        ArrayList arrayList;
        this.f14911a = i9;
        switch (i9) {
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                String uuid = UUID.randomUUID().toString();
                kotlin.jvm.internal.k.e(uuid, "randomUUID().toString()");
                M7.f fVar = new M7.f(43, 128, 1);
                K7.d dVar = K7.e.f4116a;
                try {
                    int o8 = AbstractC1198l.o(fVar);
                    Iterable cVar = new M7.c('a', 'z');
                    M7.c cVar2 = new M7.c('A', 'Z');
                    if (cVar instanceof Collection) {
                        arrayList = y7.g.W((Collection) cVar, cVar2);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        y7.m.M(arrayList2, cVar);
                        y7.m.M(arrayList2, cVar2);
                        arrayList = arrayList2;
                    }
                    ArrayList V4 = y7.g.V(y7.g.V(y7.g.V(y7.g.V(y7.g.W(arrayList, new M7.c('0', '9')), '-'), '.'), '_'), '~');
                    ArrayList arrayList3 = new ArrayList(o8);
                    for (int i10 = 0; i10 < o8; i10++) {
                        K7.d dVar2 = K7.e.f4116a;
                        if (!V4.isEmpty()) {
                            int size = V4.size();
                            dVar2.getClass();
                            Character ch = (Character) V4.get(K7.e.f4117b.d().nextInt(size));
                            ch.getClass();
                            arrayList3.add(ch);
                        } else {
                            throw new NoSuchElementException("Collection is empty.");
                        }
                    }
                    String codeVerifier = y7.g.T(arrayList3, StringUtils.EMPTY, null, null, null, 62);
                    kotlin.jvm.internal.k.f(codeVerifier, "codeVerifier");
                    if ((uuid.length() == 0 ? false : !(uuid.indexOf(32, 0) >= 0)) && AbstractC1192f.k(codeVerifier)) {
                        HashSet hashSet = list != null ? new HashSet(list) : new HashSet();
                        hashSet.add("openid");
                        Set unmodifiableSet = Collections.unmodifiableSet(hashSet);
                        kotlin.jvm.internal.k.e(unmodifiableSet, "unmodifiableSet(permissions)");
                        this.f14913c = unmodifiableSet;
                        this.f14912b = uuid;
                        this.f14914d = codeVerifier;
                        return;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                } catch (IllegalArgumentException e9) {
                    throw new NoSuchElementException(e9.getMessage());
                }
            default:
                this.f14912b = list;
                this.f14913c = new I[list.size()];
                this.f14914d = new D2.n(new C0030x(this, 12));
                return;
        }
    }

    public b(int i9) {
        this.f14911a = i9;
        switch (i9) {
            case 22:
                this.f14912b = new ConcurrentLinkedQueue();
                break;
            case 26:
                this.f14912b = new AtomicBoolean(false);
                break;
            default:
                L0.j jVar = L0.j.f4183a;
                this.f14912b = new HashSet();
                this.f14913c = jVar;
                break;
        }
    }

    public b(s3.k kVar, s3.k kVar2) {
        this.f14911a = 23;
        this.f14914d = kVar;
        this.f14913c = kVar2;
        C0864b c0864b = new C0864b(this, new ThreadFactoryC0866d(this));
        this.f14912b = c0864b;
        c0864b.setKeepAliveTime(3L, TimeUnit.SECONDS);
    }

    public b(Runnable runnable) {
        this.f14911a = 18;
        this.f14913c = new CopyOnWriteArrayList();
        this.f14914d = new HashMap();
        this.f14912b = runnable;
    }

    public b(C.e eVar) {
        this.f14911a = 3;
        this.f14912b = new ArrayList();
        this.f14913c = new D.b();
        this.f14914d = eVar;
    }

    public b(D d4) {
        this.f14911a = 15;
        this.f14913c = new HashSet();
        this.f14914d = d4;
        O6.v vVar = (O6.v) d4;
        this.f14912b = new C[]{new O6.A(vVar.getBinaryMessenger()), new A0.l(new x(vVar.getBinaryMessenger()))};
        Z6.f binaryMessenger = vVar.getBinaryMessenger();
        L5.c cVar = new L5.c();
        new r(binaryMessenger, "flutter/keyboard", Z6.x.f8223b, null).b(new R2.C(cVar));
        cVar.f4340a = this;
    }

    public b(InterfaceC1408g[] interfaceC1408gArr) {
        this.f14911a = 5;
        E e9 = new E();
        C1411j c1411j = new C1411j();
        c1411j.f17272c = 1.0f;
        c1411j.f17273d = 1.0f;
        C1406e c1406e = C1406e.f17237e;
        c1411j.f17274e = c1406e;
        c1411j.f17275f = c1406e;
        c1411j.f17276g = c1406e;
        c1411j.f17277h = c1406e;
        ByteBuffer byteBuffer = InterfaceC1408g.f17242a;
        c1411j.f17280k = byteBuffer;
        c1411j.l = byteBuffer.asShortBuffer();
        c1411j.m = byteBuffer;
        c1411j.f17271b = -1;
        InterfaceC1408g[] interfaceC1408gArr2 = new InterfaceC1408g[interfaceC1408gArr.length + 2];
        this.f14912b = interfaceC1408gArr2;
        System.arraycopy(interfaceC1408gArr, 0, interfaceC1408gArr2, 0, interfaceC1408gArr.length);
        this.f14913c = e9;
        this.f14914d = c1411j;
        interfaceC1408gArr2[interfaceC1408gArr.length] = e9;
        interfaceC1408gArr2[interfaceC1408gArr.length + 1] = c1411j;
    }

    public b(Signature signature) {
        this.f14911a = 13;
        this.f14912b = signature;
        this.f14913c = null;
        this.f14914d = null;
    }

    public b(Cipher cipher) {
        this.f14911a = 13;
        this.f14913c = cipher;
        this.f14912b = null;
        this.f14914d = null;
    }

    public b(Mac mac) {
        this.f14911a = 13;
        this.f14914d = mac;
        this.f14913c = null;
        this.f14912b = null;
    }

    public b(ConcurrentHashMap concurrentHashMap, ArrayList arrayList, C4.l lVar, L4.a aVar, Class cls) {
        this.f14911a = 2;
        this.f14912b = concurrentHashMap;
        this.f14913c = lVar;
        this.f14914d = aVar;
    }

    public b(Y6.f fVar) {
        this.f14911a = 25;
        this.f14912b = fVar;
        this.f14913c = new ReentrantLock();
        this.f14914d = new WeakHashMap();
    }

    public b(URL url, X2.i iVar, String str) {
        this.f14911a = 19;
        this.f14913c = url;
        this.f14914d = iVar;
        this.f14912b = str;
    }

    public b(E0.A a2) {
        this.f14911a = 6;
        this.f14914d = a2;
        this.f14912b = new Handler(Looper.myLooper());
        this.f14913c = new E0.z(this);
    }
}
