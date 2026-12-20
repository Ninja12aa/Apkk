package Tb;

import android.content.Context;
import android.os.Build;
import com.onesignal.common.AndroidUtils;
import com.onesignal.common.NetworkUtils;
import com.onesignal.common.consistency.enums.IamFetchRywTokenKey;
import com.onesignal.core.internal.device.IDeviceService;
import com.onesignal.core.internal.operations.ExecutionResult;
import com.onesignal.debug.LogLevel;
import com.onesignal.user.internal.backend.SubscriptionObjectType;
import com.onesignal.user.internal.subscriptions.SubscriptionStatus;
import com.onesignal.user.internal.subscriptions.SubscriptionType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.H;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubscriptionOperationExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0018BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"LTb/p;", "LE9/b;", "LJb/c;", "_subscriptionBackend", "Lcom/onesignal/core/internal/device/IDeviceService;", "_deviceService", "Ln9/e;", "_applicationService", "LYb/e;", "_subscriptionModelStore", "Lt9/b;", "_configModelStore", "LLb/a;", "_buildUserService", "LVb/a;", "_newRecordState", "Lf9/c;", "_consistencyManager", "LQb/c;", "_jwtTokenStore", "Lu9/d;", "_identityVerificationService", "<init>", "(LJb/c;Lcom/onesignal/core/internal/device/IDeviceService;Ln9/e;LYb/e;Lt9/b;LLb/a;LVb/a;Lf9/c;LQb/c;Lu9/d;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class p implements E9.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f8137k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Jb.c f8138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final IDeviceService f8139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p215n9.e f8140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Yb.e f8141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p311t9.b f8142e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Lb.a f8143f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Vb.a f8144g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final p088f9.c f8145h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final Qb.c f8146i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final p327u9.d f8147j;

    /* JADX INFO: compiled from: SubscriptionOperationExecutor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"LTb/p$a;", "", "<init>", "()V", "", "CREATE_SUBSCRIPTION", "Ljava/lang/String;", "DELETE_SUBSCRIPTION", "TRANSFER_SUBSCRIPTION", "UPDATE_SUBSCRIPTION", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: SubscriptionOperationExecutor.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f8149b;

        static {
            int[] iArr = new int[NetworkUtils.ResponseStatusType.values().length];
            try {
                iArr[NetworkUtils.ResponseStatusType.RETRYABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NetworkUtils.ResponseStatusType.CONFLICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NetworkUtils.ResponseStatusType.INVALID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NetworkUtils.ResponseStatusType.UNAUTHORIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[NetworkUtils.ResponseStatusType.MISSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f8148a = iArr;
            int[] iArr2 = new int[SubscriptionType.values().length];
            try {
                iArr2[SubscriptionType.SMS.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[SubscriptionType.EMAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            f8149b = iArr2;
        }
    }

    /* JADX INFO: compiled from: SubscriptionOperationExecutor.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.user.internal.operations.impl.executors.SubscriptionOperationExecutor", f = "SubscriptionOperationExecutor.kt", l = {58}, m = "execute")
    public static final class c extends p077ed.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p f8150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public E9.e f8151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f8152c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f8154e;

        public c(p045cd.b<? super c> bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f8152c = obj;
            this.f8154e |= Integer.MIN_VALUE;
            return p.this.a(null, this);
        }
    }

    static {
        new a(null);
    }

    public p(@NotNull Jb.c _subscriptionBackend, @NotNull IDeviceService _deviceService, @NotNull p215n9.e _applicationService, @NotNull Yb.e _subscriptionModelStore, @NotNull p311t9.b _configModelStore, @NotNull Lb.a _buildUserService, @NotNull Vb.a _newRecordState, @NotNull p088f9.c _consistencyManager, @NotNull Qb.c _jwtTokenStore, @NotNull p327u9.d _identityVerificationService) {
        Intrinsics.checkNotNullParameter(_subscriptionBackend, "_subscriptionBackend");
        Intrinsics.checkNotNullParameter(_deviceService, "_deviceService");
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_subscriptionModelStore, "_subscriptionModelStore");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_buildUserService, "_buildUserService");
        Intrinsics.checkNotNullParameter(_newRecordState, "_newRecordState");
        Intrinsics.checkNotNullParameter(_consistencyManager, "_consistencyManager");
        Intrinsics.checkNotNullParameter(_jwtTokenStore, "_jwtTokenStore");
        Intrinsics.checkNotNullParameter(_identityVerificationService, "_identityVerificationService");
        this.f8138a = _subscriptionBackend;
        this.f8139b = _deviceService;
        this.f8140c = _applicationService;
        this.f8141d = _subscriptionModelStore;
        this.f8142e = _configModelStore;
        this.f8143f = _buildUserService;
        this.f8144g = _newRecordState;
        this.f8145h = _consistencyManager;
        this.f8146i = _jwtTokenStore;
        this.f8147j = _identityVerificationService;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:109:0x0200  */
    /* JADX WARN: Code duplicated, block: B:114:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:50:0x0103  */
    /* JADX WARN: Code duplicated, block: B:74:0x0180  */
    /* JADX WARN: Code duplicated, block: B:75:0x0188  */
    /* JADX WARN: Code duplicated, block: B:77:0x018c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0195  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:107:0x01ec, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:109:0x0200, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // E9.b
    @Nullable
    public final Object a(@NotNull List<? extends E9.e> list, @NotNull p045cd.b<? super E9.a> bVar) throws Exception {
        c cVar;
        Object objF;
        p pVar;
        E9.e eVar;
        ListIterator listIterator;
        Object objPrevious;
        Sb.r rVar;
        boolean enabled;
        String address;
        SubscriptionStatus status;
        String subscriptionId;
        String str;
        if (bVar instanceof c) {
            cVar = (c) bVar;
            int i10 = cVar.f8154e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f8154e = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(bVar);
            }
        } else {
            cVar = new c(bVar);
        }
        Object obj = cVar.f8152c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar.f8154e;
        if (i11 == 0) {
            kotlin.q.b(obj);
            E9.e eVar2 = (E9.e) CollectionsKt.I(list);
            cVar.f8150a = this;
            cVar.f8151b = eVar2;
            cVar.f8154e = 1;
            S9.a.f(LogLevel.DEBUG, "SubscriptionOperationExecutor(operations: " + list + ')');
            if (eVar2 instanceof Sb.a) {
                p041c9.d dVar = p041c9.d.f16542a;
                Sb.a aVar = (Sb.a) eVar2;
                String subscriptionId2 = aVar.getSubscriptionId();
                dVar.getClass();
                if (p041c9.d.b(subscriptionId2)) {
                    objF = d(aVar, (ArrayList) list, cVar);
                } else if (list.isEmpty()) {
                    ArrayList arrayList = (ArrayList) list;
                    listIterator = arrayList.listIterator(arrayList.size());
                    do {
                        if (listIterator.hasPrevious()) {
                            objPrevious = null;
                            break;
                        }
                        objPrevious = listIterator.previous();
                    } while (!(((E9.e) objPrevious) instanceof Sb.r));
                    rVar = (Sb.r) objPrevious;
                    String appId = aVar.getAppId();
                    String onesignalId = aVar.getOnesignalId();
                    String externalId = aVar.getExternalId();
                    String subscriptionId3 = aVar.getSubscriptionId();
                    SubscriptionType type = aVar.getType();
                    if (rVar != null) {
                        enabled = rVar.getEnabled();
                    } else {
                        enabled = aVar.getEnabled();
                    }
                    boolean z10 = enabled;
                    if (rVar != null || (address = rVar.getAddress()) == null) {
                        address = aVar.getAddress();
                    }
                    String str2 = address;
                    if (rVar != null || (status = rVar.getStatus()) == null) {
                        status = aVar.getStatus();
                    }
                    Sb.r rVar2 = new Sb.r(appId, onesignalId, externalId, subscriptionId3, type, z10, str2, status);
                    objF = g(rVar2, C2979o.c(rVar2), cVar);
                } else {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            ArrayList arrayList2 = (ArrayList) list;
                            listIterator = arrayList2.listIterator(arrayList2.size());
                            do {
                                if (listIterator.hasPrevious()) {
                                    objPrevious = null;
                                    break;
                                }
                                objPrevious = listIterator.previous();
                            } while (!(((E9.e) objPrevious) instanceof Sb.r));
                            rVar = (Sb.r) objPrevious;
                            String appId2 = aVar.getAppId();
                            String onesignalId2 = aVar.getOnesignalId();
                            String externalId2 = aVar.getExternalId();
                            String subscriptionId4 = aVar.getSubscriptionId();
                            SubscriptionType type2 = aVar.getType();
                            if (rVar != null) {
                                enabled = rVar.getEnabled();
                            } else {
                                enabled = aVar.getEnabled();
                            }
                            boolean z11 = enabled;
                            if (rVar != null) {
                                address = aVar.getAddress();
                            } else {
                                address = aVar.getAddress();
                            }
                            String str3 = address;
                            if (rVar != null) {
                                status = aVar.getStatus();
                            } else {
                                status = aVar.getStatus();
                            }
                            Sb.r rVar3 = new Sb.r(appId2, onesignalId2, externalId2, subscriptionId4, type2, z11, str3, status);
                            objF = g(rVar3, C2979o.c(rVar3), cVar);
                        } else if (((E9.e) it.next()) instanceof Sb.c) {
                            objF = new E9.a(ExecutionResult.SUCCESS, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                        }
                    }
                }
            } else if (!list.isEmpty()) {
                Iterator<T> it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((E9.e) it2.next()) instanceof Sb.c) {
                            if (((ArrayList) list).size() > 1) {
                                throw new Exception("Only supports one operation! Attempted operations:\n" + list);
                            }
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj2 : list) {
                                if (obj2 instanceof Sb.c) {
                                    arrayList3.add(obj2);
                                }
                            }
                            objF = e((Sb.c) CollectionsKt.I(arrayList3), cVar);
                        }
                    } else if (eVar2 instanceof Sb.r) {
                        objF = g((Sb.r) eVar2, list, cVar);
                    } else {
                        if (eVar2 instanceof Sb.q) {
                            throw new Exception("Unrecognized operation: " + eVar2);
                        }
                        if (((ArrayList) list).size() <= 1) {
                            throw new Exception("TransferSubscriptionOperation only supports one operation! Attempted operations:\n" + list);
                        }
                        objF = f((Sb.q) eVar2, cVar);
                    }
                }
            } else if (eVar2 instanceof Sb.r) {
                objF = g((Sb.r) eVar2, list, cVar);
            } else {
                if (eVar2 instanceof Sb.q) {
                    throw new Exception("Unrecognized operation: " + eVar2);
                }
                if (((ArrayList) list).size() <= 1) {
                    throw new Exception("TransferSubscriptionOperation only supports one operation! Attempted operations:\n" + list);
                }
                objF = f((Sb.q) eVar2, cVar);
            }
            if (objF == coroutineSingletons) {
                return coroutineSingletons;
            }
            pVar = this;
            obj = objF;
            eVar = eVar2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eVar = cVar.f8151b;
            pVar = cVar.f8150a;
            kotlin.q.b(obj);
        }
        E9.a aVar2 = (E9.a) obj;
        pVar.getClass();
        if (!(eVar instanceof Sb.a)) {
            if (eVar instanceof Sb.r) {
                subscriptionId = ((Sb.r) eVar).getSubscriptionId();
            }
            return obj;
        }
        subscriptionId = ((Sb.a) eVar).getSubscriptionId();
        ExecutionResult executionResult = aVar2.f1674a;
        if (executionResult != ExecutionResult.FAIL_RETRY && executionResult != ExecutionResult.FAIL_UNAUTHORIZED && executionResult != ExecutionResult.FAIL_PAUSE_OPREPO) {
            Map<String, String> map = aVar2.f1675b;
            if (map != null && (str = map.get(subscriptionId)) != null) {
                subscriptionId = str;
            }
            Yb.d dVar2 = (Yb.d) pVar.f8141d.n(subscriptionId);
            if (dVar2 != null) {
                dVar2.remoteDisableClearedByUser = false;
            }
        }
        return obj;
    }

    @Override // E9.b
    @NotNull
    public final List<String> b() {
        return p174kotlin.collections.p.g("create-subscription", "update-subscription", "delete-subscription", "transfer-subscription");
    }

    public final SubscriptionObjectType c(SubscriptionType subscriptionType) {
        int i10 = b.f8149b[subscriptionType.ordinal()];
        if (i10 == 1) {
            return SubscriptionObjectType.SMS;
        }
        if (i10 == 2) {
            return SubscriptionObjectType.EMAIL;
        }
        SubscriptionObjectType.Companion companion = SubscriptionObjectType.INSTANCE;
        IDeviceService.DeviceType deviceTypeF = this.f8139b.f();
        companion.getClass();
        return SubscriptionObjectType.Companion.a(deviceTypeF);
    }

    /* JADX WARN: Code duplicated, block: B:117:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:66:0x0165 A[Catch: a -> 0x017f, TryCatch #1 {a -> 0x017f, blocks: (B:79:0x01b6, B:81:0x01ba, B:83:0x01c6, B:84:0x01cf, B:86:0x01e3, B:87:0x01ec, B:64:0x0161, B:66:0x0165, B:70:0x0182, B:72:0x018c, B:76:0x01a5), top: B:121:0x0161 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0182 A[Catch: a -> 0x017f, TryCatch #1 {a -> 0x017f, blocks: (B:79:0x01b6, B:81:0x01ba, B:83:0x01c6, B:84:0x01cf, B:86:0x01e3, B:87:0x01ec, B:64:0x0161, B:66:0x0165, B:70:0x0182, B:72:0x018c, B:76:0x01a5), top: B:121:0x0161 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x018c A[Catch: a -> 0x017f, TryCatch #1 {a -> 0x017f, blocks: (B:79:0x01b6, B:81:0x01ba, B:83:0x01c6, B:84:0x01cf, B:86:0x01e3, B:87:0x01ec, B:64:0x0161, B:66:0x0165, B:70:0x0182, B:72:0x018c, B:76:0x01a5), top: B:121:0x0161 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x01a5 A[Catch: a -> 0x017f, TryCatch #1 {a -> 0x017f, blocks: (B:79:0x01b6, B:81:0x01ba, B:83:0x01c6, B:84:0x01cf, B:86:0x01e3, B:87:0x01ec, B:64:0x0161, B:66:0x0165, B:70:0x0182, B:72:0x018c, B:76:0x01a5), top: B:121:0x0161 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c6 A[Catch: a -> 0x017f, TryCatch #1 {a -> 0x017f, blocks: (B:79:0x01b6, B:81:0x01ba, B:83:0x01c6, B:84:0x01cf, B:86:0x01e3, B:87:0x01ec, B:64:0x0161, B:66:0x0165, B:70:0x0182, B:72:0x018c, B:76:0x01a5), top: B:121:0x0161 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01e3 A[Catch: a -> 0x017f, TryCatch #1 {a -> 0x017f, blocks: (B:79:0x01b6, B:81:0x01ba, B:83:0x01c6, B:84:0x01cf, B:86:0x01e3, B:87:0x01ec, B:64:0x0161, B:66:0x0165, B:70:0x0182, B:72:0x018c, B:76:0x01a5), top: B:121:0x0161 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x022c  */
    /* JADX WARN: Code duplicated, block: B:96:0x022e A[ADDED_TO_REGION] */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object d(Sb.a aVar, ArrayList arrayList, p077ed.c cVar) {
        q qVar;
        int i10;
        Object objD;
        String str;
        p pVar;
        int i11;
        p pVar2;
        p311t9.b bVar;
        Yb.d dVar;
        p pVar3;
        Pair pair;
        String str2;
        p057d9.b bVar2;
        p088f9.c cVar2;
        p088f9.c cVar3;
        String onesignalId;
        IamFetchRywTokenKey iamFetchRywTokenKey;
        Object objPrevious;
        String address;
        SubscriptionStatus status;
        Sb.a aVar2 = aVar;
        p215n9.e eVar = this.f8140c;
        if (cVar instanceof q) {
            qVar = (q) cVar;
            int i12 = qVar.f8160f;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                qVar.f8160f = i12 - Integer.MIN_VALUE;
            } else {
                qVar = new q(this, cVar);
            }
        } else {
            qVar = new q(this, cVar);
        }
        Object obj = qVar.f8158d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i13 = qVar.f8160f;
        if (i13 != 0) {
            try {
                if (i13 == 1) {
                    aVar2 = qVar.f8156b;
                    p pVar4 = qVar.f8155a;
                    kotlin.q.b(obj);
                    objD = obj;
                    i10 = 1;
                    pVar3 = pVar4;
                    try {
                        pair = (Pair) objD;
                        if (pair == null) {
                            return new E9.a(ExecutionResult.SUCCESS, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                        }
                        str2 = (String) pair.f31174a;
                        bVar2 = (p057d9.b) pair.f31175b;
                        if (bVar2 != null) {
                            cVar3 = pVar3.f8145h;
                            onesignalId = aVar2.getOnesignalId();
                            iamFetchRywTokenKey = IamFetchRywTokenKey.SUBSCRIPTION;
                            qVar.f8155a = pVar3;
                            qVar.f8156b = aVar2;
                            qVar.f8157c = str2;
                            qVar.f8160f = 2;
                            if (cVar3.a(onesignalId, iamFetchRywTokenKey, bVar2, qVar) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            cVar2 = pVar3.f8145h;
                            qVar.f8155a = pVar3;
                            qVar.f8156b = aVar2;
                            qVar.f8157c = str2;
                            qVar.f8160f = 3;
                            if (cVar2.c() == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                        str = str2;
                        pVar2 = pVar3;
                    } catch (p120h9.a e10) {
                        e = e10;
                        pVar = pVar3;
                        NetworkUtils.f25603a.getClass();
                        int i14 = e.f28705a;
                        i11 = b.f8148a[NetworkUtils.a(i14).ordinal()];
                        if (i11 == i10) {
                            return new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                        }
                        if (i11 != 2 || i11 == 3) {
                            return new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                        }
                        if (i11 == 4) {
                            return new E9.a(ExecutionResult.FAIL_UNAUTHORIZED, null, null, e.f28707c, null, null, null, 118, null);
                        }
                        if (i11 != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (i14 == 404 && pVar.f8144g.b(aVar2.getOnesignalId())) {
                            return new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                        }
                        ArrayList arrayListA = pVar.f8143f.a(aVar2.getAppId(), aVar2.getOnesignalId());
                        return arrayListA == null ? new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null) : new E9.a(ExecutionResult.FAIL_RETRY, null, arrayListA, e.f28707c, null, null, null, 114, null);
                    }
                } else {
                    if (i13 != 2 && i13 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = qVar.f8157c;
                    aVar2 = qVar.f8156b;
                    p pVar5 = qVar.f8155a;
                    kotlin.q.b(obj);
                    pVar2 = pVar5;
                }
                Yb.e eVar2 = pVar2.f8141d;
                bVar = pVar2.f8142e;
                dVar = (Yb.d) eVar2.n(aVar2.getSubscriptionId());
                if (dVar != null) {
                    p136i9.g.f0(dVar, "id", str, "HYDRATE", 8);
                }
                if (Intrinsics.a(bVar.f().getPushSubscriptionId(), aVar2.getSubscriptionId())) {
                    bVar.f().h0(str);
                }
                return new E9.a(ExecutionResult.SUCCESS, H.d(new Pair(aVar2.getSubscriptionId(), str)), null, null, null, null, null, 124, null);
            } catch (p120h9.a e11) {
                e = e11;
                i10 = 1;
                pVar = eVar;
                NetworkUtils.f25603a.getClass();
                int i15 = e.f28705a;
                i11 = b.f8148a[NetworkUtils.a(i15).ordinal()];
                if (i11 == i10) {
                    return new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                }
                if (i11 != 2) {
                }
                return new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
            }
        }
        kotlin.q.b(obj);
        if (arrayList == null || !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((E9.e) it.next()) instanceof Sb.c) {
                    return new E9.a(ExecutionResult.SUCCESS, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                }
            }
        }
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!(((E9.e) objPrevious) instanceof Sb.r));
        Sb.r rVar = (Sb.r) objPrevious;
        boolean enabled = rVar != null ? rVar.getEnabled() : aVar.getEnabled();
        if (rVar == null || (address = rVar.getAddress()) == null) {
            address = aVar.getAddress();
        }
        String str3 = address;
        if (rVar == null || (status = rVar.getStatus()) == null) {
            status = aVar.getStatus();
        }
        try {
            SubscriptionObjectType subscriptionObjectTypeC = c(aVar.getType());
            Boolean boolValueOf = Boolean.valueOf(enabled);
            Integer num = new Integer(status.getValue());
            p041c9.j.f16545a.getClass();
            String strA = p041c9.j.a();
            String str4 = Build.MODEL;
            String str5 = Build.VERSION.RELEASE;
            p041c9.m.f16553a.getClass();
            Boolean boolValueOf2 = Boolean.valueOf(p041c9.m.a());
            p041c9.c cVar4 = p041c9.c.f16540a;
            Context contextF = eVar.f();
            cVar4.getClass();
            Integer numB = p041c9.c.b(contextF);
            String strA2 = p041c9.c.a(eVar.f());
            AndroidUtils androidUtils = AndroidUtils.f25600a;
            Context contextF2 = eVar.f();
            androidUtils.getClass();
            Jb.h hVar = new Jb.h(null, subscriptionObjectTypeC, str3, boolValueOf, num, strA, str4, str5, boolValueOf2, numB, strA2, AndroidUtils.a(contextF2));
            d dVarA = Tb.b.a(aVar2, aVar.getOnesignalId(), this.f8146i, this.f8147j);
            Jb.c cVar5 = this.f8138a;
            String appId = aVar.getAppId();
            String str6 = dVarA.f8066a;
            String str7 = dVarA.f8067b;
            String str8 = dVarA.f8068c;
            qVar.f8155a = this;
            qVar.f8156b = aVar2;
            qVar.f8160f = 1;
            i10 = 1;
            try {
                objD = cVar5.d(appId, str6, str7, hVar, str8, qVar);
                if (objD == coroutineSingletons) {
                    return coroutineSingletons;
                }
                pVar3 = this;
                pair = (Pair) objD;
                if (pair == null) {
                    return new E9.a(ExecutionResult.SUCCESS, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                }
                str2 = (String) pair.f31174a;
                bVar2 = (p057d9.b) pair.f31175b;
                if (bVar2 != null) {
                    cVar3 = pVar3.f8145h;
                    onesignalId = aVar2.getOnesignalId();
                    iamFetchRywTokenKey = IamFetchRywTokenKey.SUBSCRIPTION;
                    qVar.f8155a = pVar3;
                    qVar.f8156b = aVar2;
                    qVar.f8157c = str2;
                    qVar.f8160f = 2;
                    if (cVar3.a(onesignalId, iamFetchRywTokenKey, bVar2, qVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    cVar2 = pVar3.f8145h;
                    qVar.f8155a = pVar3;
                    qVar.f8156b = aVar2;
                    qVar.f8157c = str2;
                    qVar.f8160f = 3;
                    if (cVar2.c() == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                str = str2;
                pVar2 = pVar3;
                Yb.e eVar3 = pVar2.f8141d;
                bVar = pVar2.f8142e;
                dVar = (Yb.d) eVar3.n(aVar2.getSubscriptionId());
                if (dVar != null) {
                    p136i9.g.f0(dVar, "id", str, "HYDRATE", 8);
                }
                if (Intrinsics.a(bVar.f().getPushSubscriptionId(), aVar2.getSubscriptionId())) {
                    bVar.f().h0(str);
                }
                return new E9.a(ExecutionResult.SUCCESS, H.d(new Pair(aVar2.getSubscriptionId(), str)), null, null, null, null, null, 124, null);
            } catch (p120h9.a e12) {
                e = e12;
                pVar = this;
                NetworkUtils.f25603a.getClass();
                int i16 = e.f28705a;
                i11 = b.f8148a[NetworkUtils.a(i16).ordinal()];
                if (i11 == i10) {
                    return new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                }
                if (i11 != 2) {
                }
                return new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
            }
        } catch (p120h9.a e13) {
            e = e13;
            i10 = 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0095  */
    /* JADX WARN: Code duplicated, block: B:33:0x0098  */
    /* JADX WARN: Code duplicated, block: B:35:0x009b  */
    /* JADX WARN: Code duplicated, block: B:36:0x00af  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:51:0x0118  */
    /* JADX WARN: Code duplicated, block: B:52:0x012c  */
    /* JADX WARN: Code duplicated, block: B:59:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:? A[LOOP:0: B:44:0x00d7->B:60:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object e(Sb.c cVar, p077ed.c cVar2) {
        r rVar;
        p pVar;
        int i10;
        int i11;
        E9.a aVar;
        List listG;
        Iterator it;
        Sb.c cVar3 = cVar;
        if (cVar2 instanceof r) {
            rVar = (r) cVar2;
            int i12 = rVar.f8165e;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                rVar.f8165e = i12 - Integer.MIN_VALUE;
            } else {
                rVar = new r(this, cVar2);
            }
        } else {
            rVar = new r(this, cVar2);
        }
        Object obj = rVar.f8163c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i13 = rVar.f8165e;
        if (i13 == 0) {
            kotlin.q.b(obj);
            String strB = Tb.b.b(cVar3, this.f8146i, this.f8147j);
            try {
                Jb.c cVar4 = this.f8138a;
                String appId = cVar.getAppId();
                String subscriptionId = cVar.getSubscriptionId();
                rVar.f8161a = this;
                rVar.f8162b = cVar3;
                rVar.f8165e = 1;
                if (cVar4.a(appId, subscriptionId, strB, rVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                pVar = this;
            } catch (p120h9.a e10) {
                e = e10;
                pVar = this;
                NetworkUtils.f25603a.getClass();
                i10 = e.f28705a;
                i11 = b.f8148a[NetworkUtils.a(i10).ordinal()];
                if (i11 != 1) {
                    if (i11 != 4) {
                        return new E9.a(ExecutionResult.FAIL_UNAUTHORIZED, null, null, e.f28707c, null, null, null, 118, null);
                    }
                    if (i11 != 5) {
                        return new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                    }
                    if (i10 == 404) {
                        listG = p174kotlin.collections.p.g(cVar3.getOnesignalId(), cVar3.getSubscriptionId());
                        if ((listG instanceof Collection) || !listG.isEmpty()) {
                            it = listG.iterator();
                            while (it.hasNext()) {
                                if (pVar.f8144g.b((String) it.next())) {
                                    aVar = new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                                }
                            }
                        }
                    }
                    return new E9.a(ExecutionResult.SUCCESS, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                }
                aVar = new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                return aVar;
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar3 = rVar.f8162b;
            pVar = rVar.f8161a;
            try {
                kotlin.q.b(obj);
            } catch (p120h9.a e11) {
                e = e11;
                NetworkUtils.f25603a.getClass();
                i10 = e.f28705a;
                i11 = b.f8148a[NetworkUtils.a(i10).ordinal()];
                if (i11 != 1) {
                    if (i11 != 4) {
                        return new E9.a(ExecutionResult.FAIL_UNAUTHORIZED, null, null, e.f28707c, null, null, null, 118, null);
                    }
                    if (i11 != 5) {
                        return new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                    }
                    if (i10 == 404) {
                        listG = p174kotlin.collections.p.g(cVar3.getOnesignalId(), cVar3.getSubscriptionId());
                        if (listG instanceof Collection) {
                            it = listG.iterator();
                            while (it.hasNext()) {
                                if (pVar.f8144g.b((String) it.next())) {
                                    aVar = new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                                }
                            }
                        } else {
                            it = listG.iterator();
                            while (it.hasNext()) {
                                if (pVar.f8144g.b((String) it.next())) {
                                    aVar = new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                                }
                            }
                        }
                    }
                    return new E9.a(ExecutionResult.SUCCESS, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                }
                aVar = new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                return aVar;
            }
        }
        pVar.f8141d.x(cVar3.getSubscriptionId(), "HYDRATE");
        return new E9.a(ExecutionResult.SUCCESS, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object f(Sb.q qVar, p077ed.c cVar) {
        s sVar;
        E9.a aVar;
        if (cVar instanceof s) {
            sVar = (s) cVar;
            int i10 = sVar.f8168c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                sVar.f8168c = i10 - Integer.MIN_VALUE;
            } else {
                sVar = new s(this, cVar);
            }
        } else {
            sVar = new s(this, cVar);
        }
        s sVar2 = sVar;
        Object obj = sVar2.f8166a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = sVar2.f8168c;
        int i12 = 1;
        try {
            if (i11 == 0) {
                kotlin.q.b(obj);
                d dVarA = Tb.b.a(qVar, qVar.getOnesignalId(), this.f8146i, this.f8147j);
                Jb.c cVar2 = this.f8138a;
                String appId = qVar.getAppId();
                String subscriptionId = qVar.getSubscriptionId();
                String str = dVarA.f8066a;
                String str2 = dVarA.f8067b;
                String str3 = dVarA.f8068c;
                sVar2.f8168c = 1;
                if (cVar2.c(appId, subscriptionId, str, str2, str3, sVar2) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            i12 = 0;
            return new E9.a(ExecutionResult.SUCCESS, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
        } catch (p120h9.a e10) {
            NetworkUtils.f25603a.getClass();
            int i13 = b.f8148a[NetworkUtils.a(e10.f28705a).ordinal()];
            if (i13 == i12) {
                aVar = new E9.a(ExecutionResult.FAIL_RETRY, null, null, e10.f28707c, null, null, null, 118, null);
            } else {
                if (i13 != 4) {
                    return new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                }
                aVar = new E9.a(ExecutionResult.FAIL_UNAUTHORIZED, null, null, e10.f28707c, null, null, null, 118, null);
            }
            return aVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0156  */
    /* JADX WARN: Code duplicated, block: B:52:0x0159  */
    /* JADX WARN: Code duplicated, block: B:54:0x015c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0170  */
    /* JADX WARN: Code duplicated, block: B:57:0x0174  */
    /* JADX WARN: Code duplicated, block: B:59:0x018a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0194  */
    /* JADX WARN: Code duplicated, block: B:65:0x019e  */
    /* JADX WARN: Code duplicated, block: B:71:0x01da  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:76:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:78:0x020a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0214  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:82:0x0244  */
    /* JADX WARN: Code duplicated, block: B:84:0x0281  */
    /* JADX WARN: Code duplicated, block: B:85:0x0295  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:? A[LOOP:0: B:63:0x0198->B:98:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object g(Sb.r rVar, List list, p077ed.c cVar) {
        t tVar;
        Sb.r rVar2;
        p pVar;
        Sb.r rVar3;
        Object objB;
        p pVar2;
        Sb.r rVar4;
        int i10;
        int i11;
        String strA;
        String subscriptionId;
        Yb.d dVar;
        Integer numValueOf;
        Pair pair;
        p311t9.b bVar;
        List listG;
        Iterator it;
        p215n9.e eVar = this.f8140c;
        if (cVar instanceof t) {
            tVar = (t) cVar;
            int i12 = tVar.f8174f;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                tVar.f8174f = i12 - Integer.MIN_VALUE;
            } else {
                tVar = new t(this, cVar);
            }
        } else {
            tVar = new t(this, cVar);
        }
        Object obj = tVar.f8172d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i13 = tVar.f8174f;
        try {
            if (i13 != 0) {
                if (i13 == 1) {
                    rVar4 = tVar.f8171c;
                    Sb.r rVar5 = tVar.f8170b;
                    pVar2 = tVar.f8169a;
                    try {
                        kotlin.q.b(obj);
                        rVar2 = rVar4;
                        objB = obj;
                        rVar3 = rVar5;
                    } catch (p120h9.a e10) {
                        e = e10;
                        pVar = pVar2;
                    }
                } else {
                    if (i13 != 2 && i13 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    rVar4 = tVar.f8170b;
                    pVar = tVar.f8169a;
                    try {
                        kotlin.q.b(obj);
                        return new E9.a(ExecutionResult.SUCCESS, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                    } catch (p120h9.a e11) {
                        e = e11;
                    }
                }
                NetworkUtils.f25603a.getClass();
                i10 = e.f28705a;
                i11 = b.f8148a[NetworkUtils.a(i10).ordinal()];
                if (i11 == 1) {
                    return new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                }
                if (i11 == 4) {
                    return new E9.a(ExecutionResult.FAIL_UNAUTHORIZED, null, null, e.f28707c, null, null, null, 118, null);
                }
                if (i11 != 5) {
                    return new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                }
                if (i10 == 404) {
                    listG = p174kotlin.collections.p.g(rVar4.getOnesignalId(), rVar4.getSubscriptionId());
                    if ((listG instanceof Collection) || !listG.isEmpty()) {
                        it = listG.iterator();
                        while (it.hasNext()) {
                            if (pVar.f8144g.b((String) it.next())) {
                                return new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                            }
                        }
                    }
                }
                p041c9.d.f16542a.getClass();
                strA = p041c9.d.a();
                subscriptionId = rVar4.getSubscriptionId();
                dVar = (Yb.d) pVar.f8141d.n(subscriptionId);
                if (dVar != null) {
                    p136i9.g.f0(dVar, "id", strA, "HYDRATE", 8);
                }
                if (dVar != null) {
                    p136i9.g.X(dVar, "remoteDisabledReason", 0, "HYDRATE", 8);
                }
                if (dVar != null) {
                    Ub.c.f8394e.getClass();
                    pair = Ub.c.a.a(dVar);
                } else {
                    SubscriptionStatus.Companion companion = SubscriptionStatus.INSTANCE;
                    numValueOf = Integer.valueOf(rVar4.getStatus().getValue());
                    companion.getClass();
                    if (SubscriptionStatus.Companion.b(numValueOf) != null) {
                        pair = new Pair(Boolean.TRUE, SubscriptionStatus.SUBSCRIBED);
                    } else {
                        pair = new Pair(Boolean.valueOf(rVar4.getEnabled()), rVar4.getStatus());
                    }
                }
                boolean zBooleanValue = ((Boolean) pair.f31174a).booleanValue();
                SubscriptionStatus subscriptionStatus = (SubscriptionStatus) pair.f31175b;
                bVar = pVar.f8142e;
                if (Intrinsics.a(bVar.f().getPushSubscriptionId(), subscriptionId)) {
                    bVar.f().h0(strA);
                }
                return new E9.a(ExecutionResult.FAIL_NORETRY, null, C2979o.c(new Sb.a(rVar4.getAppId(), rVar4.getOnesignalId(), rVar4.getExternalId(), strA, rVar4.getType(), zBooleanValue, rVar4.getAddress(), subscriptionStatus)), null, null, null, null, 122, null);
            }
            kotlin.q.b(obj);
            Object objP = CollectionsKt.P(list);
            Intrinsics.d(objP, "null cannot be cast to non-null type com.onesignal.user.internal.operations.UpdateSubscriptionOperation");
            rVar2 = (Sb.r) objP;
            try {
                SubscriptionObjectType subscriptionObjectTypeC = c(rVar2.getType());
                String address = rVar2.getAddress();
                Boolean boolValueOf = Boolean.valueOf(rVar2.getEnabled());
                Integer num = new Integer(rVar2.getStatus().getValue());
                p041c9.j.f16545a.getClass();
                String strA2 = p041c9.j.a();
                String str = Build.MODEL;
                String str2 = Build.VERSION.RELEASE;
                p041c9.m.f16553a.getClass();
                Boolean boolValueOf2 = Boolean.valueOf(p041c9.m.a());
                p041c9.c cVar2 = p041c9.c.f16540a;
                Context contextF = eVar.f();
                cVar2.getClass();
                Integer numB = p041c9.c.b(contextF);
                String strA3 = p041c9.c.a(eVar.f());
                AndroidUtils androidUtils = AndroidUtils.f25600a;
                Context contextF2 = eVar.f();
                androidUtils.getClass();
                Jb.h hVar = new Jb.h(null, subscriptionObjectTypeC, address, boolValueOf, num, strA2, str, str2, boolValueOf2, numB, strA3, AndroidUtils.a(contextF2));
                String strB = Tb.b.b(rVar2, this.f8146i, this.f8147j);
                Jb.c cVar3 = this.f8138a;
                String appId = rVar2.getAppId();
                String subscriptionId2 = rVar2.getSubscriptionId();
                tVar.f8169a = this;
                rVar3 = rVar;
                tVar.f8170b = rVar3;
                tVar.f8171c = rVar2;
                tVar.f8174f = 1;
                objB = cVar3.b(appId, subscriptionId2, hVar, strB, tVar);
                if (objB == coroutineSingletons) {
                    return coroutineSingletons;
                }
                pVar2 = this;
            } catch (p120h9.a e12) {
                e = e12;
                pVar = this;
                rVar4 = rVar2;
                NetworkUtils.f25603a.getClass();
                i10 = e.f28705a;
                i11 = b.f8148a[NetworkUtils.a(i10).ordinal()];
                if (i11 == 1) {
                    return new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                }
                if (i11 == 4) {
                    return new E9.a(ExecutionResult.FAIL_UNAUTHORIZED, null, null, e.f28707c, null, null, null, 118, null);
                }
                if (i11 != 5) {
                    return new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                }
                if (i10 == 404) {
                    listG = p174kotlin.collections.p.g(rVar4.getOnesignalId(), rVar4.getSubscriptionId());
                    if (listG instanceof Collection) {
                        it = listG.iterator();
                        while (it.hasNext()) {
                            if (pVar.f8144g.b((String) it.next())) {
                                return new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                            }
                        }
                    } else {
                        it = listG.iterator();
                        while (it.hasNext()) {
                            if (pVar.f8144g.b((String) it.next())) {
                                return new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                            }
                        }
                    }
                }
                p041c9.d.f16542a.getClass();
                strA = p041c9.d.a();
                subscriptionId = rVar4.getSubscriptionId();
                dVar = (Yb.d) pVar.f8141d.n(subscriptionId);
                if (dVar != null) {
                    p136i9.g.f0(dVar, "id", strA, "HYDRATE", 8);
                }
                if (dVar != null) {
                    p136i9.g.X(dVar, "remoteDisabledReason", 0, "HYDRATE", 8);
                }
                if (dVar != null) {
                    Ub.c.f8394e.getClass();
                    pair = Ub.c.a.a(dVar);
                } else {
                    SubscriptionStatus.Companion companion2 = SubscriptionStatus.INSTANCE;
                    numValueOf = Integer.valueOf(rVar4.getStatus().getValue());
                    companion2.getClass();
                    if (SubscriptionStatus.Companion.b(numValueOf) != null) {
                        pair = new Pair(Boolean.TRUE, SubscriptionStatus.SUBSCRIBED);
                    } else {
                        pair = new Pair(Boolean.valueOf(rVar4.getEnabled()), rVar4.getStatus());
                    }
                }
                boolean zBooleanValue2 = ((Boolean) pair.f31174a).booleanValue();
                SubscriptionStatus subscriptionStatus2 = (SubscriptionStatus) pair.f31175b;
                bVar = pVar.f8142e;
                if (Intrinsics.a(bVar.f().getPushSubscriptionId(), subscriptionId)) {
                    bVar.f().h0(strA);
                }
                return new E9.a(ExecutionResult.FAIL_NORETRY, null, C2979o.c(new Sb.a(rVar4.getAppId(), rVar4.getOnesignalId(), rVar4.getExternalId(), strA, rVar4.getType(), zBooleanValue2, rVar4.getAddress(), subscriptionStatus2)), null, null, null, null, 122, null);
            }
            p057d9.b bVar2 = (p057d9.b) objB;
            if (bVar2 != null) {
                p088f9.c cVar4 = pVar2.f8145h;
                String onesignalId = rVar3.getOnesignalId();
                IamFetchRywTokenKey iamFetchRywTokenKey = IamFetchRywTokenKey.SUBSCRIPTION;
                tVar.f8169a = pVar2;
                tVar.f8170b = rVar2;
                tVar.f8171c = null;
                tVar.f8174f = 2;
                if (cVar4.a(onesignalId, iamFetchRywTokenKey, bVar2, tVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                p088f9.c cVar5 = pVar2.f8145h;
                tVar.f8169a = pVar2;
                tVar.f8170b = rVar2;
                tVar.f8171c = null;
                tVar.f8174f = 3;
                if (cVar5.c() == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return new E9.a(ExecutionResult.SUCCESS, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
        } catch (p120h9.a e13) {
            e = e13;
            pVar = pVar2;
            rVar4 = rVar2;
            NetworkUtils.f25603a.getClass();
            i10 = e.f28705a;
            i11 = b.f8148a[NetworkUtils.a(i10).ordinal()];
            if (i11 == 1) {
                return new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
            }
            if (i11 == 4) {
                return new E9.a(ExecutionResult.FAIL_UNAUTHORIZED, null, null, e.f28707c, null, null, null, 118, null);
            }
            if (i11 != 5) {
                return new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
            }
            if (i10 == 404) {
                listG = p174kotlin.collections.p.g(rVar4.getOnesignalId(), rVar4.getSubscriptionId());
                if (listG instanceof Collection) {
                    it = listG.iterator();
                    while (it.hasNext()) {
                        if (pVar.f8144g.b((String) it.next())) {
                            return new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                        }
                    }
                } else {
                    it = listG.iterator();
                    while (it.hasNext()) {
                        if (pVar.f8144g.b((String) it.next())) {
                            return new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                        }
                    }
                }
            }
            p041c9.d.f16542a.getClass();
            strA = p041c9.d.a();
            subscriptionId = rVar4.getSubscriptionId();
            dVar = (Yb.d) pVar.f8141d.n(subscriptionId);
            if (dVar != null) {
                p136i9.g.f0(dVar, "id", strA, "HYDRATE", 8);
            }
            if (dVar != null) {
                p136i9.g.X(dVar, "remoteDisabledReason", 0, "HYDRATE", 8);
            }
            if (dVar != null) {
                Ub.c.f8394e.getClass();
                pair = Ub.c.a.a(dVar);
            } else {
                SubscriptionStatus.Companion companion3 = SubscriptionStatus.INSTANCE;
                numValueOf = Integer.valueOf(rVar4.getStatus().getValue());
                companion3.getClass();
                if (SubscriptionStatus.Companion.b(numValueOf) != null) {
                    pair = new Pair(Boolean.TRUE, SubscriptionStatus.SUBSCRIBED);
                } else {
                    pair = new Pair(Boolean.valueOf(rVar4.getEnabled()), rVar4.getStatus());
                }
            }
            boolean zBooleanValue3 = ((Boolean) pair.f31174a).booleanValue();
            SubscriptionStatus subscriptionStatus3 = (SubscriptionStatus) pair.f31175b;
            bVar = pVar.f8142e;
            if (Intrinsics.a(bVar.f().getPushSubscriptionId(), subscriptionId)) {
                bVar.f().h0(strA);
            }
            return new E9.a(ExecutionResult.FAIL_NORETRY, null, C2979o.c(new Sb.a(rVar4.getAppId(), rVar4.getOnesignalId(), rVar4.getExternalId(), strA, rVar4.getType(), zBooleanValue3, rVar4.getAddress(), subscriptionStatus3)), null, null, null, null, 122, null);
        }
    }
}
