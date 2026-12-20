package com.usdk.android;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: com.usdk.android.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2677y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f26347a = new HashSet();

    /* JADX INFO: renamed from: com.usdk.android.y$a */
    public class a extends TypeAdapter<Map<String, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashSet f26348a;

        private a(C2677y c2677y) {
            this.f26348a = new HashSet();
        }

        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public final Map<String, Object> read2(JsonReader jsonReader) throws IOException {
            HashMap map = new HashMap();
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (map.containsKey(strNextName)) {
                    this.f26348a.add(strNextName);
                }
                map.put(strNextName, "");
                if (strNextName.equals("messageExtension")) {
                    try {
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            HashMap map2 = new HashMap();
                            jsonReader.beginObject();
                            while (jsonReader.hasNext()) {
                                String strNextName2 = jsonReader.nextName();
                                if (map2.containsKey(strNextName2)) {
                                    this.f26348a.add(strNextName2);
                                }
                                map2.put(strNextName2, "");
                                jsonReader.skipValue();
                            }
                            jsonReader.endObject();
                        }
                        jsonReader.endArray();
                    } catch (IllegalStateException unused) {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.skipValue();
            }
            jsonReader.endObject();
            return map;
        }

        @Override // com.google.gson.TypeAdapter
        public final /* bridge */ /* synthetic */ void write(JsonWriter jsonWriter, Map<String, Object> map) {
        }
    }

    public static void b(Class cls, ArrayList arrayList) {
        Class superclass = cls.getSuperclass();
        if (superclass != null) {
            b(superclass, arrayList);
        }
        arrayList.addAll(Arrays.asList(cls.getDeclaredFields()));
    }

    public static boolean c(JsonElement jsonElement, FormatValidation formatValidation) {
        String asString = jsonElement.isJsonPrimitive() ? jsonElement.getAsString() : jsonElement.toString();
        int length = formatValidation.units() == FormatValidation.Units.symbols ? asString.length() : asString.getBytes().length;
        return length >= formatValidation.minLength() && length <= formatValidation.maxLength();
    }

    public static boolean d(JsonElement jsonElement, FormatValidation formatValidation) {
        boolean zEquals;
        if (formatValidation.type() != ResponseFieldType.STRING && formatValidation.type() != ResponseFieldType.UUID) {
            if (formatValidation.type() == ResponseFieldType.NUMBER) {
                return jsonElement.isJsonPrimitive() && ((JsonPrimitive) jsonElement).isNumber();
            }
            if (formatValidation.type() == ResponseFieldType.BOOLEAN) {
                return jsonElement.isJsonPrimitive() && ((JsonPrimitive) jsonElement).isBoolean();
            }
            if (formatValidation.type() == ResponseFieldType.ARRAY) {
                return jsonElement.isJsonArray();
            }
            if (formatValidation.type() == ResponseFieldType.OBJECT) {
                return jsonElement.isJsonObject();
            }
            return formatValidation.type() == ResponseFieldType.COMPLEX;
        }
        if (jsonElement.isJsonPrimitive() && ((JsonPrimitive) jsonElement).isString()) {
            if (formatValidation.type() != ResponseFieldType.UUID) {
                return true;
            }
            String asString = jsonElement.getAsString();
            try {
                zEquals = UUID.fromString(asString).toString().equals(asString);
            } catch (Exception unused) {
                zEquals = false;
            }
            if (zEquals) {
                return true;
            }
        }
        return false;
    }

    public static boolean e(Class cls, String str, JsonObject jsonObject) {
        ArrayList<Field> arrayList = new ArrayList();
        b(cls, arrayList);
        for (Field field : arrayList) {
            field.setAccessible(true);
            FormatValidation formatValidation = (FormatValidation) field.getAnnotation(FormatValidation.class);
            if (formatValidation != null) {
                String strValue = ((SerializedName) field.getAnnotation(SerializedName.class)).value();
                if (!strValue.equals(str)) {
                    continue;
                } else {
                    if ((formatValidation.inclusionType() == FormatValidation.InclusionType.OPTIONAL || formatValidation.inclusionType() == FormatValidation.InclusionType.CONDITIONAL) && jsonObject.has(strValue) && (jsonObject.get(strValue).isJsonNull() || TextUtils.isEmpty(jsonObject.get(strValue).toString()))) {
                        return false;
                    }
                    JsonElement jsonElement = jsonObject.get(strValue);
                    if (jsonElement == null) {
                        continue;
                    } else {
                        if (!d(jsonElement, formatValidation)) {
                            return false;
                        }
                        String strRegexp = formatValidation.regexp();
                        if (!strRegexp.equals("")) {
                            if (!(jsonElement.isJsonPrimitive() ? jsonElement.getAsString() : jsonElement.toString()).matches(strRegexp)) {
                                return false;
                            }
                        }
                        if (!c(jsonElement, formatValidation)) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public static HashSet f(Class cls, JsonObject jsonObject) {
        HashSet hashSet = new HashSet();
        ArrayList<Field> arrayList = new ArrayList();
        b(cls, arrayList);
        for (Field field : arrayList) {
            field.setAccessible(true);
            FormatValidation formatValidation = (FormatValidation) field.getAnnotation(FormatValidation.class);
            if (formatValidation != null) {
                String strValue = ((SerializedName) field.getAnnotation(SerializedName.class)).value();
                JsonElement jsonElement = jsonObject.get(strValue);
                FormatValidation.InclusionType inclusionType = formatValidation.inclusionType();
                FormatValidation.InclusionType inclusionType2 = FormatValidation.InclusionType.REQUIRED;
                if (inclusionType == inclusionType2 || jsonElement == null) {
                    if (formatValidation.inclusionType() == inclusionType2 && jsonElement != null) {
                        if (!TextUtils.isEmpty((jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isString()) ? jsonElement.getAsString() : jsonElement.toString())) {
                        }
                    }
                }
                if (!d(jsonElement, formatValidation) || !c(jsonElement, formatValidation)) {
                    hashSet.add(strValue);
                }
            }
        }
        return hashSet;
    }

    public final void a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            this.f26347a.add(str);
        }
    }
}
