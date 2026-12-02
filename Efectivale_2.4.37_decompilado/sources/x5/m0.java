package x5;

import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Incomplete;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
