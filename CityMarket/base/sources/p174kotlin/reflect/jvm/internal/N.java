package p174kotlin.reflect.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public class N implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f31341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W.a f31342b;

    public N(W w10, W.a aVar) {
        this.f31341a = w10;
        this.f31342b = aVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        j<Object>[] jVarArr = W.a.f31375m;
        W w10 = this.f31341a;
        if (w10.f31373d.isAnonymousClass()) {
            return null;
        }
        b bVarH = w10.H();
        if (!bVarH.f32387c) {
            String strC = bVarH.f().c();
            Intrinsics.checkNotNullExpressionValue(strC, "asString(...)");
            return strC;
        }
        this.f31342b.getClass();
        Class<T> cls = w10.f31373d;
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return StringsKt.R(simpleName, enclosingMethod.getName() + '$');
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            return StringsKt.Q('$', simpleName, simpleName);
        }
        return StringsKt.R(simpleName, enclosingConstructor.getName() + '$');
    }
}
