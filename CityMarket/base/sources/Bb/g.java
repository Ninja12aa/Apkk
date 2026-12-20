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

/* JADX INFO: compiled from: NotificationTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LBb/g;", "LBb/a;", "LBb/e;", "dataRepository", "LN9/a;", "timeProvider", "<init>", "(LBb/e;LN9/a;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class g extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull e dataRepository, @NotNull N9.a timeProvider) {
        super(dataRepository, timeProvider);
        Intrinsics.checkNotNullParameter(dataRepository, "dataRepository");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
    }

    @Override // Bb.b
    @NotNull
    public final String d() {
        return "notification_id";
    }

    @Override // Bb.b
    @NotNull
    public final InfluenceChannel f() {
        return InfluenceChannel.NOTIFICATION;
    }

    @Override // Bb.b
    public final void i() {
        InfluenceType influenceType = this.f610c;
        if (influenceType == null) {
            influenceType = InfluenceType.UNATTRIBUTED;
        }
        e eVar = this.f608a;
        eVar.getClass();
        Intrinsics.checkNotNullParameter(influenceType, "influenceType");
        String string = influenceType.toString();
        J9.a aVar = eVar.f616a;
        aVar.f("OneSignal", "PREFS_OS_OUTCOMES_CURRENT_SESSION", string);
        aVar.f("OneSignal", "PREFS_OS_LAST_ATTRIBUTED_NOTIFICATION_OPEN", this.f612e);
    }

    @Override // Bb.a
    public final int n() {
        return this.f608a.f617b.f().getInfluenceParams().getNotificationLimit();
    }

    @Override // Bb.a
    public final int o() {
        return this.f608a.f617b.f().getInfluenceParams().getIndirectNotificationAttributionWindow();
    }

    @Override // Bb.a
    @NotNull
    public final JSONArray p() {
        String strB = this.f608a.f616a.b("OneSignal", "PREFS_OS_LAST_NOTIFICATIONS_RECEIVED", HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
        return strB != null ? new JSONArray(strB) : new JSONArray();
    }

    @Override // Bb.a
    @NotNull
    public final JSONArray q(@Nullable String str) {
        try {
            return p();
        } catch (JSONException e10) {
            S9.a.c("Generating Notification tracker getLastChannelObjects JSONObject ", e10);
            return new JSONArray();
        }
    }

    @Override // Bb.a
    public final void r() {
        e eVar = this.f608a;
        eVar.getClass();
        String string = InfluenceType.UNATTRIBUTED.toString();
        J9.a aVar = eVar.f616a;
        String strB = aVar.b("OneSignal", "PREFS_OS_OUTCOMES_CURRENT_SESSION", string);
        InfluenceType.INSTANCE.getClass();
        InfluenceType influenceTypeA = InfluenceType.Companion.a(strB);
        if (influenceTypeA.isIndirect()) {
            this.f611d = k();
        } else if (influenceTypeA.isDirect()) {
            this.f612e = aVar.b("OneSignal", "PREFS_OS_LAST_ATTRIBUTED_NOTIFICATION_OPEN", null);
        }
        this.f610c = influenceTypeA;
        S9.a.b("NotificationTracker.initInfluencedTypeFromCache: " + this);
    }

    @Override // Bb.a
    public final void s(@NotNull JSONArray notifications) {
        Intrinsics.checkNotNullParameter(notifications, "channelObjects");
        e eVar = this.f608a;
        eVar.getClass();
        Intrinsics.checkNotNullParameter(notifications, "notifications");
        eVar.f616a.f("OneSignal", "PREFS_OS_LAST_NOTIFICATIONS_RECEIVED", notifications.toString());
    }
}
