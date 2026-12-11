package X2;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1066g;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1119m4;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class U2 {
    public static Rect a(List list, Matrix matrix) {
        Iterator it = list.iterator();
        int i5 = Integer.MIN_VALUE;
        int i6 = Integer.MAX_VALUE;
        int i7 = Integer.MAX_VALUE;
        int i8 = Integer.MIN_VALUE;
        while (it.hasNext()) {
            Point point = (Point) it.next();
            i6 = Math.min(i6, point.x);
            i5 = Math.max(i5, point.x);
            i7 = Math.min(i7, point.y);
            i8 = Math.max(i8, point.y);
        }
        RectF rectF = new RectF(i6, i7, i5, i8);
        if (matrix != null) {
            matrix.mapRect(rectF);
        }
        Rect rect = new Rect();
        rectF.round(rect);
        return rect;
    }

    public static C1119m4 b(C1066g c1066g) {
        return c1066g.t() ? c1066g.p().p() : c1066g.o() ? c1066g.r().o() : c1066g.q();
    }

    public static List c(C1119m4 c1119m4) {
        double sin = Math.sin(Math.toRadians(c1119m4.o()));
        double cos = Math.cos(Math.toRadians(c1119m4.o()));
        Point point = new Point((int) (c1119m4.q() + (c1119m4.s() * cos)), (int) ((c1119m4.s() * sin) + c1119m4.r()));
        double d4 = point.x;
        double p6 = c1119m4.p() * sin;
        double p7 = (c1119m4.p() * cos) + r0[1].y;
        Point point2 = r0[0];
        int i5 = point2.x;
        Point point3 = r0[2];
        int i6 = point3.x;
        Point point4 = r0[1];
        Point[] pointArr = {new Point(c1119m4.q(), c1119m4.r()), point, new Point((int) (d4 - p6), (int) p7), new Point((i6 - point4.x) + i5, (point3.y - point4.y) + point2.y)};
        return Arrays.asList(pointArr);
    }
}
