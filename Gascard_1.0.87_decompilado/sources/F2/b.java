package F2;

import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.Field;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b extends H2.c implements a {

    /* renamed from: f, reason: collision with root package name */
    public final Object f972f;

    public b(Object obj) {
        super("com.google.android.gms.dynamic.IObjectWrapper", 2);
        this.f972f = obj;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [H2.a, F2.a] */
    public static a r(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
        if (queryLocalInterface instanceof a) {
            return (a) queryLocalInterface;
        }
        return new H2.a(iBinder, "com.google.android.gms.dynamic.IObjectWrapper", 2);
    }

    public static Object s(a aVar) {
        if (aVar instanceof b) {
            return ((b) aVar).f972f;
        }
        IBinder asBinder = aVar.asBinder();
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
            v.g(field);
            if (!field.isAccessible()) {
                field.setAccessible(true);
                try {
                    return field.get(asBinder);
                } catch (IllegalAccessException e5) {
                    throw new IllegalArgumentException("Could not access the field in remoteBinder.", e5);
                } catch (NullPointerException e6) {
                    throw new IllegalArgumentException("Binder object is null.", e6);
                }
            }
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        int length = declaredFields.length;
        StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 53);
        sb.append("Unexpected number of IObjectWrapper declared fields: ");
        sb.append(length);
        throw new IllegalArgumentException(sb.toString());
    }
}
