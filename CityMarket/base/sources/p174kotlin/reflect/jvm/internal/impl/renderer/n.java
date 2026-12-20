package p174kotlin.reflect.jvm.internal.impl.renderer;

import java.lang.reflect.Field;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.ArrayIterator;
import p174kotlin.jvm.internal.B;
import p174kotlin.jvm.internal.C2981c;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.reflect.c;
import p251pd.b;

/* JADX INFO: loaded from: classes3.dex */
public class n implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f32549a;

    public n(t tVar) {
        this.f32549a = tVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() throws IllegalAccessException {
        int i10 = t.f32555g;
        s changeOptions = s.f32554a;
        t tVar = this.f32549a;
        tVar.getClass();
        Intrinsics.checkNotNullParameter(changeOptions, "changeOptions");
        y yVar = tVar.f32556e;
        yVar.getClass();
        y yVar2 = new y();
        ArrayIterator arrayIteratorA = C2981c.a(y.class.getDeclaredFields());
        while (arrayIteratorA.hasNext()) {
            Field field = (Field) arrayIteratorA.next();
            if ((field.getModifiers() & 8) == 0) {
                field.setAccessible(true);
                Object obj = field.get(yVar);
                b bVar = obj instanceof b ? (b) obj : null;
                if (bVar != null) {
                    String name = field.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    p174kotlin.text.n.q(name, "is", false);
                    c cVarB = J.f31221a.b(y.class);
                    String name2 = field.getName();
                    StringBuilder sb2 = new StringBuilder("get");
                    String name3 = field.getName();
                    Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                    if (name3.length() > 0) {
                        char upperCase = Character.toUpperCase(name3.charAt(0));
                        String strSubstring = name3.substring(1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        name3 = upperCase + strSubstring;
                    }
                    sb2.append(name3);
                    B property = new B(cVarB, name2, sb2.toString());
                    Intrinsics.checkNotNullParameter(property, "property");
                    field.set(yVar2, yVar2.o(bVar.f34511a));
                }
            }
        }
        changeOptions.invoke(yVar2);
        yVar2.f32590a = true;
        return new t(yVar2);
    }
}
