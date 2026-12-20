package com.usdk.android;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.citymarket.nuevaapp.R;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import io.flutter.Build;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.usdk.android.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C2669p extends M {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static transient C2655b f26258U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static transient C2655b f26259V;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    @SerializedName("challengeAddInfo")
    @FormatValidation(maxLength = 256, minLength = 1)
    String f26260A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    @SerializedName("whyInfoLabel")
    @FormatValidation(maxLength = 45, minLength = 1)
    String f26261B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    @SerializedName("whyInfoText")
    @FormatValidation(maxLength = 256, minLength = 1)
    String f26262C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    @SerializedName("whitelistingInfoText")
    @FormatValidation(maxLength = 64, minLength = 1)
    String f26263D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    @SerializedName("expandInfoLabel")
    @FormatValidation(maxLength = 45, minLength = 1)
    String f26264E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    @SerializedName("expandInfoText")
    @FormatValidation(maxLength = 256, minLength = 1)
    String f26265F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    @SerializedName("oobAppLabel")
    @FormatValidation(inclusionType = FormatValidation.InclusionType.CONDITIONAL, maxLength = 45, minLength = 1)
    String f26266G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    @SerializedName("oobContinueLabel")
    @FormatValidation(inclusionType = FormatValidation.InclusionType.CONDITIONAL, maxLength = 45, minLength = 1)
    String f26267H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    @SerializedName("oobAppURL")
    @FormatValidation(maxLength = 2048, minLength = 1)
    String f26268I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @SerializedName("acsHTML")
    @FormatValidation(inclusionType = FormatValidation.InclusionType.CONDITIONAL, maxLength = 102400, minLength = 1, units = FormatValidation.Units.bytes)
    String f26269J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public String f26270K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    @SerializedName("acsHTMLRefresh")
    @FormatValidation(maxLength = 102400, minLength = 1, units = FormatValidation.Units.bytes)
    String f26271L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f26272M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    @SerializedName("challengeSelectInfo")
    @FormatValidation(type = ResponseFieldType.ARRAY)
    String f26273N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public transient LinkedHashMap<String, String> f26274O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    @SerializedName("issuerImage")
    @FormatValidation(inclusionType = FormatValidation.InclusionType.CONDITIONAL, maxLength = 2048, minLength = 1, type = ResponseFieldType.COMPLEX)
    String f26275P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    @SerializedName("psImage")
    @FormatValidation(inclusionType = FormatValidation.InclusionType.CONDITIONAL, maxLength = 2048, minLength = 1, type = ResponseFieldType.COMPLEX)
    String f26276Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    @SerializedName("messageExtension")
    @FormatValidation(inclusionType = FormatValidation.InclusionType.CONDITIONAL, maxLength = 81920, minLength = 1, type = ResponseFieldType.ARRAY)
    String f26277R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public transient List<f0> f26278S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public transient j0 f26279T;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SerializedName("threeDSServerTransID")
    @FormatValidation(inclusionType = FormatValidation.InclusionType.REQUIRED, maxLength = Build.API_LEVELS.API_36, minLength = Build.API_LEVELS.API_36, type = ResponseFieldType.UUID)
    String f26280i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @SerializedName("sdkTransID")
    @FormatValidation(inclusionType = FormatValidation.InclusionType.REQUIRED, maxLength = Build.API_LEVELS.API_36, minLength = Build.API_LEVELS.API_36, type = ResponseFieldType.UUID)
    String f26281j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @SerializedName("acsTransID")
    @FormatValidation(inclusionType = FormatValidation.InclusionType.REQUIRED, maxLength = Build.API_LEVELS.API_36, minLength = Build.API_LEVELS.API_36, type = ResponseFieldType.UUID)
    String f26282k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @SerializedName("challengeCompletionInd")
    @FormatValidation(inclusionType = FormatValidation.InclusionType.REQUIRED, maxLength = 1, minLength = 1)
    String f26283l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ChallengeCompletionIndicator f26284m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @SerializedName("transStatus")
    @FormatValidation(inclusionType = FormatValidation.InclusionType.CONDITIONAL, maxLength = 1, minLength = 1)
    String f26285n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public transient TransactionStatus f26286o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @SerializedName("acsCounterAtoS")
    @FormatValidation(inclusionType = FormatValidation.InclusionType.REQUIRED, maxLength = 3, minLength = 3)
    String f26287p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Integer f26288q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @SerializedName("acsUiType")
    @FormatValidation(inclusionType = FormatValidation.InclusionType.REQUIRED, maxLength = 2, minLength = 2)
    String f26289r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public transient UIType f26290s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @SerializedName("challengeInfoTextIndicator")
    @FormatValidation(maxLength = 1, minLength = 1)
    String f26291t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ChallengeInfoTextIndicator f26292u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @SerializedName("resendInformationLabel")
    @FormatValidation(inclusionType = FormatValidation.InclusionType.CONDITIONAL, maxLength = 45, minLength = 1)
    String f26293v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @SerializedName("submitAuthenticationLabel")
    @FormatValidation(inclusionType = FormatValidation.InclusionType.CONDITIONAL, maxLength = 45, minLength = 1)
    String f26294w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @SerializedName("challengeInfoHeader")
    @FormatValidation(maxLength = 45, minLength = 1)
    String f26295x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @SerializedName("challengeInfoLabel")
    @FormatValidation(maxLength = 45, minLength = 1)
    String f26296y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @SerializedName("challengeInfoText")
    @FormatValidation(maxLength = 350, minLength = 1)
    String f26297z;

    /* JADX INFO: renamed from: com.usdk.android.p$a */
    public interface a {
    }

    /* JADX INFO: renamed from: com.usdk.android.p$b */
    public static class b implements JsonDeserializer<C2669p> {

        /* JADX INFO: renamed from: com.usdk.android.p$b$a */
        class a extends TypeToken<List<f0>> {
            public a(b bVar) {
            }
        }

        @Override // com.google.gson.JsonDeserializer
        public final C2669p deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            f0 next;
            C2669p c2669p = new C2669p();
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            c2669p.f26097h.getClass();
            ArrayList<Field> arrayList = new ArrayList();
            C2677y.b(C2669p.class, arrayList);
            for (Field field : arrayList) {
                field.setAccessible(true);
                SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
                if (serializedName != null) {
                    try {
                        JsonElement jsonElement2 = asJsonObject.get(serializedName.value());
                        if (jsonElement2 != null) {
                            field.set(c2669p, field.getType().isAssignableFrom(String.class) ? jsonElement2.isJsonPrimitive() ? jsonElement2.getAsString() : jsonElement2.toString() : Integer.valueOf(jsonElement2.getAsInt()));
                        }
                    } catch (IllegalAccessException e10) {
                        throw new RuntimeException("That is impossible situation", e10);
                    }
                }
            }
            try {
                c2669p.f26288q = Integer.valueOf(c2669p.f26287p);
            } catch (NumberFormatException unused) {
            }
            c2669p.f26286o = (TransactionStatus) r0.a(TransactionStatus.class, c2669p.f26285n);
            c2669p.f26284m = (ChallengeCompletionIndicator) r0.a(ChallengeCompletionIndicator.class, c2669p.f26283l);
            c2669p.f26290s = (UIType) r0.a(UIType.class, c2669p.f26289r);
            c2669p.f26093d = (MessageVersion) r0.a(MessageVersion.class, c2669p.f26092c);
            JsonElement jsonElement3 = asJsonObject.get("challengeSelectInfo");
            if (jsonElement3 != null && jsonElement3.isJsonArray()) {
                c2669p.f26274O = new LinkedHashMap<>();
                for (JsonElement jsonElement4 : jsonElement3.getAsJsonArray()) {
                    if (jsonElement4 != null && jsonElement4.isJsonObject()) {
                        Map.Entry<String, JsonElement> next2 = jsonElement4.getAsJsonObject().entrySet().iterator().next();
                        if (next2.getValue().isJsonPrimitive()) {
                            c2669p.f26274O.put(next2.getKey(), next2.getValue().getAsString());
                        }
                    }
                }
            }
            if (asJsonObject.get("challengeInfoTextIndicator") != null) {
                c2669p.f26292u = (ChallengeInfoTextIndicator) r0.a(ChallengeInfoTextIndicator.class, c2669p.f26291t);
            }
            JsonElement jsonElement5 = asJsonObject.get("issuerImage");
            if (jsonElement5 != null && C2669p.f26258U == null) {
                C2669p.f26258U = C2655b.a(jsonElement5);
            }
            JsonElement jsonElement6 = asJsonObject.get("psImage");
            if (jsonElement6 != null && C2669p.f26259V == null) {
                C2669p.f26259V = C2655b.a(jsonElement6);
            }
            JsonElement jsonElement7 = asJsonObject.get("messageExtension");
            if (jsonElement7 != null && jsonElement7.isJsonArray()) {
                List<f0> list = (List) jsonDeserializationContext.deserialize(jsonElement7, new a(this).getType());
                c2669p.f26278S = list;
                String str = a0.f26127a;
                if (list == null) {
                    next = null;
                    break;
                }
                Iterator<f0> it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!"A000000802-004".equalsIgnoreCase(next.k()));
                if (next != null) {
                    c2669p.f26279T = j0.a(next);
                }
            }
            String str2 = c2669p.f26269J;
            if (str2 != null) {
                try {
                    c2669p.f26270K = A.a(str2);
                } catch (Exception e11) {
                    Log.d("p", "Can't make de-base64 for acsHtml", e11);
                }
            }
            String str3 = c2669p.f26271L;
            if (str3 != null) {
                try {
                    c2669p.f26272M = A.a(str3);
                } catch (Exception e12) {
                    Log.d("p", "Can't make de-base64 for acsHtmlRefresh", e12);
                }
            }
            return c2669p;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00e1  */
    @Override // com.usdk.android.M
    public final d0 c(Context context, L l9) {
        int length;
        int length2;
        LinkedHashMap<String, String> linkedHashMap;
        TransactionStatus transactionStatus;
        d0 d0VarC = super.c(context, l9);
        if (!d0VarC.f26169a) {
            return d0VarC;
        }
        if (TextUtils.isEmpty(this.f26287p)) {
            return M.d(Error.DATA_DECRYPTION_FAILURE, "acsCounterAtoS");
        }
        String str = this.f26281j;
        C2677y c2677y = this.f26097h;
        c2677y.a("sdkTransID", str);
        c2677y.a("threeDSServerTransID", this.f26280i);
        c2677y.a("acsTransID", this.f26282k);
        c2677y.a("challengeCompletionInd", this.f26283l);
        if (this.f26284m == ChallengeCompletionIndicator.COMPLETED) {
            c2677y.a("transStatus", this.f26285n);
        }
        ChallengeCompletionIndicator challengeCompletionIndicator = this.f26284m;
        ChallengeCompletionIndicator challengeCompletionIndicator2 = ChallengeCompletionIndicator.NOT_COMPLETED;
        HashSet hashSet = c2677y.f26347a;
        if (challengeCompletionIndicator == challengeCompletionIndicator2) {
            c2677y.a("acsUiType", this.f26289r);
            UIType uIType = this.f26290s;
            UIType uIType2 = UIType.TEXT;
            if (uIType == uIType2 || uIType == UIType.SINGLE_SELECT || uIType == UIType.MULTI_SELECT || uIType == UIType.OOB) {
                c2677y.a("challengeInfoHeader", this.f26295x);
                c2677y.a("challengeInfoText", this.f26297z);
            }
            UIType uIType3 = this.f26290s;
            if (uIType3 == uIType2 || uIType3 == UIType.SINGLE_SELECT || uIType3 == UIType.MULTI_SELECT) {
                c2677y.a("submitAuthenticationLabel", this.f26294w);
                c2677y.a("challengeInfoLabel", this.f26296y);
            }
            UIType uIType4 = this.f26290s;
            if (uIType4 == UIType.SINGLE_SELECT || uIType4 == UIType.MULTI_SELECT) {
                c2677y.a("challengeSelectInfo", this.f26273N);
                try {
                    if (new JSONArray(this.f26273N).length() == 0) {
                        hashSet.add("challengeSelectInfo");
                    }
                } catch (Exception unused) {
                }
            }
            UIType uIType5 = this.f26290s;
            UIType uIType6 = UIType.OOB;
            if (uIType5 == uIType6) {
                if (MessageVersion.V2_3_0.compareTo(l9.f26085n) <= 0) {
                    if (TextUtils.isEmpty(this.f26267H)) {
                        c2677y.a("oobContinueLabel", this.f26266G);
                        c2677y.a("oobContinueLabel", this.f26268I);
                    }
                    if (TextUtils.isEmpty(this.f26268I)) {
                        c2677y.a("oobContinueLabel", this.f26267H);
                    }
                } else {
                    c2677y.a("oobContinueLabel", this.f26267H);
                }
            }
            if (this.f26290s == UIType.HTML) {
                c2677y.a("acsHTML", this.f26269J);
            }
            j0 j0Var = this.f26279T;
            if (j0Var != null) {
                if (this.f26290s == UIType.TEXT) {
                    c2677y.a("messageExtension", j0Var.b());
                }
                if (this.f26290s == uIType6 && !TextUtils.isEmpty(this.f26279T.d())) {
                    c2677y.a("messageExtension", this.f26279T.c());
                }
            }
        }
        if (!hashSet.isEmpty()) {
            return new d0(Error.REQUIRED_ELEMENT_MISSING, hashSet);
        }
        HashSet hashSet2 = new HashSet(C2677y.f(C2669p.class, this.f26095f));
        if (this.f26287p != null && this.f26288q == null) {
            hashSet2.add("acsCounterAtoS");
        }
        if (this.f26285n != null && ((transactionStatus = this.f26286o) == null || !r0.f26303a.contains(transactionStatus))) {
            hashSet2.add("transStatus");
        }
        if (this.f26289r != null && this.f26290s == null) {
            hashSet2.add("acsUiType");
        }
        if (this.f26273N != null && ((linkedHashMap = this.f26274O) == null || linkedHashMap.isEmpty())) {
            hashSet2.add("challengeSelectInfo");
        }
        if (this.f26283l != null && this.f26284m == null) {
            hashSet2.add("challengeCompletionInd");
        }
        if (this.f26275P != null && f26258U == null) {
            hashSet2.add("issuerImage");
        }
        if (this.f26276Q != null && f26259V == null) {
            hashSet2.add("psImage");
        }
        if (this.f26291t != null && this.f26292u == null) {
            hashSet2.add("challengeInfoTextIndicator");
        }
        String str2 = this.f26269J;
        if (str2 != null && (this.f26270K == null || !A.c(str2))) {
            hashSet2.add("acsHTML");
        }
        String str3 = this.f26271L;
        if (str3 != null && (this.f26272M == null || !A.c(str3))) {
            hashSet2.add("acsHTMLRefresh");
        }
        LinkedHashMap<String, String> linkedHashMap2 = this.f26274O;
        if (linkedHashMap2 != null) {
            for (Map.Entry<String, String> entry : linkedHashMap2.entrySet()) {
                if (TextUtils.isEmpty(entry.getKey()) || TextUtils.isEmpty(entry.getValue()) || (length = entry.getKey().length()) < 1 || length > 45 || (length2 = entry.getValue().length()) < 1 || length2 > 45) {
                    hashSet2.add("challengeSelectInfo");
                }
            }
        }
        if (this.f26278S != null) {
            Iterator<JsonElement> it = this.f26095f.get("messageExtension").getAsJsonArray().iterator();
            while (it.hasNext()) {
                if (!C2677y.f(f0.class, it.next().getAsJsonObject()).isEmpty()) {
                    hashSet2.add("messageExtension");
                }
            }
            Iterator<f0> it2 = this.f26278S.iterator();
            while (it2.hasNext()) {
                if (it2.next().l()) {
                    hashSet2.add("messageExtension");
                }
            }
        }
        List<f0> list = this.f26278S;
        if (list != null && list.size() > 10) {
            hashSet2.add("messageExtension");
        }
        j0 j0Var2 = this.f26279T;
        if (j0Var2 != null && !j0Var2.e()) {
            hashSet2.add("messageExtension");
        }
        d0 d0Var = hashSet2.isEmpty() ? new d0() : new d0(Error.INVALID_FORMAT_OF_ELEMENTS, hashSet2);
        if (!d0Var.f26169a) {
            return d0Var;
        }
        if ((!TextUtils.isEmpty(this.f26281j) && !l9.f26073b.equals(this.f26281j)) || ((!TextUtils.isEmpty(this.f26280i) && !l9.f26072a.f6640a.equals(this.f26280i)) || (!TextUtils.isEmpty(this.f26282k) && !l9.f26072a.f6643d.equals(this.f26282k)))) {
            return M.d(Error.TRANSACTION_ID_NOT_RECOGNIZED, context.getString(R.string.msg_invalid_transaction_id));
        }
        List<f0> list2 = this.f26278S;
        if (list2 != null) {
            HashSet hashSet3 = new HashSet();
            for (f0 f0Var : list2) {
                if (f0Var.a().booleanValue()) {
                    hashSet3.add(f0Var.k());
                }
            }
            if (!hashSet3.isEmpty()) {
                return new d0(Error.CRITICAL_MESSAGE_EXTENSION_NOT_RECOGNISED, hashSet3);
            }
        }
        return new d0();
    }

    public final void e(C2661h.d.a aVar) {
        m0 m0Var = new m0(this, aVar);
        C2655b c2655b = f26259V;
        if (c2655b != null) {
            c2655b.d(m0Var);
        } else {
            m0Var.a();
        }
        C2655b c2655b2 = f26258U;
        if (c2655b2 != null) {
            c2655b2.d(m0Var);
        } else {
            m0Var.a();
        }
    }

    public final j0 f() {
        if (this.f26093d == MessageVersion.V2_2_0) {
            return this.f26279T;
        }
        return null;
    }
}
