package com.onesignal.session.internal.influence;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Influence.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\rB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B#\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0004\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/onesignal/session/internal/influence/a;", "", "", "jsonString", "<init>", "(Ljava/lang/String;)V", "Lcom/onesignal/session/internal/influence/InfluenceChannel;", "influenceChannel", "Lcom/onesignal/session/internal/influence/InfluenceType;", "influenceType", "Lorg/json/JSONArray;", "ids", "(Lcom/onesignal/session/internal/influence/InfluenceChannel;Lcom/onesignal/session/internal/influence/InfluenceType;Lorg/json/JSONArray;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public InfluenceType f26012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final InfluenceChannel f26013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public JSONArray f26014c;

    /* JADX INFO: renamed from: com.onesignal.session.internal.influence.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Influence.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/onesignal/session/internal/influence/a$a;", "", "<init>", "()V", "", "INFLUENCE_CHANNEL", "Ljava/lang/String;", "INFLUENCE_IDS", "INFLUENCE_TYPE", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0302a {
        private C0302a() {
        }

        public /* synthetic */ C0302a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new C0302a(null);
    }

    public a(@NotNull InfluenceChannel influenceChannel, @NotNull InfluenceType influenceType, @Nullable JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(influenceChannel, "influenceChannel");
        Intrinsics.checkNotNullParameter(influenceType, "influenceType");
        this.f26013b = influenceChannel;
        this.f26012a = influenceType;
        this.f26014c = jSONArray;
    }

    public a(@NotNull String jsonString) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        JSONObject jSONObject = new JSONObject(jsonString);
        String string = jSONObject.getString("influence_channel");
        String string2 = jSONObject.getString("influence_type");
        String string3 = jSONObject.getString("influence_ids");
        InfluenceChannel.INSTANCE.getClass();
        this.f26013b = InfluenceChannel.Companion.a(string);
        InfluenceType.INSTANCE.getClass();
        this.f26012a = InfluenceType.Companion.a(string2);
        Intrinsics.c(string3);
        this.f26014c = string3.length() == 0 ? null : new JSONArray(string3);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !a.class.equals(obj.getClass())) {
            return false;
        }
        a aVar = (a) obj;
        return this.f26013b == aVar.f26013b && this.f26012a == aVar.f26012a;
    }

    public final int hashCode() {
        return this.f26012a.hashCode() + (this.f26013b.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "SessionInfluence{influenceChannel=" + this.f26013b + ", influenceType=" + this.f26012a + ", ids=" + this.f26014c + '}';
    }
}
