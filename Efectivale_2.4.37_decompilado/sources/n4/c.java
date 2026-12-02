package n4;

import j4.g;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class c extends b {

    /* renamed from: d, reason: collision with root package name */
    private static Class f13938d;

    /* renamed from: b, reason: collision with root package name */
    private final Object f13939b = d();

    /* renamed from: c, reason: collision with root package name */
    private final Field f13940c = c();

    private static Field c() {
        try {
            return AccessibleObject.class.getDeclaredField("override");
        } catch (Exception unused) {
            return null;
        }
    }

    private static Object d() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            f13938d = cls;
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // n4.b
    public void b(AccessibleObject accessibleObject) {
        if (!e(accessibleObject)) {
            try {
                accessibleObject.setAccessible(true);
            } catch (SecurityException e6) {
                throw new g("Gson couldn't modify fields for " + accessibleObject + "\nand sun.misc.Unsafe not found.\nEither write a custom type adapter, or make fields accessible, or include sun.misc.Unsafe.", e6);
            }
        }
    }

    boolean e(AccessibleObject accessibleObject) {
        if (this.f13939b != null && this.f13940c != null) {
            try {
                Long l6 = (Long) f13938d.getMethod("objectFieldOffset", Field.class).invoke(this.f13939b, this.f13940c);
                l6.longValue();
                f13938d.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE).invoke(this.f13939b, accessibleObject, l6, Boolean.TRUE);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
