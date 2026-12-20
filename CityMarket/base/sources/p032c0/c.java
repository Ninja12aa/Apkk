package p032c0;

import A3.h;
import Q.e;
import android.app.Application;
import android.content.Context;
import androidx.camera.core.CameraX;
import io.flutter.embedding.engine.dart.DartExecutor;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p400z3.b;
import p400z3.d;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f16424d;

    public /* synthetic */ c(int i10, Object obj, Object obj2, Object obj3) {
        this.f16421a = i10;
        this.f16422b = obj;
        this.f16423c = obj2;
        this.f16424d = obj3;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object obj2 = this.f16424d;
        Object obj3 = this.f16423c;
        Object obj4 = this.f16422b;
        switch (this.f16421a) {
            case 0:
                Void r10 = (Void) obj;
                ((d) obj4).g((CameraX) obj3, e.a((Context) obj2));
                return r10;
            default:
                DartExecutor dartExecutor = (DartExecutor) obj;
                o3.c.a aVar = p225o3.c.f33842b;
                Intrinsics.checkNotNullParameter(dartExecutor, "dartExecutor");
                p400z3.c.f38245a.getClass();
                if (z3.c.a.f38247b != null) {
                    ((b) d.a()).j(dartExecutor);
                } else {
                    Application application = ((p225o3.c) obj4).getApplication();
                    Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                    d.b(new b(application, dartExecutor));
                }
                ((Function1) obj3).invoke((h) obj2);
                return Unit.f31176a;
        }
    }
}
