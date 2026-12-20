package p174kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import java.util.List;
import p174kotlin.collections.q;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;
import p394yd.Y;

/* JADX INFO: loaded from: classes3.dex */
public class T implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W.a f31361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W f31362b;

    public T(W.a aVar, W w10) {
        this.f31361a = aVar;
        this.f31362b = w10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        j<Object>[] jVarArr = W.a.f31375m;
        List<Y> listV = this.f31361a.a().v();
        Intrinsics.checkNotNullExpressionValue(listV, "getDeclaredTypeParameters(...)");
        List<Y> list = listV;
        ArrayList arrayList = new ArrayList(q.m(list, 10));
        for (Y y10 : list) {
            Intrinsics.c(y10);
            arrayList.add(new U0(this.f31362b, y10));
        }
        return arrayList;
    }
}
