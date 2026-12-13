package com.google.crypto.tink.internal;

import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.math.BigDecimal;

/* loaded from: classes.dex */
public final class a extends Number {

    /* renamed from: a, reason: collision with root package name */
    public final String f10751a;

    public a(String str) {
        this.f10751a = str;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new NotSerializableException("serialization is not supported");
    }

    private Object writeReplace() {
        throw new NotSerializableException("serialization is not supported");
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.f10751a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.f10751a.equals(((a) obj).f10751a);
        }
        return false;
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.f10751a);
    }

    public final int hashCode() {
        return this.f10751a.hashCode();
    }

    @Override // java.lang.Number
    public final int intValue() {
        String str = this.f10751a;
        try {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(str);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(str).intValue();
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        String str = this.f10751a;
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return new BigDecimal(str).longValue();
        }
    }

    public final String toString() {
        return this.f10751a;
    }
}
