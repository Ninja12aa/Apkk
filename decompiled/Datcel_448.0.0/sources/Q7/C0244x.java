package Q7;

import z7.InterfaceC1575i;

/* renamed from: Q7.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0244x extends kotlin.jvm.internal.l implements I7.p {

    /* renamed from: b, reason: collision with root package name */
    public static final C0244x f5618b = new C0244x(2, 0);

    /* renamed from: c, reason: collision with root package name */
    public static final C0244x f5619c = new C0244x(2, 1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5620a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0244x(int i9, int i10) {
        super(i9);
        this.f5620a = i10;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f5620a) {
            case 0:
                return ((z7.k) obj).plus((InterfaceC1575i) obj2);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            default:
                return ((z7.k) obj).plus((InterfaceC1575i) obj2);
        }
    }
}
