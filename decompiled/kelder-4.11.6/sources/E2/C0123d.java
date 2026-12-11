package E2;

import B.C0009c0;
import F2.C0139o;
import F2.C0140p;
import F2.C0141q;
import F2.O;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import h0.C1435f;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: E2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0123d implements Handler.Callback {

    /* renamed from: p, reason: collision with root package name */
    public static final Status f1330p = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);

    /* renamed from: q, reason: collision with root package name */
    public static final Status f1331q = new Status(4, "The user must be signed in to make this API call.", null, null);

    /* renamed from: r, reason: collision with root package name */
    public static final Object f1332r = new Object();

    /* renamed from: s, reason: collision with root package name */
    public static C0123d f1333s;

    /* renamed from: a, reason: collision with root package name */
    public long f1334a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1335b;

    /* renamed from: c, reason: collision with root package name */
    public C0141q f1336c;

    /* renamed from: d, reason: collision with root package name */
    public H2.e f1337d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f1338e;

    /* renamed from: f, reason: collision with root package name */
    public final C2.f f1339f;

    /* renamed from: g, reason: collision with root package name */
    public final C0009c0 f1340g;

    /* renamed from: h, reason: collision with root package name */
    public final AtomicInteger f1341h;

    /* renamed from: i, reason: collision with root package name */
    public final AtomicInteger f1342i;
    public final ConcurrentHashMap j;

    /* renamed from: k, reason: collision with root package name */
    public k f1343k;

    /* renamed from: l, reason: collision with root package name */
    public final C1435f f1344l;

    /* renamed from: m, reason: collision with root package name */
    public final C1435f f1345m;

    /* renamed from: n, reason: collision with root package name */
    public final R2.f f1346n;

    /* renamed from: o, reason: collision with root package name */
    public volatile boolean f1347o;

    public C0123d(Context context, Looper looper) {
        C2.f fVar = C2.f.f819e;
        this.f1334a = 10000L;
        this.f1335b = false;
        this.f1341h = new AtomicInteger(1);
        this.f1342i = new AtomicInteger(0);
        this.j = new ConcurrentHashMap(5, 0.75f, 1);
        this.f1343k = null;
        this.f1344l = new C1435f(0);
        this.f1345m = new C1435f(0);
        this.f1347o = true;
        this.f1338e = context;
        R2.f fVar2 = new R2.f(looper, this);
        Looper.getMainLooper();
        this.f1346n = fVar2;
        this.f1339f = fVar;
        this.f1340g = new C0009c0(21);
        PackageManager packageManager = context.getPackageManager();
        if (L2.d.f2340f == null) {
            L2.d.f2340f = Boolean.valueOf(L2.d.d() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (L2.d.f2340f.booleanValue()) {
            this.f1347o = false;
        }
        fVar2.sendMessage(fVar2.obtainMessage(6));
    }

    public static Status c(C0120a c0120a, C2.b bVar) {
        String str = (String) c0120a.f1322b.f193U;
        String valueOf = String.valueOf(bVar);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), bVar.f808U, bVar);
    }

    public static C0123d d(Context context) {
        C0123d c0123d;
        HandlerThread handlerThread;
        synchronized (f1332r) {
            if (f1333s == null) {
                synchronized (O.f1519g) {
                    try {
                        handlerThread = O.f1521i;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            O.f1521i = handlerThread2;
                            handlerThread2.start();
                            handlerThread = O.f1521i;
                        }
                    } finally {
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = C2.f.f818d;
                f1333s = new C0123d(applicationContext, looper);
            }
            c0123d = f1333s;
        }
        return c0123d;
    }

    public final n a(D2.g gVar) {
        ConcurrentHashMap concurrentHashMap = this.j;
        C0120a c0120a = gVar.f1205f;
        n nVar = (n) concurrentHashMap.get(c0120a);
        if (nVar == null) {
            nVar = new n(this, gVar);
            concurrentHashMap.put(c0120a, nVar);
        }
        if (nVar.f1366d.b()) {
            this.f1345m.add(c0120a);
        }
        nVar.r();
        return nVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(k3.C1498k r9, int r10, D2.g r11) {
        /*
            r8 = this;
            if (r10 == 0) goto L77
            E2.a r3 = r11.f1205f
            boolean r11 = r8.f()
            if (r11 != 0) goto Lb
            goto L47
        Lb:
            F2.o r11 = F2.C0139o.b()
            java.lang.Object r11 = r11.f1596a
            F2.p r11 = (F2.C0140p) r11
            r0 = 1
            if (r11 == 0) goto L4a
            boolean r1 = r11.f1598T
            if (r1 == 0) goto L47
            java.util.concurrent.ConcurrentHashMap r1 = r8.j
            java.lang.Object r1 = r1.get(r3)
            E2.n r1 = (E2.n) r1
            if (r1 == 0) goto L44
            D2.c r2 = r1.f1366d
            boolean r4 = r2 instanceof F2.AbstractC0129e
            if (r4 == 0) goto L47
            F2.e r2 = (F2.AbstractC0129e) r2
            F2.K r4 = r2.f1554w
            if (r4 == 0) goto L44
            boolean r4 = r2.s()
            if (r4 != 0) goto L44
            F2.g r11 = E2.s.a(r1, r2, r10)
            if (r11 == 0) goto L47
            int r2 = r1.f1375n
            int r2 = r2 + r0
            r1.f1375n = r2
            boolean r0 = r11.f1560U
            goto L4a
        L44:
            boolean r0 = r11.f1599U
            goto L4a
        L47:
            r10 = 0
            r1 = r8
            goto L64
        L4a:
            E2.s r11 = new E2.s
            r1 = 0
            if (r0 == 0) goto L55
            long r4 = java.lang.System.currentTimeMillis()
            goto L56
        L55:
            r4 = r1
        L56:
            if (r0 == 0) goto L5c
            long r1 = android.os.SystemClock.elapsedRealtime()
        L5c:
            r0 = r11
            r6 = r1
            r1 = r8
            r2 = r10
            r0.<init>(r1, r2, r3, r4, r6)
            r10 = r0
        L64:
            if (r10 == 0) goto L78
            k3.q r9 = r9.f10495a
            R2.f r11 = r1.f1346n
            java.util.Objects.requireNonNull(r11)
            G.a r0 = new G.a
            r2 = 1
            r0.<init>(r11, r2)
            r9.b(r0, r10)
            return
        L77:
            r1 = r8
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: E2.C0123d.b(k3.k, int, D2.g):void");
    }

    public final void e(k kVar) {
        synchronized (f1332r) {
            try {
                if (this.f1343k != kVar) {
                    this.f1343k = kVar;
                    this.f1344l.clear();
                }
                this.f1344l.addAll(kVar.f1359X);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean f() {
        int i5;
        if (this.f1335b) {
            return false;
        }
        C0140p c0140p = (C0140p) C0139o.b().f1596a;
        if (c0140p != null && !c0140p.f1598T) {
            return false;
        }
        SparseIntArray sparseIntArray = (SparseIntArray) this.f1340g.f192T;
        synchronized (sparseIntArray) {
            i5 = sparseIntArray.get(203400000, -1);
        }
        return i5 == -1 || i5 == 0;
    }

    public final boolean g(C2.b bVar, int i5) {
        C2.f fVar = this.f1339f;
        fVar.getClass();
        Context context = this.f1338e;
        if (!N2.a.a(context)) {
            int i6 = bVar.f807T;
            PendingIntent pendingIntent = bVar.f808U;
            if (!((i6 == 0 || pendingIntent == null) ? false : true)) {
                pendingIntent = null;
                Intent b2 = fVar.b(i6, context, null);
                if (b2 != null) {
                    pendingIntent = PendingIntent.getActivity(context, 0, b2, 201326592);
                }
            }
            if (pendingIntent != null) {
                int i7 = GoogleApiActivity.f6714T;
                Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", pendingIntent);
                intent.putExtra("failing_client_id", i5);
                intent.putExtra("notify_manager", true);
                fVar.g(context, i6, PendingIntent.getActivity(context, 0, intent, R2.e.f2998a | 134217728));
                fVar.h(context, bVar, false);
                return true;
            }
        }
        return false;
    }

    public final void h(C2.b bVar, int i5) {
        if (g(bVar, i5)) {
            return;
        }
        R2.f fVar = this.f1346n;
        fVar.sendMessage(fVar.obtainMessage(5, i5, 0, bVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cd  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleMessage(android.os.Message r17) {
        /*
            Method dump skipped, instructions count: 1190
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: E2.C0123d.handleMessage(android.os.Message):boolean");
    }
}
