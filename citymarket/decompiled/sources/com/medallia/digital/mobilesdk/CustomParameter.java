package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import com.genexus.android.websockets.WebSocketClient;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class CustomParameter implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    private static final int f22914d = 89;

    /* renamed from: a, reason: collision with root package name */
    private String f22915a;

    /* renamed from: b, reason: collision with root package name */
    private Object f22916b;

    /* renamed from: c, reason: collision with root package name */
    private CustomParameterType f22917c;

    public enum CustomParameterType {
        TypeString,
        TypeInteger,
        TypeLong,
        TypeDouble,
        TypeFloat,
        TypeBoolean,
        TypeNull;

        protected static CustomParameterType fromString(String str) {
            CustomParameterType customParameterType = TypeString;
            if (customParameterType.name().equals(str)) {
                return customParameterType;
            }
            CustomParameterType customParameterType2 = TypeInteger;
            if (customParameterType2.name().equals(str)) {
                return customParameterType2;
            }
            CustomParameterType customParameterType3 = TypeLong;
            if (customParameterType3.name().equals(str)) {
                return customParameterType3;
            }
            CustomParameterType customParameterType4 = TypeDouble;
            if (customParameterType4.name().equals(str)) {
                return customParameterType4;
            }
            CustomParameterType customParameterType5 = TypeFloat;
            if (customParameterType5.name().equals(str)) {
                return customParameterType5;
            }
            CustomParameterType customParameterType6 = TypeBoolean;
            if (customParameterType6.name().equals(str)) {
                return customParameterType6;
            }
            CustomParameterType customParameterType7 = TypeNull;
            if (customParameterType7.name().equals(str)) {
                return customParameterType7;
            }
            return null;
        }

        protected static CustomParameterType parseType(Object obj) {
            if (obj == null) {
                return TypeNull;
            }
            if (obj instanceof String) {
                return TypeString;
            }
            if (obj instanceof Integer) {
                return TypeInteger;
            }
            if (obj instanceof Long) {
                return TypeLong;
            }
            if (obj instanceof Double) {
                return TypeDouble;
            }
            if (obj instanceof Float) {
                return TypeFloat;
            }
            if (obj instanceof Boolean) {
                return TypeBoolean;
            }
            return null;
        }

        public Object validateValueFromType(Object obj) {
            if (this == TypeNull) {
                return obj;
            }
            if (this == TypeString) {
                return obj.toString();
            }
            if (this == TypeInteger) {
                return Integer.valueOf((int) Double.valueOf(String.valueOf(obj)).longValue());
            }
            if (this == TypeLong) {
                return Long.valueOf(Double.valueOf(String.valueOf(obj)).longValue());
            }
            if (this == TypeDouble) {
                return Double.valueOf(String.valueOf(obj));
            }
            if (this == TypeFloat) {
                return Float.valueOf(String.valueOf(obj));
            }
            if (this != TypeBoolean) {
                return null;
            }
            String valueOf = String.valueOf(obj);
            if (valueOf.equalsIgnoreCase("true") || valueOf.equalsIgnoreCase(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED)) {
                return Boolean.TRUE;
            }
            if (valueOf.equalsIgnoreCase("false") || valueOf.equalsIgnoreCase(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED)) {
                return Boolean.FALSE;
            }
            return null;
        }
    }

    public CustomParameter() {
    }

    public CustomParameter(JSONObject jSONObject) {
        try {
            if (jSONObject.has(AppMeasurementSdk.ConditionalUserProperty.NAME) && !jSONObject.isNull(AppMeasurementSdk.ConditionalUserProperty.NAME)) {
                this.f22915a = jSONObject.getString(AppMeasurementSdk.ConditionalUserProperty.NAME);
            }
            if (jSONObject.has(c7.f23162c) && !jSONObject.isNull(c7.f23162c)) {
                this.f22917c = CustomParameterType.fromString(jSONObject.getString(c7.f23162c));
            }
            if (!jSONObject.has("value") || jSONObject.isNull("value")) {
                return;
            }
            this.f22916b = jSONObject.get("value");
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }

    protected CustomParameterType a() {
        return this.f22917c;
    }

    public String b() {
        return this.f22915a;
    }

    public Object c() {
        return this.f22916b;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (!(obj instanceof CustomParameter)) {
            return 1;
        }
        CustomParameter customParameter = (CustomParameter) obj;
        String str = this.f22915a;
        if (str == null) {
            return -1;
        }
        String str2 = customParameter.f22915a;
        if (str2 == null) {
            return 1;
        }
        return str.compareTo(str2);
    }

    protected JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.NAME, j3.a((Object) this.f22915a));
            jSONObject.put(c7.f23162c, j3.a(this.f22917c));
            jSONObject.put("value", j3.a(this.f22916b));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
        return jSONObject;
    }

    protected String e() {
        return "Name: " + this.f22915a + " Value: " + this.f22916b;
    }

    public boolean equals(Object obj) {
        String str;
        if (!(obj instanceof CustomParameter)) {
            return false;
        }
        CustomParameter customParameter = (CustomParameter) obj;
        String str2 = this.f22915a;
        return (str2 == null || (str = customParameter.f22915a) == null || this.f22916b == null || customParameter.f22916b == null || !str2.equals(str) || !this.f22916b.equals(customParameter.f22916b)) ? false : true;
    }

    protected CustomParameter f() {
        this.f22916b = this.f22917c.validateValueFromType(this.f22916b);
        return this;
    }

    public int hashCode() {
        int hashCode = super.hashCode() * 89;
        String str = this.f22915a;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 89;
        Object obj = this.f22916b;
        return hashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "Name: " + this.f22915a + " Value: " + this.f22916b;
    }

    protected boolean a(Object obj) {
        CustomParameterType parseType = CustomParameterType.parseType(obj);
        if (parseType == null) {
            return false;
        }
        this.f22917c = parseType;
        this.f22916b = obj;
        return true;
    }

    protected boolean a(String str) {
        if (str == null || TextUtils.isEmpty(str.trim())) {
            return false;
        }
        this.f22915a = str;
        return true;
    }
}
