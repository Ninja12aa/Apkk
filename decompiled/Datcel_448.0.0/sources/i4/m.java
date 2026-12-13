package i4;

import android.graphics.Canvas;
import android.graphics.Matrix;
import h4.C0782a;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class m extends s {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f12530c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Matrix f12531d;

    public m(ArrayList arrayList, Matrix matrix) {
        this.f12530c = arrayList;
        this.f12531d = matrix;
    }

    @Override // i4.s
    public final void a(Matrix matrix, C0782a c0782a, int i9, Canvas canvas) {
        Iterator it = this.f12530c.iterator();
        while (it.hasNext()) {
            ((s) it.next()).a(this.f12531d, c0782a, i9, canvas);
        }
    }
}
