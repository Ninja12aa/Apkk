package Db;

import com.onesignal.common.NetworkUtils;
import com.onesignal.common.threading.F;
import com.onesignal.core.internal.device.IDeviceService;
import com.onesignal.session.internal.influence.InfluenceChannel;
import com.onesignal.session.internal.influence.InfluenceType;
import com.onesignal.user.internal.backend.SubscriptionObjectType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OutcomeEventsController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BW\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"LDb/i;", "LCb/a;", "LM9/b;", "LFb/a;", "LFb/b;", "_session", "LAb/a;", "_influenceManager", "LDb/d;", "_outcomeEventsCache", "LDb/c;", "_outcomeEventsPreferences", "LDb/b;", "_outcomeEventsBackend", "Lt9/b;", "_configModelStore", "LPb/b;", "_identityModelStore", "LYb/b;", "_subscriptionManager", "Lcom/onesignal/core/internal/device/IDeviceService;", "_deviceService", "LN9/a;", "_time", "<init>", "(LFb/b;LAb/a;LDb/d;LDb/c;LDb/b;Lt9/b;LPb/b;LYb/b;Lcom/onesignal/core/internal/device/IDeviceService;LN9/a;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class i implements Cb.a, M9.b, Fb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Fb.b f1220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Ab.a f1221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final d f1222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final c f1223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final InterfaceC0559b f1224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p311t9.b f1225f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Pb.b f1226g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final Yb.b f1227h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final IDeviceService f1228i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final N9.a f1229j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public LinkedHashSet f1230k;

    /* JADX INFO: compiled from: OutcomeEventsController.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f1232b;

        static {
            int[] iArr = new int[InfluenceType.values().length];
            try {
                iArr[InfluenceType.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InfluenceType.INDIRECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InfluenceType.UNATTRIBUTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InfluenceType.DISABLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f1231a = iArr;
            int[] iArr2 = new int[InfluenceChannel.values().length];
            try {
                iArr2[InfluenceChannel.IAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[InfluenceChannel.NOTIFICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            f1232b = iArr2;
        }
    }

    /* JADX INFO: compiled from: OutcomeEventsController.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.session.internal.outcomes.impl.OutcomeEventsController$start$1", f = "OutcomeEventsController.kt", l = {45, 46}, m = "invokeSuspend")
    public static final class b extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1233a;

        public b(p045cd.b<? super b> bVar) {
            super(1, bVar);
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return i.this.new b(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((b) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f1233a;
            i iVar = i.this;
            if (i10 != 0) {
                if (i10 == 1) {
                    kotlin.q.b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.q.b(obj);
                }
                return Unit.f31176a;
            }
            kotlin.q.b(obj);
            this.f1233a = 1;
            if (i.e(iVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            d dVar = iVar.f1222c;
            this.f1233a = 2;
            if (dVar.f(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return Unit.f31176a;
        }
    }

    public i(@NotNull Fb.b _session, @NotNull Ab.a _influenceManager, @NotNull d _outcomeEventsCache, @NotNull c _outcomeEventsPreferences, @NotNull InterfaceC0559b _outcomeEventsBackend, @NotNull p311t9.b _configModelStore, @NotNull Pb.b _identityModelStore, @NotNull Yb.b _subscriptionManager, @NotNull IDeviceService _deviceService, @NotNull N9.a _time) {
        Intrinsics.checkNotNullParameter(_session, "_session");
        Intrinsics.checkNotNullParameter(_influenceManager, "_influenceManager");
        Intrinsics.checkNotNullParameter(_outcomeEventsCache, "_outcomeEventsCache");
        Intrinsics.checkNotNullParameter(_outcomeEventsPreferences, "_outcomeEventsPreferences");
        Intrinsics.checkNotNullParameter(_outcomeEventsBackend, "_outcomeEventsBackend");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_identityModelStore, "_identityModelStore");
        Intrinsics.checkNotNullParameter(_subscriptionManager, "_subscriptionManager");
        Intrinsics.checkNotNullParameter(_deviceService, "_deviceService");
        Intrinsics.checkNotNullParameter(_time, "_time");
        this.f1220a = _session;
        this.f1221b = _influenceManager;
        this.f1222c = _outcomeEventsCache;
        this.f1223d = _outcomeEventsPreferences;
        this.f1224e = _outcomeEventsBackend;
        this.f1225f = _configModelStore;
        this.f1226g = _identityModelStore;
        this.f1227h = _subscriptionManager;
        this.f1228i = _deviceService;
        this.f1229j = _time;
        this.f1230k = new LinkedHashSet();
        Set<String> setA = _outcomeEventsPreferences.a();
        this.f1230k = setA != null ? CollectionsKt.k0(setA) : new LinkedHashSet();
        _session.q(this);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:? A[LOOP:0: B:20:0x0057->B:30:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object e(i iVar, p077ed.c cVar) {
        n nVar;
        i iVar2;
        Iterator it;
        f fVar;
        iVar.getClass();
        if (cVar instanceof n) {
            nVar = (n) cVar;
            int i10 = nVar.f1257e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                nVar.f1257e = i10 - Integer.MIN_VALUE;
            } else {
                nVar = new n(iVar, cVar);
            }
        } else {
            nVar = new n(iVar, cVar);
        }
        Object objD = nVar.f1255c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = nVar.f1257e;
        if (i11 != 0) {
            if (i11 == 1) {
                iVar = nVar.f1253a;
                kotlin.q.b(objD);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = nVar.f1254b;
                iVar2 = nVar.f1253a;
                kotlin.q.b(objD);
            }
            while (it.hasNext()) {
                fVar = (f) it.next();
                nVar.f1253a = iVar2;
                nVar.f1254b = it;
                nVar.f1257e = 2;
                if (iVar2.i(fVar, nVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f31176a;
        }
        kotlin.q.b(objD);
        nVar.f1253a = iVar;
        nVar.f1257e = 1;
        objD = iVar.f1222c.d(nVar);
        if (objD == coroutineSingletons) {
            return coroutineSingletons;
        }
        iVar2 = iVar;
        it = ((List) objD).iterator();
        while (it.hasNext()) {
            fVar = (f) it.next();
            nVar.f1253a = iVar2;
            nVar.f1254b = it;
            nVar.f1257e = 2;
            if (iVar2.i(fVar, nVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f31176a;
    }

    @Override // Cb.a
    @Nullable
    public final Object a(long j10, @NotNull Gb.a.b bVar) {
        return h("os__session_duration", 0.0f, j10, this.f1221b.c(), bVar);
    }

    @Override // Cb.a
    @Nullable
    public final Object b(@NotNull String str, @NotNull p077ed.c cVar) {
        return h(str, 0.0f, 0L, this.f1221b.c(), cVar);
    }

    @Override // Cb.a
    @Nullable
    public final Object c(@NotNull String str, @NotNull p077ed.c cVar) {
        return j(str, this.f1221b.c(), cVar);
    }

    @Override // Cb.a
    @Nullable
    public final Object d(@NotNull String str, float f10, @NotNull p077ed.c cVar) {
        return h(str, f10, 0L, this.f1221b.c(), cVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(String str, ArrayList arrayList, p077ed.c cVar) {
        j jVar;
        if (cVar instanceof j) {
            jVar = (j) cVar;
            int i10 = jVar.f1237c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f1237c = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, cVar);
            }
        } else {
            jVar = new j(this, cVar);
        }
        Object objA = jVar.f1235a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = jVar.f1237c;
        if (i11 == 0) {
            kotlin.q.b(objA);
            jVar.f1237c = 1;
            objA = this.f1222c.a(str, arrayList, jVar);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(objA);
        }
        List list = (List) objA;
        if (list.isEmpty()) {
            return null;
        }
        return list;
    }

    public final Object g(f fVar, p077ed.c cVar) throws p120h9.a {
        Boolean bool;
        String appId = this.f1225f.f().getAppId();
        String id2 = this.f1227h.E().a().getId();
        SubscriptionObjectType.Companion companion = SubscriptionObjectType.INSTANCE;
        IDeviceService.DeviceType deviceTypeF = this.f1228i.f();
        companion.getClass();
        String value = SubscriptionObjectType.Companion.a(deviceTypeF).getValue();
        if (id2.length() == 0 || value.length() == 0) {
            throw new p120h9.a(0, null, null, 6, null);
        }
        e.f1204g.getClass();
        e eVarA = e.a.a(fVar);
        int i10 = a.f1231a[eVarA.f1205a.ordinal()];
        if (i10 != 1) {
            bool = i10 != 2 ? null : Boolean.FALSE;
        } else {
            bool = Boolean.TRUE;
        }
        Object objA = this.f1224e.a(appId, this.f1226g.f().getOnesignalId(), id2, value, bool, eVarA, cVar);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x012c A[Catch: a -> 0x013d, TryCatch #3 {a -> 0x013d, blocks: (B:62:0x0113, B:64:0x011a, B:66:0x011e, B:69:0x0123, B:71:0x0133, B:70:0x012c), top: B:95:0x0113 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x0176  */
    /* JADX WARN: Code duplicated, block: B:84:0x019c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x019d  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c1 A[RETURN] */
    /* JADX WARN: Instruction removed from duplicated block: B:82:0x0176, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:85:0x019d, please report this as an issue */
    public final Object h(String str, float f10, long j10, List list, p077ed.c cVar) {
        l lVar;
        long jB;
        f fVar;
        String str2;
        i iVar;
        NetworkUtils.ResponseStatusType responseStatusTypeA;
        String str3;
        d dVar;
        d dVar2;
        z zVar;
        if (cVar instanceof l) {
            lVar = (l) cVar;
            int i10 = lVar.f1247g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lVar.f1247g = i10 - Integer.MIN_VALUE;
            } else {
                lVar = new l(this, cVar);
            }
        } else {
            lVar = new l(this, cVar);
        }
        Object obj = lVar.f1245e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = lVar.f1247g;
        if (i11 == 0) {
            kotlin.q.b(obj);
            jB = this.f1229j.b() / ((long) 1000);
            Iterator it = list.iterator();
            boolean z10 = false;
            A a10 = null;
            A a11 = null;
            while (it.hasNext()) {
                com.onesignal.session.internal.influence.a aVar = (com.onesignal.session.internal.influence.a) it.next();
                int i12 = a.f1231a[aVar.f26012a.ordinal()];
                if (i12 == 1) {
                    if (a10 == null) {
                        a10 = new A(null, null, 3, null);
                    }
                    int i13 = a.f1232b[aVar.f26013b.ordinal()];
                    if (i13 == 1) {
                        a10.f1201b = aVar.f26014c;
                    } else if (i13 == 2) {
                        a10.f1200a = aVar.f26014c;
                    }
                } else if (i12 == 2) {
                    if (a11 == null) {
                        a11 = new A(null, null, 3, null);
                    }
                    int i14 = a.f1232b[aVar.f26013b.ordinal()];
                    if (i14 == 1) {
                        a11.f1201b = aVar.f26014c;
                    } else if (i14 == 2) {
                        a11.f1200a = aVar.f26014c;
                    }
                } else if (i12 == 3) {
                    z10 = true;
                } else if (i12 == 4) {
                    S9.a.h("OutcomeEventsController.sendAndCreateOutcomeEvent: Outcomes disabled for channel: " + aVar.f26013b);
                }
            }
            if (a10 == null && a11 == null && !z10) {
                S9.a.h("OutcomeEventsController.sendAndCreateOutcomeEvent: Outcomes disabled for all channels");
                return null;
            }
            fVar = new f(str, new z(a10, a11), f10, j10, 0L);
            try {
                lVar.f1241a = this;
                str2 = str;
                try {
                    lVar.f1242b = str2;
                    lVar.f1243c = fVar;
                    lVar.f1244d = jB;
                    lVar.f1247g = 1;
                    if (g(fVar, lVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    iVar = this;
                    iVar.getClass();
                    zVar = fVar.f1212b;
                    if (zVar != null) {
                        iVar.f1223d.b(iVar.f1230k);
                    } else {
                        iVar.f1223d.b(iVar.f1230k);
                    }
                    e.f1204g.getClass();
                    return e.a.a(fVar);
                } catch (p120h9.a e10) {
                    e = e10;
                    iVar = this;
                    NetworkUtils.f25603a.getClass();
                    int i15 = e.f28705a;
                    responseStatusTypeA = NetworkUtils.a(i15);
                    str3 = "OutcomeEventsController.sendAndCreateOutcomeEvent: Sending outcome with name: " + str2 + " failed with status code: " + i15 + " and response: " + e.f28706b;
                    if (responseStatusTypeA == NetworkUtils.ResponseStatusType.RETRYABLE) {
                        S9.a.d(str3 + " Outcome event was cached and will be reattempted on app cold start", null);
                        fVar.f1215e = jB;
                        dVar2 = iVar.f1222c;
                        lVar.f1241a = null;
                        lVar.f1242b = null;
                        lVar.f1243c = null;
                        lVar.f1247g = 2;
                        if (dVar2.b(fVar, lVar) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        S9.a.i(str3 + " Outcome event will be omitted!", null);
                        dVar = iVar.f1222c;
                        lVar.f1241a = null;
                        lVar.f1242b = null;
                        lVar.f1243c = null;
                        lVar.f1247g = 3;
                        if (dVar.e(fVar, lVar) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    return null;
                }
            } catch (p120h9.a e11) {
                e = e11;
                str2 = str;
            }
        } else {
            if (i11 == 1) {
                jB = lVar.f1244d;
                fVar = lVar.f1243c;
                String str4 = lVar.f1242b;
                i iVar2 = lVar.f1241a;
                try {
                    kotlin.q.b(obj);
                    str2 = str4;
                    iVar = iVar2;
                    try {
                        iVar.getClass();
                        zVar = fVar.f1212b;
                        if (zVar != null || (zVar.f1294a == null && zVar.f1295b == null)) {
                            iVar.f1223d.b(iVar.f1230k);
                        } else {
                            F.g(new k(iVar, fVar, null));
                        }
                        e.f1204g.getClass();
                        return e.a.a(fVar);
                    } catch (p120h9.a e12) {
                        e = e12;
                        NetworkUtils.f25603a.getClass();
                        int i16 = e.f28705a;
                        responseStatusTypeA = NetworkUtils.a(i16);
                        str3 = "OutcomeEventsController.sendAndCreateOutcomeEvent: Sending outcome with name: " + str2 + " failed with status code: " + i16 + " and response: " + e.f28706b;
                        if (responseStatusTypeA == NetworkUtils.ResponseStatusType.RETRYABLE) {
                            S9.a.d(str3 + " Outcome event was cached and will be reattempted on app cold start", null);
                            fVar.f1215e = jB;
                            dVar2 = iVar.f1222c;
                            lVar.f1241a = null;
                            lVar.f1242b = null;
                            lVar.f1243c = null;
                            lVar.f1247g = 2;
                            if (dVar2.b(fVar, lVar) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            S9.a.i(str3 + " Outcome event will be omitted!", null);
                            dVar = iVar.f1222c;
                            lVar.f1241a = null;
                            lVar.f1242b = null;
                            lVar.f1243c = null;
                            lVar.f1247g = 3;
                            if (dVar.e(fVar, lVar) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                        return null;
                    }
                } catch (p120h9.a e13) {
                    e = e13;
                    str2 = str4;
                    iVar = iVar2;
                    NetworkUtils.f25603a.getClass();
                    int i17 = e.f28705a;
                    responseStatusTypeA = NetworkUtils.a(i17);
                    str3 = "OutcomeEventsController.sendAndCreateOutcomeEvent: Sending outcome with name: " + str2 + " failed with status code: " + i17 + " and response: " + e.f28706b;
                    if (responseStatusTypeA == NetworkUtils.ResponseStatusType.RETRYABLE) {
                        S9.a.d(str3 + " Outcome event was cached and will be reattempted on app cold start", null);
                        fVar.f1215e = jB;
                        dVar2 = iVar.f1222c;
                        lVar.f1241a = null;
                        lVar.f1242b = null;
                        lVar.f1243c = null;
                        lVar.f1247g = 2;
                        if (dVar2.b(fVar, lVar) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        S9.a.i(str3 + " Outcome event will be omitted!", null);
                        dVar = iVar.f1222c;
                        lVar.f1241a = null;
                        lVar.f1242b = null;
                        lVar.f1243c = null;
                        lVar.f1247g = 3;
                        if (dVar.e(fVar, lVar) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    return null;
                }
            }
            if (i11 != 2 && i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(obj);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public final Object i(f fVar, p077ed.c cVar) {
        m mVar;
        i iVar;
        if (cVar instanceof m) {
            mVar = (m) cVar;
            int i10 = mVar.f1252e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f1252e = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(this, cVar);
            }
        } else {
            mVar = new m(this, cVar);
        }
        Object obj = mVar.f1250c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        i iVar2 = mVar.f1252e;
        try {
            if (iVar2 != 0) {
                if (iVar2 == 1) {
                    fVar = mVar.f1249b;
                    iVar = mVar.f1248a;
                    kotlin.q.b(obj);
                } else if (iVar2 == 2) {
                    f fVar2 = mVar.f1249b;
                    i iVar3 = mVar.f1248a;
                    kotlin.q.b(obj);
                } else {
                    if (iVar2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.q.b(obj);
                }
                return Unit.f31176a;
            }
            kotlin.q.b(obj);
            try {
                mVar.f1248a = this;
                mVar.f1249b = fVar;
                mVar.f1252e = 1;
                if (g(fVar, mVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                iVar = this;
            } catch (p120h9.a e10) {
                e = e10;
                iVar2 = this;
                NetworkUtils.f25603a.getClass();
                int i11 = e.f28705a;
                NetworkUtils.ResponseStatusType responseStatusTypeA = NetworkUtils.a(i11);
                String str = "OutcomeEventsController.sendSavedOutcomeEvent: Sending outcome with name: " + fVar.f1211a + " failed with status code: " + i11 + " and response: " + e.f28706b;
                if (responseStatusTypeA == NetworkUtils.ResponseStatusType.RETRYABLE) {
                    S9.a.d(str + " Outcome event was cached and will be reattempted on app cold start", null);
                } else {
                    S9.a.i(str + " Outcome event will be omitted!", null);
                    d dVar = iVar2.f1222c;
                    mVar.f1248a = null;
                    mVar.f1249b = null;
                    mVar.f1252e = 3;
                    if (dVar.e(fVar, mVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            d dVar2 = iVar.f1222c;
            mVar.f1248a = iVar;
            mVar.f1249b = fVar;
            mVar.f1252e = 2;
            if (dVar2.e(fVar, mVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } catch (p120h9.a e11) {
            e = e11;
        }
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Instruction removed from duplicated block: B:40:0x00c2, please report this as an issue */
    public final Object j(String str, List list, p077ed.c cVar) {
        o oVar;
        i iVar;
        String str2;
        ArrayList arrayList;
        List list2;
        if (cVar instanceof o) {
            oVar = (o) cVar;
            int i10 = oVar.f1263f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                oVar.f1263f = i10 - Integer.MIN_VALUE;
            } else {
                oVar = new o(this, cVar);
            }
        } else {
            oVar = new o(this, cVar);
        }
        o oVar2 = oVar;
        Object objH = oVar2.f1261d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = oVar2.f1263f;
        if (i11 == 0) {
            kotlin.q.b(objH);
            ArrayList arrayListJ0 = CollectionsKt.j0(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                com.onesignal.session.internal.influence.a aVar = (com.onesignal.session.internal.influence.a) it.next();
                if (aVar.f26012a.isDisabled()) {
                    S9.a.b("OutcomeEventsController.removeDisabledInfluences: Outcomes disabled for channel: " + aVar.f26013b);
                    arrayListJ0.remove(aVar);
                }
            }
            if (arrayListJ0.isEmpty()) {
                S9.a.b("OutcomeEventsController.sendUniqueOutcomeEvent: Unique Outcome disabled for current session");
                return null;
            }
            Iterator it2 = arrayListJ0.iterator();
            do {
                if (!it2.hasNext()) {
                    if (!this.f1230k.contains(str)) {
                        this.f1230k.add(str);
                        oVar2.f1263f = 3;
                        objH = h(str, 0.0f, 0L, arrayListJ0, oVar2);
                        return objH == coroutineSingletons ? coroutineSingletons : objH;
                    }
                    S9.a.b(p174kotlin.text.h.b("\n                    Measure endpoint will not send because unique outcome already sent for:\n                    Session: " + InfluenceType.UNATTRIBUTED + "\n                    Outcome name: " + str + "\n                    "));
                    return null;
                }
            } while (!((com.onesignal.session.internal.influence.a) it2.next()).f26012a.isAttributed());
            oVar2.f1258a = this;
            oVar2.f1259b = str;
            oVar2.f1260c = arrayListJ0;
            oVar2.f1263f = 1;
            Object objF = f(str, arrayListJ0, oVar2);
            if (objF == coroutineSingletons) {
                return coroutineSingletons;
            }
            iVar = this;
            str2 = str;
            arrayList = arrayListJ0;
            objH = objF;
            list2 = (List) objH;
            if (list2 == null) {
                S9.a.b(p174kotlin.text.h.b("\n                    Measure endpoint will not send because unique outcome already sent for:\n                    SessionInfluences: " + arrayList + "\n                    Outcome name: " + str2 + "\n                    "));
                return null;
            }
            oVar2.f1258a = null;
            oVar2.f1259b = null;
            oVar2.f1260c = null;
            oVar2.f1263f = 2;
            objH = iVar.h(str2, 0.0f, 0L, list2, oVar2);
            if (objH == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i11 == 1) {
            arrayList = oVar2.f1260c;
            str2 = oVar2.f1259b;
            iVar = oVar2.f1258a;
            kotlin.q.b(objH);
            list2 = (List) objH;
            if (list2 == null) {
                S9.a.b(p174kotlin.text.h.b("\n                    Measure endpoint will not send because unique outcome already sent for:\n                    SessionInfluences: " + arrayList + "\n                    Outcome name: " + str2 + "\n                    "));
                return null;
            }
            oVar2.f1258a = null;
            oVar2.f1259b = null;
            oVar2.f1260c = null;
            oVar2.f1263f = 2;
            objH = iVar.h(str2, 0.0f, 0L, list2, oVar2);
            if (objH == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 2) {
                if (i11 == 3) {
                    kotlin.q.b(objH);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(objH);
        }
        return objH;
    }

    @Override // Fb.a
    public final void l() {
        S9.a.b("OutcomeEventsController.sessionStarted: Cleaning outcomes for new session");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f1230k = linkedHashSet;
        this.f1223d.b(linkedHashSet);
    }

    @Override // Fb.a
    public final void n(long j10) {
    }

    @Override // M9.b
    public final void start() {
        F.g(new b(null));
    }

    @Override // Fb.a
    public final void v() {
    }
}
