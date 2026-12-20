package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import io.flutter.plugins.firebase.analytics.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class CustomParameter implements Comparable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f23426d = 89;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f23427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f23428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CustomParameterType f23429c;

    public enum CustomParameterType {
        TypeString,
        TypeInteger,
        TypeLong,
        TypeDouble,
        TypeFloat,
        TypeBoolean,
        TypeNull;

        public static CustomParameterType fromString(String str) {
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

        public static CustomParameterType parseType(Object obj) {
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

        public String toDisplayString() {
            switch (this) {
                case TypeString:
                    return "String";
                case TypeInteger:
                    return "Integer";
                case TypeLong:
                    return "Long";
                case TypeDouble:
                    return "Double";
                case TypeFloat:
                    return "Float";
                case TypeBoolean:
                    return "Boolean";
                case TypeNull:
                    return "Null";
                default:
                    return "";
            }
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
            String strValueOf = String.valueOf(obj);
            if (strValueOf.equalsIgnoreCase("true") || strValueOf.equalsIgnoreCase("1")) {
                return Boolean.TRUE;
            }
            if (strValueOf.equalsIgnoreCase("false") || strValueOf.equalsIgnoreCase("0")) {
                return Boolean.FALSE;
            }
            return null;
        }
    }

    public CustomParameter() {
    }

    public CustomParameter(JSONObject jSONObject) {
        try {
            if (jSONObject.has(Constants.NAME) && !jSONObject.isNull(Constants.NAME)) {
                this.f23427a = jSONObject.getString(Constants.NAME);
            }
            if (jSONObject.has(C2638z3.f25548c) && !jSONObject.isNull(C2638z3.f25548c)) {
                this.f23429c = CustomParameterType.fromString(jSONObject.getString(C2638z3.f25548c));
            }
            if (!jSONObject.has("value") || jSONObject.isNull("value")) {
                return;
            }
            this.f23428b = jSONObject.get("value");
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public CustomParameterType a() {
        return this.f23429c;
    }

    public boolean a(Object obj) {
        CustomParameterType type = CustomParameterType.parseType(obj);
        if (type == null) {
            return false;
        }
        this.f23429c = type;
        this.f23428b = obj;
        return true;
    }

    public boolean a(String str) {
        if (str == null || TextUtils.isEmpty(str.trim())) {
            return false;
        }
        this.f23427a = str;
        return true;
    }

    public String b() {
        return this.f23427a;
    }

    public Object c() {
        return this.f23428b;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (!(obj instanceof CustomParameter)) {
            return 1;
        }
        CustomParameter customParameter = (CustomParameter) obj;
        String str = this.f23427a;
        if (str == null) {
            return -1;
        }
        String str2 = customParameter.f23427a;
        if (str2 == null) {
            return 1;
        }
        return str.compareTo(str2);
    }

    public JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constants.NAME, C2606t1.a((Object) this.f23427a));
            jSONObject.put(C2638z3.f25548c, C2606t1.a(this.f23429c));
            jSONObject.put("value", C2606t1.a(this.f23428b));
            return jSONObject;
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return jSONObject;
        }
    }

    public String e() {
        return "Name: " + this.f23427a + " Value: " + this.f23428b;
    }

    public boolean equals(Object obj) {
        String str;
        if (!(obj instanceof CustomParameter)) {
            return false;
        }
        CustomParameter customParameter = (CustomParameter) obj;
        String str2 = this.f23427a;
        return (str2 == null || (str = customParameter.f23427a) == null || this.f23428b == null || customParameter.f23428b == null || !str2.equals(str) || !this.f23428b.equals(customParameter.f23428b)) ? false : true;
    }

    public CustomParameter f() {
        this.f23428b = this.f23429c.validateValueFromType(this.f23428b);
        return this;
    }

    public int hashCode() {
        int iHashCode = super.hashCode() * f23426d;
        String str = this.f23427a;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * f23426d;
        Object obj = this.f23428b;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "Name: " + this.f23427a + " Value: " + this.f23428b;
    }
}
