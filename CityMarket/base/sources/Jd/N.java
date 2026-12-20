package Jd;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import p174kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;

/* JADX INFO: loaded from: classes3.dex */
public class N implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f3930a;

    public N(W w10) {
        this.f3930a = w10;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        p174kotlin.reflect.jvm.internal.impl.name.f name = (p174kotlin.reflect.jvm.internal.impl.name.f) obj;
        p174kotlin.reflect.j<Object>[] jVarArr = W.f3938m;
        Intrinsics.checkNotNullParameter(name, "name");
        W w10 = this.f3930a;
        W w11 = w10.f3940c;
        if (w11 != null) {
            return (Collection) ((LockBasedStorageManager.k) w11.f3943f).invoke(name);
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Md.q> it = w10.f3942e.invoke().f(name).iterator();
        while (it.hasNext()) {
            JavaMethodDescriptor javaMethodDescriptorT = w10.t(it.next());
            if (w10.r(javaMethodDescriptorT)) {
                ((Hd.k.a) w10.f3939b.f3236a.f3208g).getClass();
                arrayList.add(javaMethodDescriptorT);
            }
        }
        w10.j(arrayList, name);
        return arrayList;
    }
}
