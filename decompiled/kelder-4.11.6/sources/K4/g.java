package K4;

import I4.k;
import I4.l;

/* loaded from: classes.dex */
public abstract class g extends a {
    public g(I4.f fVar) {
        super(fVar);
        if (fVar != null && fVar.getContext() != l.f2130S) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // I4.f
    public final k getContext() {
        return l.f2130S;
    }
}
