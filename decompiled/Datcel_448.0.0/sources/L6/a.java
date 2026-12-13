package L6;

import K7.e;
import defpackage.f;
import p7.C1078b;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements I7.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4341a;

    public /* synthetic */ a(int i9) {
        this.f4341a = i9;
    }

    @Override // I7.a
    public final Object invoke() {
        switch (this.f4341a) {
            case 0:
                return 33554432;
            case 1:
                return new f(0);
            case 2:
                return Integer.valueOf(e.f4117b.d().nextInt(2147418112) + 65536);
            case 3:
                return new C1078b(1);
            case 4:
                return new f(1);
            case 5:
                return new f(1);
            default:
                return new f(2);
        }
    }
}
