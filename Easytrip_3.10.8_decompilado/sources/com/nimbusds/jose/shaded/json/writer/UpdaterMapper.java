package com.nimbusds.jose.shaded.json.writer;

import com.nimbusds.jose.shaded.json.parser.ParseException;
import java.io.IOException;
import java.lang.reflect.Type;

/* loaded from: classes5.dex */
public class UpdaterMapper<T> extends JsonReaderI<T> {
    final JsonReaderI<?> mapper;
    final T obj;

    public UpdaterMapper(JsonReader jsonReader, T t) {
        super(jsonReader);
        if (t == null) {
            throw new NullPointerException("can not update null Object");
        }
        this.obj = t;
        this.mapper = jsonReader.getMapper((Class) t.getClass());
    }

    public UpdaterMapper(JsonReader jsonReader, T t, Type type) {
        super(jsonReader);
        if (t == null) {
            throw new NullPointerException("can not update null Object");
        }
        this.obj = t;
        this.mapper = jsonReader.getMapper(type);
    }

    @Override // com.nimbusds.jose.shaded.json.writer.JsonReaderI
    public JsonReaderI<?> startObject(String str) throws ParseException, IOException {
        Object value = this.mapper.getValue(this.obj, str);
        if (value == null) {
            return this.mapper.startObject(str);
        }
        return new UpdaterMapper(this.base, value, this.mapper.getType(str));
    }

    @Override // com.nimbusds.jose.shaded.json.writer.JsonReaderI
    public JsonReaderI<?> startArray(String str) throws ParseException, IOException {
        return this.mapper.startArray(str);
    }

    @Override // com.nimbusds.jose.shaded.json.writer.JsonReaderI
    public void setValue(Object obj, String str, Object obj2) throws ParseException, IOException {
        this.mapper.setValue(obj, str, obj2);
    }

    @Override // com.nimbusds.jose.shaded.json.writer.JsonReaderI
    public void addValue(Object obj, Object obj2) throws ParseException, IOException {
        this.mapper.addValue(obj, obj2);
    }

    @Override // com.nimbusds.jose.shaded.json.writer.JsonReaderI
    public Object createObject() {
        T t = this.obj;
        return t != null ? t : this.mapper.createObject();
    }

    @Override // com.nimbusds.jose.shaded.json.writer.JsonReaderI
    public Object createArray() {
        T t = this.obj;
        return t != null ? t : this.mapper.createArray();
    }

    @Override // com.nimbusds.jose.shaded.json.writer.JsonReaderI
    public T convert(Object obj) {
        T t = this.obj;
        return t != null ? t : (T) this.mapper.convert(obj);
    }
}
