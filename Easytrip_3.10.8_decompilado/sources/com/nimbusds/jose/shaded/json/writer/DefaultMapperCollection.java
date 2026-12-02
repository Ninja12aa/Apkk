package com.nimbusds.jose.shaded.json.writer;

import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public class DefaultMapperCollection<T> extends JsonReaderI<T> {
    Class<T> clz;

    @Override // com.nimbusds.jose.shaded.json.writer.JsonReaderI
    public JsonReaderI<T> startArray(String str) {
        return this;
    }

    @Override // com.nimbusds.jose.shaded.json.writer.JsonReaderI
    public JsonReaderI<T> startObject(String str) {
        return this;
    }

    public DefaultMapperCollection(JsonReader jsonReader, Class<T> cls) {
        super(jsonReader);
        this.clz = cls;
    }

    @Override // com.nimbusds.jose.shaded.json.writer.JsonReaderI
    public Object createObject() {
        try {
            return this.clz.getConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.nimbusds.jose.shaded.json.writer.JsonReaderI
    public Object createArray() {
        try {
            return this.clz.getConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.nimbusds.jose.shaded.json.writer.JsonReaderI
    public void setValue(Object obj, String str, Object obj2) {
        ((Map) obj).put(str, obj2);
    }

    @Override // com.nimbusds.jose.shaded.json.writer.JsonReaderI
    public void addValue(Object obj, Object obj2) {
        ((List) obj).add(obj2);
    }
}
