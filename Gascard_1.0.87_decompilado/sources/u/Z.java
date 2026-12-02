package u;

import H.C0090n0;
import H.C0099s0;
import H.C0111y0;
import android.graphics.PointF;
import android.graphics.Rect;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import android.util.Rational;
import androidx.camera.camera2.internal.compat.quirk.AfRegionFlipHorizontallyQuirk;
import io.sentry.C1174q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import t.C1688a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Z {

    /* renamed from: t, reason: collision with root package name */
    public static final MeteringRectangle[] f13182t = new MeteringRectangle[0];

    /* renamed from: a, reason: collision with root package name */
    public final C1752l f13183a;

    /* renamed from: b, reason: collision with root package name */
    public final J.i f13184b;

    /* renamed from: c, reason: collision with root package name */
    public final J.c f13185c;

    /* renamed from: f, reason: collision with root package name */
    public final C1174q f13188f;

    /* renamed from: i, reason: collision with root package name */
    public ScheduledFuture f13191i;
    public ScheduledFuture j;

    /* renamed from: o, reason: collision with root package name */
    public MeteringRectangle[] f13196o;

    /* renamed from: p, reason: collision with root package name */
    public MeteringRectangle[] f13197p;

    /* renamed from: q, reason: collision with root package name */
    public MeteringRectangle[] f13198q;

    /* renamed from: r, reason: collision with root package name */
    public a0.i f13199r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f13200s;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f13186d = false;

    /* renamed from: e, reason: collision with root package name */
    public volatile Rational f13187e = null;

    /* renamed from: g, reason: collision with root package name */
    public boolean f13189g = false;

    /* renamed from: h, reason: collision with root package name */
    public Integer f13190h = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f13192k = 0;

    /* renamed from: l, reason: collision with root package name */
    public boolean f13193l = false;

    /* renamed from: m, reason: collision with root package name */
    public int f13194m = 1;

    /* renamed from: n, reason: collision with root package name */
    public W f13195n = null;

    public Z(C1752l c1752l, J.c cVar, J.i iVar, C0111y0 c0111y0) {
        MeteringRectangle[] meteringRectangleArr = f13182t;
        this.f13196o = meteringRectangleArr;
        this.f13197p = meteringRectangleArr;
        this.f13198q = meteringRectangleArr;
        this.f13199r = null;
        this.f13200s = false;
        this.f13183a = c1752l;
        this.f13184b = iVar;
        this.f13185c = cVar;
        this.f13188f = new C1174q(c0111y0);
    }

    public final void a() {
        C1752l c1752l = this.f13183a;
        ((HashSet) c1752l.f13289b.f13258b).remove(null);
        ((HashSet) c1752l.f13289b.f13258b).remove(this.f13195n);
        a0.i iVar = this.f13199r;
        if (iVar != null) {
            iVar.b(new Exception("Cancelled by cancelFocusAndMetering()"));
            this.f13199r = null;
        }
        ScheduledFuture scheduledFuture = this.f13191i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f13191i = null;
        }
        ScheduledFuture scheduledFuture2 = this.j;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(true);
            this.j = null;
        }
        if (this.f13196o.length > 0 && this.f13186d) {
            B.w0 w0Var = new B.w0();
            w0Var.f326L = true;
            w0Var.f325H = this.f13194m;
            C0090n0 k6 = C0090n0.k();
            k6.r(C1688a.Y(CaptureRequest.CONTROL_AF_TRIGGER), 2);
            w0Var.c(new A.j(0, C0099s0.c(k6)));
            this.f13183a.w(Collections.singletonList(w0Var.d()));
        }
        MeteringRectangle[] meteringRectangleArr = f13182t;
        this.f13196o = meteringRectangleArr;
        this.f13197p = meteringRectangleArr;
        this.f13198q = meteringRectangleArr;
        this.f13189g = false;
        c1752l.x();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List b(List list, int i6, Rational rational, Rect rect, int i7) {
        PointF pointF;
        MeteringRectangle meteringRectangle;
        if (!list.isEmpty() && i6 != 0) {
            ArrayList arrayList = new ArrayList();
            Rational rational2 = new Rational(rect.width(), rect.height());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                B.q0 q0Var = (B.q0) it.next();
                if (arrayList.size() == i6) {
                    break;
                }
                float f2 = q0Var.f297a;
                if (f2 >= 0.0f && f2 <= 1.0f) {
                    float f6 = q0Var.f298b;
                    if (f6 >= 0.0f && f6 <= 1.0f) {
                        if (i7 == 1 && ((C0111y0) this.f13188f.f10241H).a(AfRegionFlipHorizontallyQuirk.class)) {
                            pointF = new PointF(1.0f - f2, f6);
                            if (!rational.equals(rational2)) {
                                if (rational.compareTo(rational2) > 0) {
                                    float doubleValue = (float) (rational.doubleValue() / rational2.doubleValue());
                                    pointF.y = (1.0f / doubleValue) * (((float) ((doubleValue - 1.0d) / 2.0d)) + pointF.y);
                                } else {
                                    float doubleValue2 = (float) (rational2.doubleValue() / rational.doubleValue());
                                    pointF.x = (1.0f / doubleValue2) * (((float) ((doubleValue2 - 1.0d) / 2.0d)) + pointF.x);
                                }
                            }
                            int width = (int) ((pointF.x * rect.width()) + rect.left);
                            int height = (int) ((pointF.y * rect.height()) + rect.top);
                            int width2 = ((int) (rect.width() * 0.15f)) / 2;
                            int height2 = ((int) (0.15f * rect.height())) / 2;
                            Rect rect2 = new Rect(width - width2, height - height2, width + width2, height + height2);
                            rect2.left = Math.min(Math.max(rect2.left, rect.left), rect.right);
                            rect2.right = Math.min(Math.max(rect2.right, rect.left), rect.right);
                            rect2.top = Math.min(Math.max(rect2.top, rect.top), rect.bottom);
                            rect2.bottom = Math.min(Math.max(rect2.bottom, rect.top), rect.bottom);
                            meteringRectangle = new MeteringRectangle(rect2, 1000);
                            if (meteringRectangle.getWidth() != 0 && meteringRectangle.getHeight() != 0) {
                                arrayList.add(meteringRectangle);
                            }
                        }
                        pointF = new PointF(f2, f6);
                        if (!rational.equals(rational2)) {
                        }
                        int width3 = (int) ((pointF.x * rect.width()) + rect.left);
                        int height3 = (int) ((pointF.y * rect.height()) + rect.top);
                        int width22 = ((int) (rect.width() * 0.15f)) / 2;
                        int height22 = ((int) (0.15f * rect.height())) / 2;
                        Rect rect22 = new Rect(width3 - width22, height3 - height22, width3 + width22, height3 + height22);
                        rect22.left = Math.min(Math.max(rect22.left, rect.left), rect.right);
                        rect22.right = Math.min(Math.max(rect22.right, rect.left), rect.right);
                        rect22.top = Math.min(Math.max(rect22.top, rect.top), rect.bottom);
                        rect22.bottom = Math.min(Math.max(rect22.bottom, rect.top), rect.bottom);
                        meteringRectangle = new MeteringRectangle(rect22, 1000);
                        if (meteringRectangle.getWidth() != 0) {
                            arrayList.add(meteringRectangle);
                        }
                    }
                }
            }
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.EMPTY_LIST;
    }
}
