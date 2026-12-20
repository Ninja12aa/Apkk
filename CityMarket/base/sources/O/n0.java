package O;

import androidx.camera.core.impl.SurfaceConfig;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: SurfaceCombination.java */
/* JADX INFO: loaded from: classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5398a;

    public n0() {
        this.f5398a = new ArrayList();
    }

    public n0(SurfaceConfig... surfaceConfigArr) {
        ArrayList arrayList = new ArrayList();
        this.f5398a = arrayList;
        Collections.addAll(arrayList, surfaceConfigArr);
    }

    public static void b(ArrayList arrayList, int i10, int[] iArr, int i11) {
        if (i11 >= iArr.length) {
            arrayList.add((int[]) iArr.clone());
            return;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = 0;
            while (true) {
                if (i13 >= i11) {
                    iArr[i11] = i12;
                    b(arrayList, i10, iArr, i11 + 1);
                    break;
                } else if (i12 == iArr[i13]) {
                    break;
                } else {
                    i13++;
                }
            }
        }
    }

    public final void a(SurfaceConfig surfaceConfig) {
        this.f5398a.add(surfaceConfig);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007d, code lost:
    
        r11 = androidx.camera.core.impl.StreamUseCase.DEFAULT;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List c(java.util.ArrayList r14) {
        /*
            r13 = this;
            boolean r0 = r14.isEmpty()
            if (r0 == 0) goto Lc
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            return r14
        Lc:
            int r0 = r14.size()
            java.util.ArrayList r1 = r13.f5398a
            int r2 = r1.size()
            r3 = 0
            if (r0 == r2) goto L1a
            return r3
        L1a:
            int r0 = r1.size()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int[] r4 = new int[r0]
            r5 = 0
            b(r2, r0, r4, r5)
            int r0 = r14.size()
            androidx.camera.core.impl.SurfaceConfig[] r0 = new androidx.camera.core.impl.SurfaceConfig[r0]
            java.util.Iterator r2 = r2.iterator()
        L33:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L9f
            java.lang.Object r4 = r2.next()
            int[] r4 = (int[]) r4
            r6 = 1
            r7 = r5
            r8 = r6
        L42:
            int r9 = r1.size()
            if (r7 >= r9) goto L9c
            r9 = r4[r7]
            int r10 = r14.size()
            if (r9 >= r10) goto L99
            java.lang.Object r9 = r1.get(r7)
            androidx.camera.core.impl.SurfaceConfig r9 = (androidx.camera.core.impl.SurfaceConfig) r9
            r10 = r4[r7]
            java.lang.Object r10 = r14.get(r10)
            androidx.camera.core.impl.SurfaceConfig r10 = (androidx.camera.core.impl.SurfaceConfig) r10
            r9.getClass()
            java.lang.String r11 = "other"
            p174kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r11)
            androidx.camera.core.impl.SurfaceConfig$ConfigSize r11 = r10.f13677b
            int r11 = r11.getId()
            androidx.camera.core.impl.SurfaceConfig$ConfigSize r12 = r9.f13677b
            int r12 = r12.getId()
            if (r11 <= r12) goto L76
        L74:
            r9 = r5
            goto L8b
        L76:
            androidx.camera.core.impl.SurfaceConfig$ConfigType r11 = r10.f13676a
            androidx.camera.core.impl.SurfaceConfig$ConfigType r12 = r9.f13676a
            if (r11 == r12) goto L7d
            goto L74
        L7d:
            androidx.camera.core.impl.StreamUseCase r11 = androidx.camera.core.impl.StreamUseCase.DEFAULT
            androidx.camera.core.impl.StreamUseCase r9 = r9.f13678c
            if (r9 == r11) goto L8a
            androidx.camera.core.impl.StreamUseCase r10 = r10.f13678c
            if (r10 == r11) goto L8a
            if (r10 == r9) goto L8a
            goto L74
        L8a:
            r9 = r6
        L8b:
            r8 = r8 & r9
            if (r8 != 0) goto L8f
            goto L9c
        L8f:
            r9 = r4[r7]
            java.lang.Object r10 = r1.get(r7)
            androidx.camera.core.impl.SurfaceConfig r10 = (androidx.camera.core.impl.SurfaceConfig) r10
            r0[r9] = r10
        L99:
            int r7 = r7 + 1
            goto L42
        L9c:
            if (r8 == 0) goto L33
            r5 = r6
        L9f:
            if (r5 == 0) goto La5
            java.util.List r3 = java.util.Arrays.asList(r0)
        La5:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: O.n0.c(java.util.ArrayList):java.util.List");
    }
}
