package be;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;

/* loaded from: classes3.dex */
class z0 {

    /* renamed from: a, reason: collision with root package name */
    private final Annotation[] f5668a;

    /* renamed from: b, reason: collision with root package name */
    private final Field f5669b;

    /* renamed from: c, reason: collision with root package name */
    private final String f5670c;

    public z0(Field field) {
        this.f5668a = field.getDeclaredAnnotations();
        this.f5670c = field.getName();
        this.f5669b = field;
    }

    public Annotation[] a() {
        return this.f5668a;
    }

    public Field b() {
        return this.f5669b;
    }
}
