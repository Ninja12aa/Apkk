package x5;

import G5.i;
import G5.q;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: x5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1907g extends AbstractC1903c implements G5.f {

    /* renamed from: Q, reason: collision with root package name */
    public final int f14086Q;

    public AbstractC1907g(int i6, v5.e eVar) {
        super(eVar);
        this.f14086Q = i6;
    }

    @Override // G5.f
    public final int getArity() {
        return this.f14086Q;
    }

    @Override // x5.AbstractC1901a
    public final String toString() {
        if (this.f14080H == null) {
            q.f1132a.getClass();
            String obj = getClass().getGenericInterfaces()[0].toString();
            if (obj.startsWith("kotlin.jvm.functions.")) {
                obj = obj.substring(21);
            }
            i.e("renderLambdaToString(...)", obj);
            return obj;
        }
        return super.toString();
    }
}
