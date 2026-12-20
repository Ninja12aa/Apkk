package p409zd;

import Wd.e;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p093fe.i;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.renderer.m;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p394yd.InterfaceC3364b;
import p394yd.T;

/* JADX INFO: compiled from: AnnotationDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P f38350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<f, g<?>> f38351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T f38352c;

    public d(@NotNull P p10, @NotNull Map<f, g<?>> map, @NotNull T t10) {
        if (p10 == null) {
            c(0);
            throw null;
        }
        if (map == null) {
            c(1);
            throw null;
        }
        if (t10 == null) {
            c(2);
            throw null;
        }
        this.f38350a = p10;
        this.f38351b = map;
        this.f38352c = t10;
    }

    public static /* synthetic */ void c(int i10) {
        String str = (i10 == 3 || i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 3 || i10 == 4 || i10 == 5) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "valueArguments";
        } else if (i10 == 2) {
            objArr[0] = "source";
        } else if (i10 == 3 || i10 == 4 || i10 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i10 == 3) {
            objArr[1] = "getType";
        } else if (i10 == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 3 && i10 != 4 && i10 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 3 && i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p409zd.c
    @NotNull
    public final Map<f, g<?>> a() {
        Map<f, g<?>> map = this.f38351b;
        if (map != null) {
            return map;
        }
        c(4);
        throw null;
    }

    @Override // p409zd.c
    @Nullable
    public final c d() {
        InterfaceC3364b interfaceC3364bD = e.d(this);
        if (interfaceC3364bD == null) {
            return null;
        }
        if (i.f(interfaceC3364bD)) {
            interfaceC3364bD = null;
        }
        if (interfaceC3364bD != null) {
            return e.c(interfaceC3364bD);
        }
        return null;
    }

    @Override // p409zd.c
    @NotNull
    public final P getType() {
        P p10 = this.f38350a;
        if (p10 != null) {
            return p10;
        }
        c(3);
        throw null;
    }

    @Override // p409zd.c
    @NotNull
    public final T j() {
        T t10 = this.f38352c;
        if (t10 != null) {
            return t10;
        }
        c(5);
        throw null;
    }

    public final String toString() {
        return m.f32544b.x(this, null);
    }
}
