package com.nimbusds.jose.shaded.asm;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes5.dex */
public class BasicFiledFilter implements FieldFilter {
    public static final BasicFiledFilter SINGLETON = new BasicFiledFilter();

    @Override // com.nimbusds.jose.shaded.asm.FieldFilter
    public boolean canRead(Field field) {
        return true;
    }

    @Override // com.nimbusds.jose.shaded.asm.FieldFilter
    public boolean canUse(Field field) {
        return true;
    }

    @Override // com.nimbusds.jose.shaded.asm.FieldFilter
    public boolean canUse(Field field, Method method) {
        return true;
    }

    @Override // com.nimbusds.jose.shaded.asm.FieldFilter
    public boolean canWrite(Field field) {
        return true;
    }
}
