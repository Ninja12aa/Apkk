package Bb;

import androidx.datastore.preferences.protobuf.C1443e;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.onesignal.session.internal.influence.InfluenceChannel;
import com.onesignal.session.internal.influence.InfluenceType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.h;

/* JADX INFO: compiled from: ChannelTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LBb/a;", "LBb/b;", "LBb/e;", "dataRepository", "LN9/a;", "timeProvider", "<init>", "(LBb/e;LN9/a;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final N9.a f609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public InfluenceType f610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public JSONArray f611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public String f612e;

    public a(@NotNull e dataRepository, @NotNull N9.a timeProvider) {
        Intrinsics.checkNotNullParameter(dataRepository, "dataRepository");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.f608a = dataRepository;
        this.f609b = timeProvider;
    }

    @Override // Bb.b
    public final void a(@Nullable String str) {
        StringBuilder sbQ = C1443e.q("ChannelTracker.saveLastId(id: ", str, "): idTag=");
        sbQ.append(d());
        S9.a.b(sbQ.toString());
        if (str == null || str.length() == 0) {
            return;
        }
        JSONArray jSONArrayQ = q(str);
        S9.a.b("ChannelTracker.saveLastId: for " + d() + " saveLastId with lastChannelObjectsReceived: " + jSONArrayQ);
        try {
            jSONArrayQ.put(new JSONObject().put(d(), str).put(CrashHianalyticsData.TIME, this.f609b.b()));
            if (jSONArrayQ.length() > n()) {
                JSONArray jSONArray = new JSONArray();
                int length = jSONArrayQ.length();
                for (int length2 = jSONArrayQ.length() - n(); length2 < length; length2++) {
                    try {
                        jSONArray.put(jSONArrayQ.get(length2));
                    } catch (JSONException e10) {
                        S9.a.c("ChannelTracker.saveLastId: Generating tracker lastChannelObjectsReceived get JSONObject ", e10);
                    }
                }
                jSONArrayQ = jSONArray;
            }
            S9.a.b("ChannelTracker.saveLastId: for " + d() + " with channelObjectToSave: " + jSONArrayQ);
            s(jSONArrayQ);
        } catch (JSONException e11) {
            S9.a.c("ChannelTracker.saveLastId: Generating tracker newInfluenceId JSONObject ", e11);
        }
    }

    @Override // Bb.b
    public final void b(@Nullable InfluenceType influenceType) {
        this.f610c = influenceType;
    }

    @Override // Bb.b
    public final void c(@Nullable String str) {
        this.f612e = str;
    }

    @Override // Bb.b
    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final JSONArray getF611d() {
        return this.f611d;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        a aVar = (a) obj;
        return this.f610c == aVar.f610c && aVar.d().equals(d());
    }

    @Override // Bb.b
    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final InfluenceType getF610c() {
        return this.f610c;
    }

    @Override // Bb.b
    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getF612e() {
        return this.f612e;
    }

    public final int hashCode() {
        InfluenceType influenceType = this.f610c;
        return d().hashCode() + ((influenceType != null ? influenceType.hashCode() : 0) * 31);
    }

    @Override // Bb.b
    public final void j(@Nullable JSONArray jSONArray) {
        this.f611d = jSONArray;
    }

    @Override // Bb.b
    @NotNull
    public final JSONArray k() {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONArray jSONArrayP = p();
            S9.a.b("ChannelTracker.getLastReceivedIds: lastChannelObjectReceived: " + jSONArrayP);
            long jO = ((long) (o() * 60)) * 1000;
            long jB = this.f609b.b();
            int length = jSONArrayP.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject = jSONArrayP.getJSONObject(i10);
                if (jB - jSONObject.getLong(CrashHianalyticsData.TIME) <= jO) {
                    jSONArray.put(jSONObject.getString(d()));
                }
            }
        } catch (JSONException e10) {
            S9.a.c("ChannelTracker.getLastReceivedIds: Generating tracker getLastReceivedIds JSONObject ", e10);
        }
        return jSONArray;
    }

    @Override // Bb.b
    public final void l() {
        this.f612e = null;
        JSONArray jSONArrayK = k();
        this.f611d = jSONArrayK;
        this.f610c = jSONArrayK.length() > 0 ? InfluenceType.INDIRECT : InfluenceType.UNATTRIBUTED;
        i();
        S9.a.b("ChannelTracker.resetAndInitInfluence: " + d() + " finish with influenceType: " + this.f610c);
    }

    @Override // Bb.b
    @NotNull
    public final com.onesignal.session.internal.influence.a m() {
        InfluenceChannel influenceChannelF = f();
        InfluenceType influenceType = InfluenceType.DISABLED;
        com.onesignal.session.internal.influence.a aVar = new com.onesignal.session.internal.influence.a(influenceChannelF, influenceType, null);
        if (this.f610c == null) {
            r();
        }
        InfluenceType influenceType2 = this.f610c;
        if (influenceType2 != null) {
            influenceType = influenceType2;
        }
        boolean zIsDirect = influenceType.isDirect();
        e eVar = this.f608a;
        if (zIsDirect) {
            if (eVar.f617b.f().getInfluenceParams().isDirectEnabled()) {
                aVar.f26014c = new JSONArray().put(this.f612e);
                InfluenceType influenceType3 = InfluenceType.DIRECT;
                Intrinsics.checkNotNullParameter(influenceType3, "<set-?>");
                aVar.f26012a = influenceType3;
            }
        } else if (influenceType.isIndirect()) {
            if (eVar.f617b.f().getInfluenceParams().isIndirectEnabled()) {
                aVar.f26014c = this.f611d;
                InfluenceType influenceType4 = InfluenceType.INDIRECT;
                Intrinsics.checkNotNullParameter(influenceType4, "<set-?>");
                aVar.f26012a = influenceType4;
            }
        } else if (eVar.f617b.f().getInfluenceParams().isUnattributedEnabled()) {
            InfluenceType influenceType5 = InfluenceType.UNATTRIBUTED;
            Intrinsics.checkNotNullParameter(influenceType5, "<set-?>");
            aVar.f26012a = influenceType5;
        }
        return aVar;
    }

    public abstract int n();

    public abstract int o();

    @NotNull
    public abstract JSONArray p();

    @NotNull
    public abstract JSONArray q(@Nullable String str);

    public abstract void r();

    public abstract void s(@NotNull JSONArray jSONArray);

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ChannelTracker{tag=");
        sb2.append(d());
        sb2.append(", influenceType=");
        sb2.append(this.f610c);
        sb2.append(", indirectIds=");
        sb2.append(this.f611d);
        sb2.append(", directId=");
        return h.h(sb2, this.f612e, '}');
    }
}
