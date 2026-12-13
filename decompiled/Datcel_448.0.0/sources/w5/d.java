package w5;

import java.util.Date;
import java.util.HashMap;
import u5.InterfaceC1292d;
import u5.f;
import u5.g;
import v5.InterfaceC1394a;

/* loaded from: classes.dex */
public final class d implements InterfaceC1394a {

    /* renamed from: f, reason: collision with root package name */
    public static final b f17314f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f17315g;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f17317a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f17318b;

    /* renamed from: c, reason: collision with root package name */
    public final C1420a f17319c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f17320d;

    /* renamed from: e, reason: collision with root package name */
    public static final C1420a f17313e = new C1420a(0);

    /* renamed from: h, reason: collision with root package name */
    public static final c f17316h = new c();

    /* JADX WARN: Type inference failed for: r0v1, types: [w5.b] */
    /* JADX WARN: Type inference failed for: r0v2, types: [w5.b] */
    static {
        final int i9 = 0;
        f17314f = new f() { // from class: w5.b
            @Override // u5.InterfaceC1289a
            public final void a(Object obj, Object obj2) {
                switch (i9) {
                    case 0:
                        ((g) obj2).c((String) obj);
                        break;
                    default:
                        ((g) obj2).e(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final int i10 = 1;
        f17315g = new f() { // from class: w5.b
            @Override // u5.InterfaceC1289a
            public final void a(Object obj, Object obj2) {
                switch (i10) {
                    case 0:
                        ((g) obj2).c((String) obj);
                        break;
                    default:
                        ((g) obj2).e(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public d() {
        HashMap hashMap = new HashMap();
        this.f17317a = hashMap;
        HashMap hashMap2 = new HashMap();
        this.f17318b = hashMap2;
        this.f17319c = f17313e;
        this.f17320d = false;
        hashMap2.put(String.class, f17314f);
        hashMap.remove(String.class);
        hashMap2.put(Boolean.class, f17315g);
        hashMap.remove(Boolean.class);
        hashMap2.put(Date.class, f17316h);
        hashMap.remove(Date.class);
    }

    public final InterfaceC1394a a(Class cls, InterfaceC1292d interfaceC1292d) {
        this.f17317a.put(cls, interfaceC1292d);
        this.f17318b.remove(cls);
        return this;
    }
}
