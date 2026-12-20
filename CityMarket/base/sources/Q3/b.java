package Q3;

import com.emarsys.mobileengage.api.geofence.TriggerType;
import com.medallia.digital.mobilesdk.S0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.h;

/* JADX INFO: compiled from: Trigger.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\bHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/emarsys/mobileengage/api/geofence/Trigger;", "", "id", "", S0.f24292a, "", "Lcom/emarsys/mobileengage/api/geofence/TriggerType;", "loiteringDelay", "", "action", "Lorg/json/JSONObject;", "<init>", "(Ljava/lang/String;Ljava/lang/Enum;ILorg/json/JSONObject;)V", "getId", "()Ljava/lang/String;", "getType", "()Ljava/lang/Enum;", "getLoiteringDelay", "()I", "getAction", "()Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "mobile-engage-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f6117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Enum<TriggerType> f6118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final JSONObject f6120d;

    public b(@NotNull String id2, @NotNull Enum<TriggerType> type, int i10, @NotNull JSONObject action) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(action, "action");
        this.f6117a = id2;
        this.f6118b = type;
        this.f6119c = i10;
        this.f6120d = action;
    }

    public /* synthetic */ b(String str, Enum r10, int i10, JSONObject jSONObject, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, r10, (i11 & 4) != 0 ? 0 : i10, jSONObject);
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof b)) {
            return false;
        }
        b bVar = (b) other;
        return Intrinsics.a(this.f6117a, bVar.f6117a) && Intrinsics.a(this.f6118b, bVar.f6118b) && this.f6119c == bVar.f6119c && Intrinsics.a(this.f6120d, bVar.f6120d);
    }

    public final int hashCode() {
        return this.f6120d.hashCode() + h.e(this.f6119c, (this.f6118b.hashCode() + (this.f6117a.hashCode() * 31)) * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "Trigger(id=" + this.f6117a + ", type=" + this.f6118b + ", loiteringDelay=" + this.f6119c + ", action=" + this.f6120d + ")";
    }
}
