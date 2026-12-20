package U3;

import N3.k;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.datastore.preferences.protobuf.C1443e;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.util.Arrays;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: DefaultDeepLinkInternal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\"\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0014\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/emarsys/mobileengage/deeplink/DefaultDeepLinkInternal;", "Lcom/emarsys/mobileengage/deeplink/DeepLinkInternal;", "requestContext", "Lcom/emarsys/mobileengage/MobileEngageRequestContext;", "deepLinkServiceProvider", "Lcom/emarsys/core/endpoint/ServiceEndpointProvider;", "manager", "Lcom/emarsys/core/request/RequestManager;", "<init>", "(Lcom/emarsys/mobileengage/MobileEngageRequestContext;Lcom/emarsys/core/endpoint/ServiceEndpointProvider;Lcom/emarsys/core/request/RequestManager;)V", "trackDeepLinkOpen", "", "activity", "Landroid/app/Activity;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "completionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "createHeaders", "", "", "Companion", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final k f8307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final H2.b f8308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final U2.b f8309c;

    /* JADX INFO: compiled from: DefaultDeepLinkInternal.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/emarsys/mobileengage/deeplink/DefaultDeepLinkInternal$Companion;", "", "<init>", "()V", "TAG", "", "EMS_DEEP_LINK_TRACKED_KEY", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public c(@NotNull k requestContext, @NotNull H2.b deepLinkServiceProvider, @NotNull U2.b manager) {
        Intrinsics.checkNotNullParameter(requestContext, "requestContext");
        Intrinsics.checkNotNullParameter(deepLinkServiceProvider, "deepLinkServiceProvider");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.f8307a = requestContext;
        this.f8308b = deepLinkServiceProvider;
        this.f8309c = manager;
    }

    @Override // U3.b
    public final void a(@NotNull Activity activity, @NotNull Intent intent) {
        String queryParameter;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Uri data = intent.getData();
        Intent intent2 = activity.getIntent();
        if ((intent2 != null ? intent2.getBooleanExtra("ems_deep_link_tracked", false) : false) || data == null) {
            return;
        }
        try {
            queryParameter = data.getQueryParameter("ems_dl");
        } catch (UnsupportedOperationException unused) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f31225a;
            String str = String.format("Deep-link URI %1$s is not hierarchical", Arrays.copyOf(new Object[]{data}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            Log.e("Emarsys SDK - DeepLink", str);
            queryParameter = null;
        }
        if (queryParameter != null) {
            HashMap payload = new HashMap();
            payload.put("ems_dl", queryParameter);
            k kVar = this.f8307a;
            W2.b.a aVar = new W2.b.a(kVar.f4997e, kVar.f4998f);
            String strA = this.f8308b.a();
            X3.a.f9333a.getClass();
            aVar.e(strA + "/api/clicks");
            HashMap headers = new HashMap();
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.f31225a;
            headers.put("User-Agent", C1443e.m(2, "Emarsys SDK %s Android %s", "format(...)", new Object[]{kVar.f4996d.f1986p, Integer.valueOf(Build.VERSION.SDK_INT)}));
            Intrinsics.checkNotNullParameter(headers, "headers");
            aVar.f8822d = headers;
            Intrinsics.checkNotNullParameter(payload, "payload");
            aVar.f8821c = payload;
            W2.b bVarA = aVar.a();
            if (intent2 != null) {
                intent2.putExtra("ems_deep_link_tracked", true);
            }
            this.f8309c.a(bVarA, null);
        }
    }
}
