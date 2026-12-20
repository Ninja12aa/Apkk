package p362wd;

import p174kotlin.jvm.internal.F;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.java.E;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.x;
import p174kotlin.reflect.jvm.internal.impl.name.b;

/* JADX INFO: compiled from: SpecialJvmAnnotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements x.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F f36915a;

    public a(F f10) {
        this.f36915a = f10;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.c
    public final void a() {
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.c
    public final x.a b(b classId, Dd.b source) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(source, "source");
        E.f31589a.getClass();
        if (!classId.equals(E.f31591c)) {
            return null;
        }
        this.f36915a.f31217a = true;
        return null;
    }
}
