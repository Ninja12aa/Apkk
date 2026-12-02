package com.nimbusds.jose.shaded.asm;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes5.dex */
public interface FieldFilter {
    boolean canRead(Field field);

    boolean canUse(Field field);

    boolean canUse(Field field, Method method);

    boolean canWrite(Field field);
}
