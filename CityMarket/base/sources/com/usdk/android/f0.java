package com.usdk.android;

import android.text.TextUtils;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import io.flutter.plugins.firebase.analytics.Constants;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName(Constants.NAME)
    @FormatValidation(maxLength = 64, minLength = 1)
    private String f26175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("id")
    @FormatValidation(maxLength = 64, minLength = 1)
    private String f26176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("criticalityIndicator")
    @FormatValidation(maxLength = 5, minLength = 4, type = ResponseFieldType.BOOLEAN)
    private Boolean f26177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("data")
    @FormatValidation(maxLength = 8059, minLength = 1, type = ResponseFieldType.OBJECT)
    private Map<String, Object> f26178d;

    public static class a implements JsonDeserializer<f0> {

        /* JADX INFO: renamed from: com.usdk.android.f0$a$a, reason: collision with other inner class name */
        class C0306a extends TypeToken<Map<String, Object>> {
            public C0306a(a aVar) {
            }
        }

        @Override // com.google.gson.JsonDeserializer
        public final f0 deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            f0 f0Var = new f0();
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            JsonElement jsonElement2 = asJsonObject.get(Constants.NAME);
            if (jsonElement2 != null && jsonElement2.isJsonPrimitive() && jsonElement2.getAsJsonPrimitive().isString()) {
                f0Var.f26175a = jsonElement2.getAsString();
            }
            JsonElement jsonElement3 = asJsonObject.get("id");
            if (jsonElement3 != null && jsonElement3.isJsonPrimitive() && jsonElement3.getAsJsonPrimitive().isString()) {
                f0Var.f26176b = jsonElement3.getAsString();
            }
            JsonElement jsonElement4 = asJsonObject.get("criticalityIndicator");
            if (jsonElement4 != null && jsonElement4.isJsonPrimitive() && jsonElement4.getAsJsonPrimitive().isBoolean()) {
                f0Var.f26177c = Boolean.valueOf(jsonElement4.getAsBoolean());
            }
            JsonElement jsonElement5 = asJsonObject.get("data");
            if (jsonElement5 != null && jsonElement5.isJsonObject()) {
                f0Var.f26178d = (Map) jsonDeserializationContext.deserialize(jsonElement5, new C0306a(this).getType());
            }
            return f0Var;
        }
    }

    public final Boolean a() {
        return this.f26177c;
    }

    public final void b() {
        this.f26177c = Boolean.FALSE;
    }

    public final void f(String str) {
        this.f26176b = str;
    }

    public final void g(HashMap map) {
        this.f26178d = map;
    }

    public final Map<String, Object> h() {
        return this.f26178d;
    }

    public final void j(String str) {
        this.f26175a = str;
    }

    public final String k() {
        return this.f26176b;
    }

    public final boolean l() {
        return TextUtils.isEmpty(this.f26175a) || TextUtils.isEmpty(this.f26176b) || this.f26177c == null || this.f26178d == null;
    }
}
