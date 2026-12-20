package Tb;

import com.onesignal.common.NetworkUtils;
import com.onesignal.core.internal.operations.ExecutionResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.H;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdentityOperationExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0010B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"LTb/c;", "LE9/b;", "LJb/b;", "_identityBackend", "LPb/b;", "_identityModelStore", "LLb/a;", "_buildUserService", "LVb/a;", "_newRecordState", "LQb/c;", "_jwtTokenStore", "Lu9/d;", "_identityVerificationService", "<init>", "(LJb/b;LPb/b;LLb/a;LVb/a;LQb/c;Lu9/d;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class c implements E9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Jb.b f8053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Pb.b f8054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Lb.a f8055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Vb.a f8056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Qb.c f8057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p327u9.d f8058f;

    /* JADX INFO: compiled from: IdentityOperationExecutor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"LTb/c$a;", "", "<init>", "()V", "", "DELETE_ALIAS", "Ljava/lang/String;", "SET_ALIAS", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: IdentityOperationExecutor.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8059a;

        static {
            int[] iArr = new int[NetworkUtils.ResponseStatusType.values().length];
            try {
                iArr[NetworkUtils.ResponseStatusType.RETRYABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NetworkUtils.ResponseStatusType.INVALID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NetworkUtils.ResponseStatusType.CONFLICT.ordinal()] = 3;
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
            f8059a = iArr;
        }
    }

    /* JADX INFO: renamed from: Tb.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IdentityOperationExecutor.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.user.internal.operations.impl.executors.IdentityOperationExecutor", f = "IdentityOperationExecutor.kt", l = {52, 97}, m = "execute")
    public static final class C0110c extends p077ed.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c f8060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public E9.e f8061b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f8062c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f8064e;

        public C0110c(p045cd.b<? super C0110c> bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f8062c = obj;
            this.f8064e |= Integer.MIN_VALUE;
            return c.this.a(null, this);
        }
    }

    static {
        new a(null);
    }

    public c(@NotNull Jb.b _identityBackend, @NotNull Pb.b _identityModelStore, @NotNull Lb.a _buildUserService, @NotNull Vb.a _newRecordState, @NotNull Qb.c _jwtTokenStore, @NotNull p327u9.d _identityVerificationService) {
        Intrinsics.checkNotNullParameter(_identityBackend, "_identityBackend");
        Intrinsics.checkNotNullParameter(_identityModelStore, "_identityModelStore");
        Intrinsics.checkNotNullParameter(_buildUserService, "_buildUserService");
        Intrinsics.checkNotNullParameter(_newRecordState, "_newRecordState");
        Intrinsics.checkNotNullParameter(_jwtTokenStore, "_jwtTokenStore");
        Intrinsics.checkNotNullParameter(_identityVerificationService, "_identityVerificationService");
        this.f8053a = _identityBackend;
        this.f8054b = _identityModelStore;
        this.f8055c = _buildUserService;
        this.f8056d = _newRecordState;
        this.f8057e = _jwtTokenStore;
        this.f8058f = _identityVerificationService;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0210  */
    /* JADX WARN: Code duplicated, block: B:103:0x0216  */
    /* JADX WARN: Code duplicated, block: B:104:0x0229  */
    /* JADX WARN: Code duplicated, block: B:105:0x0243  */
    /* JADX WARN: Code duplicated, block: B:106:0x0255  */
    /* JADX WARN: Code duplicated, block: B:117:0x02bf A[Catch: a -> 0x02d2, TRY_LEAVE, TryCatch #3 {a -> 0x02d2, blocks: (B:115:0x02a6, B:117:0x02bf), top: B:154:0x02a6 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x02ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x02f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:130:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:132:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:134:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:139:0x0335  */
    /* JADX WARN: Code duplicated, block: B:141:0x033b  */
    /* JADX WARN: Code duplicated, block: B:142:0x034e  */
    /* JADX WARN: Code duplicated, block: B:143:0x0366  */
    /* JADX WARN: Code duplicated, block: B:144:0x0378  */
    /* JADX WARN: Code duplicated, block: B:73:0x016f A[Catch: a -> 0x0188, TRY_LEAVE, TryCatch #1 {a -> 0x0188, blocks: (B:71:0x0156, B:73:0x016f), top: B:150:0x0156 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x01aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:87:0x01af  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:91:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:99:0x01fe  */
    @Override // E9.b
    @Nullable
    public final Object a(@NotNull List<? extends E9.e> list, @NotNull p045cd.b<? super E9.a> bVar) throws Exception {
        C0110c c0110c;
        int i10;
        int i11;
        int i12;
        c cVar;
        E9.e eVar;
        int i13;
        int i14;
        int i15;
        c cVar2;
        E9.e eVar2;
        int i16;
        int i17;
        int i18;
        int i19;
        if (bVar instanceof C0110c) {
            c0110c = (C0110c) bVar;
            int i20 = c0110c.f8064e;
            if ((i20 & Integer.MIN_VALUE) != 0) {
                c0110c.f8064e = i20 - Integer.MIN_VALUE;
            } else {
                c0110c = new C0110c(bVar);
            }
        } else {
            c0110c = new C0110c(bVar);
        }
        C0110c c0110c2 = c0110c;
        Object obj = c0110c2.f8062c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i21 = c0110c2.f8064e;
        if (i21 != 0) {
            if (i21 != 1) {
                if (i21 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eVar = c0110c2.f8061b;
                cVar = c0110c2.f8060a;
                try {
                    kotlin.q.b(obj);
                    i11 = 2;
                    i10 = 1;
                    i12 = 3;
                    try {
                        if (Intrinsics.a(cVar.f8054b.f().getOnesignalId(), ((Sb.b) eVar).getOnesignalId())) {
                            p136i9.g.e0(cVar.f8054b.f(), ((Sb.b) eVar).getLabel(), null, "HYDRATE", 8);
                        }
                        return new E9.a(ExecutionResult.SUCCESS, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                    } catch (p120h9.a e10) {
                        e = e10;
                        NetworkUtils.f25603a.getClass();
                        i18 = e.f28705a;
                        i19 = b.f8059a[NetworkUtils.a(i18).ordinal()];
                        if (i19 == i10) {
                            return new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                        }
                        if (i19 == i11) {
                            return new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                        }
                        if (i19 == i12) {
                            return new E9.a(ExecutionResult.SUCCESS, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                        }
                        if (i19 == 4) {
                            return new E9.a(ExecutionResult.FAIL_UNAUTHORIZED, null, null, e.f28707c, null, null, null, 118, null);
                        }
                        if (i19 == 5) {
                            if (i18 == 404) {
                            }
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                } catch (p120h9.a e11) {
                    e = e11;
                    i11 = 2;
                    i10 = 1;
                    i12 = 3;
                    NetworkUtils.f25603a.getClass();
                    i18 = e.f28705a;
                    i19 = b.f8059a[NetworkUtils.a(i18).ordinal()];
                    if (i19 == i10) {
                        return new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                    }
                    if (i19 == i11) {
                        return new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                    }
                    if (i19 == i12) {
                        return new E9.a(ExecutionResult.SUCCESS, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                    }
                    if (i19 == 4) {
                        return new E9.a(ExecutionResult.FAIL_UNAUTHORIZED, null, null, e.f28707c, null, null, null, 118, null);
                    }
                    if (i19 == 5) {
                        if (i18 == 404) {
                        }
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }
            eVar2 = c0110c2.f8061b;
            cVar2 = c0110c2.f8060a;
            try {
                kotlin.q.b(obj);
                i14 = 2;
                i13 = 1;
                i15 = 3;
                try {
                    if (Intrinsics.a(cVar2.f8054b.f().getOnesignalId(), ((Sb.j) eVar2).getOnesignalId())) {
                        p136i9.g.f0(cVar2.f8054b.f(), ((Sb.j) eVar2).getLabel(), ((Sb.j) eVar2).getValue(), "HYDRATE", 8);
                    }
                    return new E9.a(ExecutionResult.SUCCESS, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                } catch (p120h9.a e12) {
                    e = e12;
                    NetworkUtils.f25603a.getClass();
                    i16 = e.f28705a;
                    i17 = b.f8059a[NetworkUtils.a(i16).ordinal()];
                    if (i17 == i13) {
                        return new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                    }
                    if (i17 == i14) {
                        return new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                    }
                    if (i17 == i15) {
                        return new E9.a(ExecutionResult.FAIL_CONFLICT, null, null, e.f28707c, null, null, null, 118, null);
                    }
                    if (i17 == 4) {
                        return new E9.a(ExecutionResult.FAIL_UNAUTHORIZED, null, null, e.f28707c, null, null, null, 118, null);
                    }
                    if (i17 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (i16 != 404 && cVar2.f8056d.b(((Sb.j) eVar2).getOnesignalId())) {
                        return new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                    }
                    Sb.j jVar = (Sb.j) eVar2;
                    ArrayList arrayListA = cVar2.f8055c.a(jVar.getAppId(), jVar.getOnesignalId());
                    return arrayListA == null ? new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null) : new E9.a(ExecutionResult.FAIL_RETRY, null, arrayListA, e.f28707c, null, null, null, 114, null);
                }
            } catch (p120h9.a e13) {
                e = e13;
                i14 = 2;
                i13 = 1;
                i15 = 3;
                NetworkUtils.f25603a.getClass();
                i16 = e.f28705a;
                i17 = b.f8059a[NetworkUtils.a(i16).ordinal()];
                if (i17 == i13) {
                    return new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                }
                if (i17 == i14) {
                    return new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                }
                if (i17 == i15) {
                    return new E9.a(ExecutionResult.FAIL_CONFLICT, null, null, e.f28707c, null, null, null, 118, null);
                }
                if (i17 == 4) {
                    return new E9.a(ExecutionResult.FAIL_UNAUTHORIZED, null, null, e.f28707c, null, null, null, 118, null);
                }
                if (i17 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                if (i16 != 404) {
                }
                Sb.j jVar2 = (Sb.j) eVar2;
                ArrayList arrayListA2 = cVar2.f8055c.a(jVar2.getAppId(), jVar2.getOnesignalId());
                if (arrayListA2 == null) {
                }
            }
        }
        kotlin.q.b(obj);
        S9.a.b("IdentityOperationExecutor(operations: " + list + ')');
        List<? extends E9.e> list2 = list;
        boolean z10 = list2 instanceof Collection;
        if (!z10 || !list2.isEmpty()) {
            for (E9.e eVar3 : list2) {
                if (!(eVar3 instanceof Sb.j) && !(eVar3 instanceof Sb.b)) {
                    throw new Exception("Unrecognized operation(s)! Attempted operations:\n" + list);
                }
            }
        }
        if (!z10 || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (((E9.e) it.next()) instanceof Sb.j) {
                    if (!z10 || !list2.isEmpty()) {
                        Iterator<T> it2 = list2.iterator();
                        while (it2.hasNext()) {
                            if (((E9.e) it2.next()) instanceof Sb.b) {
                                throw new Exception("Can't process SetAliasOperation and DeleteAliasOperation at the same time.");
                            }
                        }
                        break;
                    }
                    break;
                }
            }
        }
        E9.e eVar4 = (E9.e) CollectionsKt.P(list);
        boolean z11 = eVar4 instanceof Sb.j;
        p327u9.d dVar = this.f8058f;
        Qb.c cVar3 = this.f8057e;
        if (z11) {
            d dVarA = Tb.b.a(eVar4, ((Sb.j) eVar4).getOnesignalId(), cVar3, dVar);
            try {
                Jb.b bVar2 = this.f8053a;
                String appId = ((Sb.j) eVar4).getAppId();
                String str = dVarA.f8066a;
                String str2 = dVarA.f8067b;
                Map mapD = H.d(new Pair(((Sb.j) eVar4).getLabel(), ((Sb.j) eVar4).getValue()));
                String str3 = dVarA.f8068c;
                c0110c2.f8060a = this;
                c0110c2.f8061b = eVar4;
                c0110c2.f8064e = 1;
                i14 = 2;
                i13 = 1;
                i15 = 3;
                try {
                    if (bVar2.b(appId, str, str2, mapD, str3, c0110c2) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    cVar2 = this;
                    eVar2 = eVar4;
                    if (Intrinsics.a(cVar2.f8054b.f().getOnesignalId(), ((Sb.j) eVar2).getOnesignalId())) {
                        p136i9.g.f0(cVar2.f8054b.f(), ((Sb.j) eVar2).getLabel(), ((Sb.j) eVar2).getValue(), "HYDRATE", 8);
                    }
                } catch (p120h9.a e14) {
                    e = e14;
                    cVar2 = this;
                    eVar2 = eVar4;
                    NetworkUtils.f25603a.getClass();
                    i16 = e.f28705a;
                    i17 = b.f8059a[NetworkUtils.a(i16).ordinal()];
                    if (i17 == i13) {
                        return new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                    }
                    if (i17 == i14) {
                        return new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                    }
                    if (i17 == i15) {
                        return new E9.a(ExecutionResult.FAIL_CONFLICT, null, null, e.f28707c, null, null, null, 118, null);
                    }
                    if (i17 == 4) {
                        return new E9.a(ExecutionResult.FAIL_UNAUTHORIZED, null, null, e.f28707c, null, null, null, 118, null);
                    }
                    if (i17 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (i16 != 404) {
                    }
                    Sb.j jVar3 = (Sb.j) eVar2;
                    ArrayList arrayListA3 = cVar2.f8055c.a(jVar3.getAppId(), jVar3.getOnesignalId());
                    if (arrayListA3 == null) {
                    }
                }
            } catch (p120h9.a e15) {
                e = e15;
                i13 = 1;
                i14 = 2;
                i15 = 3;
            }
        } else {
            i10 = 1;
            i11 = 2;
            i12 = 3;
            if (eVar4 instanceof Sb.b) {
                d dVarA2 = Tb.b.a(eVar4, ((Sb.b) eVar4).getOnesignalId(), cVar3, dVar);
                try {
                    Jb.b bVar3 = this.f8053a;
                    String appId2 = ((Sb.b) eVar4).getAppId();
                    String str4 = dVarA2.f8066a;
                    String str5 = dVarA2.f8067b;
                    String label = ((Sb.b) eVar4).getLabel();
                    String str6 = dVarA2.f8068c;
                    c0110c2.f8060a = this;
                    c0110c2.f8061b = eVar4;
                    c0110c2.f8064e = 2;
                    if (bVar3.a(appId2, str4, str5, label, str6, c0110c2) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    cVar = this;
                    eVar = eVar4;
                    if (Intrinsics.a(cVar.f8054b.f().getOnesignalId(), ((Sb.b) eVar).getOnesignalId())) {
                        p136i9.g.e0(cVar.f8054b.f(), ((Sb.b) eVar).getLabel(), null, "HYDRATE", 8);
                    }
                } catch (p120h9.a e16) {
                    e = e16;
                    cVar = this;
                    eVar = eVar4;
                    NetworkUtils.f25603a.getClass();
                    i18 = e.f28705a;
                    i19 = b.f8059a[NetworkUtils.a(i18).ordinal()];
                    if (i19 == i10) {
                        return new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                    }
                    if (i19 == i11) {
                        return new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                    }
                    if (i19 == i12) {
                        return new E9.a(ExecutionResult.SUCCESS, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                    }
                    if (i19 == 4) {
                        return new E9.a(ExecutionResult.FAIL_UNAUTHORIZED, null, null, e.f28707c, null, null, null, 118, null);
                    }
                    if (i19 == 5) {
                        return (i18 == 404 || !cVar.f8056d.b(((Sb.b) eVar).getOnesignalId())) ? new E9.a(ExecutionResult.SUCCESS, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null) : new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        return new E9.a(ExecutionResult.SUCCESS, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
    }

    @Override // E9.b
    @NotNull
    public final List<String> b() {
        return p174kotlin.collections.p.g("set-alias", "delete-alias");
    }
}
