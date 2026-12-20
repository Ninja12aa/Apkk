package com.google.api.client.json;

import com.google.api.client.json.JsonPolymorphicTypeMap;
import com.google.api.client.util.Beta;
import com.google.api.client.util.ClassInfo;
import com.google.api.client.util.Data;
import com.google.api.client.util.FieldInfo;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.Sets;
import com.google.api.client.util.Types;
import java.io.Closeable;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes2.dex */
public abstract class JsonParser implements Closeable {
    private static WeakHashMap<Class<?>, Field> cachedTypemapFields = new WeakHashMap<>();
    private static final Lock lock = new ReentrantLock();

    /* renamed from: com.google.api.client.json.JsonParser$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$api$client$json$JsonToken;

        static {
            int[] iArr = new int[JsonToken.values().length];
            $SwitchMap$com$google$api$client$json$JsonToken = iArr;
            try {
                iArr[JsonToken.START_OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.START_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.END_ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.FIELD_NAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.END_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.VALUE_TRUE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.VALUE_FALSE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.VALUE_NUMBER_FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.VALUE_NUMBER_INT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.VALUE_STRING.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.VALUE_NULL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    private static Field getCachedTypemapFieldFor(Class<?> cls) {
        Field field = null;
        if (cls == null) {
            return null;
        }
        Lock lock2 = lock;
        lock2.lock();
        try {
            if (cachedTypemapFields.containsKey(cls)) {
                Field field2 = cachedTypemapFields.get(cls);
                lock2.unlock();
                return field2;
            }
            Iterator<FieldInfo> it = ClassInfo.of(cls).getFieldInfos().iterator();
            while (it.hasNext()) {
                Field field3 = it.next().getField();
                JsonPolymorphicTypeMap jsonPolymorphicTypeMap = (JsonPolymorphicTypeMap) field3.getAnnotation(JsonPolymorphicTypeMap.class);
                if (jsonPolymorphicTypeMap != null) {
                    Preconditions.checkArgument(field == null, "Class contains more than one field with @JsonPolymorphicTypeMap annotation: %s", cls);
                    Preconditions.checkArgument(Data.isPrimitive(field3.getType()), "Field which has the @JsonPolymorphicTypeMap, %s, is not a supported type: %s", cls, field3.getType());
                    JsonPolymorphicTypeMap.TypeDef[] typeDefinitions = jsonPolymorphicTypeMap.typeDefinitions();
                    HashSet newHashSet = Sets.newHashSet();
                    Preconditions.checkArgument(typeDefinitions.length > 0, "@JsonPolymorphicTypeMap must have at least one @TypeDef");
                    for (JsonPolymorphicTypeMap.TypeDef typeDef : typeDefinitions) {
                        Preconditions.checkArgument(newHashSet.add(typeDef.key()), "Class contains two @TypeDef annotations with identical key: %s", typeDef.key());
                    }
                    field = field3;
                }
            }
            cachedTypemapFields.put(cls, field);
            return field;
        } finally {
            lock.unlock();
        }
    }

    private void parseMap(Field field, Map<String, Object> map, Type type, ArrayList<Type> arrayList, CustomizeJsonParser customizeJsonParser) {
        JsonToken startParsingObjectOrArray = startParsingObjectOrArray();
        while (startParsingObjectOrArray == JsonToken.FIELD_NAME) {
            String text = getText();
            nextToken();
            if (customizeJsonParser != null && customizeJsonParser.stopAt(map, text)) {
                return;
            }
            map.put(text, parseValue(field, type, arrayList, map, customizeJsonParser, true));
            startParsingObjectOrArray = nextToken();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x01cc A[Catch: IllegalArgumentException -> 0x0061, TryCatch #1 {IllegalArgumentException -> 0x0061, blocks: (B:14:0x002f, B:17:0x004a, B:18:0x0060, B:20:0x0068, B:24:0x0070, B:26:0x0077, B:28:0x007f, B:30:0x0085, B:32:0x0092, B:34:0x0098, B:36:0x00a5, B:38:0x00ae, B:41:0x00c2, B:45:0x00e2, B:48:0x00ec, B:52:0x00f4, B:53:0x00f9, B:55:0x00c8, B:57:0x00d0, B:59:0x00d8, B:62:0x0104, B:66:0x010c, B:68:0x0113, B:73:0x0121, B:76:0x0128, B:81:0x0132, B:85:0x0139, B:90:0x0142, B:95:0x014b, B:100:0x0154, B:103:0x0159, B:104:0x016f, B:105:0x0170, B:107:0x0179, B:109:0x0182, B:111:0x018b, B:113:0x0194, B:115:0x019d, B:117:0x01a6, B:120:0x01ad, B:123:0x01b3, B:127:0x01bf, B:129:0x01cc, B:131:0x01cf, B:134:0x01d2, B:138:0x01dc, B:142:0x01e6, B:145:0x01f3, B:147:0x01fb, B:150:0x0202, B:151:0x0215, B:153:0x0228, B:157:0x0209, B:159:0x0211, B:162:0x0232, B:164:0x0242, B:167:0x024c, B:169:0x0254, B:173:0x025f, B:175:0x0277, B:177:0x027d, B:179:0x0282, B:181:0x028a, B:183:0x0290, B:185:0x0299, B:229:0x026d, B:230:0x0272), top: B:13:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01cf A[Catch: IllegalArgumentException -> 0x0061, TryCatch #1 {IllegalArgumentException -> 0x0061, blocks: (B:14:0x002f, B:17:0x004a, B:18:0x0060, B:20:0x0068, B:24:0x0070, B:26:0x0077, B:28:0x007f, B:30:0x0085, B:32:0x0092, B:34:0x0098, B:36:0x00a5, B:38:0x00ae, B:41:0x00c2, B:45:0x00e2, B:48:0x00ec, B:52:0x00f4, B:53:0x00f9, B:55:0x00c8, B:57:0x00d0, B:59:0x00d8, B:62:0x0104, B:66:0x010c, B:68:0x0113, B:73:0x0121, B:76:0x0128, B:81:0x0132, B:85:0x0139, B:90:0x0142, B:95:0x014b, B:100:0x0154, B:103:0x0159, B:104:0x016f, B:105:0x0170, B:107:0x0179, B:109:0x0182, B:111:0x018b, B:113:0x0194, B:115:0x019d, B:117:0x01a6, B:120:0x01ad, B:123:0x01b3, B:127:0x01bf, B:129:0x01cc, B:131:0x01cf, B:134:0x01d2, B:138:0x01dc, B:142:0x01e6, B:145:0x01f3, B:147:0x01fb, B:150:0x0202, B:151:0x0215, B:153:0x0228, B:157:0x0209, B:159:0x0211, B:162:0x0232, B:164:0x0242, B:167:0x024c, B:169:0x0254, B:173:0x025f, B:175:0x0277, B:177:0x027d, B:179:0x0282, B:181:0x028a, B:183:0x0290, B:185:0x0299, B:229:0x026d, B:230:0x0272), top: B:13:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01fb A[Catch: IllegalArgumentException -> 0x0061, TryCatch #1 {IllegalArgumentException -> 0x0061, blocks: (B:14:0x002f, B:17:0x004a, B:18:0x0060, B:20:0x0068, B:24:0x0070, B:26:0x0077, B:28:0x007f, B:30:0x0085, B:32:0x0092, B:34:0x0098, B:36:0x00a5, B:38:0x00ae, B:41:0x00c2, B:45:0x00e2, B:48:0x00ec, B:52:0x00f4, B:53:0x00f9, B:55:0x00c8, B:57:0x00d0, B:59:0x00d8, B:62:0x0104, B:66:0x010c, B:68:0x0113, B:73:0x0121, B:76:0x0128, B:81:0x0132, B:85:0x0139, B:90:0x0142, B:95:0x014b, B:100:0x0154, B:103:0x0159, B:104:0x016f, B:105:0x0170, B:107:0x0179, B:109:0x0182, B:111:0x018b, B:113:0x0194, B:115:0x019d, B:117:0x01a6, B:120:0x01ad, B:123:0x01b3, B:127:0x01bf, B:129:0x01cc, B:131:0x01cf, B:134:0x01d2, B:138:0x01dc, B:142:0x01e6, B:145:0x01f3, B:147:0x01fb, B:150:0x0202, B:151:0x0215, B:153:0x0228, B:157:0x0209, B:159:0x0211, B:162:0x0232, B:164:0x0242, B:167:0x024c, B:169:0x0254, B:173:0x025f, B:175:0x0277, B:177:0x027d, B:179:0x0282, B:181:0x028a, B:183:0x0290, B:185:0x0299, B:229:0x026d, B:230:0x0272), top: B:13:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0202 A[Catch: IllegalArgumentException -> 0x0061, TryCatch #1 {IllegalArgumentException -> 0x0061, blocks: (B:14:0x002f, B:17:0x004a, B:18:0x0060, B:20:0x0068, B:24:0x0070, B:26:0x0077, B:28:0x007f, B:30:0x0085, B:32:0x0092, B:34:0x0098, B:36:0x00a5, B:38:0x00ae, B:41:0x00c2, B:45:0x00e2, B:48:0x00ec, B:52:0x00f4, B:53:0x00f9, B:55:0x00c8, B:57:0x00d0, B:59:0x00d8, B:62:0x0104, B:66:0x010c, B:68:0x0113, B:73:0x0121, B:76:0x0128, B:81:0x0132, B:85:0x0139, B:90:0x0142, B:95:0x014b, B:100:0x0154, B:103:0x0159, B:104:0x016f, B:105:0x0170, B:107:0x0179, B:109:0x0182, B:111:0x018b, B:113:0x0194, B:115:0x019d, B:117:0x01a6, B:120:0x01ad, B:123:0x01b3, B:127:0x01bf, B:129:0x01cc, B:131:0x01cf, B:134:0x01d2, B:138:0x01dc, B:142:0x01e6, B:145:0x01f3, B:147:0x01fb, B:150:0x0202, B:151:0x0215, B:153:0x0228, B:157:0x0209, B:159:0x0211, B:162:0x0232, B:164:0x0242, B:167:0x024c, B:169:0x0254, B:173:0x025f, B:175:0x0277, B:177:0x027d, B:179:0x0282, B:181:0x028a, B:183:0x0290, B:185:0x0299, B:229:0x026d, B:230:0x0272), top: B:13:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0228 A[Catch: IllegalArgumentException -> 0x0061, TryCatch #1 {IllegalArgumentException -> 0x0061, blocks: (B:14:0x002f, B:17:0x004a, B:18:0x0060, B:20:0x0068, B:24:0x0070, B:26:0x0077, B:28:0x007f, B:30:0x0085, B:32:0x0092, B:34:0x0098, B:36:0x00a5, B:38:0x00ae, B:41:0x00c2, B:45:0x00e2, B:48:0x00ec, B:52:0x00f4, B:53:0x00f9, B:55:0x00c8, B:57:0x00d0, B:59:0x00d8, B:62:0x0104, B:66:0x010c, B:68:0x0113, B:73:0x0121, B:76:0x0128, B:81:0x0132, B:85:0x0139, B:90:0x0142, B:95:0x014b, B:100:0x0154, B:103:0x0159, B:104:0x016f, B:105:0x0170, B:107:0x0179, B:109:0x0182, B:111:0x018b, B:113:0x0194, B:115:0x019d, B:117:0x01a6, B:120:0x01ad, B:123:0x01b3, B:127:0x01bf, B:129:0x01cc, B:131:0x01cf, B:134:0x01d2, B:138:0x01dc, B:142:0x01e6, B:145:0x01f3, B:147:0x01fb, B:150:0x0202, B:151:0x0215, B:153:0x0228, B:157:0x0209, B:159:0x0211, B:162:0x0232, B:164:0x0242, B:167:0x024c, B:169:0x0254, B:173:0x025f, B:175:0x0277, B:177:0x027d, B:179:0x0282, B:181:0x028a, B:183:0x0290, B:185:0x0299, B:229:0x026d, B:230:0x0272), top: B:13:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0231 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0207  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object parseValue(Field field, Type type, ArrayList<Type> arrayList, Object obj, CustomizeJsonParser customizeJsonParser, boolean z10) {
        Class<?> cls;
        boolean z11;
        Collection<Object> newInstanceForArray;
        boolean z12;
        Type resolveWildcardTypeOrTypeVariable = Data.resolveWildcardTypeOrTypeVariable(arrayList, type);
        Type type2 = null;
        Class<?> cls2 = resolveWildcardTypeOrTypeVariable instanceof Class ? (Class) resolveWildcardTypeOrTypeVariable : null;
        if (resolveWildcardTypeOrTypeVariable instanceof ParameterizedType) {
            cls2 = Types.getRawClass((ParameterizedType) resolveWildcardTypeOrTypeVariable);
        }
        if (cls2 == Void.class) {
            skipChildren();
            return null;
        }
        JsonToken currentToken = getCurrentToken();
        try {
            boolean z13 = true;
            switch (AnonymousClass1.$SwitchMap$com$google$api$client$json$JsonToken[getCurrentToken().ordinal()]) {
                case 1:
                case 4:
                case 5:
                    Preconditions.checkArgument(!Types.isArray(resolveWildcardTypeOrTypeVariable), "expected object or map type but got %s", resolveWildcardTypeOrTypeVariable);
                    Field cachedTypemapFieldFor = z10 ? getCachedTypemapFieldFor(cls2) : null;
                    Object newInstanceForObject = (cls2 == null || customizeJsonParser == null) ? null : customizeJsonParser.newInstanceForObject(obj, cls2);
                    boolean z14 = cls2 != null && Types.isAssignableToOrFrom(cls2, Map.class);
                    if (cachedTypemapFieldFor != null) {
                        newInstanceForObject = new GenericJson();
                    } else if (newInstanceForObject == null) {
                        if (!z14 && cls2 != null) {
                            newInstanceForObject = Types.newInstance(cls2);
                        }
                        newInstanceForObject = Data.newMapInstance(cls2);
                    }
                    Object obj2 = newInstanceForObject;
                    int size = arrayList.size();
                    if (resolveWildcardTypeOrTypeVariable != null) {
                        arrayList.add(resolveWildcardTypeOrTypeVariable);
                    }
                    if (z14 && !GenericData.class.isAssignableFrom(cls2)) {
                        Type mapValueParameter = Map.class.isAssignableFrom(cls2) ? Types.getMapValueParameter(resolveWildcardTypeOrTypeVariable) : null;
                        if (mapValueParameter != null) {
                            parseMap(field, (Map) obj2, mapValueParameter, arrayList, customizeJsonParser);
                            return obj2;
                        }
                    }
                    try {
                        parse(arrayList, obj2, customizeJsonParser);
                        if (resolveWildcardTypeOrTypeVariable != null) {
                            arrayList.remove(size);
                        }
                        if (cachedTypemapFieldFor == null) {
                            return obj2;
                        }
                        Object obj3 = ((GenericJson) obj2).get(cachedTypemapFieldFor.getName());
                        Preconditions.checkArgument(obj3 != null, "No value specified for @JsonPolymorphicTypeMap field");
                        String obj4 = obj3.toString();
                        JsonPolymorphicTypeMap.TypeDef[] typeDefinitions = ((JsonPolymorphicTypeMap) cachedTypemapFieldFor.getAnnotation(JsonPolymorphicTypeMap.class)).typeDefinitions();
                        int length = typeDefinitions.length;
                        int i10 = 0;
                        while (true) {
                            if (i10 < length) {
                                JsonPolymorphicTypeMap.TypeDef typeDef = typeDefinitions[i10];
                                if (typeDef.key().equals(obj4)) {
                                    cls = typeDef.ref();
                                } else {
                                    i10++;
                                }
                            } else {
                                cls = null;
                            }
                        }
                        if (cls == null) {
                            z13 = false;
                        }
                        Preconditions.checkArgument(z13, "No TypeDef annotation found with key: " + obj4);
                        JsonFactory factory = getFactory();
                        JsonParser createJsonParser = factory.createJsonParser(factory.toString(obj2));
                        createJsonParser.startParsing();
                        return createJsonParser.parseValue(field, cls, arrayList, null, null, false);
                    } catch (IllegalArgumentException e10) {
                        e = e10;
                        break;
                    }
                    break;
                case 2:
                case 3:
                    boolean isArray = Types.isArray(resolveWildcardTypeOrTypeVariable);
                    if (resolveWildcardTypeOrTypeVariable != null && !isArray && (cls2 == null || !Types.isAssignableToOrFrom(cls2, Collection.class))) {
                        z11 = false;
                        Preconditions.checkArgument(z11, "expected collection or array type but got %s", resolveWildcardTypeOrTypeVariable);
                        newInstanceForArray = (customizeJsonParser != null || field == null) ? null : customizeJsonParser.newInstanceForArray(obj, field);
                        if (newInstanceForArray == null) {
                            newInstanceForArray = Data.newCollectionInstance(resolveWildcardTypeOrTypeVariable);
                        }
                        Collection<Object> collection = newInstanceForArray;
                        if (!isArray) {
                            type2 = Types.getArrayComponentType(resolveWildcardTypeOrTypeVariable);
                        } else if (cls2 != null && Iterable.class.isAssignableFrom(cls2)) {
                            type2 = Types.getIterableParameter(resolveWildcardTypeOrTypeVariable);
                        }
                        Type resolveWildcardTypeOrTypeVariable2 = Data.resolveWildcardTypeOrTypeVariable(arrayList, type2);
                        parseArray(field, collection, resolveWildcardTypeOrTypeVariable2, arrayList, customizeJsonParser);
                        return !isArray ? Types.toArray(collection, Types.getRawArrayComponentType(arrayList, resolveWildcardTypeOrTypeVariable2)) : collection;
                    }
                    z11 = true;
                    Preconditions.checkArgument(z11, "expected collection or array type but got %s", resolveWildcardTypeOrTypeVariable);
                    if (customizeJsonParser != null) {
                    }
                    if (newInstanceForArray == null) {
                    }
                    Collection<Object> collection2 = newInstanceForArray;
                    if (!isArray) {
                    }
                    Type resolveWildcardTypeOrTypeVariable22 = Data.resolveWildcardTypeOrTypeVariable(arrayList, type2);
                    parseArray(field, collection2, resolveWildcardTypeOrTypeVariable22, arrayList, customizeJsonParser);
                    if (!isArray) {
                    }
                    break;
                case 6:
                case 7:
                    if (resolveWildcardTypeOrTypeVariable != null && cls2 != Boolean.TYPE && (cls2 == null || !cls2.isAssignableFrom(Boolean.class))) {
                        z12 = false;
                        Preconditions.checkArgument(z12, "expected type Boolean or boolean but got %s", resolveWildcardTypeOrTypeVariable);
                        return currentToken != JsonToken.VALUE_TRUE ? Boolean.TRUE : Boolean.FALSE;
                    }
                    z12 = true;
                    Preconditions.checkArgument(z12, "expected type Boolean or boolean but got %s", resolveWildcardTypeOrTypeVariable);
                    if (currentToken != JsonToken.VALUE_TRUE) {
                    }
                    break;
                case 8:
                case 9:
                    if (field != null && field.getAnnotation(JsonString.class) != null) {
                        z13 = false;
                    }
                    Preconditions.checkArgument(z13, "number type formatted as a JSON number cannot use @JsonString annotation");
                    if (cls2 != null && !cls2.isAssignableFrom(BigDecimal.class)) {
                        if (cls2 == BigInteger.class) {
                            return getBigIntegerValue();
                        }
                        if (cls2 != Double.class && cls2 != Double.TYPE) {
                            if (cls2 != Long.class && cls2 != Long.TYPE) {
                                if (cls2 != Float.class && cls2 != Float.TYPE) {
                                    if (cls2 != Integer.class && cls2 != Integer.TYPE) {
                                        if (cls2 != Short.class && cls2 != Short.TYPE) {
                                            if (cls2 != Byte.class && cls2 != Byte.TYPE) {
                                                throw new IllegalArgumentException("expected numeric type but got " + resolveWildcardTypeOrTypeVariable);
                                            }
                                            return Byte.valueOf(getByteValue());
                                        }
                                        return Short.valueOf(getShortValue());
                                    }
                                    return Integer.valueOf(getIntValue());
                                }
                                return Float.valueOf(getFloatValue());
                            }
                            return Long.valueOf(getLongValue());
                        }
                        return Double.valueOf(getDoubleValue());
                    }
                    return getDecimalValue();
                case 10:
                    String lowerCase = getText().trim().toLowerCase(Locale.US);
                    if ((cls2 != Float.TYPE && cls2 != Float.class && cls2 != Double.TYPE && cls2 != Double.class) || (!lowerCase.equals("nan") && !lowerCase.equals("infinity") && !lowerCase.equals("-infinity"))) {
                        if (cls2 != null && Number.class.isAssignableFrom(cls2) && (field == null || field.getAnnotation(JsonString.class) == null)) {
                            z13 = false;
                        }
                        Preconditions.checkArgument(z13, "number field formatted as a JSON string must use the @JsonString annotation");
                    }
                    return Data.parsePrimitiveValue(resolveWildcardTypeOrTypeVariable, getText());
                case 11:
                    if (cls2 != null && cls2.isPrimitive()) {
                        z13 = false;
                    }
                    Preconditions.checkArgument(z13, "primitive number field but found a JSON null");
                    if (cls2 != null && (cls2.getModifiers() & 1536) != 0) {
                        if (Types.isAssignableToOrFrom(cls2, Collection.class)) {
                            return Data.nullOf(Data.newCollectionInstance(resolveWildcardTypeOrTypeVariable).getClass());
                        }
                        if (Types.isAssignableToOrFrom(cls2, Map.class)) {
                            return Data.nullOf(Data.newMapInstance(cls2).getClass());
                        }
                    }
                    return Data.nullOf(Types.getRawArrayComponentType(arrayList, resolveWildcardTypeOrTypeVariable));
                default:
                    throw new IllegalArgumentException("unexpected JSON node type: " + currentToken);
            }
        } catch (IllegalArgumentException e11) {
            e = e11;
        }
        StringBuilder sb2 = new StringBuilder();
        String currentName = getCurrentName();
        if (currentName != null) {
            sb2.append("key ");
            sb2.append(currentName);
        }
        if (field != null) {
            if (currentName != null) {
                sb2.append(", ");
            }
            sb2.append("field ");
            sb2.append(field);
        }
        throw new IllegalArgumentException(sb2.toString(), e);
    }

    private JsonToken startParsing() {
        JsonToken currentToken = getCurrentToken();
        if (currentToken == null) {
            currentToken = nextToken();
        }
        Preconditions.checkArgument(currentToken != null, "no JSON input found");
        return currentToken;
    }

    private JsonToken startParsingObjectOrArray() {
        JsonToken startParsing = startParsing();
        int i10 = AnonymousClass1.$SwitchMap$com$google$api$client$json$JsonToken[startParsing.ordinal()];
        boolean z10 = true;
        if (i10 != 1) {
            return i10 != 2 ? startParsing : nextToken();
        }
        JsonToken nextToken = nextToken();
        if (nextToken != JsonToken.FIELD_NAME && nextToken != JsonToken.END_OBJECT) {
            z10 = false;
        }
        Preconditions.checkArgument(z10, nextToken);
        return nextToken;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    public abstract BigInteger getBigIntegerValue();

    public abstract byte getByteValue();

    public abstract String getCurrentName();

    public abstract JsonToken getCurrentToken();

    public abstract BigDecimal getDecimalValue();

    public abstract double getDoubleValue();

    public abstract JsonFactory getFactory();

    public abstract float getFloatValue();

    public abstract int getIntValue();

    public abstract long getLongValue();

    public abstract short getShortValue();

    public abstract String getText();

    public abstract JsonToken nextToken();

    public final <T> T parse(Class<T> cls) {
        return (T) parse((Class) cls, (CustomizeJsonParser) null);
    }

    public final <T> T parseAndClose(Class<T> cls) {
        return (T) parseAndClose((Class) cls, (CustomizeJsonParser) null);
    }

    public final <T> Collection<T> parseArray(Class<?> cls, Class<T> cls2) {
        return parseArray(cls, cls2, (CustomizeJsonParser) null);
    }

    public final <T> Collection<T> parseArrayAndClose(Class<?> cls, Class<T> cls2) {
        return parseArrayAndClose(cls, cls2, (CustomizeJsonParser) null);
    }

    public abstract JsonParser skipChildren();

    public final String skipToKey(Set<String> set) {
        JsonToken startParsingObjectOrArray = startParsingObjectOrArray();
        while (startParsingObjectOrArray == JsonToken.FIELD_NAME) {
            String text = getText();
            nextToken();
            if (set.contains(text)) {
                return text;
            }
            skipChildren();
            startParsingObjectOrArray = nextToken();
        }
        return null;
    }

    @Beta
    public final <T> T parse(Class<T> cls, CustomizeJsonParser customizeJsonParser) {
        return (T) parse((Type) cls, false, customizeJsonParser);
    }

    @Beta
    public final <T> T parseAndClose(Class<T> cls, CustomizeJsonParser customizeJsonParser) {
        try {
            return (T) parse((Class) cls, customizeJsonParser);
        } finally {
            close();
        }
    }

    @Beta
    public final <T> Collection<T> parseArray(Class<?> cls, Class<T> cls2, CustomizeJsonParser customizeJsonParser) {
        Collection<T> collection = (Collection<T>) Data.newCollectionInstance(cls);
        parseArray(collection, cls2, customizeJsonParser);
        return collection;
    }

    @Beta
    public final <T> Collection<T> parseArrayAndClose(Class<?> cls, Class<T> cls2, CustomizeJsonParser customizeJsonParser) {
        try {
            return parseArray(cls, cls2, customizeJsonParser);
        } finally {
            close();
        }
    }

    public final void skipToKey(String str) {
        skipToKey(Collections.singleton(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> void parseArray(Field field, Collection<T> collection, Type type, ArrayList<Type> arrayList, CustomizeJsonParser customizeJsonParser) {
        JsonToken startParsingObjectOrArray = startParsingObjectOrArray();
        while (startParsingObjectOrArray != JsonToken.END_ARRAY) {
            collection.add(parseValue(field, type, arrayList, collection, customizeJsonParser, true));
            startParsingObjectOrArray = nextToken();
        }
    }

    public Object parse(Type type, boolean z10) {
        return parse(type, z10, (CustomizeJsonParser) null);
    }

    public final void parseAndClose(Object obj) {
        parseAndClose(obj, (CustomizeJsonParser) null);
    }

    public final <T> void parseArrayAndClose(Collection<? super T> collection, Class<T> cls) {
        parseArrayAndClose(collection, cls, (CustomizeJsonParser) null);
    }

    @Beta
    public Object parse(Type type, boolean z10, CustomizeJsonParser customizeJsonParser) {
        try {
            if (!Void.class.equals(type)) {
                startParsing();
            }
            Object parseValue = parseValue(null, type, new ArrayList<>(), null, customizeJsonParser, true);
            if (z10) {
                close();
            }
            return parseValue;
        } catch (Throwable th) {
            if (z10) {
                close();
            }
            throw th;
        }
    }

    @Beta
    public final void parseAndClose(Object obj, CustomizeJsonParser customizeJsonParser) {
        try {
            parse(obj, customizeJsonParser);
        } finally {
            close();
        }
    }

    public final <T> void parseArray(Collection<? super T> collection, Class<T> cls) {
        parseArray(collection, cls, (CustomizeJsonParser) null);
    }

    @Beta
    public final <T> void parseArrayAndClose(Collection<? super T> collection, Class<T> cls, CustomizeJsonParser customizeJsonParser) {
        try {
            parseArray(collection, cls, customizeJsonParser);
        } finally {
            close();
        }
    }

    public final void parse(Object obj) {
        parse(obj, (CustomizeJsonParser) null);
    }

    @Beta
    public final <T> void parseArray(Collection<? super T> collection, Class<T> cls, CustomizeJsonParser customizeJsonParser) {
        parseArray(null, collection, cls, new ArrayList<>(), customizeJsonParser);
    }

    @Beta
    public final void parse(Object obj, CustomizeJsonParser customizeJsonParser) {
        ArrayList<Type> arrayList = new ArrayList<>();
        arrayList.add(obj.getClass());
        parse(arrayList, obj, customizeJsonParser);
    }

    private void parse(ArrayList<Type> arrayList, Object obj, CustomizeJsonParser customizeJsonParser) {
        if (obj instanceof GenericJson) {
            ((GenericJson) obj).setFactory(getFactory());
        }
        JsonToken startParsingObjectOrArray = startParsingObjectOrArray();
        Class<?> cls = obj.getClass();
        ClassInfo of = ClassInfo.of(cls);
        boolean isAssignableFrom = GenericData.class.isAssignableFrom(cls);
        if (!isAssignableFrom && Map.class.isAssignableFrom(cls)) {
            parseMap(null, (Map) obj, Types.getMapValueParameter(cls), arrayList, customizeJsonParser);
            return;
        }
        while (startParsingObjectOrArray == JsonToken.FIELD_NAME) {
            String text = getText();
            nextToken();
            if (customizeJsonParser != null && customizeJsonParser.stopAt(obj, text)) {
                return;
            }
            FieldInfo fieldInfo = of.getFieldInfo(text);
            if (fieldInfo != null) {
                if (fieldInfo.isFinal() && !fieldInfo.isPrimitive()) {
                    throw new IllegalArgumentException("final array/object fields are not supported");
                }
                Field field = fieldInfo.getField();
                int size = arrayList.size();
                arrayList.add(field.getGenericType());
                Object parseValue = parseValue(field, fieldInfo.getGenericType(), arrayList, obj, customizeJsonParser, true);
                arrayList.remove(size);
                fieldInfo.setValue(obj, parseValue);
            } else if (isAssignableFrom) {
                ((GenericData) obj).set(text, parseValue(null, null, arrayList, obj, customizeJsonParser, true));
            } else {
                if (customizeJsonParser != null) {
                    customizeJsonParser.handleUnrecognizedKey(obj, text);
                }
                skipChildren();
            }
            startParsingObjectOrArray = nextToken();
        }
    }
}
