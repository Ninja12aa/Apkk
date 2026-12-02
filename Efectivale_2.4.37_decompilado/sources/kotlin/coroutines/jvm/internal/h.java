package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.FunctionBase;
import s5.q;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class h extends g implements FunctionBase, SuspendFunction {

    /* renamed from: b, reason: collision with root package name */
    private final int f13349b;

    public h(int i6, Continuation continuation) {
        super(continuation);
        this.f13349b = i6;
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return this.f13349b;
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
