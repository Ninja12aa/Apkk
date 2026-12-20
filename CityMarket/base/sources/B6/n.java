package B6;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ShapePath.java */
/* JADX INFO: loaded from: classes.dex */
public class n extends o.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Matrix f459d;

    public n(o oVar, List list, Matrix matrix) {
        this.f458c = list;
        this.f459d = matrix;
    }

    @Override // B6.o.f
    public final void a(Matrix matrix, A6.a aVar, int i10, Canvas canvas) {
        Iterator it = this.f458c.iterator();
        while (it.hasNext()) {
            ((o.f) it.next()).a(this.f459d, aVar, i10, canvas);
        }
    }
}
