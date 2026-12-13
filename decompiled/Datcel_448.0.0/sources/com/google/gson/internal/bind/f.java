package com.google.gson.internal.bind;

import B2.v;
import com.google.gson.l;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f11187a;

    /* renamed from: b, reason: collision with root package name */
    public final Field f11188b;

    /* renamed from: c, reason: collision with root package name */
    public final String f11189c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f11190d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f11191e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Method f11192f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f11193g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l f11194h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.google.gson.a f11195i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ T5.a f11196j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f11197k;
    public final /* synthetic */ boolean l;

    public f(String str, Field field, boolean z8, boolean z9, Method method, boolean z10, l lVar, com.google.gson.a aVar, T5.a aVar2, boolean z11, boolean z12) {
        this.f11192f = method;
        this.f11193g = z10;
        this.f11194h = lVar;
        this.f11195i = aVar;
        this.f11196j = aVar2;
        this.f11197k = z11;
        this.l = z12;
        this.f11187a = str;
        this.f11188b = field;
        this.f11189c = field.getName();
        this.f11190d = z8;
        this.f11191e = z9;
    }

    public final void a(U5.c cVar, Object obj) {
        Object obj2;
        if (this.f11190d) {
            Field field = this.f11188b;
            Method method = this.f11192f;
            if (method != null) {
                try {
                    obj2 = method.invoke(obj, new Object[0]);
                } catch (InvocationTargetException e9) {
                    throw new com.google.gson.f(v.k("Accessor ", S5.c.d(method, false), " threw exception"), e9.getCause());
                }
            } else {
                obj2 = field.get(obj);
            }
            if (obj2 == obj) {
                return;
            }
            cVar.g(this.f11187a);
            boolean z8 = this.f11193g;
            l lVar = this.f11194h;
            if (!z8) {
                lVar = new TypeAdapterRuntimeTypeWrapper(this.f11195i, lVar, this.f11196j.g());
            }
            lVar.c(cVar, obj2);
        }
    }
}
