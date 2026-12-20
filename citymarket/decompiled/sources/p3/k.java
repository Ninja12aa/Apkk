package p3;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    private static final ArrayList f32596a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private static final x3.l f32597b = new x3.l();

    /* JADX WARN: Multi-variable type inference failed */
    public static j a(l lVar, String str, j jVar) {
        Class<?> cls = (jVar == null || !f32596a.contains(jVar.getClass())) ? (Class) f32597b.get(str) : jVar.getClass();
        if (cls == null) {
            return new j(lVar, jVar);
        }
        try {
            return (j) cls.getConstructor(l.class, j.class).newInstance(lVar, jVar);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e10) {
            throw new IllegalArgumentException(String.format("Error creating class '%s' by reflection. Does it have the proper constructor?", cls.getName()), e10);
        }
    }
}
