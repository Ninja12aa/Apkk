package be;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/* loaded from: classes3.dex */
class y0 implements t {

    /* renamed from: a, reason: collision with root package name */
    private final ge.a f5659a = new ge.b();

    /* renamed from: b, reason: collision with root package name */
    private final Annotation[] f5660b;

    /* renamed from: c, reason: collision with root package name */
    private final Annotation f5661c;

    /* renamed from: d, reason: collision with root package name */
    private final Field f5662d;

    /* renamed from: e, reason: collision with root package name */
    private final String f5663e;

    /* renamed from: f, reason: collision with root package name */
    private final int f5664f;

    public y0(Field field, Annotation annotation, Annotation[] annotationArr) {
        this.f5664f = field.getModifiers();
        this.f5663e = field.getName();
        this.f5661c = annotation;
        this.f5662d = field;
        this.f5660b = annotationArr;
    }

    private Annotation c(Class cls) {
        if (this.f5659a.isEmpty()) {
            for (Annotation annotation : this.f5660b) {
                this.f5659a.b(annotation.annotationType(), annotation);
            }
        }
        return (Annotation) this.f5659a.a(cls);
    }

    @Override // be.t
    public Annotation a() {
        return this.f5661c;
    }

    @Override // be.t
    public void b(Object obj, Object obj2) {
        if (d()) {
            return;
        }
        this.f5662d.set(obj, obj2);
    }

    public boolean d() {
        return Modifier.isFinal(this.f5664f);
    }

    public boolean e() {
        return Modifier.isStatic(this.f5664f);
    }

    @Override // be.t
    public Object get(Object obj) {
        return this.f5662d.get(obj);
    }

    @Override // de.f
    public Annotation getAnnotation(Class cls) {
        return cls == this.f5661c.annotationType() ? this.f5661c : c(cls);
    }

    @Override // be.t
    public Class getDeclaringClass() {
        return this.f5662d.getDeclaringClass();
    }

    @Override // be.t
    public String getName() {
        return this.f5663e;
    }

    @Override // de.f
    public Class getType() {
        return this.f5662d.getType();
    }

    @Override // be.t
    public boolean isReadOnly() {
        return !e() && d();
    }

    public String toString() {
        return String.format("field '%s' %s", getName(), this.f5662d.toString());
    }
}
