package io.sentry.android.replay.util;

import O2.U7;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import s5.C1678f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f extends G5.j implements Function1 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ g f9723H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Bitmap f9724L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Matrix f9725M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ ArrayList f9726Q;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ Canvas f9727X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, Bitmap bitmap, Matrix matrix, ArrayList arrayList, Canvas canvas) {
        super(1);
        this.f9723H = gVar;
        this.f9724L = bitmap;
        this.f9725M = matrix;
        this.f9726Q = arrayList;
        this.f9727X = canvas;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C1678f c1678f;
        Integer num;
        List list;
        io.sentry.android.replay.viewhierarchy.h hVar = (io.sentry.android.replay.viewhierarchy.h) obj;
        g gVar = this.f9723H;
        ?? r12 = gVar.f9730M;
        ?? r22 = gVar.f9728H;
        G5.i.f("node", hVar);
        Rect rect = hVar.f9771f;
        if (hVar.f9769d && hVar.f9766a > 0 && hVar.f9767b > 0) {
            if (rect == null) {
                return Boolean.FALSE;
            }
            int i6 = -16777216;
            if (hVar instanceof io.sentry.android.replay.viewhierarchy.e) {
                List a6 = U7.a(rect);
                Bitmap bitmap = this.f9724L;
                if (!bitmap.isRecycled() && !((Bitmap) r22.getValue()).isRecycled()) {
                    Rect rect2 = new Rect(rect);
                    RectF rectF = new RectF(rect2);
                    Matrix matrix = this.f9725M;
                    if (matrix != null) {
                        matrix.mapRect(rectF);
                    }
                    rectF.round(rect2);
                    ((Canvas) gVar.f9729L.getValue()).drawBitmap(bitmap, rect2, new Rect(0, 0, 1, 1), (Paint) null);
                    i6 = ((Bitmap) r22.getValue()).getPixel(0, 0);
                }
                c1678f = new C1678f(a6, Integer.valueOf(i6));
            } else if (hVar instanceof io.sentry.android.replay.viewhierarchy.g) {
                io.sentry.android.replay.viewhierarchy.g gVar2 = (io.sentry.android.replay.viewhierarchy.g) hVar;
                m mVar = gVar2.f9763h;
                if ((mVar != null && (num = mVar.i()) != null) || (num = gVar2.f9764i) != null) {
                    i6 = num.intValue();
                }
                int i7 = gVar2.j;
                int i8 = gVar2.f9765k;
                if (mVar == null) {
                    list = U7.a(rect);
                } else {
                    ArrayList arrayList = new ArrayList();
                    int d6 = mVar.d();
                    for (int i9 = 0; i9 < d6; i9++) {
                        int q6 = (int) mVar.q(i9);
                        int e5 = (int) mVar.e(i9);
                        int j = mVar.j(i9);
                        int p6 = mVar.p(i9);
                        Rect rect3 = new Rect();
                        rect3.left = rect.left + i7 + q6;
                        rect3.right = rect.left + i7 + e5;
                        int i10 = rect.top + i8 + j;
                        rect3.top = i10;
                        rect3.bottom = (p6 - j) + i10;
                        arrayList.add(rect3);
                    }
                    list = arrayList;
                }
                c1678f = new C1678f(list, Integer.valueOf(i6));
            } else {
                c1678f = new C1678f(U7.a(rect), -16777216);
            }
            List list2 = (List) c1678f.f12839H;
            ((Paint) r12.getValue()).setColor(((Number) c1678f.f12840L).intValue());
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                this.f9727X.drawRoundRect(new RectF((Rect) it.next()), 10.0f, 10.0f, (Paint) r12.getValue());
            }
            this.f9726Q.addAll(list2);
        }
        return Boolean.TRUE;
    }
}
