package fe;

import java.lang.reflect.Constructor;
import java.util.Date;

/* loaded from: classes3.dex */
class m {

    /* renamed from: a, reason: collision with root package name */
    private final Constructor f27995a;

    public m(Class cls) {
        this(cls, Long.TYPE);
    }

    public Date a(Object... objArr) {
        return (Date) this.f27995a.newInstance(objArr);
    }

    public m(Class cls, Class... clsArr) {
        this.f27995a = cls.getDeclaredConstructor(clsArr);
    }
}
