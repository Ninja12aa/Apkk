package com.google.common.reflect;

import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: Invokable.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<T, R> implements AnnotatedElement, Member {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AccessibleObject f20961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Member f20962b;

    /* JADX INFO: renamed from: com.google.common.reflect.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Invokable.java */
    public static class C0239a<T> extends a<T, Object> {
        public C0239a(Method method) {
            super(method);
        }
    }

    public <M extends AccessibleObject & Member> a(M m10) {
        m10.getClass();
        this.f20961a = m10;
        this.f20962b = m10;
    }

    public TypeToken<T> a() {
        return new TypeToken.a(this.f20962b.getDeclaringClass());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return a().equals(aVar.a()) && this.f20962b.equals(aVar.f20962b);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final <A extends Annotation> A getAnnotation(Class<A> cls) {
        return (A) this.f20961a.getAnnotation(cls);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation[] getAnnotations() {
        return this.f20961a.getAnnotations();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation[] getDeclaredAnnotations() {
        return this.f20961a.getDeclaredAnnotations();
    }

    @Override // java.lang.reflect.Member
    public final Class<? super T> getDeclaringClass() {
        return (Class<? super T>) this.f20962b.getDeclaringClass();
    }

    @Override // java.lang.reflect.Member
    public final int getModifiers() {
        return this.f20962b.getModifiers();
    }

    @Override // java.lang.reflect.Member
    public final String getName() {
        return this.f20962b.getName();
    }

    public final int hashCode() {
        return this.f20962b.hashCode();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final boolean isAnnotationPresent(Class<? extends Annotation> cls) {
        return this.f20961a.isAnnotationPresent(cls);
    }

    @Override // java.lang.reflect.Member
    public final boolean isSynthetic() {
        return this.f20962b.isSynthetic();
    }

    public String toString() {
        return this.f20962b.toString();
    }
}
