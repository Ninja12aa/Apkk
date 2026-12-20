package com.google.api.client.json;

import com.google.api.client.util.ClassInfo;
import com.google.api.client.util.Data;
import com.google.api.client.util.DateTime;
import com.google.api.client.util.FieldInfo;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.Types;
import java.io.Closeable;
import java.io.Flushable;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public abstract class JsonGenerator implements Closeable, Flushable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    public void enablePrettyPrint() {
    }

    public abstract void flush();

    public abstract JsonFactory getFactory();

    public final void serialize(Object obj) {
        serialize(false, obj);
    }

    public abstract void writeBoolean(boolean z10);

    public abstract void writeEndArray();

    public abstract void writeEndObject();

    public abstract void writeFieldName(String str);

    public abstract void writeNull();

    public abstract void writeNumber(double d10);

    public abstract void writeNumber(float f10);

    public abstract void writeNumber(int i10);

    public abstract void writeNumber(long j10);

    public abstract void writeNumber(String str);

    public abstract void writeNumber(BigDecimal bigDecimal);

    public abstract void writeNumber(BigInteger bigInteger);

    public abstract void writeStartArray();

    public abstract void writeStartObject();

    public abstract void writeString(String str);

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0100, code lost:
    
        if (r9 == null) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void serialize(boolean z10, Object obj) {
        boolean z11;
        String name;
        if (obj == null) {
            return;
        }
        Class<?> cls = obj.getClass();
        if (!Data.isNull(obj)) {
            if (obj instanceof String) {
                writeString((String) obj);
                return;
            }
            boolean z12 = false;
            if (obj instanceof Number) {
                if (!z10) {
                    if (obj instanceof BigDecimal) {
                        writeNumber((BigDecimal) obj);
                        return;
                    }
                    if (obj instanceof BigInteger) {
                        writeNumber((BigInteger) obj);
                        return;
                    }
                    if (obj instanceof Long) {
                        writeNumber(((Long) obj).longValue());
                        return;
                    }
                    if (obj instanceof Float) {
                        float floatValue = ((Number) obj).floatValue();
                        if (!Float.isInfinite(floatValue) && !Float.isNaN(floatValue)) {
                            z12 = true;
                        }
                        Preconditions.checkArgument(z12);
                        writeNumber(floatValue);
                        return;
                    }
                    if ((obj instanceof Integer) || (obj instanceof Short) || (obj instanceof Byte)) {
                        writeNumber(((Number) obj).intValue());
                        return;
                    }
                    double doubleValue = ((Number) obj).doubleValue();
                    if (!Double.isInfinite(doubleValue) && !Double.isNaN(doubleValue)) {
                        z12 = true;
                    }
                    Preconditions.checkArgument(z12);
                    writeNumber(doubleValue);
                    return;
                }
                name = obj.toString();
            } else {
                if (obj instanceof Boolean) {
                    writeBoolean(((Boolean) obj).booleanValue());
                    return;
                }
                if (obj instanceof DateTime) {
                    name = ((DateTime) obj).toStringRfc3339();
                } else {
                    if (((obj instanceof Iterable) || cls.isArray()) && !(obj instanceof Map) && !(obj instanceof GenericData)) {
                        writeStartArray();
                        Iterator it = Types.iterableOf(obj).iterator();
                        while (it.hasNext()) {
                            serialize(z10, it.next());
                        }
                        writeEndArray();
                        return;
                    }
                    if (!cls.isEnum()) {
                        writeStartObject();
                        boolean z13 = (obj instanceof Map) && !(obj instanceof GenericData);
                        ClassInfo of = z13 ? null : ClassInfo.of(cls);
                        for (Map.Entry<String, Object> entry : Data.mapOf(obj).entrySet()) {
                            Object value = entry.getValue();
                            if (value != null) {
                                String key = entry.getKey();
                                if (z13) {
                                    z11 = z10;
                                } else {
                                    Field field = of.getField(key);
                                    z11 = (field == null || field.getAnnotation(JsonString.class) == null) ? false : true;
                                }
                                writeFieldName(key);
                                serialize(z11, value);
                            }
                        }
                        writeEndObject();
                        return;
                    }
                    name = FieldInfo.of((Enum<?>) obj).getName();
                }
            }
            writeString(name);
            return;
        }
        writeNull();
    }
}
