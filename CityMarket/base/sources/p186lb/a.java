package p186lb;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationIntentExtras.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Llb/a;", "", "Lorg/json/JSONArray;", "dataArray", "Lorg/json/JSONObject;", "jsonData", "<init>", "(Lorg/json/JSONArray;Lorg/json/JSONObject;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final JSONArray f33109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final JSONObject f33110b;

    public a(@NotNull JSONArray dataArray, @NotNull JSONObject jsonData) {
        Intrinsics.checkNotNullParameter(dataArray, "dataArray");
        Intrinsics.checkNotNullParameter(jsonData, "jsonData");
        this.f33109a = dataArray;
        this.f33110b = jsonData;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.a(this.f33109a, aVar.f33109a) && Intrinsics.a(this.f33110b, aVar.f33110b);
    }

    public final int hashCode() {
        return this.f33110b.hashCode() + (this.f33109a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "NotificationIntentExtras(dataArray=" + this.f33109a + ", jsonData=" + this.f33110b + ')';
    }
}
