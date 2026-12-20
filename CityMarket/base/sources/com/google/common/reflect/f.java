package com.google.common.reflect;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: TypeToken.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends a.C0239a<Object> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TypeToken f20971c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(TypeToken typeToken, Method method) {
        super(method);
        this.f20971c = typeToken;
    }

    @Override // com.google.common.reflect.a
    public final TypeToken<Object> a() {
        return this.f20971c;
    }

    @Override // com.google.common.reflect.a
    public final String toString() {
        String strValueOf = String.valueOf(this.f20971c);
        String string = this.f20962b.toString();
        return androidx.camera.camera2.pipe.internal.j.k(p183l7.i.e(strValueOf.length() + 1, string), strValueOf, ".", string);
    }
}
