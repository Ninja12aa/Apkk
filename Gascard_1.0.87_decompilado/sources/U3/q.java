package U3;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q extends s {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f4480b;

    public q(Method method) {
        this.f4480b = method;
    }

    @Override // U3.s
    public final boolean a(Object obj, AccessibleObject accessibleObject) {
        try {
            return ((Boolean) this.f4480b.invoke(accessibleObject, obj)).booleanValue();
        } catch (Exception e5) {
            throw new RuntimeException("Failed invoking canAccess", e5);
        }
    }
}
