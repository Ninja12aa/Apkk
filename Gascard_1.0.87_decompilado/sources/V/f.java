package V;

import B.A;
import B.C0032u;
import B.L0;
import B.n0;
import G5.i;
import K.k;
import O2.AbstractC0379w5;
import android.os.Trace;
import androidx.lifecycle.InterfaceC0722u;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import t5.AbstractC1728g;
import t5.p;
import u.C1753m;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: b, reason: collision with root package name */
    public static final f f4553b;

    /* renamed from: a, reason: collision with root package name */
    public final L4.a f4554a;

    /* JADX WARN: Type inference failed for: r1v0, types: [L4.a, java.lang.Object] */
    static {
        e eVar;
        ?? obj = new Object();
        obj.f1918b = new Object();
        obj.f1921e = k.f1612M;
        synchronized (e.f4546f) {
            try {
                if (e.f4547g == null) {
                    e.f4547g = new e();
                }
                eVar = e.f4547g;
            } catch (Throwable th) {
                throw th;
            }
        }
        i.e("getInstance(...)", eVar);
        obj.f1922f = eVar;
        obj.f1924h = new HashMap();
        obj.f1925i = new HashSet();
        f4553b = new f(obj);
    }

    public f(L4.a aVar) {
        this.f4554a = aVar;
    }

    public final b a(InterfaceC0722u interfaceC0722u, C0032u c0032u, L0... l0Arr) {
        int b6;
        i.f("lifecycleOwner", interfaceC0722u);
        L4.a aVar = this.f4554a;
        L0[] l0Arr2 = (L0[]) Arrays.copyOf(l0Arr, l0Arr.length);
        i.f("useCases", l0Arr2);
        Trace.beginSection(AbstractC0379w5.d("CX:bindToLifecycle"));
        try {
            A a6 = (A) aVar.f1923g;
            if (a6 == null) {
                b6 = 0;
            } else {
                C1753m c1753m = a6.f68g;
                if (c1753m != null) {
                    b6 = c1753m.f13316b.b();
                } else {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
            }
            if (b6 != 2) {
                L4.a.b(aVar, 1);
                return L4.a.c(aVar, interfaceC0722u, c0032u, new n0(AbstractC1728g.f(l0Arr2), p.f13078H));
            }
            throw new UnsupportedOperationException("bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first");
        } finally {
            Trace.endSection();
        }
    }
}
