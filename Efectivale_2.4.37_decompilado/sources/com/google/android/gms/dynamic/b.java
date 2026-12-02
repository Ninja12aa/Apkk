package com.google.android.gms.dynamic;

import android.os.IBinder;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b extends IObjectWrapper.a {

    /* renamed from: b, reason: collision with root package name */
    private final Object f7603b;

    private b(Object obj) {
        this.f7603b = obj;
    }

    public static Object E0(IObjectWrapper iObjectWrapper) {
        if (iObjectWrapper instanceof b) {
            return ((b) iObjectWrapper).f7603b;
        }
        IBinder asBinder = iObjectWrapper.asBinder();
        Field[] declaredFields = asBinder.getClass().getDeclaredFields();
        Field field = null;
        int i6 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i6++;
                field = field2;
            }
        }
        if (i6 == 1) {
            t1.e.m(field);
            if (!field.isAccessible()) {
                field.setAccessible(true);
                try {
                    return field.get(asBinder);
                } catch (IllegalAccessException e6) {
                    throw new IllegalArgumentException("Could not access the field in remoteBinder.", e6);
                } catch (NullPointerException e7) {
                    throw new IllegalArgumentException("Binder object is null.", e7);
                }
            }
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        throw new IllegalArgumentException("Unexpected number of IObjectWrapper declared fields: " + declaredFields.length);
    }

    public static IObjectWrapper F0(Object obj) {
        return new b(obj);
    }
}
