package be;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
class s1 {

    /* renamed from: a, reason: collision with root package name */
    private final a f5622a;

    public s1(d0 d0Var, l3 l3Var) {
        this.f5622a = new a(d0Var, l3Var);
    }

    private Annotation a(Method method) {
        Class[] b10 = b(method);
        Class j10 = j(method);
        if (j10 != null) {
            return this.f5622a.c(j10, b10);
        }
        return null;
    }

    private Class[] b(Method method) {
        u1 e10 = e(method);
        if (e10 == u1.SET) {
            return r2.i(method, 0);
        }
        if (e10 == u1.GET || e10 == u1.IS) {
            return r2.l(method);
        }
        return null;
    }

    private u1 e(Method method) {
        String name = method.getName();
        return name.startsWith("get") ? u1.GET : name.startsWith("is") ? u1.IS : name.startsWith("set") ? u1.SET : u1.NONE;
    }

    private q1 f(Method method, Annotation annotation) {
        u1 e10 = e(method);
        if (e10 != u1.GET && e10 != u1.IS) {
            if (e10 == u1.SET) {
                return l(method, e10);
            }
            throw new p1("Annotation %s must mark a set or get method", annotation);
        }
        return h(method, e10);
    }

    private Class g(Method method) {
        if (method.getParameterTypes().length == 1) {
            return method.getParameterTypes()[0];
        }
        return null;
    }

    private q1 h(Method method, u1 u1Var) {
        Class<?>[] parameterTypes = method.getParameterTypes();
        String name = method.getName();
        if (parameterTypes.length != 0) {
            throw new p1("Get method %s is not a valid property", method);
        }
        String k10 = k(name, u1Var);
        if (k10 != null) {
            return new q1(method, u1Var, k10);
        }
        throw new p1("Could not get name for %s", method);
    }

    private Class i(Method method) {
        if (method.getParameterTypes().length == 0) {
            return method.getReturnType();
        }
        return null;
    }

    private String k(String str, u1 u1Var) {
        int a10 = u1Var.a();
        int length = str.length();
        if (length > a10) {
            str = str.substring(a10, length);
        }
        return r2.g(str);
    }

    private q1 l(Method method, u1 u1Var) {
        Class<?>[] parameterTypes = method.getParameterTypes();
        String name = method.getName();
        if (parameterTypes.length != 1) {
            throw new p1("Set method %s is not a valid property", method);
        }
        String k10 = k(name, u1Var);
        if (k10 != null) {
            return new q1(method, u1Var, k10);
        }
        throw new p1("Could not get name for %s", method);
    }

    public r1 c(Method method, Annotation annotation, Annotation[] annotationArr) {
        q1 f10 = f(method, annotation);
        return f10.c() == u1.SET ? new d3(f10, annotation, annotationArr) : new c1(f10, annotation, annotationArr);
    }

    public r1 d(Method method, Annotation[] annotationArr) {
        Annotation a10 = a(method);
        if (a10 != null) {
            return c(method, a10, annotationArr);
        }
        return null;
    }

    public Class j(Method method) {
        u1 e10 = e(method);
        if (e10 == u1.SET) {
            return g(method);
        }
        if (e10 == u1.GET || e10 == u1.IS) {
            return i(method);
        }
        return null;
    }
}
