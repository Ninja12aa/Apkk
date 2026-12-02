package T;

import H.AbstractC0068c0;
import H.C;
import java.util.UUID;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k extends AbstractC0068c0 {

    /* renamed from: b, reason: collision with root package name */
    public final String f4201b;

    /* renamed from: c, reason: collision with root package name */
    public int f4202c;

    public k(C c6) {
        super(c6);
        this.f4201b = "virtual-" + c6.d() + "-" + UUID.randomUUID().toString();
    }

    @Override // H.AbstractC0068c0, H.C
    public final int b() {
        return f(0);
    }

    @Override // H.AbstractC0068c0, H.C
    public final String d() {
        return this.f4201b;
    }

    @Override // H.AbstractC0068c0, H.C
    public final int f(int i6) {
        return I.i.i(this.f1278a.f(i6) - this.f4202c);
    }
}
