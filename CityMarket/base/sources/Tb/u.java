package Tb;

import com.onesignal.common.NetworkUtils;
import com.onesignal.common.consistency.enums.IamFetchRywTokenKey;
import com.onesignal.core.internal.operations.ExecutionResult;
import com.onesignal.debug.LogLevel;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.I;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdateUserOperationExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0014BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"LTb/u;", "LE9/b;", "LJb/d;", "_userBackend", "LPb/b;", "_identityModelStore", "LWb/b;", "_propertiesModelStore", "LLb/a;", "_buildUserService", "LVb/a;", "_newRecordState", "Lf9/c;", "_consistencyManager", "LQb/c;", "_jwtTokenStore", "Lu9/d;", "_identityVerificationService", "<init>", "(LJb/d;LPb/b;LWb/b;LLb/a;LVb/a;Lf9/c;LQb/c;Lu9/d;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class u implements E9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Jb.d f8175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Pb.b f8176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Wb.b f8177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Lb.a f8178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Vb.a f8179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p088f9.c f8180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Qb.c f8181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final p327u9.d f8182h;

    /* JADX INFO: compiled from: UpdateUserOperationExecutor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006¨\u0006\f"}, d2 = {"LTb/u$a;", "", "<init>", "()V", "", "DELETE_TAG", "Ljava/lang/String;", "SET_PROPERTY", "SET_TAG", "TRACK_PURCHASE", "TRACK_SESSION_END", "TRACK_SESSION_START", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: UpdateUserOperationExecutor.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8183a;

        static {
            int[] iArr = new int[NetworkUtils.ResponseStatusType.values().length];
            try {
                iArr[NetworkUtils.ResponseStatusType.RETRYABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NetworkUtils.ResponseStatusType.UNAUTHORIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NetworkUtils.ResponseStatusType.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f8183a = iArr;
        }
    }

    /* JADX INFO: compiled from: UpdateUserOperationExecutor.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.user.internal.operations.impl.executors.UpdateUserOperationExecutor", f = "UpdateUserOperationExecutor.kt", l = {149, 160, 162}, m = "execute")
    public static final class c extends p077ed.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public u f8184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List f8185b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f8186c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f8187d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public /* synthetic */ Object f8188e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f8190g;

        public c(p045cd.b<? super c> bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f8188e = obj;
            this.f8190g |= Integer.MIN_VALUE;
            return u.this.a(null, this);
        }
    }

    static {
        new a(null);
    }

    public u(@NotNull Jb.d _userBackend, @NotNull Pb.b _identityModelStore, @NotNull Wb.b _propertiesModelStore, @NotNull Lb.a _buildUserService, @NotNull Vb.a _newRecordState, @NotNull p088f9.c _consistencyManager, @NotNull Qb.c _jwtTokenStore, @NotNull p327u9.d _identityVerificationService) {
        Intrinsics.checkNotNullParameter(_userBackend, "_userBackend");
        Intrinsics.checkNotNullParameter(_identityModelStore, "_identityModelStore");
        Intrinsics.checkNotNullParameter(_propertiesModelStore, "_propertiesModelStore");
        Intrinsics.checkNotNullParameter(_buildUserService, "_buildUserService");
        Intrinsics.checkNotNullParameter(_newRecordState, "_newRecordState");
        Intrinsics.checkNotNullParameter(_consistencyManager, "_consistencyManager");
        Intrinsics.checkNotNullParameter(_jwtTokenStore, "_jwtTokenStore");
        Intrinsics.checkNotNullParameter(_identityVerificationService, "_identityVerificationService");
        this.f8175a = _userBackend;
        this.f8176b = _identityModelStore;
        this.f8177c = _propertiesModelStore;
        this.f8178d = _buildUserService;
        this.f8179e = _newRecordState;
        this.f8180f = _consistencyManager;
        this.f8181g = _jwtTokenStore;
        this.f8182h = _identityVerificationService;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:152:0x0419 A[Catch: a -> 0x0436, TryCatch #1 {a -> 0x0436, blocks: (B:150:0x0415, B:152:0x0419, B:159:0x0438), top: B:215:0x0415 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x0430 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:159:0x0438 A[Catch: a -> 0x0436, TRY_LEAVE, TryCatch #1 {a -> 0x0436, blocks: (B:150:0x0415, B:152:0x0419, B:159:0x0438), top: B:215:0x0415 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x044e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:164:0x0461 A[Catch: a -> 0x0496, TryCatch #2 {a -> 0x0496, blocks: (B:162:0x044f, B:164:0x0461, B:165:0x0465, B:167:0x046b, B:170:0x047b, B:173:0x0498, B:175:0x049c, B:176:0x04b1, B:178:0x04b6), top: B:216:0x044f }] */
    /* JADX WARN: Code duplicated, block: B:167:0x046b A[Catch: a -> 0x0496, TRY_LEAVE, TryCatch #2 {a -> 0x0496, blocks: (B:162:0x044f, B:164:0x0461, B:165:0x0465, B:167:0x046b, B:170:0x047b, B:173:0x0498, B:175:0x049c, B:176:0x04b1, B:178:0x04b6), top: B:216:0x044f }] */
    /* JADX WARN: Code duplicated, block: B:191:0x04f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:192:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:194:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:195:0x050e  */
    /* JADX WARN: Code duplicated, block: B:203:0x0535  */
    /* JADX WARN: Code duplicated, block: B:205:0x054a  */
    /* JADX WARN: Code duplicated, block: B:207:0x055c  */
    /* JADX WARN: Code duplicated, block: B:209:0x0579  */
    /* JADX WARN: Code duplicated, block: B:229:0x0498 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x047b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x04b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x04b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x049c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x0465 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Failed to find 'out' block for switch in B:59:0x019f. Please report as an issue. */
    @Override // E9.b
    @Nullable
    public final Object a(@NotNull List<? extends E9.e> list, @NotNull p045cd.b<? super E9.a> bVar) throws Exception {
        c cVar;
        int i10;
        int i11;
        u uVar;
        String str;
        String str2;
        u uVar2;
        Jb.f fVar;
        Jb.f fVar2;
        String string;
        String string2;
        BigDecimal amountSpent;
        List list2;
        p057d9.b bVar2;
        p088f9.c cVar2;
        p088f9.c cVar3;
        IamFetchRywTokenKey iamFetchRywTokenKey;
        int i12;
        int i13;
        E9.a aVar;
        List<E9.e> list3;
        boolean z10;
        Wb.b bVar3;
        List list4;
        if (bVar instanceof c) {
            cVar = (c) bVar;
            int i14 = cVar.f8190g;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                cVar.f8190g = i14 - Integer.MIN_VALUE;
            } else {
                cVar = new c(bVar);
            }
        } else {
            cVar = new c(bVar);
        }
        Object obj = cVar.f8188e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i15 = cVar.f8190g;
        if (i15 != 0) {
            if (i15 != 1) {
                if (i15 == 2) {
                    str = cVar.f8187d;
                    str2 = cVar.f8186c;
                    List list5 = cVar.f8185b;
                    uVar = cVar.f8184a;
                    list4 = list5;
                } else {
                    if (i15 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = cVar.f8187d;
                    str2 = cVar.f8186c;
                    List list6 = cVar.f8185b;
                    uVar = cVar.f8184a;
                    list4 = list6;
                }
                try {
                    kotlin.q.b(obj);
                    i10 = 1;
                    i11 = 2;
                    list3 = list4;
                    try {
                        if (Intrinsics.a(uVar.f8176b.f().getOnesignalId(), str)) {
                            for (E9.e eVar : list3) {
                                z10 = eVar instanceof Sb.l;
                                bVar3 = uVar.f8177c;
                                if (z10) {
                                    p136i9.g.f0(bVar3.f().getTags(), ((Sb.l) eVar).getKey(), ((Sb.l) eVar).getValue(), "HYDRATE", 8);
                                } else if (eVar instanceof Sb.d) {
                                    p136i9.g.e0(bVar3.f().getTags(), ((Sb.d) eVar).getKey(), null, "HYDRATE", 8);
                                } else if (eVar instanceof Sb.k) {
                                    p136i9.g.b0(bVar3.f(), ((Sb.k) eVar).getProperty(), ((Sb.k) eVar).getValue(), "HYDRATE", 8);
                                }
                            }
                        }
                        return new E9.a(ExecutionResult.SUCCESS, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                    } catch (p120h9.a e10) {
                        e = e10;
                    }
                } catch (p120h9.a e11) {
                    e = e11;
                    i10 = 1;
                    i11 = 2;
                }
            } else {
                str = cVar.f8187d;
                str2 = cVar.f8186c;
                List list7 = cVar.f8185b;
                uVar2 = cVar.f8184a;
                try {
                    kotlin.q.b(obj);
                    i10 = 1;
                    i11 = 2;
                    list2 = list7;
                    try {
                        bVar2 = (p057d9.b) obj;
                        if (bVar2 != null) {
                            cVar3 = uVar2.f8180f;
                            iamFetchRywTokenKey = IamFetchRywTokenKey.USER;
                            cVar.f8184a = uVar2;
                            cVar.f8185b = list2;
                            cVar.f8186c = str2;
                            cVar.f8187d = str;
                            cVar.f8190g = i11;
                            if (cVar3.a(str, iamFetchRywTokenKey, bVar2, cVar) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            cVar2 = uVar2.f8180f;
                            cVar.f8184a = uVar2;
                            cVar.f8185b = list2;
                            cVar.f8186c = str2;
                            cVar.f8187d = str;
                            cVar.f8190g = 3;
                            if (cVar2.c() == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                        uVar = uVar2;
                        list3 = list2;
                        if (Intrinsics.a(uVar.f8176b.f().getOnesignalId(), str)) {
                            while (r0.hasNext()) {
                                z10 = eVar instanceof Sb.l;
                                bVar3 = uVar.f8177c;
                                if (z10) {
                                    p136i9.g.f0(bVar3.f().getTags(), ((Sb.l) eVar).getKey(), ((Sb.l) eVar).getValue(), "HYDRATE", 8);
                                } else if (eVar instanceof Sb.d) {
                                    p136i9.g.e0(bVar3.f().getTags(), ((Sb.d) eVar).getKey(), null, "HYDRATE", 8);
                                } else if (eVar instanceof Sb.k) {
                                    p136i9.g.b0(bVar3.f(), ((Sb.k) eVar).getProperty(), ((Sb.k) eVar).getValue(), "HYDRATE", 8);
                                }
                            }
                        }
                        return new E9.a(ExecutionResult.SUCCESS, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                    } catch (p120h9.a e12) {
                        e = e12;
                        uVar = uVar2;
                    }
                } catch (p120h9.a e13) {
                    e = e13;
                    uVar = uVar2;
                    i10 = 1;
                    i11 = 2;
                }
            }
            i10 = 1;
            i11 = 2;
            NetworkUtils.f25603a.getClass();
            i12 = e.f28705a;
            i13 = b.f8183a[NetworkUtils.a(i12).ordinal()];
            if (i13 != i10) {
                aVar = new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
            } else {
                if (i13 != i11) {
                    if (i13 != 3) {
                        return new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                    }
                    if (i12 != 404 && uVar.f8179e.b(str)) {
                        return new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                    }
                    ArrayList arrayListA = uVar.f8178d.a(str2, str);
                    return arrayListA == null ? new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null) : new E9.a(ExecutionResult.FAIL_RETRY, null, arrayListA, e.f28707c, null, null, null, 114, null);
                }
                aVar = new E9.a(ExecutionResult.FAIL_UNAUTHORIZED, null, null, e.f28707c, null, null, null, 118, null);
            }
            return aVar;
        }
        kotlin.q.b(obj);
        S9.a.f(LogLevel.DEBUG, "UpdateUserOperationExecutor(operation: " + list + ')');
        Jb.f fVar3 = new Jb.f(null, null, null, null, null, null, 63, null);
        Jb.e eVar2 = new Jb.e(null, null, null, null, 15, null);
        ArrayList arrayList = (ArrayList) list;
        Iterator it = arrayList.iterator();
        Jb.f propertiesObject = fVar3;
        boolean z11 = false;
        Jb.e eVar3 = eVar2;
        String onesignalId = null;
        String appId = null;
        while (it.hasNext()) {
            E9.e eVar4 = (E9.e) it.next();
            boolean z12 = eVar4 instanceof Sb.l;
            Map<String, String> map = propertiesObject.f3864a;
            if (z12) {
                if (appId == null) {
                    Sb.l lVar = (Sb.l) eVar4;
                    appId = lVar.getAppId();
                    onesignalId = lVar.getOnesignalId();
                }
                Sb.l operation = (Sb.l) eVar4;
                m.f8119a.getClass();
                Intrinsics.checkNotNullParameter(operation, "operation");
                Intrinsics.checkNotNullParameter(propertiesObject, "propertiesObject");
                LinkedHashMap linkedHashMapQ = map != null ? I.q(map) : null;
                if (linkedHashMapQ == null) {
                    linkedHashMapQ = new LinkedHashMap();
                }
                linkedHashMapQ.put(operation.getKey(), operation.getValue());
                fVar = new Jb.f(linkedHashMapQ, propertiesObject.f3865b, propertiesObject.f3866c, propertiesObject.f3867d, propertiesObject.f3868e, propertiesObject.f3869f);
            } else if (eVar4 instanceof Sb.d) {
                if (appId == null) {
                    Sb.d dVar = (Sb.d) eVar4;
                    appId = dVar.getAppId();
                    onesignalId = dVar.getOnesignalId();
                }
                Sb.d operation2 = (Sb.d) eVar4;
                m.f8119a.getClass();
                Intrinsics.checkNotNullParameter(operation2, "operation");
                Intrinsics.checkNotNullParameter(propertiesObject, "propertiesObject");
                LinkedHashMap linkedHashMapQ2 = map != null ? I.q(map) : null;
                if (linkedHashMapQ2 == null) {
                    linkedHashMapQ2 = new LinkedHashMap();
                }
                linkedHashMapQ2.put(operation2.getKey(), null);
                fVar = new Jb.f(linkedHashMapQ2, propertiesObject.f3865b, propertiesObject.f3866c, propertiesObject.f3867d, propertiesObject.f3868e, propertiesObject.f3869f);
            } else if (eVar4 instanceof Sb.k) {
                if (appId == null) {
                    Sb.k kVar = (Sb.k) eVar4;
                    appId = kVar.getAppId();
                    onesignalId = kVar.getOnesignalId();
                }
                Sb.k operation3 = (Sb.k) eVar4;
                m.f8119a.getClass();
                Intrinsics.checkNotNullParameter(operation3, "operation");
                Intrinsics.checkNotNullParameter(propertiesObject, "propertiesObject");
                String property = operation3.getProperty();
                switch (property) {
                    case "timezone":
                        Object value = operation3.getValue();
                        fVar2 = new Jb.f(propertiesObject.f3864a, propertiesObject.f3865b, value != null ? value.toString() : null, propertiesObject.f3867d, propertiesObject.f3868e, propertiesObject.f3869f);
                        propertiesObject = fVar2;
                        break;
                    case "language":
                        Object value2 = operation3.getValue();
                        fVar2 = new Jb.f(propertiesObject.f3864a, value2 != null ? value2.toString() : null, propertiesObject.f3866c, propertiesObject.f3867d, propertiesObject.f3868e, propertiesObject.f3869f);
                        propertiesObject = fVar2;
                        break;
                    case "locationLatitude":
                        Object value3 = operation3.getValue();
                        fVar2 = new Jb.f(propertiesObject.f3864a, propertiesObject.f3865b, propertiesObject.f3866c, propertiesObject.f3867d, (value3 == null || (string = value3.toString()) == null) ? null : Double.valueOf(Double.parseDouble(string)), propertiesObject.f3869f);
                        propertiesObject = fVar2;
                        break;
                    case "country":
                        Object value4 = operation3.getValue();
                        fVar2 = new Jb.f(propertiesObject.f3864a, propertiesObject.f3865b, propertiesObject.f3866c, value4 != null ? value4.toString() : null, propertiesObject.f3868e, propertiesObject.f3869f);
                        propertiesObject = fVar2;
                        break;
                    case "locationLongitude":
                        Object value5 = operation3.getValue();
                        fVar2 = new Jb.f(propertiesObject.f3864a, propertiesObject.f3865b, propertiesObject.f3866c, propertiesObject.f3867d, propertiesObject.f3868e, (value5 == null || (string2 = value5.toString()) == null) ? null : Double.valueOf(Double.parseDouble(string2)));
                        propertiesObject = fVar2;
                        break;
                    default:
                        if (property.equals("timezone")) {
                            Object value6 = operation3.getValue();
                            fVar2 = new Jb.f(propertiesObject.f3864a, propertiesObject.f3865b, value6 != null ? value6.toString() : null, propertiesObject.f3867d, propertiesObject.f3868e, propertiesObject.f3869f);
                            propertiesObject = fVar2;
                            break;
                        }
                        fVar = new Jb.f(propertiesObject.f3864a, propertiesObject.f3865b, propertiesObject.f3866c, propertiesObject.f3867d, propertiesObject.f3868e, propertiesObject.f3869f);
                        break;
                }
            } else {
                boolean z13 = eVar4 instanceof Sb.p;
                List<Jb.g> list8 = eVar3.f3863d;
                BigDecimal bigDecimal = eVar3.f3862c;
                Long l9 = eVar3.f3860a;
                Integer num = eVar3.f3861b;
                if (z13) {
                    if (appId == null) {
                        Sb.p pVar = (Sb.p) eVar4;
                        appId = pVar.getAppId();
                        onesignalId = pVar.getOnesignalId();
                    }
                    eVar3 = new Jb.e(l9, new Integer(num != null ? num.intValue() + 1 : 1), bigDecimal, list8);
                    z11 = true;
                } else if (eVar4 instanceof Sb.o) {
                    if (appId == null) {
                        Sb.o oVar = (Sb.o) eVar4;
                        appId = oVar.getAppId();
                        onesignalId = oVar.getOnesignalId();
                    }
                    eVar3 = new Jb.e(new Long(l9 != null ? ((Sb.o) eVar4).getSessionTime() + l9.longValue() : ((Sb.o) eVar4).getSessionTime()), num, bigDecimal, list8);
                } else {
                    if (!(eVar4 instanceof Sb.n)) {
                        throw new Exception("Unrecognized operation: " + eVar4);
                    }
                    if (appId == null) {
                        Sb.n nVar = (Sb.n) eVar4;
                        appId = nVar.getAppId();
                        onesignalId = nVar.getOnesignalId();
                    }
                    if (bigDecimal != null) {
                        amountSpent = bigDecimal.add(((Sb.n) eVar4).getAmountSpent());
                        Intrinsics.checkNotNullExpressionValue(amountSpent, "add(...)");
                    } else {
                        amountSpent = ((Sb.n) eVar4).getAmountSpent();
                    }
                    ArrayList arrayListJ0 = list8 != null ? CollectionsKt.j0(list8) : new ArrayList();
                    for (Sb.h hVar : ((Sb.n) eVar4).getPurchases()) {
                        arrayListJ0.add(new Jb.g(hVar.getSku(), hVar.getIso(), hVar.getAmount()));
                        onesignalId = onesignalId;
                        it = it;
                    }
                    eVar3 = new Jb.e(l9, num, amountSpent, arrayListJ0);
                    it = it;
                    onesignalId = onesignalId;
                }
            }
            propertiesObject = fVar;
        }
        if (appId != null && onesignalId != null) {
            d dVarA = Tb.b.a((E9.e) CollectionsKt.I(arrayList), onesignalId, this.f8181g, this.f8182h);
            try {
                Jb.d dVar2 = this.f8175a;
                try {
                    String str3 = dVarA.f8066a;
                    String str4 = dVarA.f8067b;
                    String str5 = dVarA.f8068c;
                    cVar.f8184a = this;
                    cVar.f8185b = arrayList;
                    cVar.f8186c = appId;
                    cVar.f8187d = onesignalId;
                    i10 = 1;
                    try {
                        cVar.f8190g = 1;
                        appId = appId;
                        i11 = 2;
                        try {
                            Object objA = dVar2.a(appId, str3, str4, propertiesObject, z11, eVar3, str5, cVar);
                            if (objA == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            uVar2 = this;
                            str2 = appId;
                            str = onesignalId;
                            obj = objA;
                            list2 = arrayList;
                            bVar2 = (p057d9.b) obj;
                            if (bVar2 != null) {
                                cVar3 = uVar2.f8180f;
                                iamFetchRywTokenKey = IamFetchRywTokenKey.USER;
                                cVar.f8184a = uVar2;
                                cVar.f8185b = list2;
                                cVar.f8186c = str2;
                                cVar.f8187d = str;
                                cVar.f8190g = i11;
                                if (cVar3.a(str, iamFetchRywTokenKey, bVar2, cVar) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                cVar2 = uVar2.f8180f;
                                cVar.f8184a = uVar2;
                                cVar.f8185b = list2;
                                cVar.f8186c = str2;
                                cVar.f8187d = str;
                                cVar.f8190g = 3;
                                if (cVar2.c() == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            }
                            uVar = uVar2;
                            list3 = list2;
                            if (Intrinsics.a(uVar.f8176b.f().getOnesignalId(), str)) {
                                while (r0.hasNext()) {
                                    z10 = eVar instanceof Sb.l;
                                    bVar3 = uVar.f8177c;
                                    if (z10) {
                                        p136i9.g.f0(bVar3.f().getTags(), ((Sb.l) eVar).getKey(), ((Sb.l) eVar).getValue(), "HYDRATE", 8);
                                    } else if (eVar instanceof Sb.d) {
                                        p136i9.g.e0(bVar3.f().getTags(), ((Sb.d) eVar).getKey(), null, "HYDRATE", 8);
                                    } else if (eVar instanceof Sb.k) {
                                        p136i9.g.b0(bVar3.f(), ((Sb.k) eVar).getProperty(), ((Sb.k) eVar).getValue(), "HYDRATE", 8);
                                    }
                                }
                            }
                        } catch (p120h9.a e14) {
                            e = e14;
                            uVar = this;
                            str = onesignalId;
                            str2 = appId;
                        }
                    } catch (p120h9.a e15) {
                        e = e15;
                        i11 = 2;
                        uVar = this;
                        str = onesignalId;
                        str2 = appId;
                        NetworkUtils.f25603a.getClass();
                        i12 = e.f28705a;
                        i13 = b.f8183a[NetworkUtils.a(i12).ordinal()];
                        if (i13 != i10) {
                            aVar = new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                        } else {
                            if (i13 != i11) {
                                if (i13 != 3) {
                                    return new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                                }
                                if (i12 != 404) {
                                }
                                ArrayList arrayListA2 = uVar.f8178d.a(str2, str);
                                if (arrayListA2 == null) {
                                }
                            }
                            aVar = new E9.a(ExecutionResult.FAIL_UNAUTHORIZED, null, null, e.f28707c, null, null, null, 118, null);
                        }
                        return aVar;
                    }
                } catch (p120h9.a e16) {
                    e = e16;
                    i10 = 1;
                }
            } catch (p120h9.a e17) {
                e = e17;
                i10 = 1;
            }
        }
        return new E9.a(ExecutionResult.SUCCESS, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
    }

    @Override // E9.b
    @NotNull
    public final List<String> b() {
        return p174kotlin.collections.p.g("set-tag", "delete-tag", "set-property", "track-session-start", "track-session-end", "track-purchase");
    }
}
