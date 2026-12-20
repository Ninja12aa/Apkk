package Bb;

import com.onesignal.session.internal.influence.InfluenceChannel;
import com.onesignal.session.internal.influence.InfluenceType;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InAppMessageTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LBb/c;", "LBb/a;", "LBb/e;", "dataRepository", "LN9/a;", "timeProvider", "<init>", "(LBb/e;LN9/a;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class c extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull e dataRepository, @NotNull N9.a timeProvider) {
        super(dataRepository, timeProvider);
        Intrinsics.checkNotNullParameter(dataRepository, "dataRepository");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
    }

    @Override // Bb.b
    @NotNull
    public final String d() {
        return "iam_id";
    }

    @Override // Bb.b
    @NotNull
    public final InfluenceChannel f() {
        return InfluenceChannel.IAM;
    }

    @Override // Bb.b
    public final void i() {
        InfluenceType influenceType = this.f610c;
        if (influenceType == null) {
            influenceType = InfluenceType.UNATTRIBUTED;
        }
        if (influenceType == InfluenceType.DIRECT) {
            influenceType = InfluenceType.INDIRECT;
        }
        e eVar = this.f608a;
        eVar.getClass();
        Intrinsics.checkNotNullParameter(influenceType, "influenceType");
        eVar.f616a.f("OneSignal", "PREFS_OS_OUTCOMES_CURRENT_IAM_INFLUENCE", influenceType.toString());
    }

    @Override // Bb.a
    public final int n() {
        return this.f608a.f617b.f().getInfluenceParams().getIamLimit();
    }

    @Override // Bb.a
    public final int o() {
        return this.f608a.f617b.f().getInfluenceParams().getIndirectIAMAttributionWindow();
    }

    @Override // Bb.a
    @NotNull
    public final JSONArray p() {
        String strB = this.f608a.f616a.b("OneSignal", "PREFS_OS_LAST_IAMS_RECEIVED", HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
        return strB != null ? new JSONArray(strB) : new JSONArray();
    }

    @Override // Bb.a
    @NotNull
    public final JSONArray q(@Nullable String str) {
        try {
            JSONArray jSONArrayP = p();
            try {
                JSONArray jSONArray = new JSONArray();
                int length = jSONArrayP.length();
                for (int i10 = 0; i10 < length; i10++) {
                    if (!Intrinsics.a(str, jSONArrayP.getJSONObject(i10).getString("iam_id"))) {
                        jSONArray.put(jSONArrayP.getJSONObject(i10));
                    }
                }
                return jSONArray;
            } catch (JSONException e10) {
                S9.a.c("Generating tracker lastChannelObjectReceived get JSONObject ", e10);
                return jSONArrayP;
            }
        } catch (JSONException e11) {
            S9.a.c("Generating IAM tracker getLastChannelObjects JSONObject ", e11);
            return new JSONArray();
        }
    }

    @Override // Bb.a
    public final void r() {
        e eVar = this.f608a;
        eVar.getClass();
        String strB = eVar.f616a.b("OneSignal", "PREFS_OS_OUTCOMES_CURRENT_IAM_INFLUENCE", InfluenceType.UNATTRIBUTED.toString());
        InfluenceType.INSTANCE.getClass();
        InfluenceType influenceTypeA = InfluenceType.Companion.a(strB);
        if (influenceTypeA.isIndirect()) {
            this.f611d = k();
        }
        this.f610c = influenceTypeA;
        S9.a.b("InAppMessageTracker.initInfluencedTypeFromCache: " + this);
    }

    @Override // Bb.a
    public final void s(@NotNull JSONArray iams) {
        Intrinsics.checkNotNullParameter(iams, "channelObjects");
        e eVar = this.f608a;
        eVar.getClass();
        Intrinsics.checkNotNullParameter(iams, "iams");
        eVar.f616a.f("OneSignal", "PREFS_OS_LAST_IAMS_RECEIVED", iams.toString());
    }
}
