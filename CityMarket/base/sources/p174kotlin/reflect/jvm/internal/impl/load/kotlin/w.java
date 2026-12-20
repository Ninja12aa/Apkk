package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import Rd.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.b;

/* JADX INFO: compiled from: KotlinClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class w {
    @Nullable
    public static final x a(@NotNull v vVar, @NotNull b classId, @NotNull e jvmMetadataVersion) {
        Intrinsics.checkNotNullParameter(vVar, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(jvmMetadataVersion, "jvmMetadataVersion");
        v.a.b bVarA = vVar.a(classId, jvmMetadataVersion);
        if (bVarA != null) {
            return bVarA.f31832a;
        }
        return null;
    }
}
