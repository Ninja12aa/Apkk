package B;

import c0.C0708A;
import c0.C0711D;
import c0.C0715d;
import e0.C1279b;
import java.util.List;
import q.InterfaceC1685a;

/* loaded from: classes.dex */
public final /* synthetic */ class Z implements InterfaceC1685a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f177a;

    public /* synthetic */ Z(int i5) {
        this.f177a = i5;
    }

    @Override // q.InterfaceC1685a
    public final Object apply(Object obj) {
        switch (this.f177a) {
            case 0:
                C0005a0 c0005a0 = C0013e0.f198z;
                return null;
            case 1:
                try {
                    return C1279b.b(C0711D.D((C0715d) obj), null);
                } catch (C0708A e6) {
                    B5.a.i("VideoEncoderInfoImpl", "Unable to find a VideoEncoderInfoImpl", e6);
                    return null;
                }
            case 2:
                return Boolean.TRUE;
            case 3:
                return null;
            case 4:
                return Boolean.valueOf(((List) obj).contains(Boolean.TRUE));
            case 5:
                int i5 = u.Q.f11903g;
                return Boolean.FALSE;
            case 6:
                int i6 = u.T.f11912h;
                return Boolean.FALSE;
            default:
                return null;
        }
    }
}
