package com.medallia.digital.mobilesdk;

import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final I0 f23822a = new I0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final String f23823b = "CSAT";

    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23824a;

        static {
            int[] iArr = new int[MDFormComponentType.values().length];
            try {
                iArr[MDFormComponentType.RATING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MDFormComponentType.RATING_1_TO_7.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MDFormComponentType.RATING_1_TO_10.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MDFormComponentType.RATING_0_TO_10.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MDFormComponentType.NPS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MDFormComponentType.CHECKBOXES.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[MDFormComponentType.TEXT_AREA.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[MDFormComponentType.TEXT_INPUT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[MDFormComponentType.RADIO_BUTTONS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[MDFormComponentType.DROPDOWN.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[MDFormComponentType.EMAIL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            f23824a = iArr;
        }
    }

    private I0() {
    }

    @NotNull
    public static final JSONObject a(@NotNull String formId, @Nullable FormTriggerType formTriggerType, @Nullable String str, @Nullable String str2, @NotNull List<CustomParameter> customParams, @NotNull List<MDFormComponent<?>> components, @NotNull JSONObject deviceDataJson) {
        Intrinsics.checkNotNullParameter(formId, "formId");
        Intrinsics.checkNotNullParameter(customParams, "customParams");
        Intrinsics.checkNotNullParameter(components, "components");
        Intrinsics.checkNotNullParameter(deviceDataJson, "deviceDataJson");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uuid", string);
            jSONObject.put("mobileDeviceData", deviceDataJson);
            jSONObject.put("formId", formId);
            jSONObject.put("triggerType", formTriggerType != null ? formTriggerType.name() : null);
            jSONObject.put("formLanguage", str);
            jSONObject.put("clientCorrelationId", string);
            jSONObject.put("fallbackScreenResolution", str2);
            jSONObject.put("dynamicData", f23822a.a(customParams, components));
            return jSONObject;
        } catch (JSONException e10) {
            J1.c(B.l.k("Error building feedback JSON: ", e10.getMessage()));
            return new JSONObject();
        }
    }

    private final JSONObject a(List<? extends MDFormComponent<?>> list) {
        JSONArray jSONArray = new JSONArray();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                MDFormComponent mDFormComponent = (MDFormComponent) it.next();
                MDFormComponentType componentType = mDFormComponent.getComponentType();
                p013ad.d builder = new p013ad.d();
                builder.put("id", Integer.valueOf(mDFormComponent.getComponentId()));
                builder.put(S0.f24292a, componentType.getInternalName$MedalliaDigitalSDK_release());
                builder.put(S0.f24293b, mDFormComponent.getUniqueName());
                Integer num = null;
                ArrayList arrayList = null;
                switch (a.f23824a[componentType.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                        if (mDFormComponent.getSubmittedValue$MedalliaDigitalSDK_release() instanceof Integer) {
                            Object submittedValue$MedalliaDigitalSDK_release = mDFormComponent.getSubmittedValue$MedalliaDigitalSDK_release();
                            Intrinsics.d(submittedValue$MedalliaDigitalSDK_release, "null cannot be cast to non-null type kotlin.Int");
                            num = (Integer) submittedValue$MedalliaDigitalSDK_release;
                        }
                        builder.put("value", num);
                        break;
                    case 6:
                        if (mDFormComponent.getSubmittedValue$MedalliaDigitalSDK_release() instanceof List) {
                            Object submittedValue$MedalliaDigitalSDK_release2 = mDFormComponent.getSubmittedValue$MedalliaDigitalSDK_release();
                            Intrinsics.d(submittedValue$MedalliaDigitalSDK_release2, "null cannot be cast to non-null type kotlin.collections.List<*>");
                            arrayList = new ArrayList();
                            for (Object obj : (List) submittedValue$MedalliaDigitalSDK_release2) {
                                if (obj instanceof String) {
                                    arrayList.add(obj);
                                }
                            }
                        }
                        builder.put("value", arrayList);
                        break;
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                        builder.put("value", mDFormComponent.getSubmittedValue$MedalliaDigitalSDK_release() instanceof String ? mDFormComponent.getSubmittedValue$MedalliaDigitalSDK_release() : null);
                        break;
                    default:
                        Unit unit = Unit.f31176a;
                        break;
                }
                String role$MedalliaDigitalSDK_release = mDFormComponent.getRole$MedalliaDigitalSDK_release();
                if (role$MedalliaDigitalSDK_release != null) {
                    builder.put("role", role$MedalliaDigitalSDK_release);
                }
                Intrinsics.checkNotNullParameter(builder, "builder");
                try {
                    jSONArray.put(new JSONObject(builder.c()));
                } catch (JSONException e10) {
                    J1.c(B.l.k("Error adding component to JSON array: ", e10.getMessage()));
                }
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("components", jSONArray);
            return jSONObject;
        } catch (JSONException e11) {
            J1.c(B.l.k("Error building components JSON: ", e11.getMessage()));
            return new JSONObject();
        }
    }

    private final JSONObject a(List<? extends CustomParameter> list, List<? extends MDFormComponent<?>> list2) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            for (CustomParameter customParameter : list) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(Constants.NAME, customParameter.b());
                jSONObject2.put("value", customParameter.c());
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("customParams", jSONArray);
            jSONObject.put("pages", new JSONArray().put(a(list2)));
            return jSONObject;
        } catch (JSONException e10) {
            J1.c(B.l.k("Error building dynamic data JSON: ", e10.getMessage()));
            return new JSONObject();
        }
    }

    @Nullable
    public static final JSONObject a(@Nullable JSONObject jSONObject, @Nullable FormConfigurations formConfigurations) {
        JSONArray jSONArray;
        if (formConfigurations == null || formConfigurations.getFeedbackPayloadExcludedTypes() == null || formConfigurations.getFeedbackPayloadExcludedTypes().isEmpty()) {
            return new JSONObject();
        }
        if (jSONObject != null) {
            try {
                jSONArray = jSONObject.getJSONArray("components");
            } catch (Exception e10) {
                J1.c(e10.getMessage());
                return null;
            }
        } else {
            jSONArray = null;
        }
        JSONArray jSONArray2 = new JSONArray();
        ArrayList<String> feedbackPayloadExcludedTypes = formConfigurations.getFeedbackPayloadExcludedTypes();
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                if (jSONObject2.has(S0.f24292a) && !feedbackPayloadExcludedTypes.contains(jSONObject2.getString(S0.f24292a))) {
                    jSONObject2.put("isCsat", jSONObject2.has("role") && Intrinsics.a(jSONObject2.getString("role"), f23823b));
                    jSONArray2.put(jSONObject2);
                }
            }
            jSONObject.put("components", jSONArray2);
        }
        return jSONObject;
    }
}
