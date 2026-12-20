package be;

import java.lang.reflect.Modifier;

/* loaded from: classes3.dex */
abstract class x0 {

    /* renamed from: a, reason: collision with root package name */
    protected w f5655a;

    /* renamed from: b, reason: collision with root package name */
    protected l3 f5656b;

    /* renamed from: c, reason: collision with root package name */
    protected Class f5657c;

    /* renamed from: d, reason: collision with root package name */
    protected de.f f5658d;

    protected x0(w wVar, de.f fVar) {
        this(wVar, fVar, null);
    }

    public static boolean d(Class cls, Class cls2) {
        if (cls.isArray()) {
            cls = cls.getComponentType();
        }
        return cls.isAssignableFrom(cls2);
    }

    public static boolean e(Class cls) {
        if (Modifier.isAbstract(cls.getModifiers())) {
            return false;
        }
        return !Modifier.isInterface(r1);
    }

    public de.g a(ee.m mVar) {
        de.g h10 = this.f5655a.h(this.f5658d, mVar);
        if (h10 != null && this.f5657c != null) {
            if (!d(this.f5657c, h10.getType())) {
                return new e2(h10, this.f5657c);
            }
        }
        return h10;
    }

    protected de.g b(ee.m mVar) {
        de.g a10 = a(mVar);
        if (a10 != null) {
            ee.x position = mVar.getPosition();
            Class type = a10.getType();
            if (!d(c(), type)) {
                throw new f1("Incompatible %s for %s at %s", type, this.f5658d, position);
            }
        }
        return a10;
    }

    public Class c() {
        Class cls = this.f5657c;
        return cls != null ? cls : this.f5658d.getType();
    }

    protected x0(w wVar, de.f fVar, Class cls) {
        this.f5656b = wVar.c();
        this.f5657c = cls;
        this.f5655a = wVar;
        this.f5658d = fVar;
    }
}
