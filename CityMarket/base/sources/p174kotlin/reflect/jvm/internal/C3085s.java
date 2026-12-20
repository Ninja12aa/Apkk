package p174kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import java.util.List;
import p174kotlin.collections.q;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.Y;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3085s implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC3099z f32898a;

    public C3085s(AbstractC3099z abstractC3099z) {
        this.f32898a = abstractC3099z;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        AbstractC3099z abstractC3099z = this.f32898a;
        List<Y> typeParameters = abstractC3099z.w().getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        List<Y> list = typeParameters;
        ArrayList arrayList = new ArrayList(q.m(list, 10));
        for (Y y10 : list) {
            Intrinsics.c(y10);
            arrayList.add(new U0(abstractC3099z, y10));
        }
        return arrayList;
    }
}
