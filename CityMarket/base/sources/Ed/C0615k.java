package Ed;

import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ed.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0615k extends AbstractC0612h implements Md.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Object[] f1781c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0615k(@Nullable p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Object[] values) {
        super(fVar, null);
        Intrinsics.checkNotNullParameter(values, "values");
        this.f1781c = values;
    }

    @Override // Md.e
    @NotNull
    public final ArrayList e() {
        Object[] objArr = this.f1781c;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            Intrinsics.c(obj);
            AbstractC0612h.f1778b.getClass();
            arrayList.add(AbstractC0612h.a.a(null, obj));
        }
        return arrayList;
    }
}
