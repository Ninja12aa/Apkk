package p106gb;

import Ha.f;
import Ha.g;
import Ha.h;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.onesignal.common.AndroidUtils;
import com.onesignal.common.threading.L;
import com.onesignal.common.threading.M;
import com.onesignal.common.threading.z;
import com.onesignal.core.internal.application.AppEntryAction;
import com.onesignal.core.internal.device.IDeviceService;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p041c9.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.ArrayDeque;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.F;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p215n9.e;

/* JADX INFO: compiled from: NotificationLifecycleService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0017BO\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lgb/a;", "Lfb/b;", "LKa/a;", "Ln9/e;", "_applicationService", "LN9/a;", "_time", "Lt9/b;", "_configModelStore", "LAb/a;", "_influenceManager", "LYb/b;", "_subscriptionManager", "Lcom/onesignal/core/internal/device/IDeviceService;", "_deviceService", "LNa/a;", "_backend", "Lpb/b;", "_receiveReceiptWorkManager", "LLa/a;", "_analyticsTracker", "<init>", "(Ln9/e;LN9/a;Lt9/b;LAb/a;LYb/b;Lcom/onesignal/core/internal/device/IDeviceService;LNa/a;Lpb/b;LLa/a;)V", "a", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements p090fb.b, Ka.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f27550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final N9.a f27551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p311t9.b f27552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Ab.a f27553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Yb.b f27554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final IDeviceService f27555f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Na.a f27556g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final p249pb.b f27557h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final La.a f27558i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final p104g9.a<p090fb.a> f27559j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final p104g9.a<g> f27560k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final p104g9.b<Ha.e> f27561l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final p104g9.b<Ha.d> f27562m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final ArrayDeque<JSONArray> f27563n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet f27564o;

    /* JADX INFO: renamed from: gb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NotificationLifecycleService.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lgb/a$a;", "", "<init>", "()V", "", "MILLIS_PER_SECOND", "J", "", "RETRY_BACKOFF_MS", "I", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0328a {
        private C0328a() {
        }

        public /* synthetic */ C0328a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: NotificationLifecycleService.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LHa/d;", "it", "", "invoke", "(LHa/d;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<Ha.d, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Ka.d f27565a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ka.d dVar) {
            super(1);
            this.f27565a = dVar;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(Ha.d dVar) {
            Ha.d it = dVar;
            Intrinsics.checkNotNullParameter(it, "it");
            it.j(this.f27565a);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: NotificationLifecycleService.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LHa/e;", "it", "", "invoke", "(LHa/e;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<Ha.e, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h f27566a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(h hVar) {
            super(1);
            this.f27566a = hVar;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(Ha.e eVar) {
            Ha.e it = eVar;
            Intrinsics.checkNotNullParameter(it, "it");
            it.c(this.f27566a);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: NotificationLifecycleService.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LHa/g;", "it", "", "invoke", "(LHa/g;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<g, Unit> {
        public d(f fVar) {
            super(1);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(g gVar) {
            g it = gVar;
            Intrinsics.checkNotNullParameter(it, "it");
            it.a();
            return Unit.f31176a;
        }
    }

    static {
        new C0328a(null);
    }

    /* JADX WARN: Type inference failed for: r2v9, types: [THandler, java.lang.Object] */
    public a(@NotNull e _applicationService, @NotNull N9.a _time, @NotNull p311t9.b _configModelStore, @NotNull Ab.a _influenceManager, @NotNull Yb.b _subscriptionManager, @NotNull IDeviceService _deviceService, @NotNull Na.a _backend, @NotNull p249pb.b _receiveReceiptWorkManager, @NotNull La.a _analyticsTracker) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_time, "_time");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_influenceManager, "_influenceManager");
        Intrinsics.checkNotNullParameter(_subscriptionManager, "_subscriptionManager");
        Intrinsics.checkNotNullParameter(_deviceService, "_deviceService");
        Intrinsics.checkNotNullParameter(_backend, "_backend");
        Intrinsics.checkNotNullParameter(_receiveReceiptWorkManager, "_receiveReceiptWorkManager");
        Intrinsics.checkNotNullParameter(_analyticsTracker, "_analyticsTracker");
        this.f27550a = _applicationService;
        this.f27551b = _time;
        this.f27552c = _configModelStore;
        this.f27553d = _influenceManager;
        this.f27554e = _subscriptionManager;
        this.f27555f = _deviceService;
        this.f27556g = _backend;
        this.f27557h = _receiveReceiptWorkManager;
        this.f27558i = _analyticsTracker;
        this.f27559j = new p104g9.a<>();
        p104g9.a<g> aVar = new p104g9.a<>();
        this.f27560k = aVar;
        this.f27561l = new p104g9.b<>();
        this.f27562m = new p104g9.b<>();
        this.f27563n = new ArrayDeque<>();
        this.f27564o = new LinkedHashSet();
        Context context = _applicationService.f();
        Intrinsics.checkNotNullParameter(context, "context");
        AndroidUtils.f25600a.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle bundleC = AndroidUtils.c(context);
        String string = bundleC != null ? bundleC.getString("com.onesignal.NotificationServiceExtension") : null;
        if (string == null) {
            S9.a.h("No class found, not setting up OSRemoteNotificationReceivedHandler");
            return;
        }
        S9.a.h("Found class: " + string + ", attempting to call constructor");
        try {
            ?? NewInstance = Class.forName(string).newInstance();
            if ((NewInstance instanceof g) && aVar.f27542a == null) {
                aVar.f27542a = NewInstance;
            }
        } catch (ClassNotFoundException e10) {
            e10.printStackTrace();
        } catch (IllegalAccessException e11) {
            e11.printStackTrace();
        } catch (InstantiationException e12) {
            e12.printStackTrace();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:46|52|24|(1:54)(1:27)) */
    /* JADX WARN: Code duplicated, block: B:27:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:46:0x0129  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b8, code lost:
    
        r17 = r10;
        r10 = r1;
        r1 = r9;
        r9 = r4;
        r4 = r11;
        r11 = r2;
        r2 = r17;
        r18 = r8;
        r8 = r7;
        r7 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c7, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0124 -> B:13:0x0042). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m(p106gb.a r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, com.onesignal.core.internal.device.IDeviceService.DeviceType r23, p077ed.c r24) throws p120h9.a {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p106gb.a.m(gb.a, java.lang.String, java.lang.String, java.lang.String, com.onesignal.core.internal.device.IDeviceService$DeviceType, ed.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p090fb.b
    @Nullable
    public final Object a(@NotNull Activity activity, @NotNull JSONObject jSONObject, @NotNull p077ed.c cVar) {
        p106gb.b bVar;
        Object objInvoke;
        F f10;
        if (cVar instanceof p106gb.b) {
            bVar = (p106gb.b) cVar;
            int i10 = bVar.f27570d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f27570d = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new p106gb.b(this, cVar);
            }
        } else {
            bVar = new p106gb.b(this, cVar);
        }
        Object obj = bVar.f27568b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f27570d;
        if (i11 == 0) {
            q.b(obj);
            F f11 = new F();
            f11.f31217a = true;
            p106gb.c cVar2 = new p106gb.c(f11, activity, jSONObject, null);
            bVar.f27567a = f11;
            bVar.f27570d = 1;
            p090fb.a aVar = this.f27559j.f27542a;
            if (aVar == null || (objInvoke = cVar2.invoke(aVar, bVar)) != coroutineSingletons) {
                objInvoke = Unit.f31176a;
            }
            if (objInvoke == coroutineSingletons) {
                return coroutineSingletons;
            }
            f10 = f11;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = bVar.f27567a;
            q.b(obj);
        }
        return Boolean.valueOf(f10.f31217a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p090fb.b
    @Nullable
    public final Object b(@NotNull JSONObject jSONObject, @NotNull p077ed.c cVar) {
        p106gb.d dVar;
        Object objInvoke;
        F f10;
        if (cVar instanceof p106gb.d) {
            dVar = (p106gb.d) cVar;
            int i10 = dVar.f27579d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f27579d = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new p106gb.d(this, cVar);
            }
        } else {
            dVar = new p106gb.d(this, cVar);
        }
        Object obj = dVar.f27577b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f27579d;
        if (i11 == 0) {
            q.b(obj);
            F f11 = new F();
            f11.f31217a = true;
            e eVar = new e(f11, jSONObject, null);
            dVar.f27576a = f11;
            dVar.f27579d = 1;
            p090fb.a aVar = this.f27559j.f27542a;
            if (aVar == null || (objInvoke = eVar.invoke(aVar, dVar)) != coroutineSingletons) {
                objInvoke = Unit.f31176a;
            }
            if (objInvoke == coroutineSingletons) {
                return coroutineSingletons;
            }
            f10 = f11;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = dVar.f27576a;
            q.b(obj);
        }
        return Boolean.valueOf(f10.f31217a);
    }

    @Override // p090fb.b
    public final void c(@NotNull Ha.d listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f27562m.t(listener);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // Ka.a
    @Nullable
    public final Object d(@NotNull Activity activity, @NotNull JSONArray jSONArray, @NotNull p077ed.c cVar) {
        k kVar;
        if (cVar instanceof k) {
            kVar = (k) cVar;
            int i10 = kVar.f27609c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kVar.f27609c = i10 - Integer.MIN_VALUE;
            } else {
                kVar = new k(this, cVar);
            }
        } else {
            kVar = new k(this, cVar);
        }
        Object objI = kVar.f27607a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = kVar.f27609c;
        try {
            if (i11 == 0) {
                q.b(objI);
                JSONObject jSONObject = jSONArray.getJSONObject(0);
                Ya.b bVar = Ya.b.f10109a;
                Intrinsics.c(jSONObject);
                bVar.getClass();
                Intent intentA = Ya.b.a(activity, jSONObject).a();
                if (intentA != null) {
                    S9.a.b("SDK running startActivity with Intent: " + intentA);
                    l lVar = new l(activity, intentA, null);
                    kVar.f27609c = 1;
                    objI = com.onesignal.common.threading.F.i(lVar, kVar);
                    if (objI == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    S9.a.b("SDK not showing an Activity automatically due to it's settings.");
                }
                return Unit.f31176a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(objI);
            if (objI == null) {
                S9.a.c("Could not open notification activity, the main thread is unavailable", null);
            }
        } catch (ActivityNotFoundException e10) {
            S9.a.i("No activity found to handle notification open intent.", e10);
        } catch (JSONException e11) {
            S9.a.c("Could not parse JSON to open notification activity.", e11);
        } catch (Exception e12) {
            S9.a.c("Could not open notification activity.", e12);
        } catch (LinkageError e13) {
            S9.a.c("Could not open notification activity.", e13);
        }
        return Unit.f31176a;
    }

    @Override // p090fb.b
    public final void e(@NotNull Ha.e listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f27561l.t(listener);
    }

    @Override // p090fb.b
    public final void f(@NotNull h willDisplayEvent) {
        Intrinsics.checkNotNullParameter(willDisplayEvent, "willDisplayEvent");
        this.f27561l.a(new c(willDisplayEvent));
    }

    @Override // p090fb.b
    @Nullable
    public final Unit g(@NotNull Ya.d dVar) {
        this.f27557h.a(dVar.b());
        this.f27553d.e(dVar.b());
        try {
            JSONObject jSONObject = new JSONObject(dVar.f10111a.toString());
            jSONObject.put("androidNotificationId", dVar.a());
            Ya.e eVar = Ya.e.f10116a;
            i.f16544a.getClass();
            JSONArray jSONArrayPut = new JSONArray().put(jSONObject);
            Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "put(...)");
            N9.a aVar = this.f27551b;
            eVar.getClass();
            Ka.c cVar = Ya.e.b(jSONArrayPut, aVar).f4328a;
            La.a aVar2 = this.f27558i;
            String str = cVar.f4302d;
            Intrinsics.c(str);
            aVar2.a(str, Ya.e.d(cVar));
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007d  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v8 */
    @Override // p090fb.b
    @Nullable
    public final Object h(@NotNull Activity activity, @NotNull JSONArray jSONArray, @NotNull p077ed.c cVar) throws JSONException {
        g gVar;
        JSONObject jSONObject;
        ?? A10;
        a aVar;
        JSONArray jSONArray2;
        boolean z10;
        boolean z11 = true;
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i10 = gVar.f27598e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f27598e = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, cVar);
            }
        } else {
            gVar = new g(this, cVar);
        }
        g gVar2 = gVar;
        Object obj = gVar2.f27596c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = gVar2.f27598e;
        if (i11 == 0) {
            q.b(obj);
            String appId = this.f27552c.f().getAppId();
            if (appId == null) {
                appId = "";
            }
            String id2 = this.f27554e.E().a().getId();
            IDeviceService.DeviceType deviceTypeF = this.f27555f.f();
            int length = jSONArray.length();
            int i12 = 0;
            int i13 = 0;
            while (i13 < length) {
                Ya.c cVar2 = Ya.c.f10110a;
                JSONObject jSONObject2 = (JSONObject) jSONArray.get(i13);
                cVar2.getClass();
                String strA = Ya.c.a(jSONObject2);
                if (strA == null) {
                    z10 = z11;
                } else {
                    LinkedHashSet linkedHashSet = this.f27564o;
                    if (linkedHashSet.contains(strA)) {
                        z10 = z11;
                    } else {
                        linkedHashSet.add(strA);
                        h block = new h(this, appId, strA, id2, deviceTypeF, null);
                        i iVar = i.f27605a;
                        AtomicBoolean atomicBoolean = com.onesignal.common.threading.F.f25640a;
                        Intrinsics.checkNotNullParameter(block, "block");
                        new M(z.f25743a).invoke(new L(block, iVar, null));
                        z10 = true;
                    }
                }
                i13++;
                i12 = i12;
                z11 = z10;
                appId = appId;
            }
            int i14 = i12;
            Ya.e.f10116a.getClass();
            Ka.c cVar3 = Ya.e.b(jSONArray, this.f27551b).f4328a;
            String str = cVar3.f4302d;
            Intrinsics.c(str);
            this.f27558i.b(str, Ya.e.d(cVar3));
            if (jSONArray.length() > 0) {
                Object obj2 = jSONArray.get(i14);
                Intrinsics.d(obj2, "null cannot be cast to non-null type org.json.JSONObject");
                jSONObject = (JSONObject) obj2;
            } else {
                jSONObject = null;
            }
            Ya.c.f10110a.getClass();
            String strA2 = Ya.c.a(jSONObject);
            e eVar = this.f27550a;
            if (eVar.a()) {
                A10 = i14;
            } else {
                try {
                    Ya.g.f10118a.getClass();
                    A10 = Ya.g.a(activity);
                } catch (JSONException e10) {
                    e10.printStackTrace();
                    A10 = 1;
                }
            }
            if (A10 != 0) {
                eVar.b(AppEntryAction.NOTIFICATION_CLICK);
                if (strA2 != null) {
                    this.f27553d.d(strA2);
                }
            }
            gVar2.f27594a = this;
            gVar2.f27595b = jSONArray;
            gVar2.f27598e = 1;
            if (d(activity, jSONArray, gVar2) == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar = this;
            jSONArray2 = jSONArray;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jSONArray2 = gVar2.f27595b;
            aVar = gVar2.f27594a;
            q.b(obj);
        }
        if (aVar.f27562m.l()) {
            Ya.e.f10116a.getClass();
            aVar.f27562m.f(new j(Ya.e.b(jSONArray2, aVar.f27551b)));
        } else {
            aVar.f27563n.addLast(jSONArray2);
        }
        return Unit.f31176a;
    }

    @Override // p090fb.b
    public final void i(@NotNull f notificationReceivedEvent) {
        Intrinsics.checkNotNullParameter(notificationReceivedEvent, "notificationReceivedEvent");
        d callback = new d(notificationReceivedEvent);
        p104g9.a<g> aVar = this.f27560k;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        g gVar = aVar.f27542a;
        if (gVar != null) {
            callback.invoke(gVar);
        }
    }

    @Override // p090fb.b
    public final void j(@NotNull Ha.e listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f27561l.q(listener);
    }

    @Override // p090fb.b
    public final void k(@NotNull Ha.d callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p104g9.b<Ha.d> bVar = this.f27562m;
        bVar.q(callback);
        if (bVar.l()) {
            ArrayDeque<JSONArray> arrayDeque = this.f27563n;
            Intrinsics.checkNotNullParameter(arrayDeque, "<this>");
            if (arrayDeque != null ? !arrayDeque.isEmpty() : arrayDeque.iterator().hasNext()) {
                for (JSONArray jSONArray : arrayDeque) {
                    Ya.e.f10116a.getClass();
                    bVar.f(new b(Ya.e.b(jSONArray, this.f27551b)));
                }
                arrayDeque.clear();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p090fb.b
    public final void l(@Nullable p137ia.c cVar) {
        this.f27559j.f27542a = cVar;
    }
}
