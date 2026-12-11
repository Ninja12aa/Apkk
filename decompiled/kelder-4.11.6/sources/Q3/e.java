package Q3;

import K3.j;
import Y2.EnumC0391c7;
import Y2.G0;
import android.graphics.Point;
import android.graphics.Rect;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final J2.b f2958a = new J2.b(1);

    public static EnumC0391c7 a(int i5) {
        switch (i5) {
            case 1:
                return EnumC0391c7.LATIN;
            case 2:
                return EnumC0391c7.LATIN_AND_CHINESE;
            case 3:
                return EnumC0391c7.LATIN_AND_DEVANAGARI;
            case 4:
                return EnumC0391c7.LATIN_AND_JAPANESE;
            case 5:
                return EnumC0391c7.LATIN_AND_KOREAN;
            case 6:
                return EnumC0391c7.CREDIT_CARD;
            case 7:
                return EnumC0391c7.DOCUMENT;
            case 8:
                return EnumC0391c7.PIXEL_AI;
            default:
                return EnumC0391c7.TYPE_UNKNOWN;
        }
    }

    public static Rect b(List list) {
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
        return new Rect(i6, i7, i5, i8);
    }

    public static C2.d[] c(O3.h hVar) {
        return hVar.d() ? j.f2289a : new C2.d[]{j.f2290b};
    }

    public static List d(G0 g02) {
        Point[] pointArr = new Point[4];
        double sin = Math.sin(Math.toRadians(g02.f4491W));
        double cos = Math.cos(Math.toRadians(g02.f4491W));
        int i5 = g02.f4487S;
        int i6 = g02.f4488T;
        pointArr[0] = new Point(i5, i6);
        double d4 = g02.f4489U;
        Point point = new Point((int) (i5 + (d4 * cos)), (int) ((d4 * sin) + i6));
        pointArr[1] = point;
        double d6 = point.x;
        int i7 = g02.f4490V;
        pointArr[2] = new Point((int) (d6 - (i7 * sin)), (int) ((i7 * cos) + pointArr[1].y));
        Point point2 = pointArr[0];
        int i8 = point2.x;
        Point point3 = pointArr[2];
        int i9 = point3.x;
        Point point4 = pointArr[1];
        pointArr[3] = new Point((i9 - point4.x) + i8, (point3.y - point4.y) + point2.y);
        return Arrays.asList(pointArr);
    }
}
