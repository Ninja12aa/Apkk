package p306t4;

import android.content.Context;
import com.emarsys.mobileengage.service.NotificationOperation;
import com.medallia.digital.mobilesdk.S0;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import p051d3.b;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p290s4.h;
import p290s4.i;
import p290s4.j;

/* JADX INFO: compiled from: RemoteMessageMapperV2.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\n\u001a\u00020\u000b2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u001e\u0010\u0011\u001a\u00020\u00122\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH\u0002J\b\u0010\u0013\u001a\u00020\u0012H\u0002J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u000eH\u0002J \u0010\u0017\u001a\u0004\u0018\u00010\u000e2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH\u0002J \u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/emarsys/mobileengage/service/mapper/RemoteMessageMapperV2;", "Lcom/emarsys/mobileengage/service/mapper/RemoteMessageMapper;", "metaDataReader", "Lcom/emarsys/core/resource/MetaDataReader;", "context", "Landroid/content/Context;", "uuidProvider", "Lcom/emarsys/core/provider/uuid/UUIDProvider;", "<init>", "(Lcom/emarsys/core/resource/MetaDataReader;Landroid/content/Context;Lcom/emarsys/core/provider/uuid/UUIDProvider;)V", "map", "Lcom/emarsys/mobileengage/service/NotificationData;", "remoteMessageData", "", "", "getNotificationResourceIds", "Lcom/emarsys/mobileengage/service/NotificationResourceIds;", "parseNotificationMethod", "Lcom/emarsys/mobileengage/service/NotificationMethod;", "createNotificationMethod", "parseOperation", "Lcom/emarsys/mobileengage/service/NotificationOperation;", "notificationMethod", "extractDefaultAction", "extractRootParams", "rootParams", "Companion", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements p306t4.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Y2.a f36048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Context f36049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final R2.a f36050d;

    /* JADX INFO: compiled from: RemoteMessageMapperV2.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/emarsys/mobileengage/service/mapper/RemoteMessageMapperV2$Companion;", "", "<init>", "()V", "MISSING_SID", "", "MISSING_MESSAGE_ID", "EMPTY_U", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public d(@NotNull Y2.a metaDataReader, @NotNull Context context, @NotNull R2.a uuidProvider) {
        Intrinsics.checkNotNullParameter(metaDataReader, "metaDataReader");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uuidProvider, "uuidProvider");
        this.f36048b = metaDataReader;
        this.f36049c = context;
        this.f36050d = uuidProvider;
    }

    @Override // p306t4.a
    @NotNull
    public final h a(@NotNull HashMap remoteMessageData) {
        NotificationOperation notificationOperationValueOf;
        i iVar;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(remoteMessageData, "remoteMessageData");
        p306t4.a.f36039a.getClass();
        int i10 = p306t4.a.C0465a.f36041b;
        this.f36048b.getClass();
        Context context = this.f36049c;
        b.b(context, "Context must not be null!");
        int iA = Y2.a.a(context, "com.emarsys.mobileengage.small_notification_icon");
        if (iA != 0) {
            i10 = iA;
        }
        j jVar = new j(i10, Y2.a.a(context, "com.emarsys.mobileengage.notification_color"));
        String str = (String) remoteMessageData.get("ems.message_id");
        if (str == null) {
            str = "Missing messageId";
        }
        String str2 = str;
        String str3 = (String) remoteMessageData.get("notification.image");
        String str4 = (String) remoteMessageData.get("notification.icon");
        String str5 = (String) remoteMessageData.get("notification.title");
        String str6 = (String) remoteMessageData.get("ems.style");
        String str7 = (String) remoteMessageData.get("ems.multichannel_id");
        String str8 = (String) remoteMessageData.get("notification.body");
        String str9 = (String) remoteMessageData.get("notification.channel_id");
        String str10 = (String) remoteMessageData.get("ems.notification_method.collapse_key");
        String str11 = (String) remoteMessageData.get("ems.notification_method.operation");
        if (str11 != null) {
            String upperCase = str11.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            notificationOperationValueOf = NotificationOperation.valueOf(upperCase);
        } else {
            notificationOperationValueOf = NotificationOperation.INIT;
        }
        if (str10 != null) {
            iVar = new i(str10, notificationOperationValueOf);
        } else {
            this.f36050d.getClass();
            String strA = R2.a.a();
            Intrinsics.checkNotNullExpressionValue(strA, "provideId(...)");
            iVar = new i(strA, NotificationOperation.INIT);
        }
        String str12 = (String) remoteMessageData.get("ems.sid");
        if (str12 == null) {
            str12 = "Missing sid";
        }
        String str13 = str12;
        String str14 = (String) remoteMessageData.get("ems.actions");
        String str15 = (String) remoteMessageData.getOrDefault("ems.tap_actions.default_action.name", null);
        String str16 = (String) remoteMessageData.getOrDefault("ems.tap_actions.default_action.type", null);
        String str17 = (String) remoteMessageData.getOrDefault("ems.tap_actions.default_action.url", null);
        String str18 = (String) remoteMessageData.getOrDefault("ems.tap_actions.default_action.payload", null);
        JSONObject jSONObjectPut = str16 != null ? new JSONObject().put(Constants.NAME, str15).put(S0.f24292a, str16).put("url", str17).put("payload", str18 != null ? new JSONObject(str18) : null) : null;
        String string = jSONObjectPut != null ? jSONObjectPut.toString() : null;
        String str19 = (String) remoteMessageData.get("ems.inapp");
        String str20 = (String) remoteMessageData.get("ems.root_params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str20 != null) {
            try {
                jSONObject = new JSONObject(str20);
            } catch (Exception unused) {
                jSONObject = new JSONObject("{}");
            }
        } else {
            jSONObject = null;
        }
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                linkedHashMap.put(next, jSONObject.get(next).toString());
            }
        }
        String str21 = (String) linkedHashMap.get("u");
        String str22 = str21 == null ? "{}" : str21;
        return new h(str3, str4, str6, str5, str8, str9, str7, str13, jVar.f35787a, jVar.f35788b, iVar.f35785a, iVar.f35786b.name(), str14, string, str19, linkedHashMap, str22, str2);
    }
}
