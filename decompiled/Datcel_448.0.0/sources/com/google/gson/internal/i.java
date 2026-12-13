package com.google.gson.internal;

import java.util.Map;

/* loaded from: classes.dex */
public final class i implements Map.Entry {

    /* renamed from: a, reason: collision with root package name */
    public i f11237a;

    /* renamed from: b, reason: collision with root package name */
    public i f11238b;

    /* renamed from: c, reason: collision with root package name */
    public i f11239c;

    /* renamed from: d, reason: collision with root package name */
    public i f11240d;

    /* renamed from: e, reason: collision with root package name */
    public i f11241e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f11242f;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f11243t;

    /* renamed from: u, reason: collision with root package name */
    public Object f11244u;

    /* renamed from: v, reason: collision with root package name */
    public int f11245v;

    public i(boolean z8) {
        this.f11242f = null;
        this.f11243t = z8;
        this.f11241e = this;
        this.f11240d = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.f11242f;
            if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                Object obj3 = this.f11244u;
                if (obj3 == null) {
                    if (entry.getValue() == null) {
                        return true;
                    }
                } else if (obj3.equals(entry.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f11242f;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f11244u;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f11242f;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f11244u;
        return (obj2 != null ? obj2.hashCode() : 0) ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj == null && !this.f11243t) {
            throw new NullPointerException("value == null");
        }
        Object obj2 = this.f11244u;
        this.f11244u = obj;
        return obj2;
    }

    public final String toString() {
        return this.f11242f + "=" + this.f11244u;
    }

    public i(boolean z8, i iVar, Object obj, i iVar2, i iVar3) {
        this.f11237a = iVar;
        this.f11242f = obj;
        this.f11243t = z8;
        this.f11245v = 1;
        this.f11240d = iVar2;
        this.f11241e = iVar3;
        iVar3.f11240d = this;
        iVar2.f11241e = this;
    }
}
