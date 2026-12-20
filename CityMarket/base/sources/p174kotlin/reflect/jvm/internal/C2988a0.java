package p174kotlin.reflect.jvm.internal;

import java.util.Comparator;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2988a0 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function2 f31393a;

    public C2988a0(Function2 function2) {
        this.f31393a = function2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        KDeclarationContainerImpl.a aVar = KDeclarationContainerImpl.f31323a;
        return ((Number) this.f31393a.invoke(obj, obj2)).intValue();
    }
}
