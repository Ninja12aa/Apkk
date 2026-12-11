package C0;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class V implements InterfaceC0040b {

    /* renamed from: a, reason: collision with root package name */
    public final File f587a;

    /* renamed from: b, reason: collision with root package name */
    public final u0 f588b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f589c;

    public V(File file, u0 serializer) {
        kotlin.jvm.internal.l.f(serializer, "serializer");
        this.f587a = file;
        this.f588b = serializer;
        this.f589c = new AtomicBoolean(false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(1:(1:(5:11|12|13|14|15)(2:25|26))(3:27|28|29))(2:40|(6:44|45|46|47|(1:49)|50)(2:42|43))|30|31))|69|6|7|(0)(0)|30|31|(3:(1:21)|(1:36)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0070, code lost:
    
        r7 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [C0.V] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(C0.V r7, K4.c r8) {
        /*
            Method dump skipped, instructions count: 185
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.V.a(C0.V, K4.c):java.lang.Object");
    }

    @Override // C0.InterfaceC0040b
    public final void close() {
        this.f589c.set(true);
    }
}
