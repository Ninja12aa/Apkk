package Bd;

import com.huawei.hms.api.ConnectionResult;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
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

/* JADX INFO: compiled from: MutableClassDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class J extends AbstractC0544l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ClassKind f652i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f653j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Modality f654k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C3376n.h f655l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C3060s f656m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList f657n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f658o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p174kotlin.reflect.jvm.internal.impl.storage.n f659p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(@NotNull InterfaceC3369g interfaceC3369g, @NotNull ClassKind classKind, boolean z10, boolean z11, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull p394yd.T t10, @NotNull p174kotlin.reflect.jvm.internal.impl.storage.n nVar) {
        super(nVar, interfaceC3369g, fVar, t10, z11);
        if (interfaceC3369g == null) {
            A0(0);
            throw null;
        }
        if (classKind == null) {
            A0(1);
            throw null;
        }
        if (fVar == null) {
            A0(2);
            throw null;
        }
        if (t10 == null) {
            A0(3);
            throw null;
        }
        if (nVar == null) {
            A0(4);
            throw null;
        }
        this.f658o = new ArrayList();
        this.f659p = nVar;
        this.f652i = classKind;
        this.f653j = z10;
    }

    public static /* synthetic */ void A0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                i11 = 2;
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "kind";
                break;
            case 2:
                objArr[0] = Constants.NAME;
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 6:
                objArr[0] = "modality";
                break;
            case 9:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "supertype";
                break;
            case 14:
                objArr[0] = "typeParameters";
                break;
            case 16:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 5:
                objArr[1] = "getAnnotations";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 7:
                objArr[1] = "getModality";
                break;
            case 8:
                objArr[1] = "getKind";
                break;
            case 10:
                objArr[1] = "getVisibility";
                break;
            case 11:
                objArr[1] = "getTypeConstructor";
                break;
            case 13:
                objArr[1] = "getConstructors";
                break;
            case 15:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 17:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 18:
                objArr[1] = "getStaticScope";
                break;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                break;
            case 6:
                objArr[2] = "setModality";
                break;
            case 9:
                objArr[2] = "setVisibility";
                break;
            case 12:
                objArr[2] = "addSupertype";
                break;
            case 14:
                objArr[2] = "setTypeParameterDescriptors";
                break;
            case 16:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                throw new IllegalStateException(str2);
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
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
            A0(16);
            throw null;
        }
        Zd.l.b bVar = Zd.l.b.f10414b;
        if (bVar != null) {
            return bVar;
        }
        A0(17);
        throw null;
    }

    @Override // p394yd.InterfaceC3383v
    public final boolean L() {
        return false;
    }

    @Override // p394yd.InterfaceC3367e
    public final boolean M() {
        return this.f653j;
    }

    @Override // p394yd.InterfaceC3364b
    @Nullable
    public final p174kotlin.reflect.jvm.internal.impl.descriptors.b R() {
        return null;
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public final Zd.l S() {
        Zd.l.b bVar = Zd.l.b.f10414b;
        if (bVar != null) {
            return bVar;
        }
        A0(18);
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
        ClassKind classKind = this.f652i;
        if (classKind != null) {
            return classKind;
        }
        A0(8);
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
        A0(5);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b, p394yd.InterfaceC3383v, p394yd.InterfaceC3373k
    @NotNull
    public final AbstractC3377o getVisibility() {
        C3376n.h hVar = this.f655l;
        if (hVar != null) {
            return hVar;
        }
        A0(10);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean isInline() {
        return false;
    }

    @Override // p394yd.InterfaceC3366d
    @NotNull
    public final p0 k() {
        C3060s c3060s = this.f656m;
        if (c3060s != null) {
            return c3060s;
        }
        A0(11);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b, p394yd.InterfaceC3383v
    @NotNull
    public final Modality l() {
        Modality modality = this.f654k;
        if (modality != null) {
            return modality;
        }
        A0(7);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public final Collection m() {
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet != null) {
            return setEmptySet;
        }
        A0(13);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean n() {
        return false;
    }

    public final String toString() {
        return AbstractC0547o.K(this);
    }

    @Override // p394yd.InterfaceC3364b, p394yd.InterfaceC3367e
    @NotNull
    public final List<p394yd.Y> v() {
        ArrayList arrayList = this.f657n;
        if (arrayList != null) {
            return arrayList;
        }
        A0(15);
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
