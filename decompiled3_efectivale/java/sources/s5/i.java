package s5;

import java.io.Serializable;
import kotlin.jvm.internal.FunctionBase;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class i implements FunctionBase, Serializable {
    private final int arity;

    public i(int i6) {
        this.arity = i6;
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return this.arity;
    }

    @NotNull
    public String toString() {
        String e6 = q.e(this);
        h.e(e6, "renderLambdaToString(...)");
        return e6;
    }
}
