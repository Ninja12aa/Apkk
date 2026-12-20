package L7;

import com.medallia.digital.medallia_digital.MedalliaDigitalPlugin;
import kotlin.Result;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4564a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f4565b;

    public /* synthetic */ j(k kVar, String str) {
        this.f4565b = str;
    }

    public /* synthetic */ j(String str) {
        this.f4565b = str;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.f4565b;
        switch (this.f4564a) {
            case 0:
                T0.b bVar = (T0.b) obj;
                T0.f.a<Long> aVar = k.f4566b;
                bVar.e(k.f4568d, str);
                k.d(bVar, str);
                return null;
            default:
                return MedalliaDigitalPlugin.createLoggedCallback$lambda$0(str, (Result) obj);
        }
    }
}
