package p174kotlin.reflect.jvm.internal.impl.load.java;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.name.f;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: specialBuiltinMembers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3012h extends SpecialGenericSignatures {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public static final C3012h f31671m = new C3012h();

    private C3012h() {
    }

    @Nullable
    public static final e a(@NotNull e functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        f name = functionDescriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        f31671m.getClass();
        if (b(name)) {
            return (e) Wd.e.b(functionDescriptor, C3010f.f31669a);
        }
        return null;
    }

    public static boolean b(@NotNull f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        SpecialGenericSignatures.f31635a.getClass();
        return SpecialGenericSignatures.f31640f.contains(fVar);
    }
}
