package com.huawei.wisesecurity.kfs.validation.core;

import com.huawei.wisesecurity.kfs.validation.constrains.validator.KfsConstraintValidator;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.annotation.Annotation;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;

/* loaded from: classes5.dex */
public class ValidatorDescriptorImpl<A extends Annotation> implements ValidatorDescriptor<A> {
    private final Map<Type, Class<? extends KfsConstraintValidator<A, ?>>> validatorDefaultMap = new ConcurrentHashMap();
    private final Map<Type, Class<? extends KfsConstraintValidator<A, ?>>> validatorArrayMap = new ConcurrentHashMap();
    private final Map<Class<?>, Class<?>> primitiveTypeMap = new ConcurrentHashMap<Class<?>, Class<?>>() { // from class: com.huawei.wisesecurity.kfs.validation.core.ValidatorDescriptorImpl.1
        {
            put(Byte.TYPE, Byte.class);
            put(Short.TYPE, Short.class);
            put(Integer.TYPE, Integer.class);
            put(Long.TYPE, Long.class);
            put(Float.TYPE, Float.class);
            put(Double.TYPE, Double.class);
            put(Character.TYPE, Character.class);
            put(Boolean.TYPE, Boolean.class);
        }
    };
    private final Map<Class<?>, Class<?>> primitiveArrayClassMap = new ConcurrentHashMap<Class<?>, Class<?>>() { // from class: com.huawei.wisesecurity.kfs.validation.core.ValidatorDescriptorImpl.2
        {
            put(Byte.TYPE, byte[].class);
            put(Short.TYPE, short[].class);
            put(Integer.TYPE, int[].class);
            put(Long.TYPE, long[].class);
            put(Float.TYPE, float[].class);
            put(Double.TYPE, double[].class);
            put(Character.TYPE, char[].class);
            put(Boolean.TYPE, boolean[].class);
        }
    };

    @SafeVarargs
    public ValidatorDescriptorImpl(Class<? extends KfsConstraintValidator<A, ?>>... clsArr) {
        for (Class<? extends KfsConstraintValidator<A, ?>> cls : clsArr) {
            putConstraint(cls);
        }
    }

    private Class<? extends KfsConstraintValidator<A, ?>> getValidatorForClassAndHierarchy(Map<Type, Class<? extends KfsConstraintValidator<A, ?>>> map, Class<?> cls) {
        if (map.containsKey(cls)) {
            return map.get(cls);
        }
        Class<? extends KfsConstraintValidator<A, ?>> validatorType = getValidatorType(map, cls.getGenericSuperclass());
        if (validatorType != null) {
            return validatorType;
        }
        for (Type type : cls.getGenericInterfaces()) {
            Class<? extends KfsConstraintValidator<A, ?>> validatorType2 = getValidatorType(map, type);
            if (validatorType2 != null) {
                return validatorType2;
            }
        }
        return null;
    }

    private Class<? extends KfsConstraintValidator<A, ?>> getValidatorType(Map<Type, Class<? extends KfsConstraintValidator<A, ?>>> map, Type type) {
        Class<? extends KfsConstraintValidator<A, ?>> validatorForClassAndHierarchy;
        if (type == null) {
            return null;
        }
        if ((type instanceof Class) && (validatorForClassAndHierarchy = getValidatorForClassAndHierarchy(map, (Class) type)) != null) {
            return validatorForClassAndHierarchy;
        }
        if (!(type instanceof ParameterizedType)) {
            return null;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getRawType() instanceof Class) {
            return getValidatorForClassAndHierarchy(map, (Class) parameterizedType.getRawType());
        }
        return null;
    }

    private Class<?> normalizeClass(Class<?> cls) {
        return this.primitiveTypeMap.containsKey(cls) ? this.primitiveTypeMap.get(cls) : cls;
    }

    private void putConstraint(Class<? extends KfsConstraintValidator<A, ?>> cls) {
        Map<Type, Class<? extends KfsConstraintValidator<A, ?>>> map;
        Type extractValidatorType = TypeHelper.extractValidatorType(cls);
        if (extractValidatorType instanceof Class) {
            Class cls2 = (Class) extractValidatorType;
            if (cls2.isArray()) {
                this.validatorArrayMap.put(cls2.getComponentType(), cls);
            }
            map = this.validatorDefaultMap;
        } else {
            if (!(extractValidatorType instanceof GenericArrayType)) {
                return;
            }
            Class cls3 = (Class) ((GenericArrayType) extractValidatorType).getGenericComponentType();
            if (!this.primitiveArrayClassMap.containsKey(cls3)) {
                return;
            }
            map = this.validatorDefaultMap;
            extractValidatorType = this.primitiveArrayClassMap.get(cls3);
        }
        map.put(extractValidatorType, cls);
    }

    @Override // com.huawei.wisesecurity.kfs.validation.core.ValidatorDescriptor
    public Class<? extends KfsConstraintValidator<A, ?>> getValidator(Class<?> cls) {
        Class<? extends KfsConstraintValidator<A, ?>> cls2;
        if (cls == null) {
            return null;
        }
        Class<?> normalizeClass = normalizeClass(cls);
        if (this.validatorDefaultMap.containsKey(Object.class)) {
            cls2 = this.validatorDefaultMap.get(Object.class);
        } else {
            if (!this.validatorDefaultMap.containsKey(normalizeClass)) {
                Class<? extends KfsConstraintValidator<A, ?>> validatorType = normalizeClass.isArray() ? getValidatorType(this.validatorArrayMap, normalizeClass.getComponentType()) : getValidatorType(this.validatorDefaultMap, normalizeClass);
                if (validatorType != null) {
                    this.validatorDefaultMap.put(normalizeClass, validatorType);
                }
                return validatorType;
            }
            cls2 = this.validatorDefaultMap.get(normalizeClass);
        }
        return cls2;
    }
}
