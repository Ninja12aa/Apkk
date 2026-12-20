package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.camera2.impl.C1302a;
import androidx.camera.core.F;
import java.util.List;

/* JADX INFO: compiled from: AttachedSurfaceInfo.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public abstract List<UseCaseConfigFactory.CaptureType> a();

    public abstract int b();

    public abstract F c();

    public abstract int d();

    public abstract Config e();

    public abstract int f();

    public abstract Size g();

    public abstract SurfaceConfig h();

    public abstract Range<Integer> i();

    public abstract boolean j();

    public final u k(C1302a c1302a) {
        f.b bVarA = u.a(g());
        bVarA.f13720d = Integer.valueOf(f());
        Range<Integer> rangeI = i();
        if (rangeI == null) {
            throw new NullPointerException("Null expectedFrameRateRange");
        }
        bVarA.f13721e = rangeI;
        F fC = c();
        if (fC == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        bVarA.f13719c = fC;
        bVarA.f13722f = c1302a;
        return bVarA.a();
    }
}
