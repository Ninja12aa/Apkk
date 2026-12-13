package V7;

import Q7.B0;
import z7.InterfaceC1575i;

/* loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.l implements I7.p {

    /* renamed from: b, reason: collision with root package name */
    public static final x f7157b = new x(2, 0);

    /* renamed from: c, reason: collision with root package name */
    public static final x f7158c = new x(2, 1);

    /* renamed from: d, reason: collision with root package name */
    public static final x f7159d = new x(2, 2);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7160a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x(int i9, int i10) {
        super(i9);
        this.f7160a = i10;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f7160a) {
            case 0:
                InterfaceC1575i interfaceC1575i = (InterfaceC1575i) obj2;
                if (!(interfaceC1575i instanceof B0)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int intValue = num != null ? num.intValue() : 1;
                return intValue == 0 ? interfaceC1575i : Integer.valueOf(intValue + 1);
            case 1:
                B0 b02 = (B0) obj;
                InterfaceC1575i interfaceC1575i2 = (InterfaceC1575i) obj2;
                if (b02 != null) {
                    return b02;
                }
                if (interfaceC1575i2 instanceof B0) {
                    return (B0) interfaceC1575i2;
                }
                return null;
            default:
                return (z) obj;
        }
    }
}
