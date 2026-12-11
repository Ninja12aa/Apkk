package e1;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import java.lang.reflect.Field;
import w0.I;

/* renamed from: e1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1290c extends Property {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8547a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1290c(Class cls, String str, int i5) {
        super(cls, str);
        this.f8547a = i5;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f8547a) {
            case 0:
                return null;
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                return Float.valueOf(AbstractC1281A.f8523a.a((View) obj));
            case 6:
                Field field = I.f12291a;
                return ((View) obj).getClipBounds();
            default:
                return Float.valueOf(((SwitchCompat) obj).f5459u0);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f8547a) {
            case 0:
                C1293f c1293f = (C1293f) obj;
                PointF pointF = (PointF) obj2;
                c1293f.getClass();
                c1293f.f8550a = Math.round(pointF.x);
                int round = Math.round(pointF.y);
                c1293f.f8551b = round;
                int i5 = c1293f.f8555f + 1;
                c1293f.f8555f = i5;
                if (i5 == c1293f.f8556g) {
                    AbstractC1281A.a(c1293f.f8554e, c1293f.f8550a, round, c1293f.f8552c, c1293f.f8553d);
                    c1293f.f8555f = 0;
                    c1293f.f8556g = 0;
                    break;
                }
                break;
            case 1:
                C1293f c1293f2 = (C1293f) obj;
                PointF pointF2 = (PointF) obj2;
                c1293f2.getClass();
                c1293f2.f8552c = Math.round(pointF2.x);
                int round2 = Math.round(pointF2.y);
                c1293f2.f8553d = round2;
                int i6 = c1293f2.f8556g + 1;
                c1293f2.f8556g = i6;
                if (c1293f2.f8555f == i6) {
                    AbstractC1281A.a(c1293f2.f8554e, c1293f2.f8550a, c1293f2.f8551b, c1293f2.f8552c, round2);
                    c1293f2.f8555f = 0;
                    c1293f2.f8556g = 0;
                    break;
                }
                break;
            case 2:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                AbstractC1281A.a(view, view.getLeft(), view.getTop(), Math.round(pointF3.x), Math.round(pointF3.y));
                break;
            case 3:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                AbstractC1281A.a(view2, Math.round(pointF4.x), Math.round(pointF4.y), view2.getRight(), view2.getBottom());
                break;
            case 4:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int round3 = Math.round(pointF5.x);
                int round4 = Math.round(pointF5.y);
                AbstractC1281A.a(view3, round3, round4, view3.getWidth() + round3, view3.getHeight() + round4);
                break;
            case 5:
                float floatValue = ((Float) obj2).floatValue();
                AbstractC1281A.f8523a.b((View) obj, floatValue);
                break;
            case 6:
                Field field = I.f12291a;
                ((View) obj).setClipBounds((Rect) obj2);
                break;
            default:
                ((SwitchCompat) obj).setThumbPosition(((Float) obj2).floatValue());
                break;
        }
    }
}
