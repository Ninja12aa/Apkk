package p306t4;

import android.content.Context;
import com.emarsys.mobileengage.service.NotificationOperation;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import p051d3.b;
import p174kotlin.Metadata;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p290s4.h;
import p290s4.i;
import p290s4.j;

/* JADX INFO: compiled from: RemoteMessageMapperV1.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\n\u001a\u00020\u000b2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0012J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0012J\b\u0010\u0015\u001a\u00020\u0012H\u0012J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0014H\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/emarsys/mobileengage/service/mapper/RemoteMessageMapperV1;", "Lcom/emarsys/mobileengage/service/mapper/RemoteMessageMapper;", "metaDataReader", "Lcom/emarsys/core/resource/MetaDataReader;", "context", "Landroid/content/Context;", "uuidProvider", "Lcom/emarsys/core/provider/uuid/UUIDProvider;", "<init>", "(Lcom/emarsys/core/resource/MetaDataReader;Landroid/content/Context;Lcom/emarsys/core/provider/uuid/UUIDProvider;)V", "map", "Lcom/emarsys/mobileengage/service/NotificationData;", "remoteMessageData", "", "", "getNotificationResourceIds", "Lcom/emarsys/mobileengage/service/NotificationResourceIds;", "parseNotificationMethod", "Lcom/emarsys/mobileengage/service/NotificationMethod;", "notificationMethod", "Lorg/json/JSONObject;", "createNotificationMethod", "parseOperation", "Lcom/emarsys/mobileengage/service/NotificationOperation;", "Companion", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class c implements p306t4.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Y2.a f36045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Context f36046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final R2.a f36047d;

    /* JADX INFO: compiled from: RemoteMessageMapperV1.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/emarsys/mobileengage/service/mapper/RemoteMessageMapperV1$Companion;", "", "<init>", "()V", "MISSING_SID", "", "MISSING_MESSAGE_ID", "EMPTY_U", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public c(@NotNull Y2.a metaDataReader, @NotNull Context context, @NotNull R2.a uuidProvider) {
        Intrinsics.checkNotNullParameter(metaDataReader, "metaDataReader");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uuidProvider, "uuidProvider");
        this.f36045b = metaDataReader;
        this.f36046c = context;
        this.f36047d = uuidProvider;
    }

    @Override // p306t4.a
    @NotNull
    public final h a(@NotNull HashMap remoteMessageData) throws JSONException {
        i iVar;
        NotificationOperation notificationOperationValueOf;
        Intrinsics.checkNotNullParameter(remoteMessageData, "remoteMessageData");
        p306t4.a.f36039a.getClass();
        int i10 = p306t4.a.C0465a.f36041b;
        this.f36045b.getClass();
        Context context = this.f36046c;
        b.b(context, "Context must not be null!");
        int iA = Y2.a.a(context, "com.emarsys.mobileengage.small_notification_icon");
        if (iA != 0) {
            i10 = iA;
        }
        j jVar = new j(i10, Y2.a.a(context, "com.emarsys.mobileengage.notification_color"));
        LinkedHashMap linkedHashMapQ = I.q(remoteMessageData);
        String str = (String) linkedHashMapQ.remove("message_id");
        if (str == null) {
            str = "Missing messageId";
        }
        String str2 = str;
        String str3 = (String) linkedHashMapQ.remove("image_url");
        String str4 = (String) linkedHashMapQ.remove("icon_url");
        String str5 = (String) linkedHashMapQ.remove("title");
        String str6 = (String) linkedHashMapQ.remove("ems");
        if (str6 == null) {
            str6 = "{}";
        }
        JSONObject jSONObject = new JSONObject(str6);
        String strOptString = jSONObject.optString("style");
        String strOptString2 = jSONObject.optString("multichannelId");
        String str7 = (String) linkedHashMapQ.remove("body");
        String str8 = (String) linkedHashMapQ.remove("channel_id");
        String str9 = (String) linkedHashMapQ.remove("u");
        if (str9 == null) {
            str9 = "{}";
        }
        String strA = p051d3.h.a("sid", new JSONObject(str9));
        if (strA == null) {
            strA = "Missing sid";
        }
        String str10 = strA;
        boolean zHas = jSONObject.has("notificationMethod");
        String str11 = str9;
        R2.a aVar = this.f36047d;
        if (zHas) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("notificationMethod");
            if (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.has("collapseId")) {
                aVar.getClass();
                String strA2 = R2.a.a();
                Intrinsics.checkNotNullExpressionValue(strA2, "provideId(...)");
                iVar = new i(strA2, NotificationOperation.INIT);
            } else {
                String string = jSONObjectOptJSONObject.getString("collapseId");
                if (jSONObjectOptJSONObject.has("operation")) {
                    String string2 = jSONObjectOptJSONObject.getString("operation");
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String upperCase = string2.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    notificationOperationValueOf = NotificationOperation.valueOf(upperCase);
                } else {
                    notificationOperationValueOf = NotificationOperation.INIT;
                }
                Intrinsics.c(string);
                iVar = new i(string, notificationOperationValueOf);
            }
        } else {
            aVar.getClass();
            String strA3 = R2.a.a();
            Intrinsics.checkNotNullExpressionValue(strA3, "provideId(...)");
            iVar = new i(strA3, NotificationOperation.INIT);
        }
        String strA4 = p051d3.h.a("actions", jSONObject);
        String strA5 = p051d3.h.a("default_action", jSONObject);
        String strA6 = p051d3.h.a("inapp", jSONObject);
        String strName = iVar.f35786b.name();
        return new h(str3, str4, strOptString, str5, str7, str8, strOptString2, str10, jVar.f35787a, jVar.f35788b, iVar.f35785a, strName, strA4, strA5, strA6, linkedHashMapQ, str11, str2);
    }
}
