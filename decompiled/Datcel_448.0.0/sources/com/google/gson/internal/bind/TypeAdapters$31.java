package com.google.gson.internal.bind;

import com.google.gson.l;
import com.google.gson.m;

/* loaded from: classes.dex */
class TypeAdapters$31 implements m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Class f11163a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f11164b;

    public TypeAdapters$31(Class cls, l lVar) {
        this.f11163a = cls;
        this.f11164b = lVar;
    }

    @Override // com.google.gson.m
    public final l create(com.google.gson.a aVar, T5.a aVar2) {
        if (aVar2.f() == this.f11163a) {
            return this.f11164b;
        }
        return null;
    }

    public final String toString() {
        return "Factory[type=" + this.f11163a.getName() + ",adapter=" + this.f11164b + "]";
    }
}
