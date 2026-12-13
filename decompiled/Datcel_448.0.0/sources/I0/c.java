package I0;

import java.util.ArrayList;
import org.apache.tika.utils.StringUtils;
import p7.C1073K;
import v0.AbstractC1341D;
import v0.C1371n;
import v0.C1372o;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f3023c = {8, 13, 11, 2, 0, 1, 7};

    /* renamed from: a, reason: collision with root package name */
    public C1073K f3024a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3025b;

    public static void a(int i9, ArrayList arrayList) {
        if (D3.c.N(i9, 0, 7, f3023c) == -1 || arrayList.contains(Integer.valueOf(i9))) {
            return;
        }
        arrayList.add(Integer.valueOf(i9));
    }

    public final C1372o b(C1372o c1372o) {
        if (!this.f3025b || !this.f3024a.e(c1372o)) {
            return c1372o;
        }
        C1371n a2 = c1372o.a();
        a2.m = AbstractC1341D.n("application/x-media3-cues");
        a2.f16916K = this.f3024a.c(c1372o);
        StringBuilder sb = new StringBuilder();
        sb.append(c1372o.f16970n);
        String str = c1372o.f16969k;
        sb.append(str != null ? StringUtils.SPACE.concat(str) : StringUtils.EMPTY);
        a2.f16929j = sb.toString();
        a2.f16935r = Long.MAX_VALUE;
        return new C1372o(a2);
    }
}
