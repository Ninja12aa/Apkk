package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.FunctionBase;
import s5.q;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class h extends g implements FunctionBase, SuspendFunction {

    /* renamed from: b, reason: collision with root package name */
    private final int f13346b;

    public h(int i6, Continuation continuation) {
        super(continuation);
        this.f13346b = i6;
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return this.f13346b;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public String toString() {
        if (getCompletion() == null) {
            String d6 = q.d(this);
            s5.h.e(d6, "renderLambdaToString(...)");
            return d6;
        }
        return super.toString();
    }
}
