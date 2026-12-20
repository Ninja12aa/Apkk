package N;

import O.q0;
import android.util.ArrayMap;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.InterfaceC1414b0;
import androidx.camera.core.t0;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: NoMetadataImageReader.java */
/* JADX INFO: loaded from: classes.dex */
public class D implements O.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O.S f4712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public I f4713b;

    public D(O.S s10) {
        this.f4712a = s10;
    }

    public final t0 a(InterfaceC1414b0 interfaceC1414b0) {
        q0 q0Var;
        if (interfaceC1414b0 == null) {
            return null;
        }
        if (this.f4713b == null) {
            q0Var = q0.f5404b;
        } else {
            I i10 = this.f4713b;
            Pair pair = new Pair(i10.f4741j, i10.f4742k.get(0));
            q0 q0Var2 = q0.f5404b;
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put((String) pair.first, pair.second);
            q0Var = new q0(arrayMap);
        }
        this.f4713b = null;
        return new t0(interfaceC1414b0, new Size(interfaceC1414b0.getWidth(), interfaceC1414b0.getHeight()), new S.c(new p000a0.i(q0Var, interfaceC1414b0.p0().getTimestamp())));
    }

    @Override // O.S
    public final InterfaceC1414b0 acquireLatestImage() {
        return a(this.f4712a.acquireLatestImage());
    }

    @Override // O.S
    public final int b() {
        return this.f4712a.b();
    }

    @Override // O.S
    public final int c() {
        return this.f4712a.c();
    }

    @Override // O.S
    public final void close() {
        this.f4712a.close();
    }

    @Override // O.S
    public final void d() {
        this.f4712a.d();
    }

    @Override // O.S
    public final void e(O.S.a aVar, Executor executor) {
        this.f4712a.e(new Cc.a(1, this, aVar), executor);
    }

    @Override // O.S
    public final InterfaceC1414b0 f() {
        return a(this.f4712a.f());
    }

    @Override // O.S
    public final int getHeight() {
        return this.f4712a.getHeight();
    }

    @Override // O.S
    public final Surface getSurface() {
        return this.f4712a.getSurface();
    }

    @Override // O.S
    public final int getWidth() {
        return this.f4712a.getWidth();
    }
}
