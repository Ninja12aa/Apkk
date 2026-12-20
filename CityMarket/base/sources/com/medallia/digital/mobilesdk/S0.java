package com.medallia.digital.mobilesdk;

import com.medallia.mobile.sdk.internal.eventbus.events.model.FormField;
import com.medallia.mobile.sdk.internal.eventbus.events.model.FormFieldType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.IntIterator;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes3.dex */
public final class S0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final String f24292a = "type";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final String f24293b = "unique_name";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final String f24294c = "value";

    @NotNull
    public static final List<FormField<?>> a(@Nullable JSONArray jSONArray) {
        FormFieldType next;
        Object dropdown;
        FormField.Image image;
        FormField.Text text;
        if (jSONArray == null) {
            return EmptyList.f31207a;
        }
        IntRange intRangeF = p174kotlin.ranges.b.f(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = intRangeF.iterator();
        while (it.hasNext()) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(((IntIterator) it).b());
            Object checkboxes = null;
            ArrayList arrayList2 = null;
            checkboxes = null;
            checkboxes = null;
            checkboxes = null;
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString(f24292a);
                String strOptString2 = jSONObjectOptJSONObject.optString(f24293b);
                Object objOpt = jSONObjectOptJSONObject.opt("value");
                Iterator<FormFieldType> it2 = FormFieldType.getEntries().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.a(next.getServerName(), strOptString));
                FormFieldType formFieldType = next;
                if (strOptString2 != null && strOptString2.length() != 0) {
                    if (formFieldType == FormFieldType.TEXT) {
                        text = new FormField.Text(strOptString2);
                    } else if (formFieldType == FormFieldType.IMAGE) {
                        image = new FormField.Image(strOptString2);
                    } else {
                        if (formFieldType == FormFieldType.TEXT_AREA) {
                            dropdown = new FormField.TextArea(strOptString2, objOpt instanceof String ? (String) objOpt : null);
                        } else if (formFieldType == FormFieldType.TEXT_INPUT) {
                            dropdown = new FormField.TextInput(strOptString2, objOpt instanceof String ? (String) objOpt : null);
                        } else if (formFieldType == FormFieldType.EMAIL) {
                            dropdown = new FormField.Email(strOptString2, objOpt instanceof String ? (String) objOpt : null);
                        } else if (formFieldType == FormFieldType.RADIO_BUTTONS) {
                            dropdown = new FormField.RadioButtons(strOptString2, objOpt instanceof String ? (String) objOpt : null);
                        } else if (formFieldType == FormFieldType.CHECKBOXES) {
                            JSONArray jSONArray2 = objOpt instanceof JSONArray ? (JSONArray) objOpt : null;
                            if (jSONArray2 != null) {
                                IntRange intRangeF2 = p174kotlin.ranges.b.f(0, jSONArray2.length());
                                ArrayList arrayList3 = new ArrayList();
                                Iterator<Integer> it3 = intRangeF2.iterator();
                                while (it3.hasNext()) {
                                    String strOptString3 = jSONArray2.optString(((IntIterator) it3).b());
                                    if (strOptString3 != null) {
                                        arrayList3.add(strOptString3);
                                    }
                                }
                                arrayList2 = arrayList3;
                            }
                            checkboxes = new FormField.Checkboxes(strOptString2, arrayList2);
                        } else if (formFieldType == FormFieldType.RATING_1_TO_7) {
                            dropdown = new FormField.Rating1to7(strOptString2, objOpt instanceof Integer ? (Integer) objOpt : null);
                        } else if (formFieldType == FormFieldType.RATING_1_TO_10) {
                            dropdown = new FormField.Rating1to10(strOptString2, objOpt instanceof Integer ? (Integer) objOpt : null);
                        } else if (formFieldType == FormFieldType.RATING_0_TO_10) {
                            dropdown = new FormField.Rating0to10(strOptString2, objOpt instanceof Integer ? (Integer) objOpt : null);
                        } else if (formFieldType == FormFieldType.RATING) {
                            dropdown = new FormField.Rating(strOptString2, objOpt instanceof Integer ? (Integer) objOpt : null);
                        } else if (formFieldType == FormFieldType.NPS) {
                            dropdown = new FormField.NPS(strOptString2, objOpt instanceof Integer ? (Integer) objOpt : null);
                        } else if (formFieldType == FormFieldType.DROPDOWN) {
                            dropdown = new FormField.Dropdown(strOptString2, objOpt instanceof String ? (String) objOpt : null);
                        }
                        checkboxes = dropdown;
                    }
                }
            }
            if (checkboxes != null) {
                checkboxes = image;
                checkboxes = text;
                arrayList.add(checkboxes);
            } else {
                checkboxes = image;
                checkboxes = text;
            }
        }
        return arrayList;
    }
}
