package x5;

import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Incomplete;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class m0 extends n implements DisposableHandle, Incomplete {
    public final n0 a() {
        s5.h.v("job");
        return null;
    }

    @Override // kotlinx.coroutines.DisposableHandle
    public void dispose() {
        a();
        throw null;
    }

    @Override // kotlinx.coroutines.internal.f
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(v.a(this));
        sb.append('@');
        sb.append(v.b(this));
        sb.append("[job@");
        a();
        sb.append(v.b(null));
        sb.append(']');
        return sb.toString();
    }
}
