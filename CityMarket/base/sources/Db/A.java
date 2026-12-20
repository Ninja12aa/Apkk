package Db;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: OutcomeSourceBody.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LDb/A;", "", "Lorg/json/JSONArray;", "notificationIds", "inAppMessagesIds", "<init>", "(Lorg/json/JSONArray;Lorg/json/JSONArray;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public JSONArray f1200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public JSONArray f1201b;

    /* JADX WARN: Multi-variable type inference failed */
    public A() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public A(@Nullable JSONArray jSONArray) {
        this(jSONArray, null, 2, 0 == true ? 1 : 0);
    }

    public A(@Nullable JSONArray jSONArray, @Nullable JSONArray jSONArray2) {
        this.f1200a = jSONArray;
        this.f1201b = jSONArray2;
    }

    public /* synthetic */ A(JSONArray jSONArray, JSONArray jSONArray2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new JSONArray() : jSONArray, (i10 & 2) != 0 ? new JSONArray() : jSONArray2);
    }

    @NotNull
    public final String toString() {
        return "OutcomeSourceBody{notificationIds=" + this.f1200a + ", inAppMessagesIds=" + this.f1201b + '}';
    }
}
