package p174kotlin.reflect.jvm.internal.impl.load.java;

import Wd.e;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p378xd.j;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassicBuiltinSpecialProperties.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3015k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C3015k f31678a = new C3015k();

    private C3015k() {
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
    @Nullable
    public static String a(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "<this>");
        j.A(callableMemberDescriptor);
        CallableMemberDescriptor callableMemberDescriptorB = e.b(e.k(callableMemberDescriptor), C3014j.f31677a);
        if (callableMemberDescriptorB == null) {
            return null;
        }
        C3013i.f31672a.getClass();
        f fVar = (f) C3013i.f31673b.get(e.g(callableMemberDescriptorB));
        if (fVar != null) {
            return fVar.c();
        }
        return null;
    }

    public static boolean b(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "callableMemberDescriptor");
        C3013i.f31672a.getClass();
        if (!C3013i.f31676e.contains(callableMemberDescriptor.getName())) {
            return false;
        }
        if (!CollectionsKt.B(C3013i.f31675d, e.c(callableMemberDescriptor)) || !callableMemberDescriptor.h().isEmpty()) {
            if (!j.A(callableMemberDescriptor)) {
                return false;
            }
            Collection<? extends CallableMemberDescriptor> collectionQ = callableMemberDescriptor.q();
            Intrinsics.checkNotNullExpressionValue(collectionQ, "getOverriddenDescriptors(...)");
            Collection<? extends CallableMemberDescriptor> collection = collectionQ;
            if (collection.isEmpty()) {
                return false;
            }
            for (CallableMemberDescriptor callableMemberDescriptor2 : collection) {
                Intrinsics.c(callableMemberDescriptor2);
                f31678a.getClass();
                if (b(callableMemberDescriptor2)) {
                }
            }
            return false;
        }
        return true;
    }
}
