package Z4;

import H1.E;
import I.RunnableC0054c;
import a5.ThreadFactoryC0362a;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Process;
import android.os.StrictMode;
import android.print.PrintJob;
import android.util.Pair;
import b5.C0445b;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.storage.t;
import e7.C0692d;
import f.v;
import g5.G;
import h2.C0779a;
import io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService;
import j7.C0879a;
import j7.C0880b;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import k.ExecutorC0901k;
import l0.AbstractActivityC0918A;
import l0.C0925H;
import n7.C1011b;
import o2.C1029a;
import org.apache.tika.embedder.ExternalEmbedder;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.parser.external.ExternalParser;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.pipes.async.AsyncProcessor;
import org.apache.tika.pipes.pipesiterator.TotalCounter;
import org.apache.tika.utils.XMLReaderUtils;
import p7.C1073K;
import q.C1124m;
import q2.B;
import q2.C;
import q2.C1156a;
import q2.C1157b;
import q2.C1159d;
import q2.EnumC1160e;
import q2.w;
import r2.AbstractC1194h;
import r2.AbstractC1195i;
import r2.C1188b;
import r2.C1191e;
import r2.C1196j;
import r2.C1204r;
import w6.AbstractC1422b;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8133a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8134b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8135c;

    public /* synthetic */ d(int i9, Object obj, Object obj2) {
        this.f8133a = i9;
        this.f8134b = obj;
        this.f8135c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01f5 A[Catch: all -> 0x01b8, TryCatch #11 {all -> 0x01b8, blocks: (B:76:0x0160, B:79:0x016c, B:82:0x0171, B:86:0x0180, B:91:0x01bc, B:93:0x01c0, B:94:0x01c2, B:97:0x01d4, B:100:0x01e0, B:103:0x01ec, B:105:0x01f5, B:108:0x0208, B:109:0x020a, B:111:0x0203, B:112:0x01e9, B:113:0x01dd, B:114:0x01d1, B:116:0x019a, B:118:0x019e), top: B:75:0x0160 }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0208 A[Catch: all -> 0x01b8, TryCatch #11 {all -> 0x01b8, blocks: (B:76:0x0160, B:79:0x016c, B:82:0x0171, B:86:0x0180, B:91:0x01bc, B:93:0x01c0, B:94:0x01c2, B:97:0x01d4, B:100:0x01e0, B:103:0x01ec, B:105:0x01f5, B:108:0x0208, B:109:0x020a, B:111:0x0203, B:112:0x01e9, B:113:0x01dd, B:114:0x01d1, B:116:0x019a, B:118:0x019e), top: B:75:0x0160 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0203 A[Catch: all -> 0x01b8, TryCatch #11 {all -> 0x01b8, blocks: (B:76:0x0160, B:79:0x016c, B:82:0x0171, B:86:0x0180, B:91:0x01bc, B:93:0x01c0, B:94:0x01c2, B:97:0x01d4, B:100:0x01e0, B:103:0x01ec, B:105:0x01f5, B:108:0x0208, B:109:0x020a, B:111:0x0203, B:112:0x01e9, B:113:0x01dd, B:114:0x01d1, B:116:0x019a, B:118:0x019e), top: B:75:0x0160 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01e9 A[Catch: all -> 0x01b8, TryCatch #11 {all -> 0x01b8, blocks: (B:76:0x0160, B:79:0x016c, B:82:0x0171, B:86:0x0180, B:91:0x01bc, B:93:0x01c0, B:94:0x01c2, B:97:0x01d4, B:100:0x01e0, B:103:0x01ec, B:105:0x01f5, B:108:0x0208, B:109:0x020a, B:111:0x0203, B:112:0x01e9, B:113:0x01dd, B:114:0x01d1, B:116:0x019a, B:118:0x019e), top: B:75:0x0160 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01dd A[Catch: all -> 0x01b8, TryCatch #11 {all -> 0x01b8, blocks: (B:76:0x0160, B:79:0x016c, B:82:0x0171, B:86:0x0180, B:91:0x01bc, B:93:0x01c0, B:94:0x01c2, B:97:0x01d4, B:100:0x01e0, B:103:0x01ec, B:105:0x01f5, B:108:0x0208, B:109:0x020a, B:111:0x0203, B:112:0x01e9, B:113:0x01dd, B:114:0x01d1, B:116:0x019a, B:118:0x019e), top: B:75:0x0160 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01d1 A[Catch: all -> 0x01b8, TryCatch #11 {all -> 0x01b8, blocks: (B:76:0x0160, B:79:0x016c, B:82:0x0171, B:86:0x0180, B:91:0x01bc, B:93:0x01c0, B:94:0x01c2, B:97:0x01d4, B:100:0x01e0, B:103:0x01ec, B:105:0x01f5, B:108:0x0208, B:109:0x020a, B:111:0x0203, B:112:0x01e9, B:113:0x01dd, B:114:0x01d1, B:116:0x019a, B:118:0x019e), top: B:75:0x0160 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01c0 A[Catch: all -> 0x01b8, TryCatch #11 {all -> 0x01b8, blocks: (B:76:0x0160, B:79:0x016c, B:82:0x0171, B:86:0x0180, B:91:0x01bc, B:93:0x01c0, B:94:0x01c2, B:97:0x01d4, B:100:0x01e0, B:103:0x01ec, B:105:0x01f5, B:108:0x0208, B:109:0x020a, B:111:0x0203, B:112:0x01e9, B:113:0x01dd, B:114:0x01d1, B:116:0x019a, B:118:0x019e), top: B:75:0x0160 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        AtomicBoolean atomicBoolean;
        Date date;
        boolean z8 = false;
        switch (this.f8133a) {
            case 0:
                m mVar = (m) this.f8134b;
                B5.b bVar = (B5.b) this.f8135c;
                synchronized (mVar) {
                    try {
                        if (mVar.f8159b == null) {
                            mVar.f8158a.add(bVar);
                        } else {
                            mVar.f8159b.add(bVar.get());
                        }
                    } finally {
                    }
                }
                return;
            case 1:
                ThreadFactoryC0362a threadFactoryC0362a = (ThreadFactoryC0362a) this.f8134b;
                Process.setThreadPriority(threadFactoryC0362a.f8422c);
                StrictMode.ThreadPolicy threadPolicy = threadFactoryC0362a.f8423d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                ((Runnable) this.f8135c).run();
                return;
            case 2:
                Callable callable = (Callable) this.f8134b;
                Y6.f fVar = (Y6.f) this.f8135c;
                try {
                    Object call = callable.call();
                    a5.i iVar = (a5.i) fVar.f8065b;
                    iVar.getClass();
                    if (call == null) {
                        call = z.h.f17896t;
                    }
                    if (z.h.f17895f.g(iVar, null, call)) {
                        z.h.c(iVar);
                        return;
                    }
                    return;
                } catch (Exception e9) {
                    fVar.x(e9);
                    return;
                }
            case 3:
                Runnable runnable = (Runnable) this.f8135c;
                a5.j jVar = (a5.j) this.f8134b;
                Semaphore semaphore = jVar.f8449b;
                try {
                    runnable.run();
                    return;
                } finally {
                    semaphore.release();
                    jVar.a();
                }
            case 4:
                ((G) this.f8134b).a(((U4.a) this.f8135c).f6787a);
                return;
            case 5:
                ((G) this.f8134b).a(((G5.b) this.f8135c).f2444a);
                return;
            case 6:
                c8.f fVar2 = (c8.f) this.f8134b;
                PrintJob printJob = fVar2.f9872c;
                int state = printJob == null ? 6 : printJob.getInfo().getState();
                boolean[] zArr = (boolean[]) this.f8135c;
                b5.m mVar2 = fVar2.f9871b;
                if (state == 5) {
                    mVar2.R(fVar2, true, null);
                    zArr[0] = false;
                    return;
                } else if (state == 7) {
                    mVar2.R(fVar2, false, null);
                    zArr[0] = false;
                    return;
                } else {
                    if (state == 6) {
                        mVar2.R(fVar2, false, "Unable to print");
                        zArr[0] = false;
                        return;
                    }
                    return;
                }
            case 7:
                c8.f fVar3 = (c8.f) this.f8134b;
                PrintJob printJob2 = fVar3.f9872c;
                fVar3.f9871b.R(fVar3, printJob2 != null && printJob2.isCompleted(), ((Exception) this.f8135c).getMessage());
                return;
            case 8:
                E e10 = (E) this.f8134b;
                Object obj = this.f8135c;
                e10.getClass();
                D.g(obj);
                synchronized (((t) e10.f2522e).f11062a) {
                    ((HashMap) e10.f2521d).remove(obj);
                    ((ConcurrentLinkedQueue) e10.f2520c).remove(obj);
                    M5.c.f4385c.a(obj);
                }
                return;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                int i9 = JobInfoSchedulerService.f9907a;
                ((JobInfoSchedulerService) this.f8134b).jobFinished((JobParameters) this.f8135c, false);
                return;
            case 10:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f8135c;
                HashMap hashMap = C0692d.f11775v;
                C0692d c0692d = (C0692d) this.f8134b;
                c0692d.getClass();
                try {
                    c0692d.c();
                    C0692d.f11775v.clear();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Exception e11) {
                    taskCompletionSource.setException(e11);
                    return;
                }
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) this.f8134b;
                abstractActivityC0918A.f2946a.a(new f.e((v) this.f8135c, abstractActivityC0918A));
                return;
            case 12:
                String str = (String) this.f8134b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.f8135c;
                HashMap hashMap2 = f7.d.f12017c;
                try {
                    try {
                        Q4.i.g(str).c();
                    } catch (IllegalStateException unused) {
                    }
                    taskCompletionSource2.setResult(null);
                    return;
                } catch (Exception e12) {
                    taskCompletionSource2.setException(e12);
                    return;
                }
            case 13:
                ((TaskCompletionSource) this.f8134b).trySetResult((C0445b) this.f8135c);
                return;
            case 14:
                TaskCompletionSource taskCompletionSource3 = (TaskCompletionSource) this.f8135c;
                HashMap hashMap3 = g7.d.f12297e;
                g7.d dVar = (g7.d) this.f8134b;
                dVar.getClass();
                try {
                    dVar.a();
                    taskCompletionSource3.setResult(null);
                    return;
                } catch (Exception e13) {
                    taskCompletionSource3.setException(e13);
                    return;
                }
            case 15:
                b5.m mVar3 = (b5.m) this.f8134b;
                ((Z6.r) mVar3.f9452c).a("FirebaseDatabase#callTransactionHandler", (HashMap) this.f8135c, new c8.a(mVar3, 1));
                return;
            case 16:
                TaskCompletionSource taskCompletionSource4 = (TaskCompletionSource) this.f8135c;
                ((h7.b) this.f8134b).getClass();
                try {
                    taskCompletionSource4.setResult(new C0779a());
                    return;
                } catch (Exception e14) {
                    taskCompletionSource4.setException(e14);
                    return;
                }
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                FlutterFirebaseMessagingBackgroundService.f12866v.n((Intent) this.f8134b, (CountDownLatch) this.f8135c);
                return;
            case 18:
                HashMap hashMap4 = C0879a.f13419c;
                C0879a c0879a = (C0879a) this.f8134b;
                c0879a.getClass();
                C0880b.a();
                ((TaskCompletionSource) this.f8135c).setResult(null);
                c0879a.h();
                return;
            case 19:
                Runnable runnable2 = (Runnable) this.f8135c;
                ExecutorC0901k executorC0901k = (ExecutorC0901k) this.f8134b;
                executorC0901k.getClass();
                try {
                    runnable2.run();
                    return;
                } finally {
                    executorC0901k.a();
                }
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                ExternalEmbedder.lambda$multiThreadedStreamCopy$0((InputStream) this.f8134b, (OutputStream) this.f8135c);
                return;
            case 21:
                ((C0925H) this.f8135c).a(((C1011b) this.f8134b).f14394y);
                return;
            case 22:
                C1029a c1029a = (C1029a) this.f8134b;
                HashMap hashMap5 = (HashMap) this.f8135c;
                if (hashMap5.isEmpty()) {
                    AbstractC1422b.b("BluetoothPrintPlusPlugin", 4, "invokeMethodUIThread: tried to call method on closed channel: ScanResult");
                    return;
                } else {
                    c1029a.f14548t.a("ScanResult", hashMap5, null);
                    return;
                }
            case 23:
                ((C1029a) ((RunnableC0054c) ((Y6.f) this.f8134b).f8065b).f2931c).f14548t.a("ReceivedData", (byte[]) this.f8135c, null);
                return;
            case 24:
                ExternalParser.lambda$sendInput$1((Process) this.f8134b, (InputStream) this.f8135c);
                return;
            case 25:
                ((AsyncProcessor) this.f8134b).lambda$startCounter$1((TotalCounter) this.f8135c);
                return;
            case 26:
                ArrayList arrayList = (ArrayList) this.f8134b;
                B requests = (B) this.f8135c;
                kotlin.jvm.internal.k.f(requests, "$requests");
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    w wVar = (w) pair.first;
                    Object obj2 = pair.second;
                    kotlin.jvm.internal.k.e(obj2, "pair.second");
                    wVar.a((C) obj2);
                }
                Iterator it2 = requests.f15441d.iterator();
                while (it2.hasNext()) {
                    C1157b c1157b = (C1157b) it2.next();
                    C1156a c1156a = c1157b.f15491b;
                    J5.v vVar = c1157b.f15490a;
                    AtomicBoolean atomicBoolean2 = c1157b.f15492c;
                    Collection collection = c1157b.f15493d;
                    Collection collection2 = c1157b.f15494e;
                    Collection collection3 = c1157b.f15495f;
                    C1159d this$0 = c1157b.f15496g;
                    kotlin.jvm.internal.k.f(this$0, "this$0");
                    AtomicBoolean atomicBoolean3 = this$0.f15502d;
                    String str2 = (String) vVar.f3957d;
                    int i10 = vVar.f3954a;
                    Long l = (Long) vVar.f3956c;
                    String str3 = (String) vVar.f3958e;
                    try {
                        C1124m c1124m = C1159d.f15497f;
                        if (c1124m.n().f15501c != null) {
                            try {
                                C1156a c1156a2 = c1124m.n().f15501c;
                                if ((c1156a2 != null ? c1156a2.f15487v : null) == c1156a.f15487v && (atomicBoolean2.get() || str2 != null || i10 != 0)) {
                                    Date date2 = c1156a.f15479a;
                                    if (vVar.f3954a != 0) {
                                        atomicBoolean = atomicBoolean2;
                                        date2 = new Date(vVar.f3954a * 1000);
                                    } else {
                                        atomicBoolean = atomicBoolean2;
                                        if (vVar.f3955b != 0) {
                                            date = new Date((vVar.f3955b * 1000) + new Date().getTime());
                                            if (str2 == null) {
                                                str2 = c1156a.f15483e;
                                            }
                                            String str4 = str2;
                                            String str5 = c1156a.f15486u;
                                            String str6 = c1156a.f15487v;
                                            if (!atomicBoolean.get()) {
                                                collection = c1156a.f15480b;
                                            }
                                            Collection collection4 = collection;
                                            if (!atomicBoolean.get()) {
                                                collection2 = c1156a.f15481c;
                                            }
                                            Collection collection5 = collection2;
                                            if (!atomicBoolean.get()) {
                                                collection3 = c1156a.f15482d;
                                            }
                                            Collection collection6 = collection3;
                                            EnumC1160e enumC1160e = c1156a.f15484f;
                                            Date date3 = new Date();
                                            Date date4 = l == null ? new Date(l.longValue() * 1000) : c1156a.f15488w;
                                            if (str3 == null) {
                                                str3 = c1156a.f15489x;
                                            }
                                            c1124m.n().c(new C1156a(str4, str5, str6, collection4, collection5, collection6, enumC1160e, date, date3, date4, str3), true);
                                            z8 = false;
                                        }
                                    }
                                    date = date2;
                                    if (str2 == null) {
                                    }
                                    String str42 = str2;
                                    String str52 = c1156a.f15486u;
                                    String str62 = c1156a.f15487v;
                                    if (!atomicBoolean.get()) {
                                    }
                                    Collection collection42 = collection;
                                    if (!atomicBoolean.get()) {
                                    }
                                    Collection collection52 = collection2;
                                    if (!atomicBoolean.get()) {
                                    }
                                    Collection collection62 = collection3;
                                    EnumC1160e enumC1160e2 = c1156a.f15484f;
                                    Date date32 = new Date();
                                    Date date42 = l == null ? new Date(l.longValue() * 1000) : c1156a.f15488w;
                                    if (str3 == null) {
                                    }
                                    c1124m.n().c(new C1156a(str42, str52, str62, collection42, collection52, collection62, enumC1160e2, date, date32, date42, str3), true);
                                    z8 = false;
                                }
                            } catch (Throwable th) {
                                th = th;
                                z8 = false;
                                atomicBoolean3.set(z8);
                                throw th;
                            }
                        }
                        atomicBoolean3.set(z8);
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                return;
            case 27:
                C1188b accessTokenAppId = (C1188b) this.f8134b;
                C1191e c1191e = (C1191e) this.f8135c;
                if (O2.a.b(AbstractC1194h.class)) {
                    return;
                }
                try {
                    kotlin.jvm.internal.k.f(accessTokenAppId, "$accessTokenAppId");
                    P6.c cVar = AbstractC1194h.f15686a;
                    synchronized (cVar) {
                        C1204r d4 = cVar.d(accessTokenAppId);
                        if (d4 != null) {
                            d4.a(c1191e);
                        }
                    }
                    String str7 = C1196j.f15690c;
                    if (C1073K.o() != 2 && AbstractC1194h.f15686a.c() > 100) {
                        AbstractC1194h.d(5);
                        return;
                    } else {
                        if (AbstractC1194h.f15688c == null) {
                            AbstractC1194h.f15688c = AbstractC1194h.f15687b.schedule(AbstractC1194h.f15689d, 15L, TimeUnit.SECONDS);
                            return;
                        }
                        return;
                    }
                } catch (Throwable th3) {
                    O2.a.a(th3, AbstractC1194h.class);
                    return;
                }
            case 28:
                C1188b c1188b = (C1188b) this.f8134b;
                C1204r c1204r = (C1204r) this.f8135c;
                if (O2.a.b(AbstractC1194h.class)) {
                    return;
                }
                try {
                    AbstractC1195i.q(c1188b, c1204r);
                    return;
                } catch (Throwable th4) {
                    O2.a.a(th4, AbstractC1194h.class);
                    return;
                }
            default:
                Context context = (Context) this.f8134b;
                C1196j c1196j = (C1196j) this.f8135c;
                Bundle bundle = new Bundle();
                String[] strArr = {"com.facebook.core.Core", "com.facebook.login.Login", "com.facebook.share.Share", "com.facebook.places.Places", "com.facebook.messenger.Messenger", "com.facebook.applinks.AppLinks", "com.facebook.marketing.Marketing", "com.facebook.gamingservices.GamingServices", "com.facebook.all.All", "com.android.billingclient.api.BillingClient", "com.android.vending.billing.IInAppBillingService"};
                String[] strArr2 = {"core_lib_included", "login_lib_included", "share_lib_included", "places_lib_included", "messenger_lib_included", "applinks_lib_included", "marketing_lib_included", "gamingservices_lib_included", "all_lib_included", "billing_client_lib_included", "billing_service_lib_included"};
                int i11 = 0;
                for (int i12 = 0; i12 < 11; i12++) {
                    String str8 = strArr[i12];
                    String str9 = strArr2[i12];
                    try {
                        Class.forName(str8);
                        bundle.putInt(str9, 1);
                        i11 |= 1 << i12;
                    } catch (ClassNotFoundException unused2) {
                    }
                }
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
                if (sharedPreferences.getInt("kitsBitmask", 0) != i11) {
                    sharedPreferences.edit().putInt("kitsBitmask", i11).apply();
                    c1196j.g("fb_sdk_initialize", bundle);
                    return;
                }
                return;
        }
    }
}
