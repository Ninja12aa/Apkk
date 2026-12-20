package com.google.common.util.concurrent;

import com.google.common.collect.C2384h;
import com.google.common.collect.Iterators;
import com.google.common.collect.Q;
import com.google.common.collect.a0;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: FuturesGetChecked.java */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f21084a;

    /* JADX INFO: compiled from: FuturesGetChecked.java */
    public class a implements com.google.common.base.g<Constructor<?>, Boolean> {
        @Override // com.google.common.base.g
        public final Boolean apply(Constructor<?> constructor) {
            return Boolean.valueOf(Arrays.asList(constructor.getParameterTypes()).contains(String.class));
        }
    }

    static {
        Q q10 = Q.f20773a;
        a aVar = new a();
        q10.getClass();
        f21084a = new a0(new C2384h(aVar, q10));
    }

    private u() {
    }

    public static void a(Class cls, Exception exc) {
        List list;
        ArrayList<Constructor> arrayList;
        Object objNewInstance;
        List listAsList = Arrays.asList(cls.getConstructors());
        a0 a0Var = f21084a;
        a0Var.getClass();
        if (listAsList instanceof Collection) {
            list = listAsList;
        } else {
            Iterator it = listAsList.iterator();
            ArrayList arrayList2 = new ArrayList();
            Iterators.a(arrayList2, it);
            list = arrayList2;
        }
        Object[] array = list.toArray();
        Arrays.sort(array, a0Var);
        List listAsList2 = Arrays.asList(array);
        listAsList2.getClass();
        if (listAsList2 instanceof Collection) {
            arrayList = new ArrayList(listAsList2);
        } else {
            Iterator it2 = listAsList2.iterator();
            arrayList = new ArrayList();
            Iterators.a(arrayList, it2);
        }
        for (Constructor constructor : arrayList) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            Object[] objArr = new Object[parameterTypes.length];
            int i10 = 0;
            while (true) {
                objNewInstance = null;
                if (i10 < parameterTypes.length) {
                    Class<?> cls2 = parameterTypes[i10];
                    if (cls2.equals(String.class)) {
                        objArr[i10] = exc.toString();
                    } else if (!cls2.equals(Throwable.class)) {
                        break;
                    } else {
                        objArr[i10] = exc;
                    }
                    i10++;
                } else {
                    try {
                        objNewInstance = constructor.newInstance(objArr);
                        break;
                    } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException unused) {
                    }
                }
            }
            Exception exc2 = (Exception) objNewInstance;
            if (exc2 != null) {
                if (exc2.getCause() == null) {
                    exc2.initCause(exc);
                    return;
                }
                return;
            }
        }
        String strValueOf = String.valueOf(cls);
        throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.k(strValueOf.length() + 82, "No appropriate constructor for exception of type ", strValueOf, " in response to chained exception"), exc);
    }
}
