package Tb;

import Je.A;
import Je.C0875b;
import android.content.Context;
import android.os.Build;
import androidx.datastore.preferences.protobuf.C1443e;
import com.onesignal.ErrorCode;
import com.onesignal.common.AndroidUtils;
import com.onesignal.common.NetworkUtils;
import com.onesignal.common.consistency.enums.IamFetchRywTokenKey;
import com.onesignal.core.internal.device.IDeviceService;
import com.onesignal.core.internal.operations.ExecutionResult;
import com.onesignal.user.internal.backend.SubscriptionObjectType;
import com.onesignal.user.internal.subscriptions.SubscriptionType;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Triple;
import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.I;
import p174kotlin.collections.K;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.P;
import p174kotlin.text.StringsKt;

/* JADX INFO: compiled from: LoginUserOperationExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001cBg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"LTb/h;", "LE9/b;", "LTb/c;", "_identityOperationExecutor", "Ln9/e;", "_application", "Lcom/onesignal/core/internal/device/IDeviceService;", "_deviceService", "LJb/d;", "_userBackend", "LPb/b;", "_identityModelStore", "LWb/b;", "_propertiesModelStore", "LYb/e;", "_subscriptionsModelStore", "Lt9/b;", "_configModelStore", "LC9/a;", "_languageContext", "LQb/c;", "_jwtTokenStore", "Lu9/d;", "_identityVerificationService", "Lf9/c;", "_consistencyManager", "<init>", "(LTb/c;Ln9/e;Lcom/onesignal/core/internal/device/IDeviceService;LJb/d;LPb/b;LWb/b;LYb/e;Lt9/b;LC9/a;LQb/c;Lu9/d;Lf9/c;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class h implements E9.b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f8083m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final c f8084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p215n9.e f8085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final IDeviceService f8086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Jb.d f8087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Pb.b f8088e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Wb.b f8089f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Yb.e f8090g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final p311t9.b f8091h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final C9.a f8092i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final Qb.c f8093j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final p327u9.d f8094k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final p088f9.c f8095l;

    /* JADX INFO: compiled from: LoginUserOperationExecutor.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"LTb/h$a;", "", "<init>", "()V", "", "CONFLICTING_ALIASES", "Ljava/lang/String;", "", "HTTP_CONFLICT", "I", "LOGIN_USER", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: LoginUserOperationExecutor.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8096a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f8097b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f8098c;

        static {
            int[] iArr = new int[ExecutionResult.values().length];
            try {
                iArr[ExecutionResult.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExecutionResult.FAIL_CONFLICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExecutionResult.FAIL_NORETRY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f8096a = iArr;
            int[] iArr2 = new int[SubscriptionType.values().length];
            try {
                iArr2[SubscriptionType.EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[SubscriptionType.SMS.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f8097b = iArr2;
            int[] iArr3 = new int[NetworkUtils.ResponseStatusType.values().length];
            try {
                iArr3[NetworkUtils.ResponseStatusType.RETRYABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[NetworkUtils.ResponseStatusType.UNAUTHORIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            f8098c = iArr3;
        }
    }

    static {
        new a(null);
    }

    public h(@NotNull c _identityOperationExecutor, @NotNull p215n9.e _application, @NotNull IDeviceService _deviceService, @NotNull Jb.d _userBackend, @NotNull Pb.b _identityModelStore, @NotNull Wb.b _propertiesModelStore, @NotNull Yb.e _subscriptionsModelStore, @NotNull p311t9.b _configModelStore, @NotNull C9.a _languageContext, @NotNull Qb.c _jwtTokenStore, @NotNull p327u9.d _identityVerificationService, @NotNull p088f9.c _consistencyManager) {
        Intrinsics.checkNotNullParameter(_identityOperationExecutor, "_identityOperationExecutor");
        Intrinsics.checkNotNullParameter(_application, "_application");
        Intrinsics.checkNotNullParameter(_deviceService, "_deviceService");
        Intrinsics.checkNotNullParameter(_userBackend, "_userBackend");
        Intrinsics.checkNotNullParameter(_identityModelStore, "_identityModelStore");
        Intrinsics.checkNotNullParameter(_propertiesModelStore, "_propertiesModelStore");
        Intrinsics.checkNotNullParameter(_subscriptionsModelStore, "_subscriptionsModelStore");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_languageContext, "_languageContext");
        Intrinsics.checkNotNullParameter(_jwtTokenStore, "_jwtTokenStore");
        Intrinsics.checkNotNullParameter(_identityVerificationService, "_identityVerificationService");
        Intrinsics.checkNotNullParameter(_consistencyManager, "_consistencyManager");
        this.f8084a = _identityOperationExecutor;
        this.f8085b = _application;
        this.f8086c = _deviceService;
        this.f8087d = _userBackend;
        this.f8088e = _identityModelStore;
        this.f8089f = _propertiesModelStore;
        this.f8090g = _subscriptionsModelStore;
        this.f8091h = _configModelStore;
        this.f8092i = _languageContext;
        this.f8093j = _jwtTokenStore;
        this.f8094k = _identityVerificationService;
        this.f8095l = _consistencyManager;
    }

    public static E9.a c(ExecutionResult executionResult, p120h9.a aVar) {
        return new E9.a(executionResult, null, null, aVar.f28707c, Integer.valueOf(aVar.f28705a), aVar.f28706b, null, 70, null);
    }

    public static Boolean f(SubscriptionObjectType subscriptionObjectType, Sb.f fVar) {
        e.f8069a.getClass();
        SubscriptionType subscriptionTypeE = e.e(subscriptionObjectType);
        int i10 = subscriptionTypeE == null ? -1 : b.f8097b[subscriptionTypeE.ordinal()];
        if (i10 == 1) {
            return fVar.getEmailEnabled$com_onesignal_core();
        }
        if (i10 != 2) {
            return null;
        }
        return fVar.getSmsEnabled$com_onesignal_core();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f1  */
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean g(E9.a aVar) {
        NetworkUtils.ResponseStatusType responseStatusTypeA;
        ArrayList arrayList;
        String str;
        p025b9.g gVar;
        boolean z10;
        LinkedHashMap linkedHashMap;
        b9.g.c cVarA;
        if (aVar.f1674a != ExecutionResult.FAIL_NORETRY) {
            return false;
        }
        Boolean boolValueOf = null;
        Integer num = aVar.f1678e;
        if (num != null) {
            int iIntValue = num.intValue();
            NetworkUtils.f25603a.getClass();
            responseStatusTypeA = NetworkUtils.a(iIntValue);
        } else {
            responseStatusTypeA = null;
        }
        if (responseStatusTypeA != NetworkUtils.ResponseStatusType.MISSING) {
            if (responseStatusTypeA != NetworkUtils.ResponseStatusType.CONFLICT) {
                return false;
            }
            p025b9.g.f16370b.getClass();
            String string = aVar.f1679f;
            if (string == null || StringsKt.G(string)) {
                arrayList = null;
            } else {
                try {
                    Je.r rVar = p025b9.g.f16371c;
                    rVar.getClass();
                    Intrinsics.checkNotNullParameter(string, "string");
                    Je.h hVar = (Je.h) rVar.a(Je.m.f4090a, string);
                    A a10 = hVar instanceof A ? (A) hVar : null;
                    Je.h hVar2 = a10 != null ? (Je.h) a10.get("errors") : null;
                    C0875b c0875b = hVar2 instanceof C0875b ? (C0875b) hVar2 : null;
                    if (c0875b != null) {
                        arrayList = new ArrayList();
                        for (Je.h hVar3 : c0875b.f4047a) {
                            A a11 = hVar3 instanceof A ? (A) hVar3 : null;
                            if (a11 == null) {
                                cVarA = null;
                            } else {
                                b9.g.c.a aVar2 = b9.g.c.f16374g;
                                ErrorCode errorCode = ErrorCode.BACKEND_ERROR;
                                p025b9.g.f16370b.getClass();
                                String strA = b9.g.b.a(a11, "code");
                                String strA2 = b9.g.b.a(a11, "title");
                                Object obj = a11.get("meta");
                                A a12 = obj instanceof A ? (A) obj : null;
                                if (a12 != null) {
                                    LinkedHashMap linkedHashMapC = b9.g.b.c(a12);
                                    if (linkedHashMapC.isEmpty()) {
                                        linkedHashMap = null;
                                    } else {
                                        linkedHashMap = linkedHashMapC;
                                    }
                                } else {
                                    linkedHashMap = null;
                                }
                                cVarA = b9.g.c.a.a(aVar2, errorCode, strA, 409, strA2, linkedHashMap);
                            }
                            if (cVarA != null) {
                                arrayList.add(cVarA);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        arrayList = null;
                    }
                } catch (Exception unused) {
                }
            }
            if (arrayList != null) {
                gVar = new p025b9.g(arrayList, null == true ? 1 : 0, null == true ? 1 : 0);
            } else {
                if (string == null) {
                    str = null;
                } else {
                    if (StringsKt.G(string)) {
                        string = null;
                    }
                    if (string == null) {
                        str = null;
                    } else {
                        str = string;
                    }
                }
                ErrorCode code = ErrorCode.BACKEND_ERROR;
                Intrinsics.checkNotNullParameter(code, "code");
                gVar = new p025b9.g(C2979o.c(b9.g.c.a.a(b9.g.c.f16374g, code, null, 409, str, null)), null == true ? 1 : 0, null == true ? 1 : 0);
            }
            List<b9.g.c> list = gVar.f16372a;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                b9.g.c cVar = (b9.g.c) obj2;
                if (cVar.f16376b == null) {
                    Map<String, Object> map = cVar.f16380f;
                    Object obj3 = map != null ? map.get("conflicting_aliases") : null;
                    Map mapF = obj3 instanceof Map ? (Map) obj3 : null;
                    if (mapF == null) {
                        mapF = I.f();
                    }
                    if (!mapF.isEmpty()) {
                    }
                }
                arrayList2.add(obj2);
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            if (arrayList2 != null) {
                if (arrayList2.isEmpty()) {
                    z10 = false;
                    break;
                }
                Iterator it = arrayList2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z10 = false;
                        break;
                    }
                    Map<String, Object> map2 = ((b9.g.c) it.next()).f16380f;
                    Object obj4 = map2 != null ? map2.get("conflicting_aliases") : null;
                    Map mapF2 = obj4 instanceof Map ? (Map) obj4 : null;
                    if (mapF2 == null) {
                        mapF2 = I.f();
                    }
                    if (mapF2.containsKey("onesignal_id")) {
                        z10 = true;
                        break;
                    }
                }
                boolValueOf = Boolean.valueOf(z10);
            }
            if (Intrinsics.a(boolValueOf, Boolean.FALSE)) {
                return false;
            }
        }
        return true;
    }

    @Override // E9.b
    @Nullable
    public final Object a(@NotNull List<? extends E9.e> list, @NotNull p045cd.b<? super E9.a> bVar) throws Exception {
        S9.a.b("LoginUserOperationExecutor(operation: " + list + ')');
        E9.e eVar = (E9.e) CollectionsKt.I(list);
        if (eVar instanceof Sb.f) {
            return e((Sb.f) eVar, CollectionsKt.D(list), (p077ed.c) bVar);
        }
        throw new Exception("Unrecognized operation: " + eVar);
    }

    @Override // E9.b
    @NotNull
    public final List<String> b() {
        return C2979o.c("login-user");
    }

    /* JADX WARN: Code duplicated, block: B:158:0x0591 A[Catch: a -> 0x057e, TryCatch #3 {a -> 0x057e, blocks: (B:153:0x057a, B:156:0x0583, B:158:0x0591, B:159:0x0596, B:160:0x05a4, B:162:0x05aa, B:165:0x05c2, B:167:0x05d7, B:168:0x05dd, B:170:0x05ef, B:171:0x05f8, B:173:0x0605, B:195:0x0656, B:227:0x070f, B:185:0x063b, B:190:0x0644, B:193:0x0650, B:191:0x064a, B:181:0x062d, B:182:0x0632, B:176:0x061d, B:196:0x065f, B:198:0x066a, B:200:0x067c, B:211:0x06a2, B:209:0x0699, B:210:0x069e, B:204:0x0689, B:212:0x06a9, B:215:0x06b3, B:222:0x06c9, B:223:0x06e1, B:225:0x06f5, B:228:0x071e, B:230:0x072a, B:232:0x072e), top: B:283:0x057a }] */
    /* JADX WARN: Code duplicated, block: B:162:0x05aa A[Catch: a -> 0x057e, TRY_LEAVE, TryCatch #3 {a -> 0x057e, blocks: (B:153:0x057a, B:156:0x0583, B:158:0x0591, B:159:0x0596, B:160:0x05a4, B:162:0x05aa, B:165:0x05c2, B:167:0x05d7, B:168:0x05dd, B:170:0x05ef, B:171:0x05f8, B:173:0x0605, B:195:0x0656, B:227:0x070f, B:185:0x063b, B:190:0x0644, B:193:0x0650, B:191:0x064a, B:181:0x062d, B:182:0x0632, B:176:0x061d, B:196:0x065f, B:198:0x066a, B:200:0x067c, B:211:0x06a2, B:209:0x0699, B:210:0x069e, B:204:0x0689, B:212:0x06a9, B:215:0x06b3, B:222:0x06c9, B:223:0x06e1, B:225:0x06f5, B:228:0x071e, B:230:0x072a, B:232:0x072e), top: B:283:0x057a }] */
    /* JADX WARN: Code duplicated, block: B:165:0x05c2 A[Catch: a -> 0x057e, TRY_ENTER, TryCatch #3 {a -> 0x057e, blocks: (B:153:0x057a, B:156:0x0583, B:158:0x0591, B:159:0x0596, B:160:0x05a4, B:162:0x05aa, B:165:0x05c2, B:167:0x05d7, B:168:0x05dd, B:170:0x05ef, B:171:0x05f8, B:173:0x0605, B:195:0x0656, B:227:0x070f, B:185:0x063b, B:190:0x0644, B:193:0x0650, B:191:0x064a, B:181:0x062d, B:182:0x0632, B:176:0x061d, B:196:0x065f, B:198:0x066a, B:200:0x067c, B:211:0x06a2, B:209:0x0699, B:210:0x069e, B:204:0x0689, B:212:0x06a9, B:215:0x06b3, B:222:0x06c9, B:223:0x06e1, B:225:0x06f5, B:228:0x071e, B:230:0x072a, B:232:0x072e), top: B:283:0x057a }] */
    /* JADX WARN: Code duplicated, block: B:167:0x05d7 A[Catch: a -> 0x057e, TryCatch #3 {a -> 0x057e, blocks: (B:153:0x057a, B:156:0x0583, B:158:0x0591, B:159:0x0596, B:160:0x05a4, B:162:0x05aa, B:165:0x05c2, B:167:0x05d7, B:168:0x05dd, B:170:0x05ef, B:171:0x05f8, B:173:0x0605, B:195:0x0656, B:227:0x070f, B:185:0x063b, B:190:0x0644, B:193:0x0650, B:191:0x064a, B:181:0x062d, B:182:0x0632, B:176:0x061d, B:196:0x065f, B:198:0x066a, B:200:0x067c, B:211:0x06a2, B:209:0x0699, B:210:0x069e, B:204:0x0689, B:212:0x06a9, B:215:0x06b3, B:222:0x06c9, B:223:0x06e1, B:225:0x06f5, B:228:0x071e, B:230:0x072a, B:232:0x072e), top: B:283:0x057a }] */
    /* JADX WARN: Code duplicated, block: B:170:0x05ef A[Catch: a -> 0x057e, TryCatch #3 {a -> 0x057e, blocks: (B:153:0x057a, B:156:0x0583, B:158:0x0591, B:159:0x0596, B:160:0x05a4, B:162:0x05aa, B:165:0x05c2, B:167:0x05d7, B:168:0x05dd, B:170:0x05ef, B:171:0x05f8, B:173:0x0605, B:195:0x0656, B:227:0x070f, B:185:0x063b, B:190:0x0644, B:193:0x0650, B:191:0x064a, B:181:0x062d, B:182:0x0632, B:176:0x061d, B:196:0x065f, B:198:0x066a, B:200:0x067c, B:211:0x06a2, B:209:0x0699, B:210:0x069e, B:204:0x0689, B:212:0x06a9, B:215:0x06b3, B:222:0x06c9, B:223:0x06e1, B:225:0x06f5, B:228:0x071e, B:230:0x072a, B:232:0x072e), top: B:283:0x057a }] */
    /* JADX WARN: Code duplicated, block: B:173:0x0605 A[Catch: a -> 0x057e, TryCatch #3 {a -> 0x057e, blocks: (B:153:0x057a, B:156:0x0583, B:158:0x0591, B:159:0x0596, B:160:0x05a4, B:162:0x05aa, B:165:0x05c2, B:167:0x05d7, B:168:0x05dd, B:170:0x05ef, B:171:0x05f8, B:173:0x0605, B:195:0x0656, B:227:0x070f, B:185:0x063b, B:190:0x0644, B:193:0x0650, B:191:0x064a, B:181:0x062d, B:182:0x0632, B:176:0x061d, B:196:0x065f, B:198:0x066a, B:200:0x067c, B:211:0x06a2, B:209:0x0699, B:210:0x069e, B:204:0x0689, B:212:0x06a9, B:215:0x06b3, B:222:0x06c9, B:223:0x06e1, B:225:0x06f5, B:228:0x071e, B:230:0x072a, B:232:0x072e), top: B:283:0x057a }] */
    /* JADX WARN: Code duplicated, block: B:176:0x061d A[Catch: a -> 0x057e, TryCatch #3 {a -> 0x057e, blocks: (B:153:0x057a, B:156:0x0583, B:158:0x0591, B:159:0x0596, B:160:0x05a4, B:162:0x05aa, B:165:0x05c2, B:167:0x05d7, B:168:0x05dd, B:170:0x05ef, B:171:0x05f8, B:173:0x0605, B:195:0x0656, B:227:0x070f, B:185:0x063b, B:190:0x0644, B:193:0x0650, B:191:0x064a, B:181:0x062d, B:182:0x0632, B:176:0x061d, B:196:0x065f, B:198:0x066a, B:200:0x067c, B:211:0x06a2, B:209:0x0699, B:210:0x069e, B:204:0x0689, B:212:0x06a9, B:215:0x06b3, B:222:0x06c9, B:223:0x06e1, B:225:0x06f5, B:228:0x071e, B:230:0x072a, B:232:0x072e), top: B:283:0x057a }] */
    /* JADX WARN: Code duplicated, block: B:178:0x0628  */
    /* JADX WARN: Code duplicated, block: B:180:0x062b  */
    /* JADX WARN: Code duplicated, block: B:181:0x062d A[Catch: a -> 0x057e, TryCatch #3 {a -> 0x057e, blocks: (B:153:0x057a, B:156:0x0583, B:158:0x0591, B:159:0x0596, B:160:0x05a4, B:162:0x05aa, B:165:0x05c2, B:167:0x05d7, B:168:0x05dd, B:170:0x05ef, B:171:0x05f8, B:173:0x0605, B:195:0x0656, B:227:0x070f, B:185:0x063b, B:190:0x0644, B:193:0x0650, B:191:0x064a, B:181:0x062d, B:182:0x0632, B:176:0x061d, B:196:0x065f, B:198:0x066a, B:200:0x067c, B:211:0x06a2, B:209:0x0699, B:210:0x069e, B:204:0x0689, B:212:0x06a9, B:215:0x06b3, B:222:0x06c9, B:223:0x06e1, B:225:0x06f5, B:228:0x071e, B:230:0x072a, B:232:0x072e), top: B:283:0x057a }] */
    /* JADX WARN: Code duplicated, block: B:182:0x0632 A[Catch: a -> 0x057e, TryCatch #3 {a -> 0x057e, blocks: (B:153:0x057a, B:156:0x0583, B:158:0x0591, B:159:0x0596, B:160:0x05a4, B:162:0x05aa, B:165:0x05c2, B:167:0x05d7, B:168:0x05dd, B:170:0x05ef, B:171:0x05f8, B:173:0x0605, B:195:0x0656, B:227:0x070f, B:185:0x063b, B:190:0x0644, B:193:0x0650, B:191:0x064a, B:181:0x062d, B:182:0x0632, B:176:0x061d, B:196:0x065f, B:198:0x066a, B:200:0x067c, B:211:0x06a2, B:209:0x0699, B:210:0x069e, B:204:0x0689, B:212:0x06a9, B:215:0x06b3, B:222:0x06c9, B:223:0x06e1, B:225:0x06f5, B:228:0x071e, B:230:0x072a, B:232:0x072e), top: B:283:0x057a }] */
    /* JADX WARN: Code duplicated, block: B:184:0x0639  */
    /* JADX WARN: Code duplicated, block: B:185:0x063b A[Catch: a -> 0x057e, TryCatch #3 {a -> 0x057e, blocks: (B:153:0x057a, B:156:0x0583, B:158:0x0591, B:159:0x0596, B:160:0x05a4, B:162:0x05aa, B:165:0x05c2, B:167:0x05d7, B:168:0x05dd, B:170:0x05ef, B:171:0x05f8, B:173:0x0605, B:195:0x0656, B:227:0x070f, B:185:0x063b, B:190:0x0644, B:193:0x0650, B:191:0x064a, B:181:0x062d, B:182:0x0632, B:176:0x061d, B:196:0x065f, B:198:0x066a, B:200:0x067c, B:211:0x06a2, B:209:0x0699, B:210:0x069e, B:204:0x0689, B:212:0x06a9, B:215:0x06b3, B:222:0x06c9, B:223:0x06e1, B:225:0x06f5, B:228:0x071e, B:230:0x072a, B:232:0x072e), top: B:283:0x057a }] */
    /* JADX WARN: Code duplicated, block: B:187:0x063f  */
    /* JADX WARN: Code duplicated, block: B:188:0x0641  */
    /* JADX WARN: Code duplicated, block: B:190:0x0644 A[Catch: a -> 0x057e, TryCatch #3 {a -> 0x057e, blocks: (B:153:0x057a, B:156:0x0583, B:158:0x0591, B:159:0x0596, B:160:0x05a4, B:162:0x05aa, B:165:0x05c2, B:167:0x05d7, B:168:0x05dd, B:170:0x05ef, B:171:0x05f8, B:173:0x0605, B:195:0x0656, B:227:0x070f, B:185:0x063b, B:190:0x0644, B:193:0x0650, B:191:0x064a, B:181:0x062d, B:182:0x0632, B:176:0x061d, B:196:0x065f, B:198:0x066a, B:200:0x067c, B:211:0x06a2, B:209:0x0699, B:210:0x069e, B:204:0x0689, B:212:0x06a9, B:215:0x06b3, B:222:0x06c9, B:223:0x06e1, B:225:0x06f5, B:228:0x071e, B:230:0x072a, B:232:0x072e), top: B:283:0x057a }] */
    /* JADX WARN: Code duplicated, block: B:191:0x064a A[Catch: a -> 0x057e, TryCatch #3 {a -> 0x057e, blocks: (B:153:0x057a, B:156:0x0583, B:158:0x0591, B:159:0x0596, B:160:0x05a4, B:162:0x05aa, B:165:0x05c2, B:167:0x05d7, B:168:0x05dd, B:170:0x05ef, B:171:0x05f8, B:173:0x0605, B:195:0x0656, B:227:0x070f, B:185:0x063b, B:190:0x0644, B:193:0x0650, B:191:0x064a, B:181:0x062d, B:182:0x0632, B:176:0x061d, B:196:0x065f, B:198:0x066a, B:200:0x067c, B:211:0x06a2, B:209:0x0699, B:210:0x069e, B:204:0x0689, B:212:0x06a9, B:215:0x06b3, B:222:0x06c9, B:223:0x06e1, B:225:0x06f5, B:228:0x071e, B:230:0x072a, B:232:0x072e), top: B:283:0x057a }] */
    /* JADX WARN: Code duplicated, block: B:193:0x0650 A[Catch: a -> 0x057e, TryCatch #3 {a -> 0x057e, blocks: (B:153:0x057a, B:156:0x0583, B:158:0x0591, B:159:0x0596, B:160:0x05a4, B:162:0x05aa, B:165:0x05c2, B:167:0x05d7, B:168:0x05dd, B:170:0x05ef, B:171:0x05f8, B:173:0x0605, B:195:0x0656, B:227:0x070f, B:185:0x063b, B:190:0x0644, B:193:0x0650, B:191:0x064a, B:181:0x062d, B:182:0x0632, B:176:0x061d, B:196:0x065f, B:198:0x066a, B:200:0x067c, B:211:0x06a2, B:209:0x0699, B:210:0x069e, B:204:0x0689, B:212:0x06a9, B:215:0x06b3, B:222:0x06c9, B:223:0x06e1, B:225:0x06f5, B:228:0x071e, B:230:0x072a, B:232:0x072e), top: B:283:0x057a }] */
    /* JADX WARN: Code duplicated, block: B:195:0x0656 A[Catch: a -> 0x057e, TryCatch #3 {a -> 0x057e, blocks: (B:153:0x057a, B:156:0x0583, B:158:0x0591, B:159:0x0596, B:160:0x05a4, B:162:0x05aa, B:165:0x05c2, B:167:0x05d7, B:168:0x05dd, B:170:0x05ef, B:171:0x05f8, B:173:0x0605, B:195:0x0656, B:227:0x070f, B:185:0x063b, B:190:0x0644, B:193:0x0650, B:191:0x064a, B:181:0x062d, B:182:0x0632, B:176:0x061d, B:196:0x065f, B:198:0x066a, B:200:0x067c, B:211:0x06a2, B:209:0x0699, B:210:0x069e, B:204:0x0689, B:212:0x06a9, B:215:0x06b3, B:222:0x06c9, B:223:0x06e1, B:225:0x06f5, B:228:0x071e, B:230:0x072a, B:232:0x072e), top: B:283:0x057a }] */
    /* JADX WARN: Code duplicated, block: B:196:0x065f A[Catch: a -> 0x057e, TryCatch #3 {a -> 0x057e, blocks: (B:153:0x057a, B:156:0x0583, B:158:0x0591, B:159:0x0596, B:160:0x05a4, B:162:0x05aa, B:165:0x05c2, B:167:0x05d7, B:168:0x05dd, B:170:0x05ef, B:171:0x05f8, B:173:0x0605, B:195:0x0656, B:227:0x070f, B:185:0x063b, B:190:0x0644, B:193:0x0650, B:191:0x064a, B:181:0x062d, B:182:0x0632, B:176:0x061d, B:196:0x065f, B:198:0x066a, B:200:0x067c, B:211:0x06a2, B:209:0x0699, B:210:0x069e, B:204:0x0689, B:212:0x06a9, B:215:0x06b3, B:222:0x06c9, B:223:0x06e1, B:225:0x06f5, B:228:0x071e, B:230:0x072a, B:232:0x072e), top: B:283:0x057a }] */
    /* JADX WARN: Code duplicated, block: B:198:0x066a A[Catch: a -> 0x057e, TryCatch #3 {a -> 0x057e, blocks: (B:153:0x057a, B:156:0x0583, B:158:0x0591, B:159:0x0596, B:160:0x05a4, B:162:0x05aa, B:165:0x05c2, B:167:0x05d7, B:168:0x05dd, B:170:0x05ef, B:171:0x05f8, B:173:0x0605, B:195:0x0656, B:227:0x070f, B:185:0x063b, B:190:0x0644, B:193:0x0650, B:191:0x064a, B:181:0x062d, B:182:0x0632, B:176:0x061d, B:196:0x065f, B:198:0x066a, B:200:0x067c, B:211:0x06a2, B:209:0x0699, B:210:0x069e, B:204:0x0689, B:212:0x06a9, B:215:0x06b3, B:222:0x06c9, B:223:0x06e1, B:225:0x06f5, B:228:0x071e, B:230:0x072a, B:232:0x072e), top: B:283:0x057a }] */
    /* JADX WARN: Code duplicated, block: B:200:0x067c A[Catch: a -> 0x057e, TryCatch #3 {a -> 0x057e, blocks: (B:153:0x057a, B:156:0x0583, B:158:0x0591, B:159:0x0596, B:160:0x05a4, B:162:0x05aa, B:165:0x05c2, B:167:0x05d7, B:168:0x05dd, B:170:0x05ef, B:171:0x05f8, B:173:0x0605, B:195:0x0656, B:227:0x070f, B:185:0x063b, B:190:0x0644, B:193:0x0650, B:191:0x064a, B:181:0x062d, B:182:0x0632, B:176:0x061d, B:196:0x065f, B:198:0x066a, B:200:0x067c, B:211:0x06a2, B:209:0x0699, B:210:0x069e, B:204:0x0689, B:212:0x06a9, B:215:0x06b3, B:222:0x06c9, B:223:0x06e1, B:225:0x06f5, B:228:0x071e, B:230:0x072a, B:232:0x072e), top: B:283:0x057a }] */
    /* JADX WARN: Code duplicated, block: B:202:0x0685  */
    /* JADX WARN: Code duplicated, block: B:204:0x0689 A[Catch: a -> 0x057e, TryCatch #3 {a -> 0x057e, blocks: (B:153:0x057a, B:156:0x0583, B:158:0x0591, B:159:0x0596, B:160:0x05a4, B:162:0x05aa, B:165:0x05c2, B:167:0x05d7, B:168:0x05dd, B:170:0x05ef, B:171:0x05f8, B:173:0x0605, B:195:0x0656, B:227:0x070f, B:185:0x063b, B:190:0x0644, B:193:0x0650, B:191:0x064a, B:181:0x062d, B:182:0x0632, B:176:0x061d, B:196:0x065f, B:198:0x066a, B:200:0x067c, B:211:0x06a2, B:209:0x0699, B:210:0x069e, B:204:0x0689, B:212:0x06a9, B:215:0x06b3, B:222:0x06c9, B:223:0x06e1, B:225:0x06f5, B:228:0x071e, B:230:0x072a, B:232:0x072e), top: B:283:0x057a }] */
    /* JADX WARN: Code duplicated, block: B:206:0x0694  */
    /* JADX WARN: Code duplicated, block: B:208:0x0697  */
    /* JADX WARN: Code duplicated, block: B:209:0x0699 A[Catch: a -> 0x057e, TryCatch #3 {a -> 0x057e, blocks: (B:153:0x057a, B:156:0x0583, B:158:0x0591, B:159:0x0596, B:160:0x05a4, B:162:0x05aa, B:165:0x05c2, B:167:0x05d7, B:168:0x05dd, B:170:0x05ef, B:171:0x05f8, B:173:0x0605, B:195:0x0656, B:227:0x070f, B:185:0x063b, B:190:0x0644, B:193:0x0650, B:191:0x064a, B:181:0x062d, B:182:0x0632, B:176:0x061d, B:196:0x065f, B:198:0x066a, B:200:0x067c, B:211:0x06a2, B:209:0x0699, B:210:0x069e, B:204:0x0689, B:212:0x06a9, B:215:0x06b3, B:222:0x06c9, B:223:0x06e1, B:225:0x06f5, B:228:0x071e, B:230:0x072a, B:232:0x072e), top: B:283:0x057a }] */
    /* JADX WARN: Code duplicated, block: B:210:0x069e A[Catch: a -> 0x057e, TryCatch #3 {a -> 0x057e, blocks: (B:153:0x057a, B:156:0x0583, B:158:0x0591, B:159:0x0596, B:160:0x05a4, B:162:0x05aa, B:165:0x05c2, B:167:0x05d7, B:168:0x05dd, B:170:0x05ef, B:171:0x05f8, B:173:0x0605, B:195:0x0656, B:227:0x070f, B:185:0x063b, B:190:0x0644, B:193:0x0650, B:191:0x064a, B:181:0x062d, B:182:0x0632, B:176:0x061d, B:196:0x065f, B:198:0x066a, B:200:0x067c, B:211:0x06a2, B:209:0x0699, B:210:0x069e, B:204:0x0689, B:212:0x06a9, B:215:0x06b3, B:222:0x06c9, B:223:0x06e1, B:225:0x06f5, B:228:0x071e, B:230:0x072a, B:232:0x072e), top: B:283:0x057a }] */
    /* JADX WARN: Code duplicated, block: B:215:0x06b3 A[Catch: a -> 0x057e, TryCatch #3 {a -> 0x057e, blocks: (B:153:0x057a, B:156:0x0583, B:158:0x0591, B:159:0x0596, B:160:0x05a4, B:162:0x05aa, B:165:0x05c2, B:167:0x05d7, B:168:0x05dd, B:170:0x05ef, B:171:0x05f8, B:173:0x0605, B:195:0x0656, B:227:0x070f, B:185:0x063b, B:190:0x0644, B:193:0x0650, B:191:0x064a, B:181:0x062d, B:182:0x0632, B:176:0x061d, B:196:0x065f, B:198:0x066a, B:200:0x067c, B:211:0x06a2, B:209:0x0699, B:210:0x069e, B:204:0x0689, B:212:0x06a9, B:215:0x06b3, B:222:0x06c9, B:223:0x06e1, B:225:0x06f5, B:228:0x071e, B:230:0x072a, B:232:0x072e), top: B:283:0x057a }] */
    /* JADX WARN: Code duplicated, block: B:217:0x06be  */
    /* JADX WARN: Code duplicated, block: B:219:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:221:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:222:0x06c9 A[Catch: a -> 0x057e, TryCatch #3 {a -> 0x057e, blocks: (B:153:0x057a, B:156:0x0583, B:158:0x0591, B:159:0x0596, B:160:0x05a4, B:162:0x05aa, B:165:0x05c2, B:167:0x05d7, B:168:0x05dd, B:170:0x05ef, B:171:0x05f8, B:173:0x0605, B:195:0x0656, B:227:0x070f, B:185:0x063b, B:190:0x0644, B:193:0x0650, B:191:0x064a, B:181:0x062d, B:182:0x0632, B:176:0x061d, B:196:0x065f, B:198:0x066a, B:200:0x067c, B:211:0x06a2, B:209:0x0699, B:210:0x069e, B:204:0x0689, B:212:0x06a9, B:215:0x06b3, B:222:0x06c9, B:223:0x06e1, B:225:0x06f5, B:228:0x071e, B:230:0x072a, B:232:0x072e), top: B:283:0x057a }] */
    /* JADX WARN: Code duplicated, block: B:223:0x06e1 A[Catch: a -> 0x057e, TryCatch #3 {a -> 0x057e, blocks: (B:153:0x057a, B:156:0x0583, B:158:0x0591, B:159:0x0596, B:160:0x05a4, B:162:0x05aa, B:165:0x05c2, B:167:0x05d7, B:168:0x05dd, B:170:0x05ef, B:171:0x05f8, B:173:0x0605, B:195:0x0656, B:227:0x070f, B:185:0x063b, B:190:0x0644, B:193:0x0650, B:191:0x064a, B:181:0x062d, B:182:0x0632, B:176:0x061d, B:196:0x065f, B:198:0x066a, B:200:0x067c, B:211:0x06a2, B:209:0x0699, B:210:0x069e, B:204:0x0689, B:212:0x06a9, B:215:0x06b3, B:222:0x06c9, B:223:0x06e1, B:225:0x06f5, B:228:0x071e, B:230:0x072a, B:232:0x072e), top: B:283:0x057a }] */
    /* JADX WARN: Code duplicated, block: B:225:0x06f5 A[Catch: a -> 0x057e, TryCatch #3 {a -> 0x057e, blocks: (B:153:0x057a, B:156:0x0583, B:158:0x0591, B:159:0x0596, B:160:0x05a4, B:162:0x05aa, B:165:0x05c2, B:167:0x05d7, B:168:0x05dd, B:170:0x05ef, B:171:0x05f8, B:173:0x0605, B:195:0x0656, B:227:0x070f, B:185:0x063b, B:190:0x0644, B:193:0x0650, B:191:0x064a, B:181:0x062d, B:182:0x0632, B:176:0x061d, B:196:0x065f, B:198:0x066a, B:200:0x067c, B:211:0x06a2, B:209:0x0699, B:210:0x069e, B:204:0x0689, B:212:0x06a9, B:215:0x06b3, B:222:0x06c9, B:223:0x06e1, B:225:0x06f5, B:228:0x071e, B:230:0x072a, B:232:0x072e), top: B:283:0x057a }] */
    /* JADX WARN: Code duplicated, block: B:245:0x0789 A[Catch: a -> 0x0796, TryCatch #0 {a -> 0x0796, blocks: (B:243:0x0777, B:245:0x0789, B:251:0x07a5, B:253:0x07ab, B:255:0x07c1, B:248:0x0799, B:250:0x079f), top: B:277:0x0777 }] */
    /* JADX WARN: Code duplicated, block: B:248:0x0799 A[Catch: a -> 0x0796, TryCatch #0 {a -> 0x0796, blocks: (B:243:0x0777, B:245:0x0789, B:251:0x07a5, B:253:0x07ab, B:255:0x07c1, B:248:0x0799, B:250:0x079f), top: B:277:0x0777 }] */
    /* JADX WARN: Code duplicated, block: B:250:0x079f A[Catch: a -> 0x0796, TryCatch #0 {a -> 0x0796, blocks: (B:243:0x0777, B:245:0x0789, B:251:0x07a5, B:253:0x07ab, B:255:0x07c1, B:248:0x0799, B:250:0x079f), top: B:277:0x0777 }] */
    /* JADX WARN: Code duplicated, block: B:253:0x07ab A[Catch: a -> 0x0796, TryCatch #0 {a -> 0x0796, blocks: (B:243:0x0777, B:245:0x0789, B:251:0x07a5, B:253:0x07ab, B:255:0x07c1, B:248:0x0799, B:250:0x079f), top: B:277:0x0777 }] */
    /* JADX WARN: Code duplicated, block: B:254:0x07bf  */
    /* JADX WARN: Code duplicated, block: B:264:0x07fb  */
    /* JADX WARN: Code duplicated, block: B:266:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:267:0x0808  */
    /* JADX WARN: Code duplicated, block: B:268:0x0812  */
    /* JADX WARN: Code duplicated, block: B:270:0x081d  */
    /* JADX WARN: Code duplicated, block: B:272:0x0826  */
    /* JADX WARN: Code duplicated, block: B:274:0x083b  */
    /* JADX WARN: Code duplicated, block: B:275:0x0856  */
    /* JADX WARN: Code duplicated, block: B:283:0x057a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Instruction removed from duplicated block: B:222:0x06c9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:225:0x06f5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:272:0x0826, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:274:0x083b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:275:0x0856, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object d(Sb.f fVar, List list, String str, p077ed.c cVar) throws Exception {
        i iVar;
        String str2;
        String str3;
        h hVar;
        List listR;
        i iVar2;
        String str4;
        CoroutineSingletons coroutineSingletons;
        Object objC;
        Object next;
        String str5;
        SubscriptionObjectType subscriptionObjectTypeA;
        Map map;
        Jb.a aVar;
        LinkedHashMap linkedHashMap;
        String str6;
        Yb.e eVar;
        p311t9.b bVar;
        Pb.a aVarF;
        Wb.a aVarF2;
        Map map2;
        String str7;
        LinkedHashSet linkedHashSetK0;
        Iterator it;
        String str8;
        String str9;
        String str10;
        String str11;
        Map map3;
        String str12;
        String str13;
        LinkedHashMap linkedHashMap2;
        Sb.f fVar2;
        p057d9.b bVar2;
        String str14;
        Map map4;
        LinkedHashMap linkedHashMap3;
        Jb.a aVar2;
        String str15;
        String str16;
        Jb.h hVarA;
        A a10;
        String str17;
        String str18;
        p311t9.b bVar3;
        SubscriptionObjectType subscriptionObjectType;
        Yb.d dVar;
        int i10;
        SubscriptionType subscriptionTypeE;
        int i11;
        String email$com_onesignal_core;
        String str19;
        int i12;
        String email$com_onesignal_core2;
        boolean z10;
        boolean zA;
        Boolean boolF;
        int i13;
        NetworkUtils.ResponseStatusType responseStatusTypeA;
        int i14;
        E9.a aVarC;
        List listC;
        this = this;
        Sb.f fVar3 = fVar;
        if (cVar instanceof i) {
            iVar = (i) cVar;
            int i15 = iVar.f8110l;
            if ((i15 & Integer.MIN_VALUE) != 0) {
                iVar.f8110l = i15 - Integer.MIN_VALUE;
            } else {
                iVar = new i(this, cVar);
            }
        } else {
            iVar = new i(this, cVar);
        }
        i iVar3 = iVar;
        Object obj = iVar3.f8108j;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i16 = iVar3.f8110l;
        String str20 = "onesignal_id";
        int i17 = 1;
        String str21 = null;
        String str22 = "op";
        int i18 = 2;
        if (i16 == 0) {
            kotlin.q.b(obj);
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            if (str != null) {
                linkedHashMap4.put("onesignal_id", str);
            }
            Map subscriptions = I.f();
            Map<String, String> tags$com_onesignal_core = fVar.getTags$com_onesignal_core();
            Map<String, String> map5 = !tags$com_onesignal_core.isEmpty() ? tags$com_onesignal_core : null;
            String language = this.f8092i.getLanguage();
            p041c9.o.f16555a.getClass();
            String id2 = ZoneId.systemDefault().getId();
            Intrinsics.c(id2);
            Jb.f fVar4 = new Jb.f(map5, language, id2, null, null, null, 56, null);
            String externalId = fVar.getExternalId();
            if (externalId != null) {
                if (p041c9.f.b(externalId)) {
                    externalId = null;
                }
                if (externalId != null) {
                    linkedHashMap4.put("external_id", externalId);
                }
            }
            for (Map.Entry<String, String> entry : fVar.getAliases$com_onesignal_core().entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (Sb.g.b(key) || p041c9.f.b(key) || p041c9.f.b(value)) {
                    S9.a.i("LoginUserOperationExecutor: skipping reserved or invalid alias label", null);
                } else {
                    linkedHashMap4.put(key, value);
                }
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                E9.e eVar2 = (E9.e) it2.next();
                if (eVar2 instanceof Sb.a) {
                    Sb.a aVar3 = (Sb.a) eVar2;
                    LinkedHashMap linkedHashMapQ = I.q(subscriptions);
                    int i19 = b.f8097b[aVar3.getType().ordinal()];
                    if (i19 == i17) {
                        subscriptionObjectTypeA = SubscriptionObjectType.EMAIL;
                    } else if (i19 != i18) {
                        SubscriptionObjectType.Companion companion = SubscriptionObjectType.INSTANCE;
                        IDeviceService.DeviceType deviceTypeF = this.f8086c.f();
                        companion.getClass();
                        subscriptionObjectTypeA = SubscriptionObjectType.Companion.a(deviceTypeF);
                    } else {
                        subscriptionObjectTypeA = SubscriptionObjectType.SMS;
                    }
                    SubscriptionObjectType subscriptionObjectType2 = subscriptionObjectTypeA;
                    p041c9.d dVar2 = p041c9.d.f16542a;
                    String subscriptionId = aVar3.getSubscriptionId();
                    dVar2.getClass();
                    linkedHashMapQ.put(aVar3.getSubscriptionId(), h(subscriptionObjectType2, aVar3.getAddress(), Boolean.valueOf(aVar3.getEnabled()), Integer.valueOf(aVar3.getStatus().getValue()), !p041c9.d.b(subscriptionId) ? aVar3.getSubscriptionId() : str21));
                    subscriptions = linkedHashMapQ;
                } else {
                    if (eVar2 instanceof Sb.q) {
                        Sb.q qVar = (Sb.q) eVar2;
                        LinkedHashMap linkedHashMapQ2 = I.q(subscriptions);
                        if (linkedHashMapQ2.containsKey(qVar.getSubscriptionId())) {
                            String subscriptionId2 = qVar.getSubscriptionId();
                            String subscriptionId3 = qVar.getSubscriptionId();
                            Object obj2 = subscriptions.get(qVar.getSubscriptionId());
                            Intrinsics.c(obj2);
                            Object obj3 = subscriptions.get(qVar.getSubscriptionId());
                            Intrinsics.c(obj3);
                            Object obj4 = subscriptions.get(qVar.getSubscriptionId());
                            Intrinsics.c(obj4);
                            Object obj5 = subscriptions.get(qVar.getSubscriptionId());
                            Intrinsics.c(obj5);
                            Object obj6 = subscriptions.get(qVar.getSubscriptionId());
                            Intrinsics.c(obj6);
                            Object obj7 = subscriptions.get(qVar.getSubscriptionId());
                            Intrinsics.c(obj7);
                            Object obj8 = subscriptions.get(qVar.getSubscriptionId());
                            Intrinsics.c(obj8);
                            Object obj9 = subscriptions.get(qVar.getSubscriptionId());
                            Intrinsics.c(obj9);
                            Object obj10 = subscriptions.get(qVar.getSubscriptionId());
                            Intrinsics.c(obj10);
                            Object obj11 = subscriptions.get(qVar.getSubscriptionId());
                            Intrinsics.c(obj11);
                            Object obj12 = subscriptions.get(qVar.getSubscriptionId());
                            Intrinsics.c(obj12);
                            linkedHashMapQ2.put(subscriptionId2, new Jb.h(subscriptionId3, ((Jb.h) obj2).f3874b, ((Jb.h) obj3).f3875c, ((Jb.h) obj4).f3876d, ((Jb.h) obj5).f3877e, ((Jb.h) obj6).f3878f, ((Jb.h) obj7).f3879g, ((Jb.h) obj8).f3880h, ((Jb.h) obj9).f3881i, ((Jb.h) obj10).f3882j, ((Jb.h) obj11).f3883k, ((Jb.h) obj12).f3884l));
                        } else {
                            linkedHashMapQ2.put(qVar.getSubscriptionId(), new Jb.h(qVar.getSubscriptionId(), null, null, null, null, null, null, null, null, null, null, null, 4094, null));
                        }
                        subscriptions = linkedHashMapQ2;
                    } else {
                        iVar3 = iVar3;
                        str22 = str22;
                        str20 = str20;
                        coroutineSingletons2 = coroutineSingletons2;
                        if (eVar2 instanceof Sb.r) {
                            Sb.r rVar = (Sb.r) eVar2;
                            LinkedHashMap linkedHashMapQ3 = I.q(subscriptions);
                            if (linkedHashMapQ3.containsKey(rVar.getSubscriptionId())) {
                                String subscriptionId4 = rVar.getSubscriptionId();
                                Object obj13 = subscriptions.get(rVar.getSubscriptionId());
                                Intrinsics.c(obj13);
                                Object obj14 = subscriptions.get(rVar.getSubscriptionId());
                                Intrinsics.c(obj14);
                                String address = rVar.getAddress();
                                Boolean boolValueOf = Boolean.valueOf(rVar.getEnabled());
                                Integer numValueOf = Integer.valueOf(rVar.getStatus().getValue());
                                Object obj15 = subscriptions.get(rVar.getSubscriptionId());
                                Intrinsics.c(obj15);
                                Object obj16 = subscriptions.get(rVar.getSubscriptionId());
                                Intrinsics.c(obj16);
                                Object obj17 = subscriptions.get(rVar.getSubscriptionId());
                                Intrinsics.c(obj17);
                                Object obj18 = subscriptions.get(rVar.getSubscriptionId());
                                Intrinsics.c(obj18);
                                Object obj19 = subscriptions.get(rVar.getSubscriptionId());
                                Intrinsics.c(obj19);
                                Object obj20 = subscriptions.get(rVar.getSubscriptionId());
                                Intrinsics.c(obj20);
                                Object obj21 = subscriptions.get(rVar.getSubscriptionId());
                                Intrinsics.c(obj21);
                                linkedHashMapQ3.put(subscriptionId4, new Jb.h(((Jb.h) obj13).f3873a, ((Jb.h) obj14).f3874b, address, boolValueOf, numValueOf, ((Jb.h) obj15).f3878f, ((Jb.h) obj16).f3879g, ((Jb.h) obj17).f3880h, ((Jb.h) obj18).f3881i, ((Jb.h) obj19).f3882j, ((Jb.h) obj20).f3883k, ((Jb.h) obj21).f3884l));
                            }
                            subscriptions = linkedHashMapQ3;
                        } else {
                            if (!(eVar2 instanceof Sb.c)) {
                                throw new Exception("Unrecognized operation: " + eVar2);
                            }
                            subscriptions = I.q(subscriptions);
                            subscriptions.remove(((Sb.c) eVar2).getSubscriptionId());
                        }
                    }
                    str20 = str20;
                    coroutineSingletons2 = coroutineSingletons2;
                    iVar3 = iVar3;
                    str22 = str22;
                }
                linkedHashMap4 = linkedHashMap4;
                i18 = 2;
                str21 = null;
                i17 = 1;
            }
            i iVar4 = iVar3;
            LinkedHashMap linkedHashMap5 = linkedHashMap4;
            String str23 = str20;
            CoroutineSingletons coroutineSingletons3 = coroutineSingletons2;
            e eVar3 = e.f8069a;
            j profileSubscription = new j(this, fVar3);
            eVar3.getClass();
            str2 = str22;
            Intrinsics.checkNotNullParameter(fVar3, str2);
            Intrinsics.checkNotNullParameter(subscriptions, "subscriptions");
            Intrinsics.checkNotNullParameter(profileSubscription, "profileSubscription");
            LinkedHashMap linkedHashMapQ4 = I.q(subscriptions);
            p013ad.b bVarB = C2979o.b();
            String email$com_onesignal_core3 = fVar.getEmail$com_onesignal_core();
            if (email$com_onesignal_core3 != null) {
                if (StringsKt.G(email$com_onesignal_core3)) {
                    email$com_onesignal_core3 = null;
                }
                if (email$com_onesignal_core3 != null) {
                    bVarB.add(new Triple(SubscriptionObjectType.EMAIL, email$com_onesignal_core3, "__profile_email"));
                }
            }
            String sms$com_onesignal_core = fVar.getSms$com_onesignal_core();
            if (sms$com_onesignal_core != null) {
                if (StringsKt.G(sms$com_onesignal_core)) {
                    sms$com_onesignal_core = null;
                }
                if (sms$com_onesignal_core != null) {
                    bVarB.add(new Triple(SubscriptionObjectType.SMS, sms$com_onesignal_core, "__profile_sms"));
                }
            }
            ListIterator listIterator = C2979o.a(bVarB).listIterator(0);
            while (true) {
                ad.b.c cVar2 = (ad.b.c) listIterator;
                if (cVar2.hasNext()) {
                    Triple triple = (Triple) cVar2.next();
                    SubscriptionObjectType subscriptionObjectType3 = (SubscriptionObjectType) triple.f10360a;
                    String str24 = (String) triple.f10361b;
                    String str25 = (String) triple.f10362c;
                    Iterator it3 = linkedHashMapQ4.entrySet().iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it3.next();
                        Map.Entry entry2 = (Map.Entry) next;
                        if (((Jb.h) entry2.getValue()).f3874b == subscriptionObjectType3) {
                            String str26 = ((Jb.h) entry2.getValue()).f3875c;
                            if (subscriptionObjectType3 == SubscriptionObjectType.EMAIL ? p174kotlin.text.n.j(str26, str24, true) : Intrinsics.a(str26, str24)) {
                                break;
                            }
                        }
                    }
                    Map.Entry entry3 = (Map.Entry) next;
                    Jb.h hVar2 = (Jb.h) profileSubscription.a(subscriptionObjectType3, str24, entry3 != null ? (Jb.h) entry3.getValue() : null);
                    if (hVar2 != null) {
                        if (entry3 != null && (str5 = (String) entry3.getKey()) != null) {
                            str25 = str5;
                        }
                        linkedHashMapQ4.put(str25, hVar2);
                    }
                } else {
                    try {
                        break;
                    } catch (p120h9.a e10) {
                        e = e10;
                        str3 = str;
                    }
                }
            }
            listR = K.r(linkedHashMapQ4);
            String strB = Tb.b.b(fVar3, this.f8093j, this.f8094k);
            Jb.d dVar3 = this.f8087d;
            String appId = fVar.getAppId();
            List list2 = listR;
            ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(list2, 10));
            Iterator it4 = list2.iterator();
            while (it4.hasNext()) {
                try {
                    arrayList.add((Jb.h) ((Pair) it4.next()).f31175b);
                } catch (p120h9.a e11) {
                    e = e11;
                    str3 = str;
                    hVar = this;
                }
            }
            iVar2 = iVar4;
            iVar2.f8099a = this;
            iVar2.f8100b = fVar3;
            str3 = str;
            try {
                iVar2.f8101c = str3;
                LinkedHashMap linkedHashMap6 = linkedHashMap5;
                iVar2.f8102d = linkedHashMap6;
                iVar2.f8103e = listR;
                iVar2.f8110l = 1;
                str4 = str23;
                coroutineSingletons = coroutineSingletons3;
                objC = dVar3.c(appId, linkedHashMap6, arrayList, fVar4, strB, iVar2);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
                hVar = this;
                map = linkedHashMap6;
                aVar = (Jb.a) objC;
                linkedHashMap = new LinkedHashMap();
                String str27 = aVar.f3856a.get(str4);
                Intrinsics.c(str27);
                str6 = str27;
                linkedHashMap.put(fVar3.getOnesignalId(), str6);
                Pb.b bVar4 = hVar.f8088e;
                eVar = hVar.f8090g;
                bVar = hVar.f8091h;
                aVarF = bVar4.f();
                aVarF2 = hVar.f8089f.f();
                CoroutineSingletons coroutineSingletons4 = coroutineSingletons;
                map2 = map;
                str7 = str3;
                if (Intrinsics.a(aVarF.getOnesignalId(), fVar3.getOnesignalId())) {
                    p136i9.g.f0(aVarF, str4, str6, "HYDRATE", 8);
                }
                if (Intrinsics.a(aVarF2.getOnesignalId(), fVar3.getOnesignalId())) {
                    p136i9.g.f0(aVarF2, "onesignalId", str6, "HYDRATE", 8);
                }
                linkedHashSetK0 = CollectionsKt.k0(aVar.f3858c);
                it = listR.iterator();
                str8 = null;
                str9 = null;
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    Iterator it5 = it;
                    hVarA = l.a(linkedHashSetK0, (String) pair.f31174a, (Jb.h) pair.f31175b);
                    a10 = pair.f31174a;
                    if (hVarA != null) {
                        subscriptionObjectType = hVarA.f3874b;
                        str18 = str9;
                        str9 = hVarA.f3873a;
                        e.f8069a.getClass();
                        if (!e.c((String) a10)) {
                            Intrinsics.c(str9);
                            linkedHashMap.put(a10, str9);
                        }
                        str17 = str8;
                        if (Intrinsics.a(bVar.f().getPushSubscriptionId(), a10)) {
                            bVar.f().h0(str9);
                        }
                        dVar = (Yb.d) eVar.n((String) a10);
                        if (dVar != null) {
                            Intrinsics.c(str9);
                            bVar3 = bVar;
                            p136i9.g.f0(dVar, "id", str9, "HYDRATE", 8);
                            str19 = hVarA.f3875c;
                            SubscriptionType subscriptionTypeE2 = e.e(subscriptionObjectType);
                            i12 = subscriptionTypeE2 != null ? b.f8097b[subscriptionTypeE2.ordinal()] : -1;
                            if (i12 != 1) {
                                email$com_onesignal_core2 = fVar3.getEmail$com_onesignal_core();
                            } else if (i12 != 2) {
                                email$com_onesignal_core2 = null;
                            } else {
                                email$com_onesignal_core2 = fVar3.getSms$com_onesignal_core();
                            }
                            if (email$com_onesignal_core2 != null) {
                                if (subscriptionObjectType == SubscriptionObjectType.EMAIL) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (z10) {
                                    zA = p174kotlin.text.n.j(email$com_onesignal_core2, str19, true);
                                } else {
                                    zA = Intrinsics.a(email$com_onesignal_core2, str19);
                                }
                                if (zA) {
                                    boolF = f(subscriptionObjectType, fVar3);
                                } else {
                                    boolF = null;
                                }
                            } else {
                                boolF = null;
                            }
                            if (boolF != null) {
                                e.a(dVar, boolF.booleanValue());
                            }
                        } else {
                            bVar3 = bVar;
                            if (e.c((String) a10)) {
                                if (Intrinsics.a(hVar.f8088e.f().getOnesignalId(), str6)) {
                                    Intrinsics.checkNotNullParameter(fVar3, str2);
                                    subscriptionTypeE = e.e(subscriptionObjectType);
                                    if (subscriptionTypeE == null) {
                                        i11 = -1;
                                    } else {
                                        i11 = e.a.f8071b[subscriptionTypeE.ordinal()];
                                    }
                                    if (i11 != 1) {
                                        email$com_onesignal_core = fVar3.getEmail$com_onesignal_core();
                                    } else if (i11 != 2) {
                                        email$com_onesignal_core = null;
                                    } else {
                                        email$com_onesignal_core = fVar3.getSms$com_onesignal_core();
                                    }
                                    e.d(hVarA, email$com_onesignal_core, eVar, f(subscriptionObjectType, fVar3));
                                }
                                SubscriptionType subscriptionTypeE3 = e.e(subscriptionObjectType);
                                i10 = subscriptionTypeE3 != null ? b.f8097b[subscriptionTypeE3.ordinal()] : -1;
                                if (i10 != 1) {
                                    if (i10 != 2) {
                                    }
                                    str8 = str17;
                                } else {
                                    str8 = str9;
                                    str9 = str18;
                                }
                                P.a(linkedHashSetK0).remove(hVarA);
                                it = it5;
                                bVar = bVar3;
                            } else {
                                S9.a.c("LoginUserOperationExecutor.createUser response is missing a local subscription model for " + ((String) a10), null);
                            }
                        }
                    } else {
                        str17 = str8;
                        str18 = str9;
                        bVar3 = bVar;
                        e.f8069a.getClass();
                        if (!e.c((String) a10)) {
                            S9.a.c("LoginUserOperationExecutor.createUser response is missing subscription data for " + ((String) a10), null);
                        }
                    }
                    str9 = str18;
                    str8 = str17;
                    P.a(linkedHashSetK0).remove(hVarA);
                    it = it5;
                    bVar = bVar3;
                }
                str10 = str8;
                str11 = str9;
                if (hVar.f8094k.c()) {
                }
                map3 = map2;
                str3 = str7;
                str12 = str10;
                str13 = str11;
                linkedHashMap2 = linkedHashMap;
                fVar2 = fVar3;
                if (Intrinsics.a(hVar.f8088e.f().getOnesignalId(), str6)) {
                    e eVar4 = e.f8069a;
                    Pb.b bVar5 = hVar.f8088e;
                    Wb.b bVar6 = hVar.f8089f;
                    eVar4.getClass();
                    e.b(fVar2, aVar, bVar5, bVar6);
                } else if (fVar2.j0()) {
                    S9.a.i("LoginUserOperationExecutor: skipped profile hydration because the current identity is not the created user", null);
                }
                if (map3.isEmpty()) {
                    listC = null;
                } else {
                    listC = C2979o.c(new Sb.i(fVar2.getAppId(), str6, fVar2.getExternalId()));
                }
                return new E9.a(ExecutionResult.SUCCESS, linkedHashMap2, listC, null, null, null, new E9.d(str6, str12, str13), 56, null);
            } catch (p120h9.a e12) {
                e = e12;
                hVar = this;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str13 = iVar3.f8107i;
                str14 = iVar3.f8106h;
                str16 = iVar3.f8105g;
                linkedHashMap3 = iVar3.f8104f;
                aVar2 = (Jb.a) iVar3.f8103e;
                Map map6 = iVar3.f8102d;
                str15 = iVar3.f8101c;
                fVar2 = iVar3.f8100b;
                hVar = iVar3.f8099a;
                try {
                    kotlin.q.b(obj);
                    map4 = map6;
                    str6 = str16;
                    linkedHashMap2 = linkedHashMap3;
                    map3 = map4;
                    str3 = str15;
                    str12 = str14;
                    aVar = aVar2;
                    try {
                        if (Intrinsics.a(hVar.f8088e.f().getOnesignalId(), str6)) {
                            e eVar5 = e.f8069a;
                            Pb.b bVar7 = hVar.f8088e;
                            Wb.b bVar8 = hVar.f8089f;
                            eVar5.getClass();
                            e.b(fVar2, aVar, bVar7, bVar8);
                        } else if (fVar2.j0()) {
                            S9.a.i("LoginUserOperationExecutor: skipped profile hydration because the current identity is not the created user", null);
                        }
                        if (map3.isEmpty()) {
                            listC = C2979o.c(new Sb.i(fVar2.getAppId(), str6, fVar2.getExternalId()));
                        } else {
                            listC = null;
                        }
                        return new E9.a(ExecutionResult.SUCCESS, linkedHashMap2, listC, null, null, null, new E9.d(str6, str12, str13), 56, null);
                    } catch (p120h9.a e13) {
                        e = e13;
                        fVar3 = fVar2;
                        NetworkUtils.f25603a.getClass();
                        i13 = e.f28705a;
                        responseStatusTypeA = NetworkUtils.a(i13);
                        i14 = b.f8098c[responseStatusTypeA.ordinal()];
                        if (i14 == 1) {
                            ExecutionResult executionResult = ExecutionResult.FAIL_RETRY;
                            hVar.getClass();
                            aVarC = c(executionResult, e);
                        } else if (i14 != 2) {
                            ExecutionResult executionResult2 = ExecutionResult.FAIL_NORETRY;
                            hVar.getClass();
                            aVarC = c(executionResult2, e);
                        } else {
                            ExecutionResult executionResult3 = ExecutionResult.FAIL_UNAUTHORIZED;
                            hVar.getClass();
                            aVarC = c(executionResult3, e);
                        }
                        if (str3 != null) {
                            hVar.getClass();
                            if (g(aVarC)) {
                                S9.a.b("LoginUserOperationExecutor merge attempt failed: HTTP " + i13);
                                if (responseStatusTypeA == NetworkUtils.ResponseStatusType.CONFLICT) {
                                    S9.a.b("LoginUserOperationExecutor now handling 409 response with \"code\": \"user-1\" by switching to user with \"external_id\": \"" + fVar3.getExternalId() + '\"');
                                }
                            } else {
                                S9.a.c("LoginUserOperationExecutor.createUser failed: HTTP " + i13, null);
                            }
                        } else {
                            S9.a.c("LoginUserOperationExecutor.createUser failed: HTTP " + i13, null);
                        }
                        return aVarC;
                    }
                } catch (p120h9.a e14) {
                    e = e14;
                    str3 = str15;
                    fVar3 = fVar2;
                    NetworkUtils.f25603a.getClass();
                    i13 = e.f28705a;
                    responseStatusTypeA = NetworkUtils.a(i13);
                    i14 = b.f8098c[responseStatusTypeA.ordinal()];
                    if (i14 == 1) {
                        ExecutionResult executionResult4 = ExecutionResult.FAIL_RETRY;
                        hVar.getClass();
                        aVarC = c(executionResult4, e);
                    } else if (i14 != 2) {
                        ExecutionResult executionResult5 = ExecutionResult.FAIL_NORETRY;
                        hVar.getClass();
                        aVarC = c(executionResult5, e);
                    } else {
                        ExecutionResult executionResult6 = ExecutionResult.FAIL_UNAUTHORIZED;
                        hVar.getClass();
                        aVarC = c(executionResult6, e);
                    }
                    if (str3 != null) {
                        hVar.getClass();
                        if (g(aVarC)) {
                            S9.a.b("LoginUserOperationExecutor merge attempt failed: HTTP " + i13);
                            if (responseStatusTypeA == NetworkUtils.ResponseStatusType.CONFLICT) {
                                S9.a.b("LoginUserOperationExecutor now handling 409 response with \"code\": \"user-1\" by switching to user with \"external_id\": \"" + fVar3.getExternalId() + '\"');
                            }
                        } else {
                            S9.a.c("LoginUserOperationExecutor.createUser failed: HTTP " + i13, null);
                        }
                    } else {
                        S9.a.c("LoginUserOperationExecutor.createUser failed: HTTP " + i13, null);
                    }
                    return aVarC;
                }
            }
            listR = (List) iVar3.f8103e;
            Map map7 = iVar3.f8102d;
            str3 = iVar3.f8101c;
            Sb.f fVar5 = iVar3.f8100b;
            h hVar3 = iVar3.f8099a;
            try {
                kotlin.q.b(obj);
                objC = obj;
                map = map7;
                coroutineSingletons = coroutineSingletons2;
                iVar2 = iVar3;
                str2 = "op";
                fVar3 = fVar5;
                str4 = "onesignal_id";
                hVar = hVar3;
                try {
                    aVar = (Jb.a) objC;
                    linkedHashMap = new LinkedHashMap();
                    String str28 = aVar.f3856a.get(str4);
                    Intrinsics.c(str28);
                    str6 = str28;
                    linkedHashMap.put(fVar3.getOnesignalId(), str6);
                    Pb.b bVar9 = hVar.f8088e;
                    eVar = hVar.f8090g;
                    bVar = hVar.f8091h;
                    aVarF = bVar9.f();
                    aVarF2 = hVar.f8089f.f();
                    CoroutineSingletons coroutineSingletons5 = coroutineSingletons;
                    map2 = map;
                    str7 = str3;
                    if (Intrinsics.a(aVarF.getOnesignalId(), fVar3.getOnesignalId())) {
                        try {
                            p136i9.g.f0(aVarF, str4, str6, "HYDRATE", 8);
                        } catch (p120h9.a e15) {
                            e = e15;
                            str3 = str7;
                        }
                    }
                    if (Intrinsics.a(aVarF2.getOnesignalId(), fVar3.getOnesignalId())) {
                        p136i9.g.f0(aVarF2, "onesignalId", str6, "HYDRATE", 8);
                    }
                    linkedHashSetK0 = CollectionsKt.k0(aVar.f3858c);
                    it = listR.iterator();
                    str8 = null;
                    str9 = null;
                    while (it.hasNext()) {
                        Pair pair2 = (Pair) it.next();
                        Iterator it6 = it;
                        hVarA = l.a(linkedHashSetK0, (String) pair2.f31174a, (Jb.h) pair2.f31175b);
                        a10 = pair2.f31174a;
                        if (hVarA != null) {
                            subscriptionObjectType = hVarA.f3874b;
                            str18 = str9;
                            str9 = hVarA.f3873a;
                            e.f8069a.getClass();
                            if (!e.c((String) a10)) {
                                Intrinsics.c(str9);
                                linkedHashMap.put(a10, str9);
                            }
                            str17 = str8;
                            if (Intrinsics.a(bVar.f().getPushSubscriptionId(), a10)) {
                                bVar.f().h0(str9);
                            }
                            dVar = (Yb.d) eVar.n((String) a10);
                            if (dVar != null) {
                                Intrinsics.c(str9);
                                bVar3 = bVar;
                                p136i9.g.f0(dVar, "id", str9, "HYDRATE", 8);
                                str19 = hVarA.f3875c;
                                SubscriptionType subscriptionTypeE4 = e.e(subscriptionObjectType);
                                i12 = subscriptionTypeE4 != null ? b.f8097b[subscriptionTypeE4.ordinal()] : -1;
                                if (i12 != 1) {
                                    email$com_onesignal_core2 = fVar3.getEmail$com_onesignal_core();
                                } else if (i12 != 2) {
                                    email$com_onesignal_core2 = null;
                                } else {
                                    email$com_onesignal_core2 = fVar3.getSms$com_onesignal_core();
                                }
                                if (email$com_onesignal_core2 != null) {
                                    if (subscriptionObjectType == SubscriptionObjectType.EMAIL) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (z10) {
                                        zA = p174kotlin.text.n.j(email$com_onesignal_core2, str19, true);
                                    } else {
                                        zA = Intrinsics.a(email$com_onesignal_core2, str19);
                                    }
                                    if (zA) {
                                        boolF = f(subscriptionObjectType, fVar3);
                                    } else {
                                        boolF = null;
                                    }
                                } else {
                                    boolF = null;
                                }
                                if (boolF != null) {
                                    e.a(dVar, boolF.booleanValue());
                                }
                            } else {
                                bVar3 = bVar;
                                if (e.c((String) a10)) {
                                    if (Intrinsics.a(hVar.f8088e.f().getOnesignalId(), str6)) {
                                        Intrinsics.checkNotNullParameter(fVar3, str2);
                                        subscriptionTypeE = e.e(subscriptionObjectType);
                                        if (subscriptionTypeE == null) {
                                            i11 = -1;
                                        } else {
                                            i11 = e.a.f8071b[subscriptionTypeE.ordinal()];
                                        }
                                        if (i11 != 1) {
                                            email$com_onesignal_core = fVar3.getEmail$com_onesignal_core();
                                        } else if (i11 != 2) {
                                            email$com_onesignal_core = null;
                                        } else {
                                            email$com_onesignal_core = fVar3.getSms$com_onesignal_core();
                                        }
                                        e.d(hVarA, email$com_onesignal_core, eVar, f(subscriptionObjectType, fVar3));
                                    }
                                    SubscriptionType subscriptionTypeE5 = e.e(subscriptionObjectType);
                                    i10 = subscriptionTypeE5 != null ? b.f8097b[subscriptionTypeE5.ordinal()] : -1;
                                    if (i10 != 1) {
                                        if (i10 != 2) {
                                        }
                                        str8 = str17;
                                    } else {
                                        str8 = str9;
                                        str9 = str18;
                                    }
                                    P.a(linkedHashSetK0).remove(hVarA);
                                    it = it6;
                                    bVar = bVar3;
                                } else {
                                    S9.a.c("LoginUserOperationExecutor.createUser response is missing a local subscription model for " + ((String) a10), null);
                                }
                            }
                        } else {
                            str17 = str8;
                            str18 = str9;
                            bVar3 = bVar;
                            e.f8069a.getClass();
                            if (!e.c((String) a10)) {
                                S9.a.c("LoginUserOperationExecutor.createUser response is missing subscription data for " + ((String) a10), null);
                            }
                        }
                        str9 = str18;
                        str8 = str17;
                        P.a(linkedHashSetK0).remove(hVarA);
                        it = it6;
                        bVar = bVar3;
                    }
                    str10 = str8;
                    str11 = str9;
                    if (hVar.f8094k.c() || (bVar2 = aVar.f3859d) == null) {
                        map3 = map2;
                        str3 = str7;
                        str12 = str10;
                        str13 = str11;
                        linkedHashMap2 = linkedHashMap;
                        fVar2 = fVar3;
                    } else {
                        p088f9.c cVar3 = hVar.f8095l;
                        IamFetchRywTokenKey iamFetchRywTokenKey = IamFetchRywTokenKey.USER;
                        iVar2.f8099a = hVar;
                        iVar2.f8100b = fVar3;
                        str3 = str7;
                        iVar2.f8101c = str3;
                        iVar2.f8102d = map2;
                        iVar2.f8103e = aVar;
                        iVar2.f8104f = linkedHashMap;
                        iVar2.f8105g = str6;
                        iVar2.f8106h = str10;
                        iVar2.f8107i = str11;
                        iVar2.f8110l = 2;
                        if (cVar3.a(str6, iamFetchRywTokenKey, bVar2, iVar2) == coroutineSingletons5) {
                            return coroutineSingletons5;
                        }
                        str14 = str10;
                        map4 = map2;
                        str13 = str11;
                        linkedHashMap3 = linkedHashMap;
                        fVar2 = fVar3;
                        aVar2 = aVar;
                        str15 = str3;
                        str16 = str6;
                        str6 = str16;
                        linkedHashMap2 = linkedHashMap3;
                        map3 = map4;
                        str3 = str15;
                        str12 = str14;
                        aVar = aVar2;
                    }
                    if (Intrinsics.a(hVar.f8088e.f().getOnesignalId(), str6)) {
                        e eVar6 = e.f8069a;
                        Pb.b bVar10 = hVar.f8088e;
                        Wb.b bVar11 = hVar.f8089f;
                        eVar6.getClass();
                        e.b(fVar2, aVar, bVar10, bVar11);
                    } else if (fVar2.j0()) {
                        S9.a.i("LoginUserOperationExecutor: skipped profile hydration because the current identity is not the created user", null);
                    }
                    if (map3.isEmpty()) {
                        listC = C2979o.c(new Sb.i(fVar2.getAppId(), str6, fVar2.getExternalId()));
                    } else {
                        listC = null;
                    }
                    return new E9.a(ExecutionResult.SUCCESS, linkedHashMap2, listC, null, null, null, new E9.d(str6, str12, str13), 56, null);
                } catch (p120h9.a e16) {
                    e = e16;
                }
            } catch (p120h9.a e17) {
                e = e17;
                hVar = hVar3;
                fVar3 = fVar5;
            }
        }
        NetworkUtils.f25603a.getClass();
        i13 = e.f28705a;
        responseStatusTypeA = NetworkUtils.a(i13);
        i14 = b.f8098c[responseStatusTypeA.ordinal()];
        if (i14 == 1) {
            ExecutionResult executionResult7 = ExecutionResult.FAIL_RETRY;
            hVar.getClass();
            aVarC = c(executionResult7, e);
        } else if (i14 != 2) {
            ExecutionResult executionResult8 = ExecutionResult.FAIL_NORETRY;
            hVar.getClass();
            aVarC = c(executionResult8, e);
        } else {
            ExecutionResult executionResult9 = ExecutionResult.FAIL_UNAUTHORIZED;
            hVar.getClass();
            aVarC = c(executionResult9, e);
        }
        if (str3 != null) {
            hVar.getClass();
            if (g(aVarC)) {
                S9.a.b("LoginUserOperationExecutor merge attempt failed: HTTP " + i13);
                if (responseStatusTypeA == NetworkUtils.ResponseStatusType.CONFLICT) {
                    S9.a.b("LoginUserOperationExecutor now handling 409 response with \"code\": \"user-1\" by switching to user with \"external_id\": \"" + fVar3.getExternalId() + '\"');
                }
            } else {
                S9.a.c("LoginUserOperationExecutor.createUser failed: HTTP " + i13, null);
            }
        } else {
            S9.a.c("LoginUserOperationExecutor.createUser failed: HTTP " + i13, null);
        }
        return aVarC;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0274  */
    /* JADX WARN: Code duplicated, block: B:114:0x0295 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:118:0x02a5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:75:0x016c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0170 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0172  */
    /* JADX WARN: Code duplicated, block: B:79:0x018e  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x01b5 A[PHI: r3
      0x01b5: PHI (r3v43 java.lang.Object) = (r3v41 java.lang.Object), (r3v1 java.lang.Object) binds: [B:80:0x01b2, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:83:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:85:0x01dd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:0x01de A[PHI: r3
      0x01de: PHI (r3v42 java.lang.Object) = (r3v38 java.lang.Object), (r3v1 java.lang.Object) binds: [B:84:0x01db, B:18:0x0047] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:87:0x01df  */
    /* JADX WARN: Code duplicated, block: B:89:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:92:0x021f  */
    /* JADX WARN: Instruction removed from duplicated block: B:79:0x018e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:83:0x01b6, please report this as an issue */
    public final Object e(Sb.f fVar, List list, p077ed.c cVar) throws Exception {
        k kVar;
        String str;
        E9.e eVar;
        String existingOnesignalId;
        h hVar;
        h hVar2;
        E9.a aVar;
        E9.a aVar2;
        int i10;
        String existingOnesignalId2;
        Sb.f fVar2 = fVar;
        List list2 = list;
        if (cVar instanceof k) {
            kVar = (k) cVar;
            int i11 = kVar.f8118f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                kVar.f8118f = i11 - Integer.MIN_VALUE;
            } else {
                kVar = new k(this, cVar);
            }
        } else {
            kVar = new k(this, cVar);
        }
        Object objD = kVar.f8116d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = kVar.f8118f;
        if (i12 == 0) {
            kotlin.q.b(objD);
            String expectedExternalId = fVar.getExternalId();
            if (expectedExternalId == null || !p041c9.f.b(expectedExternalId)) {
                str = expectedExternalId;
            } else {
                S9.a.c("login: externalId contains a null byte; dropping the alias", null);
                Pb.a aVarF = this.f8088e.f();
                String expectedOnesignalId = fVar.getOnesignalId();
                Intrinsics.checkNotNullParameter(expectedExternalId, "expectedExternalId");
                Intrinsics.checkNotNullParameter(expectedOnesignalId, "expectedOnesignalId");
                synchronized (aVarF.getData()) {
                    if (Intrinsics.a(aVarF.getExternalId(), expectedExternalId) && Intrinsics.a(aVarF.getOnesignalId(), expectedOnesignalId)) {
                        p136i9.g.e0(aVarF, "external_id", null, "HYDRATE", 8);
                        Unit unit = Unit.f31176a;
                    }
                }
                str = null;
            }
            List list3 = list2;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator it = list3.iterator();
                do {
                    if (!it.hasNext()) {
                        if (str == null) {
                            break;
                        }
                        return new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                    }
                    eVar = (E9.e) it.next();
                    if (eVar instanceof Sb.a) {
                        break;
                    }
                } while (!(eVar instanceof Sb.q));
            } else {
                if (str == null) {
                    break;
                }
                return new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
            }
            if (!fVar.j0() && !this.f8094k.b() && fVar.getExistingOnesignalId() != null && str != null) {
                c cVar2 = this.f8084a;
                String appId = fVar.getAppId();
                String existingOnesignalId3 = fVar.getExistingOnesignalId();
                Intrinsics.c(existingOnesignalId3);
                List<? extends E9.e> listC = C2979o.c(new Sb.j(appId, existingOnesignalId3, str, "external_id", str));
                kVar.f8113a = this;
                kVar.f8114b = fVar2;
                kVar.f8115c = list2;
                kVar.f8118f = 3;
                objD = cVar2.a(listC, kVar);
                if (objD == coroutineSingletons) {
                    return coroutineSingletons;
                }
                hVar2 = this;
                aVar2 = (E9.a) objD;
                i10 = b.f8096a[aVar2.f1674a.ordinal()];
                if (i10 != 1) {
                    existingOnesignalId2 = fVar2.getExistingOnesignalId();
                    Intrinsics.c(existingOnesignalId2);
                    if (Intrinsics.a(hVar2.f8088e.f().getOnesignalId(), fVar2.getOnesignalId())) {
                        p136i9.g.f0(hVar2.f8088e.f(), "onesignal_id", existingOnesignalId2, "HYDRATE", 8);
                    }
                    if (Intrinsics.a(hVar2.f8089f.f().getOnesignalId(), fVar2.getOnesignalId())) {
                        p136i9.g.f0(hVar2.f8089f.f(), "onesignalId", existingOnesignalId2, "HYDRATE", 8);
                    }
                    return new E9.a(ExecutionResult.SUCCESS_STARTING_ONLY, C1443e.r(fVar2.getOnesignalId(), existingOnesignalId2), null, null, null, null, new E9.d(existingOnesignalId2, null, null, 6, null), 60, null);
                }
                if (i10 != 2) {
                    S9.a.b("LoginUserOperationExecutor now handling 409 response with \"code\": \"user-2\" by switching to user with \"external_id\": \"" + fVar2.getExternalId() + '\"');
                    kVar.f8113a = null;
                    kVar.f8114b = null;
                    kVar.f8115c = null;
                    kVar.f8118f = 4;
                    objD = hVar2.d(fVar2, list2, null, kVar);
                    if (objD == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    return objD;
                }
                if (i10 != 3) {
                    return new E9.a(aVar2.f1674a, null, null, aVar2.f1677d, null, null, null, 118, null);
                }
                S9.a.c("LoginUserOperationExecutor encountered error. Attempt to recover by switching to user with \"external_id\": \"" + fVar2.getExternalId() + '\"', null);
                kVar.f8113a = null;
                kVar.f8114b = null;
                kVar.f8115c = null;
                kVar.f8118f = 5;
                objD = hVar2.d(fVar2, list2, null, kVar);
                if (objD == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return objD;
            }
            if (!fVar.j0() || this.f8094k.b() || str == null || (existingOnesignalId = fVar.getExistingOnesignalId()) == null) {
                existingOnesignalId = null;
            } else {
                p041c9.d.f16542a.getClass();
                if (p041c9.d.b(existingOnesignalId)) {
                    existingOnesignalId = null;
                }
            }
            if (existingOnesignalId != null) {
                kVar.f8113a = this;
                kVar.f8114b = fVar2;
                kVar.f8115c = list2;
                kVar.f8118f = 1;
                objD = d(fVar2, list2, existingOnesignalId, kVar);
                if (objD == coroutineSingletons) {
                    return coroutineSingletons;
                }
                hVar = this;
                aVar = (E9.a) objD;
                hVar.getClass();
                if (!g(aVar)) {
                    return aVar;
                }
            } else {
                hVar = this;
            }
            kVar.f8113a = null;
            kVar.f8114b = null;
            kVar.f8115c = null;
            kVar.f8118f = 2;
            objD = hVar.d(fVar2, list2, null, kVar);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i12 == 1) {
            List list4 = kVar.f8115c;
            Sb.f fVar3 = kVar.f8114b;
            hVar = kVar.f8113a;
            kotlin.q.b(objD);
            list2 = list4;
            fVar2 = fVar3;
            aVar = (E9.a) objD;
            hVar.getClass();
            if (!g(aVar)) {
                return aVar;
            }
            kVar.f8113a = null;
            kVar.f8114b = null;
            kVar.f8115c = null;
            kVar.f8118f = 2;
            objD = hVar.d(fVar2, list2, null, kVar);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i12 != 2) {
                if (i12 != 3) {
                    if (i12 == 4) {
                        kotlin.q.b(objD);
                        return objD;
                    }
                    if (i12 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.q.b(objD);
                    return objD;
                }
                List list5 = kVar.f8115c;
                Sb.f fVar4 = kVar.f8114b;
                hVar2 = kVar.f8113a;
                kotlin.q.b(objD);
                list2 = list5;
                fVar2 = fVar4;
                aVar2 = (E9.a) objD;
                i10 = b.f8096a[aVar2.f1674a.ordinal()];
                if (i10 != 1) {
                    existingOnesignalId2 = fVar2.getExistingOnesignalId();
                    Intrinsics.c(existingOnesignalId2);
                    if (Intrinsics.a(hVar2.f8088e.f().getOnesignalId(), fVar2.getOnesignalId())) {
                        p136i9.g.f0(hVar2.f8088e.f(), "onesignal_id", existingOnesignalId2, "HYDRATE", 8);
                    }
                    if (Intrinsics.a(hVar2.f8089f.f().getOnesignalId(), fVar2.getOnesignalId())) {
                        p136i9.g.f0(hVar2.f8089f.f(), "onesignalId", existingOnesignalId2, "HYDRATE", 8);
                    }
                    return new E9.a(ExecutionResult.SUCCESS_STARTING_ONLY, C1443e.r(fVar2.getOnesignalId(), existingOnesignalId2), null, null, null, null, new E9.d(existingOnesignalId2, null, null, 6, null), 60, null);
                }
                if (i10 != 2) {
                    S9.a.b("LoginUserOperationExecutor now handling 409 response with \"code\": \"user-2\" by switching to user with \"external_id\": \"" + fVar2.getExternalId() + '\"');
                    kVar.f8113a = null;
                    kVar.f8114b = null;
                    kVar.f8115c = null;
                    kVar.f8118f = 4;
                    objD = hVar2.d(fVar2, list2, null, kVar);
                    if (objD == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    return objD;
                }
                if (i10 != 3) {
                    return new E9.a(aVar2.f1674a, null, null, aVar2.f1677d, null, null, null, 118, null);
                }
                S9.a.c("LoginUserOperationExecutor encountered error. Attempt to recover by switching to user with \"external_id\": \"" + fVar2.getExternalId() + '\"', null);
                kVar.f8113a = null;
                kVar.f8114b = null;
                kVar.f8115c = null;
                kVar.f8118f = 5;
                objD = hVar2.d(fVar2, list2, null, kVar);
                if (objD == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return objD;
            }
            kotlin.q.b(objD);
        }
        return objD;
    }

    public final Jb.h h(SubscriptionObjectType subscriptionObjectType, String str, Boolean bool, Integer num, String str2) {
        p041c9.j.f16545a.getClass();
        String strA = p041c9.j.a();
        String str3 = Build.MODEL;
        String str4 = Build.VERSION.RELEASE;
        p041c9.m.f16553a.getClass();
        Boolean boolValueOf = Boolean.valueOf(p041c9.m.a());
        p041c9.c cVar = p041c9.c.f16540a;
        p215n9.e eVar = this.f8085b;
        Context contextF = eVar.f();
        cVar.getClass();
        Integer numB = p041c9.c.b(contextF);
        String strA2 = p041c9.c.a(eVar.f());
        AndroidUtils androidUtils = AndroidUtils.f25600a;
        Context contextF2 = eVar.f();
        androidUtils.getClass();
        return new Jb.h(str2, subscriptionObjectType, str, bool, num, strA, str3, str4, boolValueOf, numB, strA2, AndroidUtils.a(contextF2));
    }
}
