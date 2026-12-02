package io.sentry.android.replay.screenshot;

import android.graphics.Canvas;
import android.graphics.Matrix;
import kotlin.jvm.functions.Function0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j extends G5.j implements Function0 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9678H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ k f9679L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(k kVar, int i6) {
        super(0);
        this.f9678H = i6;
        this.f9679L = kVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f9678H) {
            case 0:
                Matrix matrix = new Matrix();
                k kVar = this.f9679L;
                matrix.preScale(kVar.f9682c.getScaleFactorX(), kVar.f9682c.getScaleFactorY());
                return matrix;
            default:
                return new Canvas(this.f9679L.f9687h);
        }
    }
}
