package n4;

import j4.g;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class c extends b {

    /* renamed from: d, reason: collision with root package name */
    private static Class f13935d;

    /* renamed from: b, reason: collision with root package name */
    private final Object f13936b = d();

    /* renamed from: c, reason: collision with root package name */
    private final Field f13937c = c();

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
            f13935d = cls;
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
        if (this.f13936b != null && this.f13937c != null) {
            try {
                Long l6 = (Long) f13935d.getMethod("objectFieldOffset", Field.class).invoke(this.f13936b, this.f13937c);
                l6.longValue();
                f13935d.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE).invoke(this.f13936b, accessibleObject, l6, Boolean.TRUE);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
