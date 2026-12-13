package I;

import Q7.C0234m;
import Q7.Z;
import X4.AbstractC0315o;
import Y4.C0334l;
import Y4.C0336n;
import android.app.Application;
import android.content.Intent;
import android.graphics.Typeface;
import android.hardware.Camera;
import android.util.Log;
import android.view.View;
import b0.C0420d;
import b5.C0445b;
import c5.C0536e;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.firebase.auth.FirebaseAuth;
import de.mintware.barcode_scan.BarcodeScannerActivity;
import e5.RunnableC0683b;
import e7.C0689a;
import g5.C0764g;
import g5.C0770m;
import g5.C0771n;
import j5.C0870h;
import j5.C0875m;
import java.io.EOFException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import o2.C1029a;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.StringUtils;
import org.apache.tika.utils.XMLReaderUtils;

/* renamed from: I.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0054c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2929a;

    /* renamed from: b, reason: collision with root package name */
    public Object f2930b;

    /* renamed from: c, reason: collision with root package name */
    public Object f2931c;

    public /* synthetic */ RunnableC0054c() {
        this.f2929a = 9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004c, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004e, code lost:
    
        ((java.lang.Runnable) r10.f2930b).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x007a, code lost:
    
        r10.f2930b = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007c, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005d, code lost:
    
        a5.k.f8451f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.f2930b), (java.lang.Throwable) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0043, code lost:
    
        if (r1 == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a() {
        boolean z8 = false;
        boolean z9 = false;
        while (true) {
            try {
                synchronized (((a5.k) this.f2931c).f8453b) {
                    if (!z8) {
                        a5.k kVar = (a5.k) this.f2931c;
                        if (kVar.f8454c != 4) {
                            kVar.f8455d++;
                            kVar.f8454c = 4;
                            z8 = true;
                        }
                    }
                    Runnable runnable = (Runnable) ((a5.k) this.f2931c).f8453b.poll();
                    this.f2930b = runnable;
                    if (runnable == null) {
                        ((a5.k) this.f2931c).f8454c = 1;
                    }
                }
                if (!z9) {
                    return;
                }
            } finally {
                if (z9) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:52:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, java.util.Map] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        V7.i iVar;
        int i9 = 0;
        r2 = null;
        String str = null;
        switch (this.f2929a) {
            case 0:
                ((C0055d) this.f2930b).f2932a = this.f2931c;
                return;
            case 1:
                ((Application) this.f2931c).unregisterActivityLifecycleCallbacks((C0055d) this.f2930b);
                return;
            case 2:
                try {
                    Method method = AbstractC0056e.f2941d;
                    Object obj = this.f2930b;
                    Object obj2 = this.f2931c;
                    if (method != null) {
                        method.invoke(obj2, obj, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        AbstractC0056e.f2942e.invoke(obj2, obj, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e9) {
                    if (e9.getClass() == RuntimeException.class && e9.getMessage() != null && e9.getMessage().startsWith("Unable to stop")) {
                        throw e9;
                    }
                    return;
                } catch (Throwable th) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
                    return;
                }
            case 3:
                ((C0234m) this.f2931c).A((Z) this.f2930b);
                return;
            case 4:
                K.b bVar = (K.b) ((L5.c) this.f2930b).f4340a;
                if (bVar != null) {
                    bVar.i((Typeface) this.f2931c);
                    return;
                }
                return;
            case 5:
                ((R.f) this.f2930b).accept(this.f2931c);
                return;
            case 6:
                C0420d c0420d = ((SwipeDismissBehavior) this.f2931c).f10252a;
                if (c0420d == null || !c0420d.f()) {
                    return;
                }
                WeakHashMap weakHashMap = U.L.f6624a;
                ((View) this.f2930b).postOnAnimation(this);
                return;
            case 7:
                ((C0234m) this.f2930b).A((R7.e) this.f2931c);
                return;
            case 8:
                do {
                    try {
                        ((Runnable) this.f2930b).run();
                    } catch (Throwable th2) {
                        Q7.E.l(th2, z7.l.f18074a);
                    }
                    iVar = (V7.i) this.f2931c;
                    Runnable e10 = iVar.e();
                    if (e10 == null) {
                        return;
                    }
                    this.f2930b = e10;
                    i9++;
                } while (i9 < 16);
                X7.l lVar = iVar.f7131c;
                lVar.getClass();
                lVar.c(iVar, this);
                return;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                ((X4.x) this.f2930b).onVerificationFailed((Q4.j) this.f2931c);
                return;
            case 10:
                ((e7.T) this.f2930b).a((FirebaseAuth) this.f2931c);
                return;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                ((C0689a) this.f2930b).a((FirebaseAuth) this.f2931c);
                return;
            case 12:
                FirebaseAuth firebaseAuth = (FirebaseAuth) this.f2930b;
                Iterator it = firebaseAuth.f10924c.iterator();
                while (it.hasNext()) {
                    C0536e c0536e = (C0536e) it.next();
                    c0536e.f9841a.execute(new Z4.d(5, c0536e.f9842b, (G5.b) this.f2931c));
                }
                Iterator it2 = firebaseAuth.f10923b.iterator();
                while (it2.hasNext()) {
                    ((e7.T) it2.next()).a(firebaseAuth);
                }
                return;
            case 13:
                FirebaseAuth firebaseAuth2 = FirebaseAuth.getInstance(Q4.i.g((String) this.f2930b));
                AbstractC0315o abstractC0315o = firebaseAuth2.f10927f;
                if (abstractC0315o != null) {
                    Task i10 = firebaseAuth2.i(abstractC0315o, true);
                    C0334l.f7992f.e("Token refreshing started", new Object[0]);
                    i10.addOnFailureListener(new C0336n(this, i9));
                    return;
                }
                return;
            case 14:
                try {
                    a();
                    return;
                } catch (Error e11) {
                    synchronized (((a5.k) this.f2931c).f8453b) {
                        ((a5.k) this.f2931c).f8454c = 1;
                        throw e11;
                    }
                }
            case 15:
                R.a aVar = (R.a) this.f2931c;
                a8.a aVar2 = ((a8.b) aVar.f5626c).f8482a;
                Camera camera = (Camera) this.f2930b;
                aVar2.setupCameraPreview(camera != null ? new a8.e(camera, aVar.f5625b) : null);
                return;
            case 16:
                b5.m mVar = (b5.m) this.f2931c;
                C0771n c0771n = (C0771n) mVar.f9451b;
                C0764g c0764g = (C0764g) mVar.f9452c;
                C0875m c0875m = (C0875m) ((C0870h) this.f2930b).f13396b;
                e5.s sVar = c0771n.f12229c;
                ArrayList i11 = c0764g.i();
                g5.M m = new g5.M(c0771n, c0764g, c0875m);
                if (sVar.f11639h == e5.m.f11605e) {
                    sVar.m("oc", i11, null, m);
                } else {
                    sVar.m.add(new e5.n("oc", i11, null, m));
                }
                sVar.b();
                return;
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                b8.b bVar2 = (b8.b) this.f2931c;
                b8.a aVar3 = bVar2.f9476H;
                bVar2.f9476H = null;
                a8.d dVar = bVar2.f8470b;
                if (dVar != null) {
                    dVar.d();
                }
                if (aVar3 == null) {
                    return;
                }
                BarcodeScannerActivity barcodeScannerActivity = (BarcodeScannerActivity) aVar3;
                Intent intent = new Intent();
                barcodeScannerActivity.setRequestedOrientation(-1);
                G6.j q4 = G6.k.q();
                G6.e eVar = G6.e.unknown;
                V5.m mVar2 = (V5.m) this.f2930b;
                ?? r62 = BarcodeScannerActivity.f11489c;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it3 = r62.entrySet().iterator();
                while (true) {
                    boolean hasNext = it3.hasNext();
                    V5.a aVar4 = mVar2.f7091d;
                    if (!hasNext) {
                        G6.e eVar2 = (G6.e) y7.g.R(linkedHashMap.keySet());
                        if (eVar2 == null) {
                            eVar2 = eVar;
                        }
                        String obj3 = eVar2 == eVar ? aVar4.toString() : StringUtils.EMPTY;
                        q4.c();
                        G6.k.o((G6.k) q4.f11399b, eVar2);
                        q4.c();
                        G6.k.p((G6.k) q4.f11399b, obj3);
                        q4.c();
                        G6.k.n((G6.k) q4.f11399b, mVar2.f7088a);
                        G6.i iVar2 = G6.i.Barcode;
                        q4.c();
                        G6.k.m((G6.k) q4.f11399b, iVar2);
                        intent.putExtra("scan_result", ((G6.k) q4.a()).b());
                        barcodeScannerActivity.setResult(-1, intent);
                        barcodeScannerActivity.finish();
                        return;
                    }
                    Map.Entry entry = (Map.Entry) it3.next();
                    if (((V5.a) entry.getValue()) == aVar4) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            case 18:
                throw new RuntimeException((String) this.f2930b, (Throwable) this.f2931c);
            case 19:
                com.google.firebase.storage.C c3 = (com.google.firebase.storage.C) this.f2931c;
                String i12 = p8.a.i(c3.f10986q);
                String h9 = p8.a.h(c3.f10987r);
                Q4.i iVar3 = c3.l.f11047b.f11009a;
                iVar3.b();
                ((N5.f) this.f2930b).n(iVar3.f5448a, i12, h9);
                return;
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                e5.x xVar = (e5.x) ((b5.m) this.f2931c).f9452c;
                if (xVar.f11666c) {
                    return;
                }
                xVar.e();
                f5.b bVar3 = xVar.f11668e;
                String str2 = (String) this.f2930b;
                if (bVar3 != null) {
                    xVar.b(str2);
                    return;
                }
                if (str2.length() <= 6) {
                    try {
                        int parseInt = Integer.parseInt(str2);
                        if (parseInt > 0) {
                            xVar.d(parseInt);
                        }
                    } catch (NumberFormatException unused) {
                    }
                    if (str == null) {
                        xVar.b(str);
                        return;
                    }
                    return;
                }
                xVar.d(1);
                str = str2;
                if (str == null) {
                }
            case 21:
                p5.d dVar2 = (p5.d) this.f2930b;
                Throwable cause = dVar2.getCause();
                b5.m mVar3 = (b5.m) this.f2931c;
                if (cause == null || !(dVar2.getCause() instanceof EOFException)) {
                    ((e5.x) mVar3.f9452c).f11673j.t("WebSocket error.", dVar2, new Object[0]);
                } else {
                    ((e5.x) mVar3.f9452c).f11673j.t("WebSocket reached EOF.", null, new Object[0]);
                }
                e5.x.a((e5.x) mVar3.f9452c);
                return;
            case 22:
                ((f5.a) this.f2931c).f11996h = null;
                ((RunnableC0683b) this.f2930b).run();
                return;
            case 23:
                ((C0770m) this.f2930b).f12216b.n(null, true, (C0445b) this.f2931c);
                return;
            case 24:
                C0770m c0770m = (C0770m) this.f2930b;
                Y7.b bVar4 = c0770m.f12217c;
                l5.i a2 = l5.i.a(c0770m.f12215a);
                C0771n c0771n2 = (C0771n) this.f2931c;
                c0771n2.o(new g5.J(c0771n2, bVar4, a2));
                return;
            case 25:
                ((C0770m) this.f2930b).f12216b.n((b5.c) this.f2931c, false, null);
                return;
            case 26:
                TaskCompletionSource taskCompletionSource = ((C0875m) this.f2930b).f13402a;
                b5.c cVar = (b5.c) this.f2931c;
                if (cVar == null) {
                    taskCompletionSource.setResult(null);
                    return;
                }
                taskCompletionSource.setException(new b5.d("Firebase Database error: " + cVar.f9430b));
                return;
            case 27:
                Iterator it4 = ((ArrayList) this.f2930b).iterator();
                while (it4.hasNext()) {
                    l5.e eVar3 = (l5.e) it4.next();
                    l5.g gVar = (l5.g) this.f2931c;
                    if (((s3.k) gVar.f14179c).N()) {
                        ((s3.k) gVar.f14179c).t("Raising " + eVar3.toString(), null, new Object[0]);
                    }
                    eVar3.a();
                }
                return;
            case 28:
                C1029a c1029a = (C1029a) this.f2931c;
                c1029a.getClass();
                String str3 = (String) this.f2930b;
                if (str3 != null) {
                    Application application = c1029a.f14543b;
                    Y6.f fVar = new Y6.f(this, 21);
                    H1.E e12 = new H1.E();
                    e12.f2521d = str3;
                    e12.f2522e = null;
                    e12.f2520c = application;
                    e12.f2523f = fVar;
                    e12.f2519b = 1;
                    p2.b.q().e(new C6.c(e12, 23));
                    return;
                }
                return;
            default:
                while (true) {
                    try {
                        this.f2930b = (Runnable) ((LinkedBlockingDeque) ((p2.b) this.f2931c).f14913c).take();
                        synchronized (this) {
                            ((ThreadPoolExecutor) ((p2.b) this.f2931c).f14914d).execute((Runnable) this.f2930b);
                        }
                    } catch (InterruptedException e13) {
                        e13.printStackTrace();
                    }
                }
        }
    }

    public String toString() {
        switch (this.f2929a) {
            case 14:
                Runnable runnable = (Runnable) this.f2930b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i9 = ((a5.k) this.f2931c).f8454c;
                sb.append(i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE");
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ RunnableC0054c(int i9, Object obj, Object obj2) {
        this.f2929a = i9;
        this.f2930b = obj;
        this.f2931c = obj2;
    }

    public /* synthetic */ RunnableC0054c(int i9, Object obj, Object obj2, boolean z8) {
        this.f2929a = i9;
        this.f2931c = obj;
        this.f2930b = obj2;
    }

    public RunnableC0054c(C0334l c0334l, String str) {
        this.f2929a = 13;
        this.f2931c = c0334l;
        com.google.android.gms.common.internal.D.d(str);
        this.f2930b = str;
    }

    public RunnableC0054c(p2.b bVar) {
        this.f2929a = 29;
        this.f2931c = bVar;
        this.f2930b = null;
    }

    public RunnableC0054c(a5.k kVar) {
        this.f2929a = 14;
        this.f2931c = kVar;
    }

    public RunnableC0054c(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z8) {
        this.f2929a = 6;
        this.f2931c = swipeDismissBehavior;
        this.f2930b = view;
    }

    public RunnableC0054c(C0875m c0875m, b5.c cVar, b5.g gVar) {
        this.f2929a = 26;
        this.f2930b = c0875m;
        this.f2931c = cVar;
    }
}
