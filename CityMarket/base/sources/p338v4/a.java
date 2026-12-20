package p338v4;

import H2.b;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;
import p174kotlin.text.n;

/* JADX INFO: compiled from: RequestModelHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0017\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J%\u0010\u0016\u001a\u00020\n*\u00020\u00172\u0012\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00170\u0019\"\u00020\u0017H\u0012¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/emarsys/mobileengage/util/RequestModelHelper;", "", "clientServiceEndpointProvider", "Lcom/emarsys/core/endpoint/ServiceEndpointProvider;", "eventServiceEndpointProvider", "messageInboxServiceEndpointProvider", "predictServiceEndpointProvider", "<init>", "(Lcom/emarsys/core/endpoint/ServiceEndpointProvider;Lcom/emarsys/core/endpoint/ServiceEndpointProvider;Lcom/emarsys/core/endpoint/ServiceEndpointProvider;Lcom/emarsys/core/endpoint/ServiceEndpointProvider;)V", "isMobileEngageRequest", "", "requestModel", "Lcom/emarsys/core/request/model/RequestModel;", "isRemoteConfigRequest", "isCustomEvent", "isInlineInAppRequest", "isMobileEngageRefreshContactTokenRequest", "isPredictMultiIdContactRequest", "isPredictMultiIdSetContactRequest", "isPredictMultiIdRefreshContactTokenRequest", "isMobileEngageSetContactRequest", "isPredictRequest", "startsWithOneOf", "", "patterns", "", "(Ljava/lang/String;[Ljava/lang/String;)Z", "Companion", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final b f36625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f36626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final b f36627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final b f36628d;

    /* JADX INFO: renamed from: v4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RequestModelHelper.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/emarsys/mobileengage/util/RequestModelHelper$Companion;", "", "<init>", "()V", "CONTACT_FIELD_ID_KEY", "", "CONTACT_FIELD_VALUE_KEY", "REFRESH_TOKEN_KEY", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0479a {
        private C0479a() {
        }

        public /* synthetic */ C0479a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new C0479a(null);
    }

    public a(@NotNull b clientServiceEndpointProvider, @NotNull b eventServiceEndpointProvider, @NotNull b messageInboxServiceEndpointProvider, @NotNull b predictServiceEndpointProvider) {
        Intrinsics.checkNotNullParameter(clientServiceEndpointProvider, "clientServiceEndpointProvider");
        Intrinsics.checkNotNullParameter(eventServiceEndpointProvider, "eventServiceEndpointProvider");
        Intrinsics.checkNotNullParameter(messageInboxServiceEndpointProvider, "messageInboxServiceEndpointProvider");
        Intrinsics.checkNotNullParameter(predictServiceEndpointProvider, "predictServiceEndpointProvider");
        this.f36625a = clientServiceEndpointProvider;
        this.f36626b = eventServiceEndpointProvider;
        this.f36627c = messageInboxServiceEndpointProvider;
        this.f36628d = predictServiceEndpointProvider;
    }

    public static boolean g(String str, String... strArr) {
        for (String str2 : strArr) {
            if (n.q(str, str2, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean a(@NotNull W2.b requestModel) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        String strA = this.f36626b.a();
        String string = requestModel.f8818g.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return g(string, strA) && n.i(string, "/events", false);
    }

    public final boolean b(@NotNull W2.b requestModel) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        String strA = this.f36626b.a();
        String string = requestModel.f8818g.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return g(string, strA) && n.i(string, "/inline-messages", false);
    }

    public final boolean c(@NotNull W2.b requestModel) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        String strA = this.f36625a.a();
        String string = requestModel.f8818g.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return g(string, strA) && n.i(string, "/client/contact-token", false);
    }

    public final boolean d(@NotNull W2.b requestModel) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        String strA = this.f36625a.a();
        String strA2 = this.f36626b.a();
        String strA3 = this.f36627c.a();
        String string = requestModel.f8818g.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return g(string, strA, strA2, strA3);
    }

    public final boolean e(@NotNull W2.b requestModel) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        String strA = this.f36625a.a();
        String string = requestModel.f8818g.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return g(string, strA) && n.i(string, "client/contact", false);
    }

    public final boolean f(@NotNull W2.b requestModel) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        String strA = this.f36625a.a();
        String string = requestModel.f8818g.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (!n.q(string, strA, false) || StringsKt.B(string, "apps", false) || !n.i(string, "/contact-token", false)) {
            return false;
        }
        Map<String, Object> map = requestModel.f8813b;
        return map != null ? map.containsKey("refreshToken") : false;
    }
}
