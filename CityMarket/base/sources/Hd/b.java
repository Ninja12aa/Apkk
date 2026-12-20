package Hd;

import com.huawei.hms.api.ConnectionResult;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.LinkedHashSet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p046ce.InterfaceC1522v;
import p174kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import p394yd.InterfaceC3364b;
import p394yd.f0;

/* JADX INFO: compiled from: DescriptorResolverUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static /* synthetic */ void a(int i10) {
        String str = i10 != 18 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 18 ? 3 : 2];
        switch (i10) {
            case 1:
            case 7:
            case 13:
                objArr[0] = "membersFromSupertypes";
                break;
            case 2:
            case 8:
            case 14:
                objArr[0] = "membersFromCurrent";
                break;
            case 3:
            case 9:
            case 15:
                objArr[0] = "classDescriptor";
                break;
            case 4:
            case 10:
            case 16:
                objArr[0] = "errorReporter";
                break;
            case 5:
            case 11:
            case 17:
                objArr[0] = "overridingUtil";
                break;
            case 6:
            case 12:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            default:
                objArr[0] = Constants.NAME;
                break;
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            case 20:
                objArr[0] = "annotationClass";
                break;
        }
        if (i10 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
        } else {
            objArr[1] = "resolveOverrides";
        }
        switch (i10) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "resolveOverridesForStaticMembers";
                break;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "resolveOverrides";
                break;
            case 18:
                break;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 20:
                objArr[2] = "getAnnotationParameterByName";
                break;
            default:
                objArr[2] = "resolveOverridesForNonStaticMembers";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 == 18) {
            throw new IllegalStateException(str2);
        }
    }

    @Nullable
    public static f0 b(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull InterfaceC3364b interfaceC3364b) {
        if (fVar == null) {
            a(19);
            throw null;
        }
        if (interfaceC3364b == null) {
            a(20);
            throw null;
        }
        Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.b> collectionM = interfaceC3364b.m();
        if (collectionM.size() != 1) {
            return null;
        }
        for (f0 f0Var : collectionM.iterator().next().h()) {
            if (f0Var.getName().equals(fVar)) {
                return f0Var;
            }
        }
        return null;
    }

    @NotNull
    public static LinkedHashSet c(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Collection collection, @NotNull Collection collection2, @NotNull InterfaceC3364b interfaceC3364b, @NotNull InterfaceC1522v interfaceC1522v, @NotNull OverridingUtil overridingUtil, boolean z10) {
        if (fVar == null) {
            a(12);
            throw null;
        }
        if (collection == null) {
            a(13);
            throw null;
        }
        if (collection2 == null) {
            a(14);
            throw null;
        }
        if (interfaceC3364b == null) {
            a(15);
            throw null;
        }
        if (interfaceC1522v == null) {
            a(16);
            throw null;
        }
        if (overridingUtil == null) {
            a(17);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        overridingUtil.j(fVar, collection, collection2, interfaceC3364b, new a(interfaceC1522v, linkedHashSet, z10));
        return linkedHashSet;
    }

    @NotNull
    public static LinkedHashSet d(@NotNull InterfaceC1522v interfaceC1522v, @NotNull AbstractCollection abstractCollection, @NotNull Collection collection, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull OverridingUtil overridingUtil, @NotNull InterfaceC3364b interfaceC3364b) {
        if (fVar == null) {
            a(0);
            throw null;
        }
        if (collection == null) {
            a(2);
            throw null;
        }
        if (interfaceC3364b == null) {
            a(3);
            throw null;
        }
        if (interfaceC1522v == null) {
            a(4);
            throw null;
        }
        if (overridingUtil != null) {
            return c(fVar, abstractCollection, collection, interfaceC3364b, interfaceC1522v, overridingUtil, false);
        }
        a(5);
        throw null;
    }

    @NotNull
    public static LinkedHashSet e(@NotNull InterfaceC1522v interfaceC1522v, @NotNull AbstractCollection abstractCollection, @NotNull Collection collection, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull OverridingUtil overridingUtil, @NotNull InterfaceC3364b interfaceC3364b) {
        if (fVar == null) {
            a(6);
            throw null;
        }
        if (collection == null) {
            a(7);
            throw null;
        }
        if (interfaceC3364b == null) {
            a(9);
            throw null;
        }
        if (interfaceC1522v == null) {
            a(10);
            throw null;
        }
        if (overridingUtil != null) {
            return c(fVar, collection, abstractCollection, interfaceC3364b, interfaceC1522v, overridingUtil, true);
        }
        a(11);
        throw null;
    }
}
