package com.usdk.android;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.citymarket.nuevaapp.R;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("messageType")
    @FormatValidation(inclusionType = FormatValidation.InclusionType.REQUIRED, maxLength = 4, minLength = 4)
    String f26090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient MessageType f26091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("messageVersion")
    @FormatValidation(inclusionType = FormatValidation.InclusionType.REQUIRED, regexp = "\\d{1,2}\\.\\d{1,2}.\\d{1,2}")
    String f26092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient MessageVersion f26093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient String f26094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient JsonObject f26095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient C2664k f26096g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient C2677y f26097h = new C2677y();

    public static class a implements JsonDeserializer<M> {

        /* JADX INFO: renamed from: com.usdk.android.M$a$a, reason: collision with other inner class name */
        class C0304a extends TypeToken<C2669p> {
            public C0304a(a aVar) {
            }
        }

        class b extends TypeToken<C2675w> {
            public b(a aVar) {
            }
        }

        @Override // com.google.gson.JsonDeserializer
        public final M deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            MessageType messageType;
            TypeToken bVar;
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            JsonElement jsonElement2 = asJsonObject.get("messageType");
            M m10 = null;
            if (jsonElement2 == null || !jsonElement2.isJsonPrimitive()) {
                messageType = null;
            } else {
                messageType = (MessageType) r0.a(MessageType.class, jsonElement2.getAsString());
                if (messageType == MessageType.C_RES) {
                    bVar = new C0304a(this);
                } else if (messageType == MessageType.ERROR) {
                    bVar = new b(this);
                }
                m10 = (M) jsonDeserializationContext.deserialize(jsonElement, bVar.getType());
            }
            if (m10 == null) {
                m10 = (M) a0.f26128b.fromJson(jsonElement.toString(), M.class);
            }
            m10.f26091b = messageType;
            m10.f26095f = asJsonObject;
            return m10;
        }
    }

    public static M a(String str) {
        M m10 = (M) new GsonBuilder().registerTypeAdapter(M.class, new a()).registerTypeAdapter(C2669p.class, new C2669p.b()).registerTypeAdapter(C2675w.class, new C2675w.a()).registerTypeAdapter(f0.class, new f0.a()).create().fromJson(str, M.class);
        m10.f26094e = str;
        return m10;
    }

    public static M b(String str, String str2, L l9) {
        M mA;
        C2664k c2664kA = C2664k.a(str2);
        if (c2664kA != null && "application".equals(c2664kA.f26225b) && "jose".equals(c2664kA.f26226c)) {
            if (!A.c(str)) {
                Log.e("com.usdk.android.M", "Response from the ACS contains invalid symbols for base64 URL encoded string");
                throw new C2665l(new Exception("Response from the ACS contains invalid symbols for base64 URL encoded string"));
            }
            try {
                new C2657d();
                try {
                    mA = a(C2657d.c(str.getBytes(), l9.f26079h.getBytes(), l9.f26076e.f26102b));
                } catch (JsonSyntaxException e10) {
                    Log.d("com.usdk.android.M", "Can not parse as JSON response from ACS", e10);
                    throw new C2666m(e10);
                }
            } catch (Exception e11) {
                Log.d("com.usdk.android.M", "Can not decrypt response from ACS", e11);
                throw new C2665l(e11);
            }
        } else {
            if (c2664kA == null || !"application".equals(c2664kA.f26225b) || !"json".equals(c2664kA.f26226c)) {
                Log.d("com.usdk.android.M", "Unexpected content type was received in response from ACS: " + str2);
                throw new C2666m();
            }
            try {
                mA = a(str);
            } catch (JsonSyntaxException e12) {
                Log.d("com.usdk.android.M", "Can not parse as JSON response from ACS", e12);
                throw new C2666m(e12);
            }
        }
        mA.f26096g = c2664kA;
        return mA;
    }

    public static d0 d(Error error, String str) {
        HashSet hashSet = new HashSet();
        hashSet.add(str);
        return new d0(error, hashSet);
    }

    public d0 c(Context context, L l9) {
        if (TextUtils.isEmpty(this.f26090a)) {
            return d(Error.MESSAGE_NOT_RECOGNISED, context.getString(R.string.msg_invalid_formatted));
        }
        if (TextUtils.isEmpty(this.f26092c)) {
            return d(Error.REQUIRED_ELEMENT_MISSING, "messageVersion");
        }
        Class<?> cls = getClass();
        JsonObject jsonObject = this.f26095f;
        final C2677y c2677y = this.f26097h;
        c2677y.getClass();
        if (!C2677y.e(cls, "messageVersion", jsonObject)) {
            return d(Error.INVALID_FORMAT_OF_ELEMENTS, "messageVersion");
        }
        if (!MessageVersion.isSupported(this.f26092c)) {
            return d(Error.MESSAGE_VERSION_NOT_SUPPORTED, MessageVersion.getSupportedVersionsString());
        }
        if (!C2677y.e(getClass(), "messageType", this.f26095f)) {
            return d(Error.INVALID_FORMAT_OF_ELEMENTS, "messageType");
        }
        if (!TextUtils.isEmpty(this.f26090a) && this.f26091b == null) {
            return d(Error.MESSAGE_RECEIVED_INVALID, context.getString(R.string.msg_invalid_message_type));
        }
        if (!r0.f26304b.contains(this.f26091b)) {
            return d(Error.VALID_MESSAGE_SENT_FROM_INAPPROPRIATE_COMPONENT, context.getString(R.string.msg_invalid_message_for_receiving_component));
        }
        if ("json".equals(this.f26096g.f26226c) && this.f26091b == MessageType.C_RES) {
            return d(Error.DATA_DECRYPTION_FAILURE, context.getString(R.string.msg_can_not_decrypt_cres));
        }
        String str = this.f26094e;
        Type type = new TypeToken<Map<String, Object>>(c2677y) { // from class: com.usdk.android.ResponseValidationHelper$a
        }.getType();
        C2677y.a aVar = new C2677y.a();
        new GsonBuilder().registerTypeAdapter(type, aVar).create().fromJson(str, type);
        HashSet hashSet = aVar.f26348a;
        return hashSet.isEmpty() ? new d0() : new d0(Error.DUPLICATE_DATA_ELEMENT, hashSet);
    }
}
