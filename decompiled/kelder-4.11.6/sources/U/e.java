package U;

import B.C0036y;
import R4.l;
import X2.AbstractC0282m;
import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import kotlin.jvm.internal.m;

/* loaded from: classes.dex */
public final class e extends m implements l {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f3117S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Context f3118T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(Context context, int i5) {
        super(1);
        this.f3117S = i5;
        this.f3118T = context;
    }

    @Override // R4.l
    public final Object invoke(Object obj) {
        MeasurementManager measurementManager;
        switch (this.f3117S) {
            case 0:
                C0036y cameraX = (C0036y) obj;
                h hVar = h.f3123h;
                kotlin.jvm.internal.l.e(cameraX, "cameraX");
                hVar.f3128e = cameraX;
                Context a3 = AbstractC0282m.a(this.f3118T);
                kotlin.jvm.internal.l.e(a3, "getApplicationContext(context)");
                hVar.f3129f = a3;
                return hVar;
            default:
                Context it = (Context) obj;
                kotlin.jvm.internal.l.f(it, "it");
                Context context = this.f3118T;
                kotlin.jvm.internal.l.f(context, "context");
                measurementManager = MeasurementManager.get(context);
                kotlin.jvm.internal.l.e(measurementManager, "get(context)");
                return new X0.b(measurementManager);
        }
    }
}
