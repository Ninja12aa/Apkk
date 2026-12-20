package U9;

import Je.A;
import com.google.mlkit.common.MlKitException;
import com.onesignal.features.RemoteFeatureFlagsUnavailableReason;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;

/* JADX INFO: compiled from: FeatureFlagsClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"LU9/c;", "", "LU9/m;", "http", "<init>", "(LU9/m;)V", "a", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f8346b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final m f8347a;

    /* JADX INFO: compiled from: FeatureFlagsClient.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LU9/c$a;", "", "<init>", "()V", "", "LOG_BODY_SNIPPET_MAX_CHARS", "I", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static String a(@Nullable String str) {
            if (str == null || str.length() == 0) {
                return "<empty>";
            }
            String strN = p174kotlin.text.n.n(p174kotlin.text.n.n(str, '\n', ' '), '\r', ' ');
            if (strN.length() <= 200) {
                return strN;
            }
            return p174kotlin.text.s.A(MlKitException.CODE_SCANNER_UNAVAILABLE, strN) + (char) 8230;
        }
    }

    public c(@NotNull m http) {
        Intrinsics.checkNotNullParameter(http, "http");
        this.f8347a = http;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Nullable
    public final Object a(@NotNull String appId, @NotNull String platform, @NotNull String sdkVersion, @NotNull p077ed.c cVar) {
        d dVar;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i10 = dVar.f8350c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f8350c = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, cVar);
            }
        } else {
            dVar = new d(this, cVar);
        }
        Object objA = dVar.f8348a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f8350c;
        q qVarA = null;
        if (i11 == 0) {
            kotlin.q.b(objA);
            w.f8389a.getClass();
            Intrinsics.checkNotNullParameter(appId, "appId");
            String string = StringsKt.X(appId).toString();
            if (string.length() != 0) {
                for (int i12 = 0; i12 < string.length(); i12++) {
                    char cCharAt = string.charAt(i12);
                    if (cCharAt != '/' && cCharAt != '?' && cCharAt != '#') {
                    }
                }
                w.f8389a.getClass();
                Intrinsics.checkNotNullParameter(sdkVersion, "label");
                if (!w.f8390b.c(sdkVersion)) {
                    p.a aVar = p.f8372f;
                    RemoteFeatureFlagsUnavailableReason remoteFeatureFlagsUnavailableReason = RemoteFeatureFlagsUnavailableReason.INVALID_SDK_VERSION;
                    aVar.getClass();
                    return p.a.a(remoteFeatureFlagsUnavailableReason, null, null);
                }
                Intrinsics.checkNotNullParameter(appId, "appId");
                Intrinsics.checkNotNullParameter(platform, "platform");
                Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
                String str = "apps/" + w.a(StringsKt.X(appId).toString()) + "/sdk/features/" + w.a(platform) + '/' + w.a(sdkVersion);
                dVar.f8350c = 1;
                objA = this.f8347a.a(str, dVar);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            p.a aVar2 = p.f8372f;
            RemoteFeatureFlagsUnavailableReason remoteFeatureFlagsUnavailableReason2 = RemoteFeatureFlagsUnavailableReason.INVALID_APP_ID;
            aVar2.getClass();
            return p.a.a(remoteFeatureFlagsUnavailableReason2, null, null);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.q.b(objA);
        e eVar = (e) objA;
        String string2 = eVar.f8352b;
        a aVar3 = f8346b;
        int i13 = eVar.f8351a;
        if (i13 != 200 && i13 != 201 && i13 != 202 && i13 != 304) {
            p.a aVar4 = p.f8372f;
            RemoteFeatureFlagsUnavailableReason remoteFeatureFlagsUnavailableReason3 = RemoteFeatureFlagsUnavailableReason.NON_SUCCESS_HTTP;
            Integer num = new Integer(i13);
            aVar3.getClass();
            String strA = a.a(string2);
            aVar4.getClass();
            return p.a.a(remoteFeatureFlagsUnavailableReason3, num, strA);
        }
        if (string2 == null || StringsKt.G(string2)) {
            p.a aVar5 = p.f8372f;
            RemoteFeatureFlagsUnavailableReason remoteFeatureFlagsUnavailableReason4 = RemoteFeatureFlagsUnavailableReason.EMPTY_BODY;
            Integer num2 = new Integer(i13);
            aVar3.getClass();
            String strA2 = a.a(string2);
            aVar5.getClass();
            return p.a.a(remoteFeatureFlagsUnavailableReason4, num2, strA2);
        }
        f.f8353a.getClass();
        Intrinsics.checkNotNullParameter(string2, "payload");
        try {
            Je.r rVar = f.f8354b;
            rVar.getClass();
            Intrinsics.checkNotNullParameter(string2, "string");
            Je.h hVar = (Je.h) rVar.a(Je.m.f4090a, string2);
            A a10 = hVar instanceof A ? (A) hVar : null;
            if (a10 != null) {
                qVarA = f.a(a10);
            }
        } catch (Throwable unused) {
        }
        q result = qVarA;
        if (result != null) {
            p.f8372f.getClass();
            Intrinsics.checkNotNullParameter(result, "result");
            return new p(true, result, null, null, null, null);
        }
        p.a aVar6 = p.f8372f;
        RemoteFeatureFlagsUnavailableReason remoteFeatureFlagsUnavailableReason5 = RemoteFeatureFlagsUnavailableReason.INVALID_JSON;
        Integer num3 = new Integer(i13);
        aVar3.getClass();
        String strA3 = a.a(string2);
        aVar6.getClass();
        return p.a.a(remoteFeatureFlagsUnavailableReason5, num3, strA3);
    }
}
