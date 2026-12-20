package Bd;

import com.huawei.hms.api.ConnectionResult;
import io.flutter.Build;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p174kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import p174kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import p174kotlin.reflect.jvm.internal.impl.types.AbstractC3056n;
import p174kotlin.reflect.jvm.internal.impl.types.C3060s;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p394yd.AbstractC3377o;
import p394yd.C3376n;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;
import p394yd.d0;

/* JADX INFO: renamed from: Bd.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class C0550s extends AbstractC0544l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C3060s f783i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f784j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p174kotlin.reflect.jvm.internal.impl.storage.i<Set<p174kotlin.reflect.jvm.internal.impl.name.f>> f785k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p409zd.g f786l;

    /* JADX INFO: renamed from: Bd.s$a */
    /* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
    public class a extends Zd.m {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p174kotlin.reflect.jvm.internal.impl.storage.g<p174kotlin.reflect.jvm.internal.impl.name.f, Collection<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.g>> f787b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p174kotlin.reflect.jvm.internal.impl.storage.g<p174kotlin.reflect.jvm.internal.impl.name.f, Collection<? extends p394yd.M>> f788c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p174kotlin.reflect.jvm.internal.impl.storage.i<Collection<InterfaceC3369g>> f789d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ C0550s f790e;

        /* JADX INFO: renamed from: Bd.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
        public class C0010a implements Function1<p174kotlin.reflect.jvm.internal.impl.name.f, Collection<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.g>> {
            public C0010a(C0550s c0550s) {
            }

            @Override // p174kotlin.jvm.functions.Function1
            public final Collection<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.g> invoke(p174kotlin.reflect.jvm.internal.impl.name.f fVar) {
                p174kotlin.reflect.jvm.internal.impl.name.f fVar2 = fVar;
                a aVar = a.this;
                if (fVar2 != null) {
                    return aVar.j(fVar2, aVar.i().g(fVar2, NoLookupLocation.FOR_NON_TRACKED_SCOPE));
                }
                aVar.getClass();
                a.h(8);
                throw null;
            }
        }

        /* JADX INFO: renamed from: Bd.s$a$b */
        /* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
        public class b implements Function1<p174kotlin.reflect.jvm.internal.impl.name.f, Collection<? extends p394yd.M>> {
            public b(C0550s c0550s) {
            }

            @Override // p174kotlin.jvm.functions.Function1
            public final Collection<? extends p394yd.M> invoke(p174kotlin.reflect.jvm.internal.impl.name.f fVar) {
                p174kotlin.reflect.jvm.internal.impl.name.f fVar2 = fVar;
                a aVar = a.this;
                if (fVar2 != null) {
                    return aVar.j(fVar2, aVar.i().b(fVar2, NoLookupLocation.FOR_NON_TRACKED_SCOPE));
                }
                aVar.getClass();
                a.h(4);
                throw null;
            }
        }

        /* JADX INFO: renamed from: Bd.s$a$c */
        /* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
        public class c implements Function0<Collection<InterfaceC3369g>> {
            public c(C0550s c0550s) {
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Collection<InterfaceC3369g> invoke() {
                a aVar = a.this;
                aVar.getClass();
                HashSet hashSet = new HashSet();
                for (p174kotlin.reflect.jvm.internal.impl.name.f fVar : aVar.f790e.f785k.invoke()) {
                    NoLookupLocation noLookupLocation = NoLookupLocation.FOR_NON_TRACKED_SCOPE;
                    hashSet.addAll(aVar.g(fVar, noLookupLocation));
                    hashSet.addAll(aVar.b(fVar, noLookupLocation));
                }
                return hashSet;
            }
        }

        public a(@NotNull C0550s c0550s, p174kotlin.reflect.jvm.internal.impl.storage.n nVar) {
            if (nVar == null) {
                h(0);
                throw null;
            }
            this.f790e = c0550s;
            this.f787b = nVar.h(new C0010a(c0550s));
            this.f788c = nVar.h(new b(c0550s));
            this.f789d = nVar.e(new c(c0550s));
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0014  */
        public static /* synthetic */ void h(int i10) {
            String str;
            int i11;
            if (i10 != 3 && i10 != 7 && i10 != 9 && i10 != 12) {
                switch (i10) {
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        str = "@NotNull method %s.%s must not return null";
                        break;
                    default:
                        str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                        break;
                }
            } else {
                str = "@NotNull method %s.%s must not return null";
            }
            if (i10 != 3 && i10 != 7 && i10 != 9 && i10 != 12) {
                switch (i10) {
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        i11 = 2;
                        break;
                    default:
                        i11 = 3;
                        break;
                }
            } else {
                i11 = 2;
            }
            Object[] objArr = new Object[i11];
            switch (i10) {
                case 1:
                case 4:
                case 5:
                case 8:
                case 10:
                    objArr[0] = Constants.NAME;
                    break;
                case 2:
                case 6:
                    objArr[0] = "location";
                    break;
                case 3:
                case 7:
                case 9:
                case 12:
                case 15:
                case 16:
                case 17:
                case 18:
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                    break;
                case 11:
                    objArr[0] = "fromSupertypes";
                    break;
                case 13:
                    objArr[0] = "kindFilter";
                    break;
                case 14:
                    objArr[0] = "nameFilter";
                    break;
                case 20:
                    objArr[0] = "p";
                    break;
                default:
                    objArr[0] = "storageManager";
                    break;
            }
            if (i10 == 3) {
                objArr[1] = "getContributedVariables";
            } else if (i10 == 7) {
                objArr[1] = "getContributedFunctions";
            } else if (i10 == 9) {
                objArr[1] = "getSupertypeScope";
            } else if (i10 != 12) {
                switch (i10) {
                    case 15:
                        objArr[1] = "getContributedDescriptors";
                        break;
                    case 16:
                        objArr[1] = "computeAllDeclarations";
                        break;
                    case 17:
                        objArr[1] = "getFunctionNames";
                        break;
                    case 18:
                        objArr[1] = "getClassifierNames";
                        break;
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        objArr[1] = "getVariableNames";
                        break;
                    default:
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                        break;
                }
            } else {
                objArr[1] = "resolveFakeOverrides";
            }
            switch (i10) {
                case 1:
                case 2:
                    objArr[2] = "getContributedVariables";
                    break;
                case 3:
                case 7:
                case 9:
                case 12:
                case 15:
                case 16:
                case 17:
                case 18:
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    break;
                case 4:
                    objArr[2] = "computeProperties";
                    break;
                case 5:
                case 6:
                    objArr[2] = "getContributedFunctions";
                    break;
                case 8:
                    objArr[2] = "computeFunctions";
                    break;
                case 10:
                case 11:
                    objArr[2] = "resolveFakeOverrides";
                    break;
                case 13:
                case 14:
                    objArr[2] = "getContributedDescriptors";
                    break;
                case 20:
                    objArr[2] = "printScopeStructure";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i10 != 3 && i10 != 7 && i10 != 9 && i10 != 12) {
                switch (i10) {
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        break;
                    default:
                        throw new IllegalArgumentException(str2);
                }
            }
            throw new IllegalStateException(str2);
        }

        @Override // Zd.m, Zd.l
        @NotNull
        public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> a() {
            Set<p174kotlin.reflect.jvm.internal.impl.name.f> setInvoke = this.f790e.f785k.invoke();
            if (setInvoke != null) {
                return setInvoke;
            }
            h(17);
            throw null;
        }

        @Override // Zd.m, Zd.l
        @NotNull
        public final Collection b(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull NoLookupLocation noLookupLocation) {
            if (fVar == null) {
                h(1);
                throw null;
            }
            if (noLookupLocation == null) {
                h(2);
                throw null;
            }
            Collection collection = (Collection) ((LockBasedStorageManager.k) this.f788c).invoke(fVar);
            if (collection != null) {
                return collection;
            }
            h(3);
            throw null;
        }

        @Override // Zd.m, Zd.l
        @NotNull
        public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> c() {
            Set<p174kotlin.reflect.jvm.internal.impl.name.f> setInvoke = this.f790e.f785k.invoke();
            if (setInvoke != null) {
                return setInvoke;
            }
            h(19);
            throw null;
        }

        @Override // Zd.m, Zd.o
        @NotNull
        public final Collection<InterfaceC3369g> d(@NotNull Zd.d dVar, @NotNull Function1<? super p174kotlin.reflect.jvm.internal.impl.name.f, Boolean> function1) {
            if (dVar == null) {
                h(13);
                throw null;
            }
            if (function1 == null) {
                h(14);
                throw null;
            }
            Collection<InterfaceC3369g> collectionInvoke = this.f789d.invoke();
            if (collectionInvoke != null) {
                return collectionInvoke;
            }
            h(15);
            throw null;
        }

        @Override // Zd.m, Zd.l
        @NotNull
        public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> e() {
            Set<p174kotlin.reflect.jvm.internal.impl.name.f> setEmptySet = Collections.emptySet();
            if (setEmptySet != null) {
                return setEmptySet;
            }
            h(18);
            throw null;
        }

        @Override // Zd.m, Zd.l
        @NotNull
        public final Collection<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.g> g(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Gd.b bVar) {
            if (fVar == null) {
                h(5);
                throw null;
            }
            if (bVar == null) {
                h(6);
                throw null;
            }
            Collection<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.g> collection = (Collection) ((LockBasedStorageManager.k) this.f787b).invoke(fVar);
            if (collection != null) {
                return collection;
            }
            h(7);
            throw null;
        }

        @NotNull
        public final Zd.l i() {
            Zd.l lVarS = ((AbstractC3056n) this.f790e.k()).n().iterator().next().s();
            if (lVarS != null) {
                return lVarS;
            }
            h(9);
            throw null;
        }

        @NotNull
        public final LinkedHashSet j(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Collection collection) {
            if (fVar == null) {
                h(10);
                throw null;
            }
            if (collection == null) {
                h(11);
                throw null;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            OverridingUtil.f32619f.j(fVar, collection, Collections.emptySet(), this.f790e, new C0551t(this, linkedHashSet));
            return linkedHashSet;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private C0550s(@NotNull p174kotlin.reflect.jvm.internal.impl.storage.n nVar, @NotNull InterfaceC3364b interfaceC3364b, @NotNull p174kotlin.reflect.jvm.internal.impl.types.P p10, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull p174kotlin.reflect.jvm.internal.impl.storage.i<Set<p174kotlin.reflect.jvm.internal.impl.name.f>> iVar, @NotNull p409zd.g gVar, @NotNull p394yd.T t10) {
        super(nVar, interfaceC3364b, fVar, t10, false);
        if (nVar == null) {
            A0(6);
            throw null;
        }
        if (interfaceC3364b == null) {
            A0(7);
            throw null;
        }
        if (p10 == null) {
            A0(8);
            throw null;
        }
        if (fVar == null) {
            A0(9);
            throw null;
        }
        if (iVar == null) {
            A0(10);
            throw null;
        }
        if (gVar == null) {
            A0(11);
            throw null;
        }
        if (t10 == null) {
            A0(12);
            throw null;
        }
        this.f786l = gVar;
        this.f783i = new C3060s(this, Collections.emptyList(), Collections.singleton(p10), nVar);
        this.f784j = new a(this, nVar);
        this.f785k = iVar;
    }

    public static /* synthetic */ void A0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 20:
            case 21:
            case Build.API_LEVELS.API_22 /* 22 */:
            case Build.API_LEVELS.API_23 /* 23 */:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 20:
            case 21:
            case Build.API_LEVELS.API_22 /* 22 */:
            case Build.API_LEVELS.API_23 /* 23 */:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "enumClass";
                break;
            case 2:
            case 9:
                objArr[0] = Constants.NAME;
                break;
            case 3:
            case 10:
                objArr[0] = "enumMemberNames";
                break;
            case 4:
            case 11:
                objArr[0] = "annotations";
                break;
            case 5:
            case 12:
                objArr[0] = "source";
                break;
            case 6:
            default:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "containingClass";
                break;
            case 8:
                objArr[0] = "supertype";
                break;
            case 13:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 20:
            case 21:
            case Build.API_LEVELS.API_22 /* 22 */:
            case Build.API_LEVELS.API_23 /* 23 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i10) {
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getConstructors";
                break;
            case 17:
                objArr[1] = "getTypeConstructor";
                break;
            case 18:
                objArr[1] = "getKind";
                break;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                objArr[1] = "getModality";
                break;
            case 20:
                objArr[1] = "getVisibility";
                break;
            case 21:
                objArr[1] = "getAnnotations";
                break;
            case Build.API_LEVELS.API_22 /* 22 */:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case Build.API_LEVELS.API_23 /* 23 */:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i10) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "<init>";
                break;
            case 13:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 20:
            case 21:
            case Build.API_LEVELS.API_22 /* 22 */:
            case Build.API_LEVELS.API_23 /* 23 */:
                break;
            default:
                objArr[2] = "create";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 20:
            case 21:
            case Build.API_LEVELS.API_22 /* 22 */:
            case Build.API_LEVELS.API_23 /* 23 */:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @NotNull
    public static C0550s K0(@NotNull p174kotlin.reflect.jvm.internal.impl.storage.n nVar, @NotNull InterfaceC3364b interfaceC3364b, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull p174kotlin.reflect.jvm.internal.impl.storage.i<Set<p174kotlin.reflect.jvm.internal.impl.name.f>> iVar, @NotNull p409zd.g gVar, @NotNull p394yd.T t10) {
        if (nVar == null) {
            A0(0);
            throw null;
        }
        if (interfaceC3364b == null) {
            A0(1);
            throw null;
        }
        if (fVar == null) {
            A0(2);
            throw null;
        }
        if (iVar == null) {
            A0(3);
            throw null;
        }
        if (t10 != null) {
            return new C0550s(nVar, interfaceC3364b, interfaceC3364b.u(), fVar, iVar, gVar, t10);
        }
        A0(5);
        throw null;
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
        A0(23);
        throw null;
    }

    @Override // Bd.E
    @NotNull
    public final Zd.l K(@NotNull p174kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
        if (gVar == null) {
            A0(13);
            throw null;
        }
        a aVar = this.f784j;
        if (aVar != null) {
            return aVar;
        }
        A0(14);
        throw null;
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
        A0(15);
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
        ClassKind classKind = ClassKind.ENUM_ENTRY;
        if (classKind != null) {
            return classKind;
        }
        A0(18);
        throw null;
    }

    @Override // p409zd.a
    @NotNull
    public final p409zd.g getAnnotations() {
        p409zd.g gVar = this.f786l;
        if (gVar != null) {
            return gVar;
        }
        A0(21);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b, p394yd.InterfaceC3383v, p394yd.InterfaceC3373k
    @NotNull
    public final AbstractC3377o getVisibility() {
        C3376n.h hVar = C3376n.f38046e;
        if (hVar != null) {
            return hVar;
        }
        A0(20);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean isInline() {
        return false;
    }

    @Override // p394yd.InterfaceC3366d
    @NotNull
    public final p0 k() {
        C3060s c3060s = this.f783i;
        if (c3060s != null) {
            return c3060s;
        }
        A0(17);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b, p394yd.InterfaceC3383v
    @NotNull
    public final Modality l() {
        Modality modality = Modality.FINAL;
        if (modality != null) {
            return modality;
        }
        A0(19);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public final Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.b> m() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        A0(16);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean n() {
        return false;
    }

    public final String toString() {
        return "enum entry " + getName();
    }

    @Override // p394yd.InterfaceC3364b, p394yd.InterfaceC3367e
    @NotNull
    public final List<p394yd.Y> v() {
        List<p394yd.Y> listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        A0(22);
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
