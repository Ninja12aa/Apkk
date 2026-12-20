package p174kotlin.reflect.jvm.internal;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.KParameter;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3089u implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC3099z f32903a;

    public C3089u(AbstractC3099z abstractC3099z) {
        this.f32903a = abstractC3099z;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        List<KParameter> parameters = this.f32903a.getParameters();
        boolean z10 = false;
        if (!(parameters instanceof Collection) || !parameters.isEmpty()) {
            Iterator<T> it = parameters.iterator();
            while (it.hasNext()) {
                if (f1.h(((KParameter) it.next()).getType())) {
                    z10 = true;
                    break;
                }
            }
        }
        return Boolean.valueOf(z10);
    }
}
