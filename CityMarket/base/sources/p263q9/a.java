package p263q9;

import U9.c;
import U9.p;
import com.onesignal.debug.LogLevel;
import com.onesignal.features.RemoteFeatureFlagsUnavailableReason;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p041c9.j;
import p174kotlin.Metadata;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureFlagsBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lq9/a;", "Lp9/b;", "LA9/b;", "http", "<init>", "(LA9/b;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements p247p9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final c f35268a;

    /* JADX INFO: renamed from: q9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FeatureFlagsBackendService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lq9/a$a;", "", "<init>", "()V", "", "TURBINE_FEATURES_PLATFORM_ANDROID", "Ljava/lang/String;", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0444a {
        private C0444a() {
        }

        public /* synthetic */ C0444a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: FeatureFlagsBackendService.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f35269a;

        static {
            int[] iArr = new int[RemoteFeatureFlagsUnavailableReason.values().length];
            try {
                iArr[RemoteFeatureFlagsUnavailableReason.INVALID_APP_ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RemoteFeatureFlagsUnavailableReason.INVALID_SDK_VERSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RemoteFeatureFlagsUnavailableReason.NON_SUCCESS_HTTP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RemoteFeatureFlagsUnavailableReason.EMPTY_BODY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RemoteFeatureFlagsUnavailableReason.INVALID_JSON.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f35269a = iArr;
        }
    }

    static {
        new C0444a(null);
    }

    public a(@NotNull A9.b http) {
        Intrinsics.checkNotNullParameter(http, "http");
        this.f35268a = new c(new d(http));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p247p9.b
    @Nullable
    public final Object a(@NotNull String str, @NotNull p077ed.c cVar) {
        p263q9.b bVar;
        String strA;
        Object objA;
        a aVar;
        int iIntValue;
        if (cVar instanceof p263q9.b) {
            bVar = (p263q9.b) cVar;
            int i10 = bVar.f35275f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f35275f = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new p263q9.b(this, cVar);
            }
        } else {
            bVar = new p263q9.b(this, cVar);
        }
        Object obj = bVar.f35273d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f35275f;
        if (i11 == 0) {
            q.b(obj);
            S9.a.f(LogLevel.DEBUG, "FeatureFlagsBackendService.fetchRemoteFeatureFlags(appId=" + str + ')');
            j.f16545a.getClass();
            strA = j.a();
            bVar.f35270a = this;
            bVar.f35271b = str;
            bVar.f35272c = strA;
            bVar.f35275f = 1;
            objA = this.f35268a.a(str, "android", strA, bVar);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str2 = bVar.f35272c;
            String str3 = bVar.f35271b;
            a aVar2 = bVar.f35270a;
            q.b(obj);
            strA = str2;
            str = str3;
            aVar = aVar2;
            objA = obj;
        }
        p pVar = (p) objA;
        if (!pVar.f8373a) {
            aVar.getClass();
            RemoteFeatureFlagsUnavailableReason remoteFeatureFlagsUnavailableReason = pVar.f8375c;
            int i12 = remoteFeatureFlagsUnavailableReason == null ? -1 : b.f35269a[remoteFeatureFlagsUnavailableReason.ordinal()];
            if (i12 == -1) {
                S9.a.i("FeatureFlagsBackendService: unavailable without reason", null);
            } else if (i12 == 1) {
                S9.a.i("FeatureFlagsBackendService: app id not usable for Turbine path: '" + str + '\'', null);
            } else if (i12 != 2) {
                String str4 = pVar.f8377e;
                Integer num = pVar.f8376d;
                if (i12 == 3) {
                    String str5 = "FeatureFlagsBackendService: non-success status=" + num + " body=" + str4;
                    if (num == null || 400 > (iIntValue = num.intValue()) || iIntValue >= 500) {
                        S9.a.b(str5);
                    } else {
                        S9.a.i(str5, null);
                    }
                } else if (i12 == 4) {
                    S9.a.i("FeatureFlagsBackendService: empty body for success status=" + num, null);
                } else if (i12 == 5) {
                    S9.a.i("FeatureFlagsBackendService: response body is not valid Turbine feature-flags JSON: " + str4, null);
                }
            } else {
                S9.a.i("FeatureFlagsBackendService: sdk version not usable for Turbine path (expected 6-digit label optional -suffix, e.g. 050801 or 050801-beta): '" + strA + '\'', null);
            }
        }
        return pVar;
    }
}
