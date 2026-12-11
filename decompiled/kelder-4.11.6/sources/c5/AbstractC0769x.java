package c5;

/* renamed from: c5.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0769x {

    /* renamed from: a, reason: collision with root package name */
    public static final InterfaceC0771z f6651a;

    static {
        String str;
        InterfaceC0771z interfaceC0771z;
        int i5 = h5.u.f9953a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            j5.e eVar = E.f6563a;
            d5.d dVar = h5.o.f9947a;
            d5.d dVar2 = dVar.f8456W;
            interfaceC0771z = dVar;
            if (dVar == null) {
                interfaceC0771z = RunnableC0768w.f6649b0;
            }
        } else {
            interfaceC0771z = RunnableC0768w.f6649b0;
        }
        f6651a = interfaceC0771z;
    }
}
