package p290s4;

import com.huawei.hms.support.api.entity.core.CommonCode;
import com.medallia.digital.mobilesdk.S0;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import p146j3.a;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationActionUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J$\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\"\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u000b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002¨\u0006\u0018"}, d2 = {"Lcom/emarsys/mobileengage/service/NotificationActionUtils;", "", "<init>", "()V", "handleAction", "", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "commandFactory", "Lcom/emarsys/mobileengage/notification/NotificationCommandFactory;", "createActions", "", "Landroidx/core/app/NotificationCompat$Action;", "context", "Landroid/content/Context;", "actionsData", "Lorg/json/JSONArray;", "notificationData", "Lcom/emarsys/mobileengage/service/NotificationData;", "createAction", "action", "Lorg/json/JSONObject;", "validate", "", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final g f35766a = new g();

    private g() {
    }

    public static ArrayList a(JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString(S0.f24292a);
        a aVarA = a.a(jSONObject);
        if ("MEAppEvent".equals(string)) {
            aVarA.b(Constants.NAME);
        }
        if ("OpenExternalUrl".equals(string)) {
            aVarA.b("url");
        }
        if ("MECustomEvent".equals(string)) {
            aVarA.b(Constants.NAME);
        }
        ArrayList arrayList = aVarA.f30531b;
        Intrinsics.checkNotNullExpressionValue(arrayList, "validate(...)");
        return arrayList;
    }
}
