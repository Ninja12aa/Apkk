package com.google.gson;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Objects;

/* loaded from: classes.dex */
public final class j extends e {

    /* renamed from: a, reason: collision with root package name */
    public final Serializable f11271a;

    public j(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f11271a = bool;
    }

    public static boolean x(j jVar) {
        Serializable serializable = jVar.f11271a;
        if (!(serializable instanceof Number)) {
            return false;
        }
        Number number = (Number) serializable;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        Serializable serializable = this.f11271a;
        Serializable serializable2 = jVar.f11271a;
        if (serializable == null) {
            return serializable2 == null;
        }
        if (x(this) && x(jVar)) {
            return w().longValue() == jVar.w().longValue();
        }
        if (!(serializable instanceof Number) || !(serializable2 instanceof Number)) {
            return serializable.equals(serializable2);
        }
        double doubleValue = w().doubleValue();
        double doubleValue2 = jVar.w().doubleValue();
        if (doubleValue != doubleValue2) {
            return Double.isNaN(doubleValue) && Double.isNaN(doubleValue2);
        }
        return true;
    }

    public final int hashCode() {
        long doubleToLongBits;
        Serializable serializable = this.f11271a;
        if (serializable == null) {
            return 31;
        }
        if (x(this)) {
            doubleToLongBits = w().longValue();
        } else {
            if (!(serializable instanceof Number)) {
                return serializable.hashCode();
            }
            doubleToLongBits = Double.doubleToLongBits(w().doubleValue());
        }
        return (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
    }

    @Override // com.google.gson.e
    public final boolean i() {
        Serializable serializable = this.f11271a;
        return serializable instanceof Boolean ? ((Boolean) serializable).booleanValue() : Boolean.parseBoolean(v());
    }

    @Override // com.google.gson.e
    public final String v() {
        Serializable serializable = this.f11271a;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        if (serializable instanceof Number) {
            return w().toString();
        }
        if (serializable instanceof Boolean) {
            return ((Boolean) serializable).toString();
        }
        throw new AssertionError("Unexpected value type: " + serializable.getClass());
    }

    public final Number w() {
        Serializable serializable = this.f11271a;
        if (serializable instanceof Number) {
            return (Number) serializable;
        }
        if (serializable instanceof String) {
            return new com.google.gson.internal.f((String) serializable);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    public j(Number number) {
        Objects.requireNonNull(number);
        this.f11271a = number;
    }

    public j(String str) {
        Objects.requireNonNull(str);
        this.f11271a = str;
    }
}
