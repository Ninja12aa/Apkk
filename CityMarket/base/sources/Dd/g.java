package Dd;

import java.io.InputStream;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.v;
import p174kotlin.text.n;
import p378xd.p;

/* JADX INFO: compiled from: ReflectKotlinClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ClassLoader f1306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p062de.d f1307b;

    public g(@NotNull ClassLoader classLoader) {
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        this.f1306a = classLoader;
        this.f1307b = new p062de.d();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.load.kotlin.v
    @Nullable
    public final v.a.b a(@NotNull p174kotlin.reflect.jvm.internal.impl.name.b classId, @NotNull Rd.e jvmMetadataVersion) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(jvmMetadataVersion, "jvmMetadataVersion");
        String strN = n.n(classId.f32386b.f32390a.f32394a, '.', '$');
        p174kotlin.reflect.jvm.internal.impl.name.c cVar = classId.f32385a;
        if (!cVar.f32390a.c()) {
            strN = cVar + '.' + strN;
        }
        Class<?> clsA = e.a(this.f1306a, strN);
        if (clsA == null) {
            return null;
        }
        f.f1303c.getClass();
        f fVarA = f.a.a(clsA);
        if (fVarA != null) {
            return new v.a.b(fVarA, null, 2, null);
        }
        return null;
    }

    @Override // p046ce.z
    @Nullable
    public final InputStream b(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c packageFqName) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        if (!packageFqName.c(p.f37455k)) {
            return null;
        }
        p062de.a.f26605q.getClass();
        String strA = p062de.a.a(packageFqName);
        this.f1307b.getClass();
        return p062de.d.a(strA);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.load.kotlin.v
    @Nullable
    public final v.a.b c(@NotNull Md.g javaClass, @NotNull Rd.e jvmMetadataVersion) {
        String str;
        Class<?> clsA;
        Intrinsics.checkNotNullParameter(javaClass, "javaClass");
        Intrinsics.checkNotNullParameter(jvmMetadataVersion, "jvmMetadataVersion");
        p174kotlin.reflect.jvm.internal.impl.name.c cVarD = javaClass.d();
        if (cVarD == null || (str = cVarD.f32390a.f32394a) == null || (clsA = e.a(this.f1306a, str)) == null) {
            return null;
        }
        f.f1303c.getClass();
        f fVarA = f.a.a(clsA);
        if (fVarA != null) {
            return new v.a.b(fVarA, null, 2, null);
        }
        return null;
    }
}
