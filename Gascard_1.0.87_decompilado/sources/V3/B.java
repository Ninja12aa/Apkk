package V3;

import a4.C0673b;
import a4.C0675d;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class B extends S3.D {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4565a;

    public /* synthetic */ B(int i6) {
        this.f4565a = i6;
    }

    @Override // S3.D
    public final Object a(C0673b c0673b) {
        switch (this.f4565a) {
            case 0:
                return new AtomicBoolean(c0673b.H());
            default:
                try {
                    return new AtomicInteger(c0673b.nextInt());
                } catch (NumberFormatException e5) {
                    throw new RuntimeException(e5);
                }
        }
    }

    @Override // S3.D
    public final void b(C0675d c0675d, Object obj) {
        switch (this.f4565a) {
            case 0:
                c0675d.Q(((AtomicBoolean) obj).get());
                return;
            default:
                c0675d.H(((AtomicInteger) obj).get());
                return;
        }
    }
}
