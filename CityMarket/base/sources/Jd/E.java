package Jd;

import java.util.HashMap;
import java.util.Map;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;

/* JADX INFO: loaded from: classes3.dex */
public class E implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f3898a;

    public E(F f10) {
        this.f3898a = f10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        p174kotlin.reflect.j<Object>[] jVarArr = F.f3899n;
        HashMap map = new HashMap();
        F f10 = this.f3898a;
        f10.getClass();
        for (Map.Entry entry : ((Map) p174kotlin.reflect.jvm.internal.impl.storage.m.a(f10.f3903j, F.f3899n[0])).entrySet()) {
            String str = (String) entry.getKey();
            p174kotlin.reflect.jvm.internal.impl.load.kotlin.x xVar = (p174kotlin.reflect.jvm.internal.impl.load.kotlin.x) entry.getValue();
            Xd.c cVarD = Xd.c.d(str);
            Intrinsics.checkNotNullExpressionValue(cVarD, "byInternalName(...)");
            KotlinClassHeader kotlinClassHeaderA = xVar.a();
            int i10 = F.a.f3907a[kotlinClassHeaderA.f31749a.ordinal()];
            if (i10 == 1) {
                String str2 = kotlinClassHeaderA.f31749a == KotlinClassHeader.Kind.MULTIFILE_CLASS_PART ? kotlinClassHeaderA.f31754f : null;
                if (str2 != null) {
                    map.put(cVarD, Xd.c.d(str2));
                }
            } else if (i10 == 2) {
                map.put(cVarD, cVarD);
            }
        }
        return map;
    }
}
