package com.usdk.android;

import android.content.Context;
import android.text.TextUtils;
import com.citymarket.nuevaapp.R;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import io.flutter.Build;
import java.lang.reflect.Type;
import java.util.HashSet;

/* JADX INFO: renamed from: com.usdk.android.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C2675w extends M {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SerializedName("threeDSServerTransID")
    @FormatValidation(inclusionType = FormatValidation.InclusionType.CONDITIONAL, maxLength = Build.API_LEVELS.API_36, minLength = Build.API_LEVELS.API_36, type = ResponseFieldType.UUID)
    String f26337i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @SerializedName("sdkTransID")
    @FormatValidation(inclusionType = FormatValidation.InclusionType.CONDITIONAL, maxLength = Build.API_LEVELS.API_36, minLength = Build.API_LEVELS.API_36, type = ResponseFieldType.UUID)
    String f26338j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @SerializedName("acsTransID")
    @FormatValidation(inclusionType = FormatValidation.InclusionType.CONDITIONAL, maxLength = Build.API_LEVELS.API_36, minLength = Build.API_LEVELS.API_36, type = ResponseFieldType.UUID)
    String f26339k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @SerializedName("errorCode")
    @FormatValidation(inclusionType = FormatValidation.InclusionType.REQUIRED, maxLength = 3, minLength = 3)
    String f26340l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @SerializedName("errorDescription")
    @FormatValidation(inclusionType = FormatValidation.InclusionType.REQUIRED, maxLength = 2048, minLength = 1)
    String f26341m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @SerializedName("errorDetail")
    @FormatValidation(inclusionType = FormatValidation.InclusionType.REQUIRED, maxLength = 2048, minLength = 1)
    String f26342n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @SerializedName("errorComponent")
    @FormatValidation(inclusionType = FormatValidation.InclusionType.REQUIRED, maxLength = 1, minLength = 1)
    String f26343o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public transient ErrorComponent f26344p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @SerializedName("errorMessageType")
    @FormatValidation(inclusionType = FormatValidation.InclusionType.CONDITIONAL, maxLength = 4, minLength = 4)
    String f26345q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public transient MessageType f26346r;

    /* JADX INFO: renamed from: com.usdk.android.w$a */
    public static class a implements JsonDeserializer<C2675w> {
        @Override // com.google.gson.JsonDeserializer
        public final C2675w deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            C2675w c2675w = (C2675w) a0.f26128b.fromJson(jsonElement.toString(), C2675w.class);
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            JsonElement jsonElement2 = asJsonObject.get("errorMessageType");
            if (jsonElement2 != null && jsonElement2.isJsonPrimitive()) {
                c2675w.f26346r = (MessageType) r0.a(MessageType.class, jsonElement2.getAsString());
            }
            JsonElement jsonElement3 = asJsonObject.get("errorComponent");
            if (jsonElement3 != null && jsonElement3.isJsonPrimitive()) {
                c2675w.f26344p = (ErrorComponent) r0.a(ErrorComponent.class, jsonElement3.getAsString());
            }
            return c2675w;
        }
    }

    @Override // com.usdk.android.M
    public final d0 c(Context context, L l9) {
        d0 d0VarC = super.c(context, l9);
        if (!d0VarC.f26169a) {
            return d0VarC;
        }
        String str = this.f26340l;
        C2677y c2677y = this.f26097h;
        c2677y.a("errorCode", str);
        c2677y.a("errorDescription", this.f26341m);
        c2677y.a("errorDetail", this.f26342n);
        c2677y.a("errorComponent", this.f26343o);
        HashSet hashSet = c2677y.f26347a;
        if (!hashSet.isEmpty()) {
            return new d0(Error.REQUIRED_ELEMENT_MISSING, hashSet);
        }
        HashSet hashSet2 = new HashSet(C2677y.f(C2675w.class, this.f26095f));
        if (this.f26343o != null && this.f26344p == null) {
            hashSet2.add("errorComponent");
        }
        if (this.f26345q != null && this.f26346r == null) {
            hashSet2.add("errorMessageType");
        }
        d0 d0Var = hashSet2.isEmpty() ? new d0() : new d0(Error.INVALID_FORMAT_OF_ELEMENTS, hashSet2);
        if (d0Var.f26169a) {
            return ((TextUtils.isEmpty(this.f26338j) || l9.f26073b.equals(this.f26338j)) && (TextUtils.isEmpty(this.f26337i) || l9.f26072a.f6640a.equals(this.f26337i)) && (TextUtils.isEmpty(this.f26339k) || l9.f26072a.f6643d.equals(this.f26339k))) ? new d0() : M.d(Error.TRANSACTION_ID_NOT_RECOGNIZED, context.getString(R.string.msg_invalid_transaction_id));
        }
        return d0Var;
    }
}
