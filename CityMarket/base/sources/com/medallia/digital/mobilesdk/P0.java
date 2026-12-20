package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f24157a = 524288;

    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f24159b;

        static {
            int[] iArr = new int[U1.values().length];
            try {
                iArr[U1.CUSTOM_PARAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[U1.COMPONENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[U1.GROUP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[U1.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f24158a = iArr;
            int[] iArr2 = new int[MDFormComponentType.values().length];
            try {
                iArr2[MDFormComponentType.TEXT_AREA.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[MDFormComponentType.TEXT_INPUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[MDFormComponentType.EMAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[MDFormComponentType.RADIO_BUTTONS.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[MDFormComponentType.CHECKBOXES.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[MDFormComponentType.RATING_1_TO_7.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[MDFormComponentType.RATING_1_TO_10.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[MDFormComponentType.RATING_0_TO_10.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[MDFormComponentType.RATING.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[MDFormComponentType.NPS.ordinal()] = 10;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[MDFormComponentType.DROPDOWN.ordinal()] = 11;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[MDFormComponentType.IMAGE.ordinal()] = 12;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[MDFormComponentType.TEXT.ordinal()] = 13;
            } catch (NoSuchFieldError unused17) {
            }
            f24159b = iArr2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0091  */
    @NotNull
    public static final MDCustomFormData a(@NotNull O0 o10) {
        String strOptString;
        String strOptString2;
        List<MDFormComponent<?>> list;
        String strOptString3;
        O2 o2A;
        String strB;
        C2493a0 c2493a0B;
        C2509c4 c2509c4C;
        Intrinsics.checkNotNullParameter(o10, "<this>");
        List<MDFormComponent<?>> listF = EmptyList.f31207a;
        String strB2 = null;
        try {
            JSONObject jSONObject = new JSONObject(o10.a());
            listF = f(jSONObject);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("settings");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("formBasicSettings") : null;
            strOptString = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("submitButtonTextColor") : null;
            if (jSONObjectOptJSONObject2 != null) {
                try {
                    strOptString2 = jSONObjectOptJSONObject2.optString("submitButtonLabel");
                } catch (JSONException e10) {
                    e = e10;
                    strOptString2 = null;
                    J1.c(androidx.camera.camera2.pipe.internal.j.m("Failed to create custom form from Configuration. Form ID: ", o10.getFormId(), ". Message: ", e.getMessage()));
                    list = listF;
                    strOptString3 = null;
                    String str = strOptString;
                    String str2 = strOptString2;
                    o2A = R3.c().a(o10.getHeaderThemeName());
                    String formId = o10.getFormId();
                    Intrinsics.checkNotNullExpressionValue(formId, "getFormId(...)");
                    String titleTextColor = o10.getTitleTextColor();
                    if (o2A != null) {
                        strB = null;
                    } else {
                        strB = null;
                    }
                    String titleBackgroundColor = o10.getTitleBackgroundColor();
                    if (o2A != null) {
                        strB2 = c2493a0B.b();
                    }
                    return new MDCustomFormData(formId, titleTextColor, strB, titleBackgroundColor, strB2, o10.getTitle(), strOptString3, str2, str, list);
                }
            } else {
                strOptString2 = null;
            }
            if (jSONObjectOptJSONObject2 != null) {
                try {
                    strOptString3 = jSONObjectOptJSONObject2.optString("submitButtoncolor");
                    list = listF;
                } catch (JSONException e11) {
                    e = e11;
                    J1.c(androidx.camera.camera2.pipe.internal.j.m("Failed to create custom form from Configuration. Form ID: ", o10.getFormId(), ". Message: ", e.getMessage()));
                    list = listF;
                    strOptString3 = null;
                }
            } else {
                list = listF;
                strOptString3 = null;
            }
        } catch (JSONException e12) {
            e = e12;
            strOptString = null;
            strOptString2 = null;
        }
        String str3 = strOptString;
        String str4 = strOptString2;
        o2A = R3.c().a(o10.getHeaderThemeName());
        String formId2 = o10.getFormId();
        Intrinsics.checkNotNullExpressionValue(formId2, "getFormId(...)");
        String titleTextColor2 = o10.getTitleTextColor();
        if (o2A != null || (c2509c4C = o2A.c()) == null) {
            strB = null;
        } else {
            strB = c2509c4C.b();
        }
        String titleBackgroundColor2 = o10.getTitleBackgroundColor();
        if (o2A != null && (c2493a0B = o2A.b()) != null) {
            strB2 = c2493a0B.b();
        }
        return new MDCustomFormData(formId2, titleTextColor2, strB, titleBackgroundColor2, strB2, o10.getTitle(), strOptString3, str4, str3, list);
    }

    private static final MDFormAutocompleteAttribute a(JSONObject jSONObject) {
        return new MDFormAutocompleteAttribute(jSONObject != null ? jSONObject.optString("value") : null, jSONObject != null ? jSONObject.optString("label") : null);
    }

    private static final MDFormComponent<? extends Object> a(MDFormComponentType mDFormComponentType, int i10, String str, String str2, String str3, String str4, String str5, List<MDFormAlternative> list, MDFormAutocompleteAttribute mDFormAutocompleteAttribute, MDFormViewFormat mDFormViewFormat, String str6, String str7, boolean z10, Q q10) {
        MDFormViewFormat mDFormViewFormatCopy$default;
        MDFormViewFormat mDFormViewFormatCopy$default2;
        int i11 = a.f24159b[mDFormComponentType.ordinal()];
        Integer numValueOf = Integer.valueOf(f24157a);
        switch (i11) {
            case 1:
                if ((mDFormViewFormat != null ? mDFormViewFormat.getMaxLength() : null) == null) {
                    mDFormViewFormatCopy$default = mDFormViewFormat != null ? MDFormViewFormat.copy$default(mDFormViewFormat, null, null, null, numValueOf, null, null, null, 119, null) : null;
                } else {
                    mDFormViewFormatCopy$default = mDFormViewFormat;
                }
                return new MDTextAreaFormComponent(i10, str, str4, str5, mDFormAutocompleteAttribute, mDFormViewFormatCopy$default, str6, str7, z10, q10);
            case 2:
                if ((mDFormViewFormat != null ? mDFormViewFormat.getMaxLength() : null) == null) {
                    mDFormViewFormatCopy$default2 = mDFormViewFormat != null ? MDFormViewFormat.copy$default(mDFormViewFormat, null, null, null, numValueOf, null, null, null, 119, null) : null;
                } else {
                    mDFormViewFormatCopy$default2 = mDFormViewFormat;
                }
                return new MDTextInputFormComponent(i10, str, str4, str5, mDFormAutocompleteAttribute, mDFormViewFormatCopy$default2, str6, str7, z10, q10);
            case 3:
                return new MDEmailFormComponent(i10, str, str4, str5, mDFormAutocompleteAttribute, mDFormViewFormat, str6, str7, z10, q10);
            case 4:
                return new MDRadioButtonsFormComponent(i10, str, str4, str5, list, mDFormAutocompleteAttribute, mDFormViewFormat, str6, str7, z10, q10);
            case 5:
                return new MDCheckboxesFormComponent(i10, str, str4, str5, list, mDFormAutocompleteAttribute, mDFormViewFormat, str6, str7, z10, q10);
            case 6:
                return new MDRatingOneToSevenFormComponent(i10, str, str4, str5, list, mDFormAutocompleteAttribute, mDFormViewFormat, str6, str7, z10, q10);
            case 7:
                return new MDRatingOneToTenFormComponent(i10, str, str4, str5, list, mDFormAutocompleteAttribute, mDFormViewFormat, str6, str7, z10, q10);
            case 8:
                return new MDRatingZeroToTenFormComponent(i10, str, str4, str5, list, mDFormAutocompleteAttribute, mDFormViewFormat, str6, str7, z10, q10);
            case 9:
                return new MDRatingFormComponent(i10, str, str4, str5, list, mDFormAutocompleteAttribute, mDFormViewFormat, str6, str7, z10, q10);
            case 10:
                return new MDNPSFormComponent(i10, str, str4, str5, list, mDFormAutocompleteAttribute, mDFormViewFormat, str6, str7, z10, q10);
            case 11:
                return new MDDropdownFormComponent(i10, str, str4, str5, list, mDFormAutocompleteAttribute, mDFormViewFormat, str6, str7, z10, q10);
            case 12:
                return new MDImageFormComponent(i10, str3 != null ? B.l.k("medalliaDigitalSDK", StringsKt.L(str3, "..")) : null, str5, mDFormViewFormat, str6, str7, z10, q10);
            case 13:
                return new MDTextFormComponent(i10, str2, mDFormViewFormat, str6, str7, z10, q10);
            default:
                return null;
        }
    }

    private static final List<MDFormAlternative> a(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                String strOptString = jSONObjectOptJSONObject.optString("id");
                String strOptString2 = jSONObjectOptJSONObject.optString("label");
                Intrinsics.c(strOptString);
                Intrinsics.c(strOptString2);
                arrayList.add(new MDFormAlternative(strOptString, strOptString2));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003d  */
    /* JADX WARN: Code duplicated, block: B:17:0x0057  */
    /* JADX WARN: Code duplicated, block: B:22:0x0071  */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    private static final MDFormViewFormat b(JSONObject jSONObject) {
        MDFormSelectionStyle mDFormSelectionStyleA;
        MDFormFormatType mDFormFormatTypeA;
        MDFormAlternativeOrder mDFormAlternativeOrderA;
        MDImageAlignment mDImageAlignmentA;
        Integer numValueOf = null;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("selectionStyle");
            Intrinsics.c(strOptString);
            if (strOptString.length() > 0) {
                MDFormSelectionStyle.a aVar = MDFormSelectionStyle.Companion;
                String strOptString2 = jSONObject.optString("selectionStyle");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                mDFormSelectionStyleA = aVar.a(strOptString2);
            } else {
                mDFormSelectionStyleA = null;
            }
        } else {
            mDFormSelectionStyleA = null;
        }
        if (jSONObject != null) {
            String strOptString3 = jSONObject.optString("format");
            Intrinsics.c(strOptString3);
            if (strOptString3.length() > 0) {
                mDFormFormatTypeA = MDFormFormatType.Companion.a(strOptString3);
            } else {
                mDFormFormatTypeA = null;
            }
        } else {
            mDFormFormatTypeA = null;
        }
        if (jSONObject != null) {
            String strOptString4 = jSONObject.optString("alternativesOrder");
            Intrinsics.c(strOptString4);
            if (strOptString4.length() > 0) {
                mDFormAlternativeOrderA = MDFormAlternativeOrder.Companion.a(strOptString4);
            } else {
                mDFormAlternativeOrderA = null;
            }
        } else {
            mDFormAlternativeOrderA = null;
        }
        if (jSONObject != null) {
            String strOptString5 = jSONObject.optString("imageAlignment");
            Intrinsics.c(strOptString5);
            if (strOptString5.length() > 0) {
                mDImageAlignmentA = MDImageAlignment.Companion.a(strOptString5);
            } else {
                mDImageAlignmentA = null;
            }
        } else {
            mDImageAlignmentA = null;
        }
        Boolean boolValueOf = (jSONObject == null || !jSONObject.has("showLabels")) ? null : Boolean.valueOf(jSONObject.optBoolean("showLabels"));
        Integer numValueOf2 = (jSONObject == null || !jSONObject.has("maxLength")) ? null : Integer.valueOf(jSONObject.optInt("maxLength"));
        if (jSONObject != null && jSONObject.has("numberOfLines")) {
            numValueOf = Integer.valueOf(jSONObject.optInt("numberOfLines"));
        }
        return new MDFormViewFormat(mDFormSelectionStyleA, mDFormFormatTypeA, boolValueOf, numValueOf2, numValueOf, mDFormAlternativeOrderA, mDImageAlignmentA);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    private static final ArrayList<Q> b(JSONArray jSONArray) {
        U1 u1A;
        ArrayList<Q> arrayList = new ArrayList<>();
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    U1.a aVar = U1.f24389a;
                    String strOptString = jSONObjectOptJSONObject.optString(S0.f24292a);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    u1A = aVar.a(strOptString);
                    if (u1A == null) {
                        u1A = U1.UNKNOWN;
                    }
                } else {
                    u1A = U1.UNKNOWN;
                }
                String strOptString2 = jSONObjectOptJSONObject.optString("value");
                String strOptString3 = jSONObjectOptJSONObject.optString("condition");
                AbstractC2556k3.b bVar = AbstractC2556k3.f25013a;
                Intrinsics.c(strOptString3);
                AbstractC2556k3 abstractC2556k3A = bVar.a(strOptString3);
                int i11 = a.f24158a[u1A.ordinal()];
                if (i11 == 1) {
                    String strOptString4 = jSONObjectOptJSONObject.optString("customParamName");
                    if (abstractC2556k3A != null) {
                        Intrinsics.c(strOptString4);
                        C2517e0 c2517e0 = new C2517e0(strOptString4);
                        Intrinsics.c(strOptString2);
                        arrayList.add(new C2550j3(c2517e0, new A3(strOptString2), abstractC2556k3A));
                    }
                } else if (i11 == 2) {
                    int iOptInt = jSONObjectOptJSONObject.optInt("id");
                    if (abstractC2556k3A != null) {
                        Intrinsics.c(strOptString2);
                        arrayList.add(new C2550j3(new A3(strOptString2), new P(iOptInt), abstractC2556k3A));
                    }
                } else if (i11 == 3) {
                    Q qD = d(jSONObjectOptJSONObject);
                    if (qD != null) {
                        arrayList.add(qD);
                    }
                } else if (i11 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        return arrayList;
    }

    private static final boolean c(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optBoolean("required");
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:5:0x0015  */
    private static final Q d(JSONObject jSONObject) {
        V1 v1A;
        if (jSONObject != null) {
            V1.a aVar = V1.f24404a;
            String strOptString = jSONObject.optString("logicalOperator");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            v1A = aVar.a(strOptString);
            if (v1A == null) {
                v1A = V1.UNKNOWN;
            }
        } else {
            v1A = V1.UNKNOWN;
        }
        C2506c1 c2506c1 = null;
        ArrayList<Q> arrayListB = b(jSONObject != null ? jSONObject.optJSONArray("conditions") : null);
        if (v1A != V1.UNKNOWN && !arrayListB.isEmpty()) {
            c2506c1 = new C2506c1(arrayListB, v1A == V1.AND ? AbstractC2500b1.a.f24539a : AbstractC2500b1.b.f24540a);
        }
        return c2506c1;
    }

    private static final MDFormComponent<?> e(JSONObject jSONObject) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        int iOptInt = jSONObject.optInt("id");
        String strOptString7 = jSONObject.optString(S0.f24293b);
        String strOptString8 = jSONObject.optString(S0.f24292a);
        MDFormComponentType.a aVar = MDFormComponentType.Companion;
        Intrinsics.c(strOptString8);
        MDFormComponentType mDFormComponentTypeA = aVar.a(strOptString8);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        String str = (jSONObjectOptJSONObject == null || (strOptString6 = jSONObjectOptJSONObject.optString("role")) == null || strOptString6.length() == 0) ? null : strOptString6;
        if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("label")) == null || strOptString.length() == 0) {
            strOptString = null;
        }
        if (jSONObjectOptJSONObject == null || (strOptString2 = jSONObjectOptJSONObject.optString("text")) == null || strOptString2.length() == 0) {
            strOptString2 = null;
        }
        if (jSONObjectOptJSONObject == null || (strOptString3 = jSONObjectOptJSONObject.optString("imageUrl")) == null || strOptString3.length() == 0) {
            strOptString3 = null;
        }
        if (jSONObjectOptJSONObject == null || (strOptString4 = jSONObjectOptJSONObject.optString("placeHolder")) == null || strOptString4.length() == 0) {
            strOptString4 = null;
        }
        if (jSONObjectOptJSONObject == null || (strOptString5 = jSONObjectOptJSONObject.optString("description")) == null || strOptString5.length() == 0) {
            strOptString5 = null;
        }
        List<MDFormAlternative> listA = a(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONArray("alternatives") : null);
        MDFormAutocompleteAttribute mDFormAutocompleteAttributeA = a(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("autocompleteAttribute") : null);
        boolean zC = c(jSONObject.optJSONObject("validation"));
        MDFormViewFormat mDFormViewFormatB = b(jSONObject.optJSONObject("view"));
        Q qD = d(jSONObject.optJSONObject("conditionalDisplay"));
        if (!mDFormAutocompleteAttributeA.hasNonNullValues$MedalliaDigitalSDK_release()) {
            mDFormAutocompleteAttributeA = null;
        }
        if (!mDFormViewFormatB.hasNonNullValues$MedalliaDigitalSDK_release()) {
            mDFormViewFormatB = null;
        }
        Intrinsics.c(strOptString7);
        return a(mDFormComponentTypeA, iOptInt, strOptString, strOptString2, strOptString3, strOptString4, strOptString5, listA, mDFormAutocompleteAttributeA, mDFormViewFormatB, strOptString7, str, zC, qD);
    }

    private static final List<MDFormComponent<?>> f(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("pages")) != null) {
            JSONArray jSONArrayOptJSONArray2 = jSONArrayOptJSONArray.optJSONObject(0).optJSONArray("components");
            if (jSONArrayOptJSONArray2 != null) {
                int length = jSONArrayOptJSONArray2.length();
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i10);
                    Intrinsics.c(jSONObjectOptJSONObject);
                    MDFormComponent<?> mDFormComponentE = e(jSONObjectOptJSONObject);
                    if (mDFormComponentE != null) {
                        arrayList.add(mDFormComponentE);
                    }
                }
            }
        }
        return arrayList;
    }
}
