package com.google.gson.internal;

import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes.dex */
public final class b implements ParameterizedType, Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Type f11118a;

    /* renamed from: b, reason: collision with root package name */
    public final Type f11119b;

    /* renamed from: c, reason: collision with root package name */
    public final Type[] f11120c;

    public b(Type type, Type type2, Type... typeArr) {
        Objects.requireNonNull(type2);
        if (type2 instanceof Class) {
            Class cls = (Class) type2;
            boolean z8 = true;
            boolean z9 = Modifier.isStatic(cls.getModifiers()) || cls.getEnclosingClass() == null;
            if (type == null && !z9) {
                z8 = false;
            }
            d.b(z8);
        }
        this.f11118a = type == null ? null : d.a(type);
        this.f11119b = d.a(type2);
        Type[] typeArr2 = (Type[]) typeArr.clone();
        this.f11120c = typeArr2;
        int length = typeArr2.length;
        for (int i9 = 0; i9 < length; i9++) {
            Objects.requireNonNull(this.f11120c[i9]);
            d.c(this.f11120c[i9]);
            Type[] typeArr3 = this.f11120c;
            typeArr3[i9] = d.a(typeArr3[i9]);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ParameterizedType) && d.d(this, (ParameterizedType) obj);
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return (Type[]) this.f11120c.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.f11118a;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.f11119b;
    }

    public final int hashCode() {
        int hashCode = Arrays.hashCode(this.f11120c) ^ this.f11119b.hashCode();
        Type type = this.f11118a;
        return hashCode ^ (type != null ? type.hashCode() : 0);
    }

    public final String toString() {
        Type[] typeArr = this.f11120c;
        int length = typeArr.length;
        Type type = this.f11119b;
        if (length == 0) {
            return d.j(type);
        }
        StringBuilder sb = new StringBuilder((length + 1) * 30);
        sb.append(d.j(type));
        sb.append("<");
        sb.append(d.j(typeArr[0]));
        for (int i9 = 1; i9 < length; i9++) {
            sb.append(", ");
            sb.append(d.j(typeArr[i9]));
        }
        sb.append(">");
        return sb.toString();
    }
}
