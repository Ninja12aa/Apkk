package A5;

import android.os.IBinder;
import androidx.annotation.NonNull;
import java.lang.reflect.Field;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class c<T> extends b.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f127e;

    private c(Object obj) {
        this.f127e = obj;
    }

    @NonNull
    public static <T> T T3(@NonNull b bVar) {
        if (bVar instanceof c) {
            return (T) ((c) bVar).f127e;
        }
        IBinder iBinderAsBinder = bVar.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i10 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i10++;
                field = field2;
            }
        }
        if (i10 != 1) {
            int length = declaredFields.length;
            throw new IllegalArgumentException(p183l7.h.i(new StringBuilder(String.valueOf(length).length() + 53), "Unexpected number of IObjectWrapper declared fields: ", length));
        }
        C3247p.h(field);
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return (T) field.get(iBinderAsBinder);
        } catch (IllegalAccessException e10) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e10);
        } catch (NullPointerException e11) {
            throw new IllegalArgumentException("Binder object is null.", e11);
        }
    }

    @NonNull
    public static c U3(@NonNull Object obj) {
        return new c(obj);
    }
}
