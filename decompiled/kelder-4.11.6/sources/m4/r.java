package m4;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class r extends ObjectInputStream {

    /* renamed from: S, reason: collision with root package name */
    public int f10995S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ ArrayList f10996T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(q qVar, ArrayList arrayList) {
        super(qVar);
        this.f10996T = arrayList;
        this.f10995S = 0;
        enableResolveObject(true);
    }

    @Override // java.io.ObjectInputStream
    public final Class resolveClass(ObjectStreamClass objectStreamClass) {
        Class<?> resolveClass = super.resolveClass(objectStreamClass);
        if (resolveClass.isArray() || resolveClass.equals(String.class) || Number.class.isAssignableFrom(resolveClass) || this.f10996T.contains(resolveClass)) {
            return resolveClass;
        }
        throw new SecurityException("deserialize unauthorized " + resolveClass);
    }

    @Override // java.io.ObjectInputStream
    public final Object resolveObject(Object obj) {
        int i5 = this.f10995S;
        this.f10995S = i5 + 1;
        if (i5 <= Long.MAX_VALUE) {
            return super.resolveObject(obj);
        }
        throw new SecurityException("too many objects from stream. Limit is 9223372036854775807");
    }
}
