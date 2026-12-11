package com.facebook.appevents.suggestedevents;

import F4.h;
import G4.v;
import S1.a;
import a5.AbstractC0617a;
import a5.o;
import android.util.Patterns;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.File;
import java.io.FileInputStream;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class FeatureExtractor {
    public static final FeatureExtractor INSTANCE = new FeatureExtractor();
    private static final int NUM_OF_FEATURES = 30;
    private static final String REGEX_ADD_TO_CART_BUTTON_TEXT = "(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart";
    private static final String REGEX_ADD_TO_CART_PAGE_TITLE = "(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart|shop|buy";
    private static final String REGEX_CR_HAS_CONFIRM_PASSWORD_FIELD = "(?i)(confirm.*password)|(password.*(confirmation|confirm)|confirmation)";
    private static final String REGEX_CR_HAS_LOG_IN_KEYWORDS = "(?i)(sign in)|login|signIn";
    private static final String REGEX_CR_HAS_SIGN_ON_KEYWORDS = "(?i)(sign.*(up|now)|registration|register|(create|apply).*(profile|account)|open.*account|account.*(open|creation|application)|enroll|join.*now)";
    private static final String REGEX_CR_PASSWORD_FIELD = "password";
    private static Map<String, String> eventInfo;
    private static boolean initialized;
    private static Map<String, String> languageInfo;
    private static JSONObject rules;
    private static Map<String, String> textTypeInfo;

    private FeatureExtractor() {
    }

    public static final float[] getDenseFeatures(JSONObject viewHierarchy, String appName) {
        String lowerCase;
        JSONObject jSONObject;
        String screenName;
        JSONArray jSONArray;
        FeatureExtractor featureExtractor;
        JSONObject interactedNode;
        if (a.b(FeatureExtractor.class)) {
            return null;
        }
        try {
            l.f(viewHierarchy, "viewHierarchy");
            l.f(appName, "appName");
            if (!initialized) {
                return null;
            }
            float[] fArr = new float[30];
            for (int i5 = 0; i5 < 30; i5++) {
                fArr[i5] = 0.0f;
            }
            try {
                lowerCase = appName.toLowerCase();
                l.e(lowerCase, "this as java.lang.String).toLowerCase()");
                jSONObject = new JSONObject(viewHierarchy.optJSONObject(ViewHierarchyConstants.VIEW_KEY).toString());
                screenName = viewHierarchy.optString(ViewHierarchyConstants.SCREEN_NAME_KEY);
                jSONArray = new JSONArray();
                featureExtractor = INSTANCE;
                featureExtractor.pruneTree(jSONObject, jSONArray);
                featureExtractor.sum(fArr, featureExtractor.parseFeatures(jSONObject));
                interactedNode = featureExtractor.getInteractedNode(jSONObject);
            } catch (JSONException unused) {
            }
            if (interactedNode == null) {
                return null;
            }
            l.e(screenName, "screenName");
            String jSONObject2 = jSONObject.toString();
            l.e(jSONObject2, "viewTree.toString()");
            featureExtractor.sum(fArr, featureExtractor.nonparseFeatures(interactedNode, jSONArray, screenName, jSONObject2, lowerCase));
            return fArr;
        } catch (Throwable th) {
            a.a(FeatureExtractor.class, th);
            return null;
        }
    }

    private final JSONObject getInteractedNode(JSONObject jSONObject) {
        if (a.b(this)) {
            return null;
        }
        try {
        } catch (JSONException unused) {
        } catch (Throwable th) {
            a.a(this, th);
        }
        if (jSONObject.optBoolean(ViewHierarchyConstants.IS_INTERACTED_KEY)) {
            return jSONObject;
        }
        JSONArray optJSONArray = jSONObject.optJSONArray(ViewHierarchyConstants.CHILDREN_VIEW_KEY);
        if (optJSONArray == null) {
            return null;
        }
        int length = optJSONArray.length();
        for (int i5 = 0; i5 < length; i5++) {
            JSONObject jSONObject2 = optJSONArray.getJSONObject(i5);
            l.e(jSONObject2, "children.getJSONObject(i)");
            JSONObject interactedNode = getInteractedNode(jSONObject2);
            if (interactedNode != null) {
                return interactedNode;
            }
        }
        return null;
    }

    public static final String getTextFeature(String buttonText, String activityName, String appName) {
        if (a.b(FeatureExtractor.class)) {
            return null;
        }
        try {
            l.f(buttonText, "buttonText");
            l.f(activityName, "activityName");
            l.f(appName, "appName");
            String lowerCase = (appName + " | " + activityName + ", " + buttonText).toLowerCase();
            l.e(lowerCase, "this as java.lang.String).toLowerCase()");
            return lowerCase;
        } catch (Throwable th) {
            a.a(FeatureExtractor.class, th);
            return null;
        }
    }

    public static final void initialize(File file) {
        if (a.b(FeatureExtractor.class)) {
            return;
        }
        try {
            try {
                rules = new JSONObject();
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                rules = new JSONObject(new String(bArr, AbstractC0617a.f5265a));
                languageInfo = v.e(new h(ViewHierarchyConstants.ENGLISH, AppEventsConstants.EVENT_PARAM_VALUE_YES), new h(ViewHierarchyConstants.GERMAN, "2"), new h(ViewHierarchyConstants.SPANISH, "3"), new h(ViewHierarchyConstants.JAPANESE, "4"));
                eventInfo = v.e(new h(ViewHierarchyConstants.VIEW_CONTENT, AppEventsConstants.EVENT_PARAM_VALUE_NO), new h(ViewHierarchyConstants.SEARCH, AppEventsConstants.EVENT_PARAM_VALUE_YES), new h(ViewHierarchyConstants.ADD_TO_CART, "2"), new h(ViewHierarchyConstants.ADD_TO_WISHLIST, "3"), new h(ViewHierarchyConstants.INITIATE_CHECKOUT, "4"), new h(ViewHierarchyConstants.ADD_PAYMENT_INFO, "5"), new h(ViewHierarchyConstants.PURCHASE, "6"), new h(ViewHierarchyConstants.LEAD, "7"), new h(ViewHierarchyConstants.COMPLETE_REGISTRATION, "8"));
                textTypeInfo = v.e(new h(ViewHierarchyConstants.BUTTON_TEXT, AppEventsConstants.EVENT_PARAM_VALUE_YES), new h(ViewHierarchyConstants.PAGE_TITLE, "2"), new h(ViewHierarchyConstants.RESOLVED_DOCUMENT_LINK, "3"), new h(ViewHierarchyConstants.BUTTON_ID, "4"));
                initialized = true;
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            a.a(FeatureExtractor.class, th);
        }
    }

    private final boolean isButton(JSONObject jSONObject) {
        if (a.b(this)) {
            return false;
        }
        try {
            return ((jSONObject.optInt(ViewHierarchyConstants.CLASS_TYPE_BITMASK_KEY) & 1) << 5) > 0;
        } catch (Throwable th) {
            a.a(this, th);
            return false;
        }
    }

    public static final boolean isInitialized() {
        if (a.b(FeatureExtractor.class)) {
            return false;
        }
        try {
            return initialized;
        } catch (Throwable th) {
            a.a(FeatureExtractor.class, th);
            return false;
        }
    }

    private final boolean matchIndicators(String[] strArr, String[] strArr2) {
        if (!a.b(this)) {
            try {
                for (String str : strArr) {
                    for (String str2 : strArr2) {
                        if (o.c(str2, str)) {
                            return true;
                        }
                    }
                }
            } catch (Throwable th) {
                a.a(this, th);
                return false;
            }
        }
        return false;
    }

    private final float[] nonparseFeatures(JSONObject jSONObject, JSONArray jSONArray, String str, String str2, String str3) {
        float[] fArr;
        float[] fArr2 = null;
        if (a.b(this)) {
            return null;
        }
        try {
            float[] fArr3 = new float[30];
            int i5 = 0;
            int i6 = 0;
            while (true) {
                if (i6 >= 30) {
                    break;
                }
                fArr3[i6] = 0.0f;
                i6++;
            }
            int length = jSONArray.length();
            fArr3[3] = length > 1 ? length - 1.0f : 0.0f;
            try {
                int length2 = jSONArray.length();
                while (i5 < length2) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i5);
                    fArr = fArr2;
                    try {
                        try {
                            l.e(jSONObject2, "siblings.getJSONObject(i)");
                            if (isButton(jSONObject2)) {
                                fArr3[9] = fArr3[9] + 1.0f;
                            }
                            i5++;
                            fArr2 = fArr;
                        } catch (JSONException unused) {
                        }
                    } catch (Throwable th) {
                        th = th;
                        a.a(this, th);
                        return fArr;
                    }
                }
            } catch (JSONException unused2) {
            }
            fArr = fArr2;
            fArr3[13] = -1.0f;
            fArr3[14] = -1.0f;
            String str4 = str + '|' + str3;
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            updateHintAndTextRecursively(jSONObject, sb2, sb);
            String sb3 = sb.toString();
            l.e(sb3, "hintSB.toString()");
            String sb4 = sb2.toString();
            l.e(sb4, "textSB.toString()");
            fArr3[15] = regexMatched(ViewHierarchyConstants.ENGLISH, ViewHierarchyConstants.COMPLETE_REGISTRATION, ViewHierarchyConstants.BUTTON_TEXT, sb4) ? 1.0f : 0.0f;
            fArr3[16] = regexMatched(ViewHierarchyConstants.ENGLISH, ViewHierarchyConstants.COMPLETE_REGISTRATION, ViewHierarchyConstants.PAGE_TITLE, str4) ? 1.0f : 0.0f;
            fArr3[17] = regexMatched(ViewHierarchyConstants.ENGLISH, ViewHierarchyConstants.COMPLETE_REGISTRATION, ViewHierarchyConstants.BUTTON_ID, sb3) ? 1.0f : 0.0f;
            fArr3[18] = o.c(str2, REGEX_CR_PASSWORD_FIELD) ? 1.0f : 0.0f;
            fArr3[19] = regexMatched(REGEX_CR_HAS_CONFIRM_PASSWORD_FIELD, str2) ? 1.0f : 0.0f;
            fArr3[20] = regexMatched(REGEX_CR_HAS_LOG_IN_KEYWORDS, str2) ? 1.0f : 0.0f;
            fArr3[21] = regexMatched(REGEX_CR_HAS_SIGN_ON_KEYWORDS, str2) ? 1.0f : 0.0f;
            fArr3[22] = regexMatched(ViewHierarchyConstants.ENGLISH, ViewHierarchyConstants.PURCHASE, ViewHierarchyConstants.BUTTON_TEXT, sb4) ? 1.0f : 0.0f;
            fArr3[24] = regexMatched(ViewHierarchyConstants.ENGLISH, ViewHierarchyConstants.PURCHASE, ViewHierarchyConstants.PAGE_TITLE, str4) ? 1.0f : 0.0f;
            fArr3[25] = regexMatched(REGEX_ADD_TO_CART_BUTTON_TEXT, sb4) ? 1.0f : 0.0f;
            fArr3[27] = regexMatched(REGEX_ADD_TO_CART_PAGE_TITLE, str4) ? 1.0f : 0.0f;
            fArr3[28] = regexMatched(ViewHierarchyConstants.ENGLISH, ViewHierarchyConstants.LEAD, ViewHierarchyConstants.BUTTON_TEXT, sb4) ? 1.0f : 0.0f;
            fArr3[29] = regexMatched(ViewHierarchyConstants.ENGLISH, ViewHierarchyConstants.LEAD, ViewHierarchyConstants.PAGE_TITLE, str4) ? 1.0f : 0.0f;
            return fArr3;
        } catch (Throwable th2) {
            th = th2;
            fArr = fArr2;
        }
    }

    private final float[] parseFeatures(JSONObject jSONObject) {
        if (a.b(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            for (int i5 = 0; i5 < 30; i5++) {
                fArr[i5] = 0.0f;
            }
            String optString = jSONObject.optString(ViewHierarchyConstants.TEXT_KEY);
            l.e(optString, "node.optString(TEXT_KEY)");
            String lowerCase = optString.toLowerCase();
            l.e(lowerCase, "this as java.lang.String).toLowerCase()");
            String optString2 = jSONObject.optString(ViewHierarchyConstants.HINT_KEY);
            l.e(optString2, "node.optString(HINT_KEY)");
            String lowerCase2 = optString2.toLowerCase();
            l.e(lowerCase2, "this as java.lang.String).toLowerCase()");
            String optString3 = jSONObject.optString(ViewHierarchyConstants.CLASS_NAME_KEY);
            l.e(optString3, "node.optString(CLASS_NAME_KEY)");
            String lowerCase3 = optString3.toLowerCase();
            l.e(lowerCase3, "this as java.lang.String).toLowerCase()");
            int optInt = jSONObject.optInt(ViewHierarchyConstants.INPUT_TYPE_KEY, -1);
            String[] strArr = {lowerCase, lowerCase2};
            if (matchIndicators(new String[]{"$", "amount", FirebaseAnalytics.Param.PRICE, "total"}, strArr)) {
                fArr[0] = fArr[0] + 1.0f;
            }
            if (matchIndicators(new String[]{REGEX_CR_PASSWORD_FIELD, "pwd"}, strArr)) {
                fArr[1] = fArr[1] + 1.0f;
            }
            if (matchIndicators(new String[]{"tel", "phone"}, strArr)) {
                fArr[2] = fArr[2] + 1.0f;
            }
            if (matchIndicators(new String[]{FirebaseAnalytics.Event.SEARCH}, strArr)) {
                fArr[4] = fArr[4] + 1.0f;
            }
            if (optInt >= 0) {
                fArr[5] = fArr[5] + 1.0f;
            }
            if (optInt == 2 || optInt == 3) {
                fArr[6] = fArr[6] + 1.0f;
            }
            if (optInt == 32 || Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
                fArr[7] = fArr[7] + 1.0f;
            }
            if (o.c(lowerCase3, "checkbox")) {
                fArr[8] = fArr[8] + 1.0f;
            }
            if (matchIndicators(new String[]{"complete", "confirm", "done", "submit"}, new String[]{lowerCase})) {
                fArr[10] = fArr[10] + 1.0f;
            }
            if (o.c(lowerCase3, "radio") && o.c(lowerCase3, "button")) {
                fArr[12] = fArr[12] + 1.0f;
            }
            try {
                JSONArray optJSONArray = jSONObject.optJSONArray(ViewHierarchyConstants.CHILDREN_VIEW_KEY);
                int length = optJSONArray.length();
                for (int i6 = 0; i6 < length; i6++) {
                    JSONObject jSONObject2 = optJSONArray.getJSONObject(i6);
                    l.e(jSONObject2, "childViews.getJSONObject(i)");
                    sum(fArr, parseFeatures(jSONObject2));
                }
            } catch (JSONException unused) {
            }
            return fArr;
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    private final boolean pruneTree(JSONObject jSONObject, JSONArray jSONArray) {
        boolean z2;
        if (a.b(this)) {
            return false;
        }
        try {
            if (jSONObject.optBoolean(ViewHierarchyConstants.IS_INTERACTED_KEY)) {
                return true;
            }
            JSONArray optJSONArray = jSONObject.optJSONArray(ViewHierarchyConstants.CHILDREN_VIEW_KEY);
            int length = optJSONArray.length();
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    z2 = false;
                    break;
                }
                if (optJSONArray.getJSONObject(i5).optBoolean(ViewHierarchyConstants.IS_INTERACTED_KEY)) {
                    z2 = true;
                    break;
                }
                i5++;
            }
            boolean z6 = z2;
            JSONArray jSONArray2 = new JSONArray();
            if (z2) {
                int length2 = optJSONArray.length();
                for (int i6 = 0; i6 < length2; i6++) {
                    jSONArray.put(optJSONArray.getJSONObject(i6));
                }
                return z6;
            }
            int length3 = optJSONArray.length();
            for (int i7 = 0; i7 < length3; i7++) {
                JSONObject child = optJSONArray.getJSONObject(i7);
                l.e(child, "child");
                if (pruneTree(child, jSONArray)) {
                    jSONArray2.put(child);
                    z6 = true;
                }
            }
            jSONObject.put(ViewHierarchyConstants.CHILDREN_VIEW_KEY, jSONArray2);
            return z6;
        } catch (JSONException unused) {
            return false;
        } catch (Throwable th) {
            a.a(this, th);
            return false;
        }
    }

    private final boolean regexMatched(String str, String str2, String str3, String str4) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        if (a.b(this)) {
            return false;
        }
        try {
            JSONObject jSONObject = rules;
            String str5 = null;
            if (jSONObject == null) {
                l.k("rules");
                throw null;
            }
            JSONObject optJSONObject3 = jSONObject.optJSONObject("rulesForLanguage");
            if (optJSONObject3 != null) {
                Map<String, String> map = languageInfo;
                if (map == null) {
                    l.k("languageInfo");
                    throw null;
                }
                JSONObject optJSONObject4 = optJSONObject3.optJSONObject(map.get(str));
                if (optJSONObject4 != null && (optJSONObject = optJSONObject4.optJSONObject("rulesForEvent")) != null) {
                    Map<String, String> map2 = eventInfo;
                    if (map2 == null) {
                        l.k("eventInfo");
                        throw null;
                    }
                    JSONObject optJSONObject5 = optJSONObject.optJSONObject(map2.get(str2));
                    if (optJSONObject5 != null && (optJSONObject2 = optJSONObject5.optJSONObject("positiveRules")) != null) {
                        Map<String, String> map3 = textTypeInfo;
                        if (map3 == null) {
                            l.k("textTypeInfo");
                            throw null;
                        }
                        str5 = optJSONObject2.optString(map3.get(str3));
                    }
                }
            }
            if (str5 == null) {
                return false;
            }
            return regexMatched(str5, str4);
        } catch (Throwable th) {
            a.a(this, th);
            return false;
        }
    }

    private final void sum(float[] fArr, float[] fArr2) {
        if (a.b(this)) {
            return;
        }
        try {
            int length = fArr.length;
            for (int i5 = 0; i5 < length; i5++) {
                fArr[i5] = fArr[i5] + fArr2[i5];
            }
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    private final void updateHintAndTextRecursively(JSONObject jSONObject, StringBuilder sb, StringBuilder sb2) {
        if (a.b(this)) {
            return;
        }
        try {
            String optString = jSONObject.optString(ViewHierarchyConstants.TEXT_KEY, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
            l.e(optString, "view.optString(TEXT_KEY, \"\")");
            String lowerCase = optString.toLowerCase();
            l.e(lowerCase, "this as java.lang.String).toLowerCase()");
            String optString2 = jSONObject.optString(ViewHierarchyConstants.HINT_KEY, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
            l.e(optString2, "view.optString(HINT_KEY, \"\")");
            String lowerCase2 = optString2.toLowerCase();
            l.e(lowerCase2, "this as java.lang.String).toLowerCase()");
            if (lowerCase.length() > 0) {
                sb.append(lowerCase);
                sb.append(" ");
            }
            if (lowerCase2.length() > 0) {
                sb2.append(lowerCase2);
                sb2.append(" ");
            }
            JSONArray optJSONArray = jSONObject.optJSONArray(ViewHierarchyConstants.CHILDREN_VIEW_KEY);
            if (optJSONArray == null) {
                return;
            }
            int length = optJSONArray.length();
            for (int i5 = 0; i5 < length; i5++) {
                try {
                    JSONObject currentChildView = optJSONArray.getJSONObject(i5);
                    l.e(currentChildView, "currentChildView");
                    updateHintAndTextRecursively(currentChildView, sb, sb2);
                } catch (JSONException unused) {
                }
            }
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    private final boolean regexMatched(String str, String str2) {
        if (a.b(this)) {
            return false;
        }
        try {
            return Pattern.compile(str).matcher(str2).find();
        } catch (Throwable th) {
            a.a(this, th);
            return false;
        }
    }
}
