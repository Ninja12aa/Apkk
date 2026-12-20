package p042ca;

import X9.C1277a;
import X9.d;
import android.annotation.TargetApi;
import android.app.Activity;
import com.huawei.hms.api.ConnectionResult;
import com.onesignal.common.threading.F;
import com.onesignal.inAppMessages.internal.display.impl.WebViewManager;
import java.io.UnsupportedEncodingException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p026ba.a;
import p074ea.b;
import p077ed.c;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p215n9.e;
import p316te.P;

/* JADX INFO: renamed from: ca.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InAppDisplayer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0014BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lca/a;", "Lba/a;", "Ln9/e;", "_applicationService", "Lea/b;", "_lifecycle", "Lja/a;", "_promptFactory", "LY9/b;", "_backend", "LAb/a;", "_influenceManager", "Lt9/b;", "_configModelStore", "LC9/a;", "_languageContext", "LN9/a;", "_time", "<init>", "(Ln9/e;Lea/b;Lja/a;LY9/b;LAb/a;Lt9/b;LC9/a;LN9/a;)V", "a", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
@TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
public final class C1501a implements a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f16558j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f16559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f16560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p153ja.a f16561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Y9.b f16562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Ab.a f16563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p311t9.b f16564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final C9.a f16565g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final N9.a f16566h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final AtomicReference<WebViewManager> f16567i;

    /* JADX INFO: renamed from: ca.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InAppDisplayer.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lca/a$a;", "", "<init>", "()V", "", "IN_APP_MESSAGE_INIT_DELAY", "I", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0217a {
        private C0217a() {
        }

        public /* synthetic */ C0217a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new C0217a(null);
    }

    public C1501a(@NotNull e _applicationService, @NotNull b _lifecycle, @NotNull p153ja.a _promptFactory, @NotNull Y9.b _backend, @NotNull Ab.a _influenceManager, @NotNull p311t9.b _configModelStore, @NotNull C9.a _languageContext, @NotNull N9.a _time) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_lifecycle, "_lifecycle");
        Intrinsics.checkNotNullParameter(_promptFactory, "_promptFactory");
        Intrinsics.checkNotNullParameter(_backend, "_backend");
        Intrinsics.checkNotNullParameter(_influenceManager, "_influenceManager");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_languageContext, "_languageContext");
        Intrinsics.checkNotNullParameter(_time, "_time");
        this.f16559a = _applicationService;
        this.f16560b = _lifecycle;
        this.f16561c = _promptFactory;
        this.f16562d = _backend;
        this.f16563e = _influenceManager;
        this.f16564f = _configModelStore;
        this.f16565g = _languageContext;
        this.f16566h = _time;
        this.f16567i = new AtomicReference<>(null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p026ba.a
    @Nullable
    public final Object a(@NotNull C1277a c1277a, @NotNull c cVar) {
        b bVar;
        C1501a c1501a;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i10 = bVar.f16572e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f16572e = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, cVar);
            }
        } else {
            bVar = new b(this, cVar);
        }
        Object objG = bVar.f16570c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f16572e;
        if (i11 != 0) {
            if (i11 == 1) {
                c1277a = bVar.f16569b;
                c1501a = bVar.f16568a;
                q.b(objG);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(objG);
            }
        }
        q.b(objG);
        String appId = this.f16564f.f().getAppId();
        String str = c1277a.f9625a;
        p010aa.a.f10648a.getClass();
        String strA = p010aa.a.a(c1277a, this.f16565g);
        bVar.f16568a = this;
        bVar.f16569b = c1277a;
        bVar.f16572e = 1;
        objG = this.f16562d.g(appId, str, strA, bVar);
        if (objG == coroutineSingletons) {
            return coroutineSingletons;
        }
        c1501a = this;
        Y9.a aVar = (Y9.a) objG;
        d dVar = aVar.f10104a;
        if (dVar == null) {
            if (aVar.f10105b) {
                return null;
            }
            return Boolean.FALSE;
        }
        Double d10 = dVar.f9653f;
        Intrinsics.c(d10);
        c1277a.f9630f = d10.doubleValue();
        c1501a.f16563e.a(c1277a.f9625a);
        d dVar2 = aVar.f10104a;
        Intrinsics.c(dVar2);
        bVar.f16568a = null;
        bVar.f16569b = null;
        bVar.f16572e = 2;
        objG = c1501a.e(c1277a, dVar2, bVar);
        return objG == coroutineSingletons ? coroutineSingletons : objG;
    }

    @Override // p026ba.a
    public final void b() {
        WebViewManager webViewManager = this.f16567i.get();
        S9.a.b("WebViewManager IAM dismissAndAwaitNextMessage lastInstance: " + webViewManager);
        if (webViewManager != null) {
            F.f(new s(webViewManager, null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p026ba.a
    @Nullable
    public final Object c(@NotNull String str, @NotNull c cVar) {
        c cVar2;
        C1501a c1501a;
        C1277a c1277a;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i10 = cVar2.f16577e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f16577e = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(this, cVar);
            }
        } else {
            cVar2 = new c(this, cVar);
        }
        Object objE = cVar2.f16575c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar2.f16577e;
        if (i11 != 0) {
            if (i11 == 1) {
                c1277a = cVar2.f16574b;
                c1501a = cVar2.f16573a;
                q.b(objE);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(objE);
            }
        }
        q.b(objE);
        C1277a c1277a2 = new C1277a(true, this.f16566h);
        String appId = this.f16564f.f().getAppId();
        cVar2.f16573a = this;
        cVar2.f16574b = c1277a2;
        cVar2.f16577e = 1;
        Object objD = this.f16562d.d(appId, str, cVar2);
        if (objD == coroutineSingletons) {
            return coroutineSingletons;
        }
        c1501a = this;
        objE = objD;
        c1277a = c1277a2;
        d dVar = (d) objE;
        if (dVar == null) {
            return Boolean.FALSE;
        }
        Double d10 = dVar.f9653f;
        Intrinsics.c(d10);
        c1277a.f9630f = d10.doubleValue();
        cVar2.f16573a = null;
        cVar2.f16574b = null;
        cVar2.f16577e = 2;
        objE = c1501a.e(c1277a, dVar, cVar2);
        return objE == coroutineSingletons ? coroutineSingletons : objE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object d(Activity activity, C1277a c1277a, d dVar, c cVar) {
        d dVar2;
        WebViewManager webViewManager;
        C1501a c1501a;
        if (cVar instanceof d) {
            dVar2 = (d) cVar;
            int i10 = dVar2.f16582e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar2.f16582e = i10 - Integer.MIN_VALUE;
            } else {
                dVar2 = new d(this, cVar);
            }
        } else {
            dVar2 = new d(this, cVar);
        }
        Object obj = dVar2.f16580c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar2.f16582e;
        try {
            if (i11 == 0) {
                q.b(obj);
                WebViewManager webViewManager2 = new WebViewManager(c1277a, activity, dVar, this.f16560b, this.f16559a, this.f16561c);
                webViewManager2.f25836q = new e(this, webViewManager2);
                this.f16567i.set(webViewManager2);
                f fVar = new f(webViewManager2, activity, WebViewManager.e(dVar, activity), dVar, null);
                dVar2.f16578a = this;
                dVar2.f16579b = webViewManager2;
                dVar2.f16582e = 1;
                Object objI = F.i(fVar, dVar2);
                if (objI == coroutineSingletons) {
                    return coroutineSingletons;
                }
                webViewManager = webViewManager2;
                obj = objI;
                c1501a = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                webViewManager = dVar2.f16579b;
                c1501a = dVar2.f16578a;
                q.b(obj);
            }
            if (((Unit) obj) != null) {
                return Boolean.TRUE;
            }
            AtomicReference<WebViewManager> atomicReference = c1501a.f16567i;
            while (!atomicReference.compareAndSet(webViewManager, null) && atomicReference.get() == webViewManager) {
            }
            S9.a.c("Could not set up the in app message web view, the main thread is unavailable", null);
            return Boolean.FALSE;
        } catch (UnsupportedEncodingException e10) {
            S9.a.c("Catch on initInAppMessage: ", e10);
            return Boolean.TRUE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(C1277a c1277a, d dVar, c cVar) {
        g gVar;
        Activity f25776f;
        C1501a c1501a;
        C1501a c1501a2;
        WebViewManager andSet;
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i10 = gVar.f16596g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f16596g = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, cVar);
            }
        } else {
            gVar = new g(this, cVar);
        }
        Object objD = gVar.f16594e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = gVar.f16596g;
        if (i11 != 0) {
            if (i11 == 1) {
                Activity activity = gVar.f16593d;
                dVar = gVar.f16592c;
                C1277a c1277a2 = gVar.f16591b;
                c1501a2 = gVar.f16590a;
                q.b(objD);
                f25776f = activity;
                c1277a = c1277a2;
                gVar.f16590a = null;
                gVar.f16591b = null;
                gVar.f16592c = null;
                gVar.f16593d = null;
                gVar.f16596g = 2;
                objD = c1501a2.d(f25776f, c1277a, dVar, gVar);
                if (objD == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 2) {
                    if (i11 == 3) {
                        dVar = gVar.f16592c;
                        c1277a = gVar.f16591b;
                        c1501a = gVar.f16590a;
                        q.b(objD);
                        gVar.f16590a = null;
                        gVar.f16591b = null;
                        gVar.f16592c = null;
                        gVar.f16596g = 4;
                        objD = c1501a.e(c1277a, dVar, gVar);
                        if (objD == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i11 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        q.b(objD);
                    }
                    return objD;
                }
                q.b(objD);
            }
            return objD;
        }
        q.b(objD);
        f25776f = this.f16559a.getF25776f();
        S9.a.b("InAppDisplayer.showMessageContent: in app message on currentActivity: " + f25776f);
        if (f25776f == null) {
            gVar.f16590a = this;
            gVar.f16591b = c1277a;
            gVar.f16592c = dVar;
            gVar.f16596g = 3;
            if (P.a(200L, gVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            c1501a = this;
            gVar.f16590a = null;
            gVar.f16591b = null;
            gVar.f16592c = null;
            gVar.f16596g = 4;
            objD = c1501a.e(c1277a, dVar, gVar);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
            return objD;
        }
        if (c1277a.f9635k && (andSet = this.f16567i.getAndSet(null)) != null) {
            gVar.f16590a = this;
            gVar.f16591b = c1277a;
            gVar.f16592c = dVar;
            gVar.f16593d = f25776f;
            gVar.f16596g = 1;
            if (andSet.d(gVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        c1501a2 = this;
        gVar.f16590a = null;
        gVar.f16591b = null;
        gVar.f16592c = null;
        gVar.f16593d = null;
        gVar.f16596g = 2;
        objD = c1501a2.d(f25776f, c1277a, dVar, gVar);
        if (objD == coroutineSingletons) {
            return coroutineSingletons;
        }
        return objD;
    }
}
