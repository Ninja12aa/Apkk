package com.google.common.reflect;

import com.google.common.base.o;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: TypeCapture.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b<T> {
    public final Type a() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        o.c(genericSuperclass, genericSuperclass instanceof ParameterizedType, "%s isn't parameterized");
        return ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
    }
}
