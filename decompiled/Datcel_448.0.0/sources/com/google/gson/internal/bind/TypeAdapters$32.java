package com.google.gson.internal.bind;

import com.google.gson.l;
import com.google.gson.m;

/* loaded from: classes.dex */
class TypeAdapters$32 implements m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Class f11165a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Class f11166b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f11167c;

    public TypeAdapters$32(Class cls, Class cls2, l lVar) {
        this.f11165a = cls;
        this.f11166b = cls2;
        this.f11167c = lVar;
    }

    @Override // com.google.gson.m
    public final l create(com.google.gson.a aVar, T5.a aVar2) {
        Class f9 = aVar2.f();
        if (f9 == this.f11165a || f9 == this.f11166b) {
            return this.f11167c;
        }
        return null;
    }

    public final String toString() {
        return "Factory[type=" + this.f11166b.getName() + "+" + this.f11165a.getName() + ",adapter=" + this.f11167c + "]";
    }
}
