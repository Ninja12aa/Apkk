package Bd;

import com.huawei.hms.api.ConnectionResult;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.types.C3060s;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p394yd.AbstractC3377o;
import p394yd.C3376n;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;
import p394yd.d0;

/* JADX INFO: renamed from: Bd.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class C0545m extends AbstractC0544l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Modality f772i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ClassKind f773j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C3060s f774k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Zd.l f775l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Set<p174kotlin.reflect.jvm.internal.impl.descriptors.b> f776m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C0543k f777n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0545m(@NotNull InterfaceC3369g interfaceC3369g, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Modality modality, @NotNull ClassKind classKind, @NotNull Collection<p174kotlin.reflect.jvm.internal.impl.types.P> collection, @NotNull p394yd.T t10, boolean z10, @NotNull p174kotlin.reflect.jvm.internal.impl.storage.n nVar) {
        super(nVar, interfaceC3369g, fVar, t10, z10);
        if (interfaceC3369g == null) {
            A0(0);
            throw null;
        }
        if (fVar == null) {
            A0(1);
            throw null;
        }
        if (modality == null) {
            A0(2);
            throw null;
        }
        if (classKind == null) {
            A0(3);
            throw null;
        }
        if (collection == null) {
            A0(4);
            throw null;
        }
        if (t10 == null) {
            A0(5);
            throw null;
        }
        if (nVar == null) {
            A0(6);
            throw null;
        }
        this.f772i = modality;
        this.f773j = classKind;
        this.f774k = new C3060s(this, Collections.emptyList(), collection, nVar);
    }

    public static /* synthetic */ void A0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                i11 = 2;
                break;
            case 12:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = Constants.NAME;
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "supertypes";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 8:
                objArr[0] = "constructors";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 12:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 9:
                objArr[1] = "getAnnotations";
                break;
            case 10:
                objArr[1] = "getTypeConstructor";
                break;
            case 11:
                objArr[1] = "getConstructors";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 14:
                objArr[1] = "getStaticScope";
                break;
            case 15:
                objArr[1] = "getKind";
                break;
            case 16:
                objArr[1] = "getModality";
                break;
            case 17:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i10) {
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                break;
            case 12:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                throw new IllegalStateException(str2);
            case 12:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean D() {
        return false;
    }

    @Override // p394yd.InterfaceC3383v
    public final boolean F0() {
        return false;
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean I0() {
        return false;
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public final Collection<InterfaceC3364b> J() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        A0(19);
        throw null;
    }

    @Override // Bd.E
    @NotNull
    public final Zd.l K(@NotNull p174kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
        if (gVar == null) {
            A0(12);
            throw null;
        }
        Zd.l lVar = this.f775l;
        if (lVar != null) {
            return lVar;
        }
        A0(13);
        throw null;
    }

    public final void K0(@NotNull Zd.l lVar, @NotNull Set set, @Nullable C0543k c0543k) {
        if (lVar == null) {
            A0(7);
            throw null;
        }
        if (set == null) {
            A0(8);
            throw null;
        }
        this.f775l = lVar;
        this.f776m = set;
        this.f777n = c0543k;
    }

    @Override // p394yd.InterfaceC3383v
    public final boolean L() {
        return false;
    }

    @Override // p394yd.InterfaceC3367e
    public final boolean M() {
        return false;
    }

    @Override // p394yd.InterfaceC3364b
    public final p174kotlin.reflect.jvm.internal.impl.descriptors.b R() {
        return this.f777n;
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public final Zd.l S() {
        Zd.l.b bVar = Zd.l.b.f10414b;
        if (bVar != null) {
            return bVar;
        }
        A0(14);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b
    @Nullable
    public final InterfaceC3364b V() {
        return null;
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public final ClassKind f() {
        ClassKind classKind = this.f773j;
        if (classKind != null) {
            return classKind;
        }
        A0(15);
        throw null;
    }

    @Override // p409zd.a
    @NotNull
    public final p409zd.g getAnnotations() {
        p409zd.g.f38359k3.getClass();
        zd.g.a.C0515a c0515a = zd.g.a.f38361b;
        if (c0515a != null) {
            return c0515a;
        }
        A0(9);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b, p394yd.InterfaceC3383v, p394yd.InterfaceC3373k
    @NotNull
    public final AbstractC3377o getVisibility() {
        C3376n.h hVar = C3376n.f38046e;
        if (hVar != null) {
            return hVar;
        }
        A0(17);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean isInline() {
        return false;
    }

    @Override // p394yd.InterfaceC3366d
    @NotNull
    public final p0 k() {
        C3060s c3060s = this.f774k;
        if (c3060s != null) {
            return c3060s;
        }
        A0(10);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b, p394yd.InterfaceC3383v
    @NotNull
    public final Modality l() {
        Modality modality = this.f772i;
        if (modality != null) {
            return modality;
        }
        A0(16);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public final Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.b> m() {
        Set<p174kotlin.reflect.jvm.internal.impl.descriptors.b> set = this.f776m;
        if (set != null) {
            return set;
        }
        A0(11);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean n() {
        return false;
    }

    public String toString() {
        return "class " + getName();
    }

    @Override // p394yd.InterfaceC3364b, p394yd.InterfaceC3367e
    @NotNull
    public final List<p394yd.Y> v() {
        List<p394yd.Y> listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        A0(18);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean z() {
        return false;
    }

    @Override // p394yd.InterfaceC3364b
    @Nullable
    public final d0<p174kotlin.reflect.jvm.internal.impl.types.Y> z0() {
        return null;
    }
}
