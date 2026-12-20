package androidx.fragment.app;

import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: androidx.fragment.app.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class C1477n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p080f0.h<ClassLoader, p080f0.h<String, Class<?>>> f15112a = new p080f0.h<>();

    @NonNull
    public static Class<?> b(@NonNull ClassLoader classLoader, @NonNull String str) throws ClassNotFoundException {
        p080f0.h<ClassLoader, p080f0.h<String, Class<?>>> hVar = f15112a;
        p080f0.h<String, Class<?>> hVar2 = hVar.get(classLoader);
        if (hVar2 == null) {
            hVar2 = new p080f0.h<>();
            hVar.put(classLoader, hVar2);
        }
        Class<?> cls = hVar2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        hVar2.put(str, cls2);
        return cls2;
    }

    @NonNull
    public static Class<? extends ComponentCallbacksC1470g> c(@NonNull ClassLoader classLoader, @NonNull String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e10) {
            throw new ComponentCallbacksC1470g.l(android.support.v4.media.session.c.k("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e10);
        } catch (ClassNotFoundException e11) {
            throw new ComponentCallbacksC1470g.l(android.support.v4.media.session.c.k("Unable to instantiate fragment ", str, ": make sure class name exists"), e11);
        }
    }

    @NonNull
    public ComponentCallbacksC1470g a(@NonNull ClassLoader classLoader, @NonNull String str) {
        try {
            return c(classLoader, str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e10) {
            throw new ComponentCallbacksC1470g.l(android.support.v4.media.session.c.k("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e10);
        } catch (InstantiationException e11) {
            throw new ComponentCallbacksC1470g.l(android.support.v4.media.session.c.k("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e11);
        } catch (NoSuchMethodException e12) {
            throw new ComponentCallbacksC1470g.l(android.support.v4.media.session.c.k("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e12);
        } catch (InvocationTargetException e13) {
            throw new ComponentCallbacksC1470g.l(android.support.v4.media.session.c.k("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e13);
        }
    }
}
