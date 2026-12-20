package be;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
interface r1 {
    Annotation a();

    Class[] b();

    u1 c();

    Annotation getAnnotation(Class cls);

    Class getDeclaringClass();

    Method getMethod();

    String getName();

    Class getType();

    Class k();
}
