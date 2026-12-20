package Sb;

import com.onesignal.core.internal.operations.GroupComparisonType;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;

/* JADX INFO: compiled from: LoginUserOperation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B;\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u001aR$\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u000f\"\u0004\b\u001c\u0010\u001aR(\u0010\u001f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00048F@@X\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u000f\"\u0004\b\u001e\u0010\u001aR(\u0010\"\u001a\u0004\u0018\u00010\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00048@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u001aR(\u0010%\u001a\u0004\u0018\u00010\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00048@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010\u001aR(\u0010+\u001a\u0004\u0018\u00010&2\b\u0010\u0017\u001a\u0004\u0018\u00010&8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R(\u0010.\u001a\u0004\u0018\u00010&2\b\u0010\u0017\u001a\u0004\u0018\u00010&8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*R<\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040/2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040/8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R<\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040/2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040/8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b5\u00101\"\u0004\b6\u00103R\u0014\u00109\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\u000fR\u0014\u0010<\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0014\u0010>\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010\u000f¨\u0006?"}, d2 = {"LSb/f;", "LE9/e;", "<init>", "()V", "", "appId", "onesignalId", "externalId", "existingOneSignalId", "Lb9/h;", "profile", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lb9/h;)V", "e", "Ljava/lang/String;", "getModifyComparisonKey", "()Ljava/lang/String;", "modifyComparisonKey", "Lcom/onesignal/core/internal/operations/GroupComparisonType;", "f", "Lcom/onesignal/core/internal/operations/GroupComparisonType;", "getGroupComparisonType", "()Lcom/onesignal/core/internal/operations/GroupComparisonType;", "groupComparisonType", "value", "getAppId", "setAppId", "(Ljava/lang/String;)V", "getOnesignalId", "setOnesignalId", "getExistingOnesignalId", "setExistingOnesignalId$com_onesignal_core", "existingOnesignalId", "getEmail$com_onesignal_core", "setEmail$com_onesignal_core", "email", "getSms$com_onesignal_core", "setSms$com_onesignal_core", "sms", "", "getEmailEnabled$com_onesignal_core", "()Ljava/lang/Boolean;", "setEmailEnabled$com_onesignal_core", "(Ljava/lang/Boolean;)V", "emailEnabled", "getSmsEnabled$com_onesignal_core", "setSmsEnabled$com_onesignal_core", "smsEnabled", "", "getTags$com_onesignal_core", "()Ljava/util/Map;", "setTags$com_onesignal_core", "(Ljava/util/Map;)V", "tags", "getAliases$com_onesignal_core", "setAliases$com_onesignal_core", "aliases", "getCreateComparisonKey", "createComparisonKey", "getCanStartExecute", "()Z", "canStartExecute", "getApplyToRecordId", "applyToRecordId", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class f extends E9.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final String modifyComparisonKey;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final GroupComparisonType groupComparisonType;

    public f() {
        super("login-user");
        this.modifyComparisonKey = "";
        this.groupComparisonType = GroupComparisonType.CREATE;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(@NotNull String appId, @NotNull String onesignalId, @Nullable String str, @Nullable String str2, @Nullable p025b9.h hVar) throws JSONException {
        String string;
        String string2;
        this();
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(onesignalId, "onesignalId");
        p136i9.g.f0(this, "appId", appId, null, 12);
        p136i9.g.f0(this, "onesignalId", onesignalId, null, 12);
        h0(str);
        p136i9.g.e0(this, "existingOnesignalId", str2, null, 12);
        if (hVar != null) {
            p136i9.g.e0(this, "profileEmail", null, null, 12);
            p136i9.g.e0(this, "profileSms", null, null, 12);
            p136i9.g.c0(this, "profileEmailEnabled", null);
            p136i9.g.c0(this, "profileSmsEnabled", null);
            Map<String, String> value = hVar.f16382a;
            Intrinsics.checkNotNullParameter(value, "value");
            if (value.isEmpty()) {
                string = null;
            } else {
                JSONObject jSONObject = new JSONObject();
                p041c9.h.b(jSONObject, value);
                string = jSONObject.toString();
            }
            p136i9.g.e0(this, "profileTags", string, null, 12);
            Map<String, String> value2 = hVar.f16383b;
            Intrinsics.checkNotNullParameter(value2, "value");
            if (value2.isEmpty()) {
                string2 = null;
            } else {
                JSONObject jSONObject2 = new JSONObject();
                p041c9.h.b(jSONObject2, value2);
                string2 = jSONObject2.toString();
            }
            p136i9.g.e0(this, "profileAliases", string2, null, 12);
        }
    }

    public /* synthetic */ f(String str, String str2, String str3, String str4, p025b9.h hVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : hVar);
    }

    @NotNull
    public final Map<String, String> getAliases$com_onesignal_core() {
        return g.a(O("profileAliases", null));
    }

    @NotNull
    public final String getAppId() {
        return P("appId", null);
    }

    @Override // E9.e
    @NotNull
    public String getApplyToRecordId() {
        String existingOnesignalId = getExistingOnesignalId();
        return existingOnesignalId == null ? getOnesignalId() : existingOnesignalId;
    }

    @Override // E9.e
    public boolean getCanStartExecute() {
        if (getExistingOnesignalId() != null) {
            p041c9.d dVar = p041c9.d.f16542a;
            String existingOnesignalId = getExistingOnesignalId();
            Intrinsics.c(existingOnesignalId);
            dVar.getClass();
            if (p041c9.d.b(existingOnesignalId)) {
                return false;
            }
        }
        return true;
    }

    @Override // E9.e
    @NotNull
    public String getCreateComparisonKey() {
        return getAppId() + ".User." + getOnesignalId();
    }

    @Nullable
    public final String getEmail$com_onesignal_core() {
        return O("profileEmail", null);
    }

    @Nullable
    public final Boolean getEmailEnabled$com_onesignal_core() {
        return p136i9.g.K(this, "profileEmailEnabled");
    }

    @Nullable
    public final String getExistingOnesignalId() {
        return O("existingOnesignalId", null);
    }

    @Override // E9.e
    @NotNull
    public GroupComparisonType getGroupComparisonType() {
        return this.groupComparisonType;
    }

    @Override // E9.e
    @NotNull
    public String getModifyComparisonKey() {
        return this.modifyComparisonKey;
    }

    @NotNull
    public final String getOnesignalId() {
        return P("onesignalId", null);
    }

    @Nullable
    public final String getSms$com_onesignal_core() {
        return O("profileSms", null);
    }

    @Nullable
    public final Boolean getSmsEnabled$com_onesignal_core() {
        return p136i9.g.K(this, "profileSmsEnabled");
    }

    @NotNull
    public final Map<String, String> getTags$com_onesignal_core() {
        return g.a(O("profileTags", null));
    }

    @Override // E9.e
    public final void i0(@NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (map.containsKey(getExistingOnesignalId())) {
            String str = map.get(getExistingOnesignalId());
            Intrinsics.c(str);
            p136i9.g.e0(this, "existingOnesignalId", str, null, 12);
        }
    }

    public final boolean j0() {
        String sms$com_onesignal_core;
        String email$com_onesignal_core = getEmail$com_onesignal_core();
        return ((email$com_onesignal_core == null || StringsKt.G(email$com_onesignal_core)) && ((sms$com_onesignal_core = getSms$com_onesignal_core()) == null || StringsKt.G(sms$com_onesignal_core)) && getTags$com_onesignal_core().isEmpty() && getAliases$com_onesignal_core().isEmpty()) ? false : true;
    }

    public final void k0(@NotNull f other) throws JSONException {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(other, "other");
        String email$com_onesignal_core = other.getEmail$com_onesignal_core();
        if (email$com_onesignal_core != null && !StringsKt.G(email$com_onesignal_core)) {
            boolean zJ = p174kotlin.text.n.j(other.getEmail$com_onesignal_core(), getEmail$com_onesignal_core(), true);
            Boolean emailEnabled$com_onesignal_core = getEmailEnabled$com_onesignal_core();
            Boolean emailEnabled$com_onesignal_core2 = other.getEmailEnabled$com_onesignal_core();
            if (!zJ || emailEnabled$com_onesignal_core2 != null) {
                emailEnabled$com_onesignal_core = emailEnabled$com_onesignal_core2;
            }
            p136i9.g.c0(this, "profileEmailEnabled", emailEnabled$com_onesignal_core);
            p136i9.g.e0(this, "profileEmail", other.getEmail$com_onesignal_core(), null, 12);
        }
        String sms$com_onesignal_core = other.getSms$com_onesignal_core();
        if (sms$com_onesignal_core != null && !StringsKt.G(sms$com_onesignal_core)) {
            boolean zA = Intrinsics.a(other.getSms$com_onesignal_core(), getSms$com_onesignal_core());
            Boolean smsEnabled$com_onesignal_core = getSmsEnabled$com_onesignal_core();
            Boolean smsEnabled$com_onesignal_core2 = other.getSmsEnabled$com_onesignal_core();
            if (!zA || smsEnabled$com_onesignal_core2 != null) {
                smsEnabled$com_onesignal_core = smsEnabled$com_onesignal_core2;
            }
            p136i9.g.c0(this, "profileSmsEnabled", smsEnabled$com_onesignal_core);
            p136i9.g.e0(this, "profileSms", other.getSms$com_onesignal_core(), null, 12);
        }
        if (!other.getTags$com_onesignal_core().isEmpty()) {
            LinkedHashMap value = I.j(getTags$com_onesignal_core(), other.getTags$com_onesignal_core());
            Intrinsics.checkNotNullParameter(value, "value");
            if (value.isEmpty()) {
                string2 = null;
            } else {
                JSONObject jSONObject = new JSONObject();
                p041c9.h.b(jSONObject, value);
                string2 = jSONObject.toString();
            }
            p136i9.g.e0(this, "profileTags", string2, null, 12);
        }
        if (other.getAliases$com_onesignal_core().isEmpty()) {
            return;
        }
        LinkedHashMap value2 = I.j(getAliases$com_onesignal_core(), other.getAliases$com_onesignal_core());
        Intrinsics.checkNotNullParameter(value2, "value");
        if (value2.isEmpty()) {
            string = null;
        } else {
            JSONObject jSONObject2 = new JSONObject();
            p041c9.h.b(jSONObject2, value2);
            string = jSONObject2.toString();
        }
        p136i9.g.e0(this, "profileAliases", string, null, 12);
    }

    @Override // E9.e
    @NotNull
    public final String toString() throws JSONException {
        JSONObject jSONObjectG0 = g0();
        String email$com_onesignal_core = getEmail$com_onesignal_core();
        if (email$com_onesignal_core != null && !StringsKt.G(email$com_onesignal_core)) {
            jSONObjectG0.put("profileEmail", "<set>");
        }
        String sms$com_onesignal_core = getSms$com_onesignal_core();
        if (sms$com_onesignal_core != null && !StringsKt.G(sms$com_onesignal_core)) {
            jSONObjectG0.put("profileSms", "<set>");
        }
        if (!getTags$com_onesignal_core().isEmpty()) {
            jSONObjectG0.put("profileTags", getTags$com_onesignal_core().size());
        }
        if (!getAliases$com_onesignal_core().isEmpty()) {
            jSONObjectG0.put("profileAliases", getAliases$com_onesignal_core().size());
        }
        String string = jSONObjectG0.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
