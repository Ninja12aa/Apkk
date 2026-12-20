package Bd;

import com.appsflyer.attribution.RequestError;
import com.huawei.hms.api.ConnectionResult;
import com.medallia.digital.mobilesdk.S0;
import io.flutter.Build;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import p174kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.z0;
import p394yd.AbstractC3374l;
import p394yd.AbstractC3377o;
import p394yd.C3376n;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3371i;
import p394yd.f0;

/* JADX INFO: renamed from: Bd.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FunctionDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0555x extends AbstractC0548p implements p174kotlin.reflect.jvm.internal.impl.descriptors.e {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final p174kotlin.reflect.jvm.internal.impl.descriptors.e f799A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final CallableMemberDescriptor.Kind f800B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    @Nullable
    public p174kotlin.reflect.jvm.internal.impl.descriptors.e f801C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public Map<p174kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0393a<?>, Object> f802D;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<p394yd.Y> f803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<f0> f804f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p174kotlin.reflect.jvm.internal.impl.types.P f805g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List<p394yd.P> f806h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Q f807i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p394yd.P f808j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Modality f809k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AbstractC3377o f810l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f811m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f812n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f813o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f814p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f815q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f816r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f817s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f818t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f819u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f820v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f821w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f822x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Collection<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.e> f823y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public volatile C0553v f824z;

    /* JADX INFO: renamed from: Bd.x$a */
    /* JADX INFO: compiled from: FunctionDescriptorImpl.java */
    public class a implements kotlin.reflect.jvm.internal.impl.descriptors.e.a<p174kotlin.reflect.jvm.internal.impl.descriptors.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public z0 f825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public InterfaceC3369g f826b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public Modality f827c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public AbstractC3377o f828d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public p174kotlin.reflect.jvm.internal.impl.descriptors.e f829e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public CallableMemberDescriptor.Kind f830f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NotNull
        public List<f0> f831g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @NotNull
        public final List<p394yd.P> f832h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Nullable
        public p394yd.P f833i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @Nullable
        public p394yd.P f834j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @NotNull
        public p174kotlin.reflect.jvm.internal.impl.types.P f835k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @Nullable
        public p174kotlin.reflect.jvm.internal.impl.name.f f836l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f837m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f838n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f839o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f840p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f841q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public EmptyList f842r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public p409zd.g f843s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public boolean f844t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final LinkedHashMap f845u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Boolean f846v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public boolean f847w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ AbstractC0555x f848x;

        public a(@NotNull AbstractC0555x abstractC0555x, @NotNull z0 z0Var, @NotNull InterfaceC3369g interfaceC3369g, @NotNull Modality modality, @NotNull AbstractC3377o abstractC3377o, @NotNull CallableMemberDescriptor.Kind kind, @NotNull List<f0> list, @Nullable List<p394yd.P> list2, @NotNull p394yd.P p10, @Nullable p174kotlin.reflect.jvm.internal.impl.types.P p11, p174kotlin.reflect.jvm.internal.impl.name.f fVar) {
            if (z0Var == null) {
                t(0);
                throw null;
            }
            if (interfaceC3369g == null) {
                t(1);
                throw null;
            }
            if (modality == null) {
                t(2);
                throw null;
            }
            if (abstractC3377o == null) {
                t(3);
                throw null;
            }
            if (kind == null) {
                t(4);
                throw null;
            }
            if (list == null) {
                t(5);
                throw null;
            }
            if (list2 == null) {
                t(6);
                throw null;
            }
            if (p11 == null) {
                t(7);
                throw null;
            }
            this.f848x = abstractC0555x;
            this.f829e = null;
            this.f834j = abstractC0555x.f808j;
            this.f837m = true;
            this.f838n = false;
            this.f839o = false;
            this.f840p = false;
            this.f841q = abstractC0555x.f818t;
            this.f842r = null;
            this.f843s = null;
            this.f844t = abstractC0555x.f819u;
            this.f845u = new LinkedHashMap();
            this.f846v = null;
            this.f847w = false;
            this.f825a = z0Var;
            this.f826b = interfaceC3369g;
            this.f827c = modality;
            this.f828d = abstractC3377o;
            this.f830f = kind;
            this.f831g = list;
            this.f832h = list2;
            this.f833i = p10;
            this.f835k = p11;
            this.f836l = fVar;
        }

        public static /* synthetic */ void t(int i10) {
            String str;
            int i11;
            switch (i10) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case Build.API_LEVELS.API_22 /* 22 */:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case Build.API_LEVELS.API_33 /* 33 */:
                case Build.API_LEVELS.API_34 /* 34 */:
                case Build.API_LEVELS.API_36 /* 36 */:
                case 38:
                case RequestError.NETWORK_FAILURE /* 40 */:
                case RequestError.NO_DEV_KEY /* 41 */:
                case 42:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                case 21:
                case Build.API_LEVELS.API_23 /* 23 */:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
            switch (i10) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case Build.API_LEVELS.API_22 /* 22 */:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case Build.API_LEVELS.API_33 /* 33 */:
                case Build.API_LEVELS.API_34 /* 34 */:
                case Build.API_LEVELS.API_36 /* 36 */:
                case 38:
                case RequestError.NETWORK_FAILURE /* 40 */:
                case RequestError.NO_DEV_KEY /* 41 */:
                case 42:
                    i11 = 2;
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                case 21:
                case Build.API_LEVELS.API_23 /* 23 */:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    i11 = 3;
                    break;
            }
            Object[] objArr = new Object[i11];
            switch (i10) {
                case 1:
                    objArr[0] = "newOwner";
                    break;
                case 2:
                    objArr[0] = "newModality";
                    break;
                case 3:
                    objArr[0] = "newVisibility";
                    break;
                case 4:
                case 14:
                    objArr[0] = "kind";
                    break;
                case 5:
                    objArr[0] = "newValueParameterDescriptors";
                    break;
                case 6:
                    objArr[0] = "newContextReceiverParameters";
                    break;
                case 7:
                    objArr[0] = "newReturnType";
                    break;
                case 8:
                    objArr[0] = "owner";
                    break;
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case Build.API_LEVELS.API_22 /* 22 */:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case Build.API_LEVELS.API_33 /* 33 */:
                case Build.API_LEVELS.API_34 /* 34 */:
                case Build.API_LEVELS.API_36 /* 36 */:
                case 38:
                case RequestError.NETWORK_FAILURE /* 40 */:
                case RequestError.NO_DEV_KEY /* 41 */:
                case 42:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case 10:
                    objArr[0] = "modality";
                    break;
                case 12:
                    objArr[0] = "visibility";
                    break;
                case 17:
                    objArr[0] = Constants.NAME;
                    break;
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                case 21:
                    objArr[0] = Constants.PARAMETERS;
                    break;
                case Build.API_LEVELS.API_23 /* 23 */:
                    objArr[0] = S0.f24292a;
                    break;
                case 25:
                    objArr[0] = "contextReceiverParameters";
                    break;
                case 35:
                    objArr[0] = "additionalAnnotations";
                    break;
                case 37:
                default:
                    objArr[0] = "substitution";
                    break;
                case 39:
                    objArr[0] = "userDataKey";
                    break;
            }
            switch (i10) {
                case 9:
                    objArr[1] = "setOwner";
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                case 21:
                case Build.API_LEVELS.API_23 /* 23 */:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case 11:
                    objArr[1] = "setModality";
                    break;
                case 13:
                    objArr[1] = "setVisibility";
                    break;
                case 15:
                    objArr[1] = "setKind";
                    break;
                case 16:
                    objArr[1] = "setCopyOverrides";
                    break;
                case 18:
                    objArr[1] = "setName";
                    break;
                case 20:
                    objArr[1] = "setValueParameters";
                    break;
                case Build.API_LEVELS.API_22 /* 22 */:
                    objArr[1] = "setTypeParameters";
                    break;
                case 24:
                    objArr[1] = "setReturnType";
                    break;
                case 26:
                    objArr[1] = "setContextReceiverParameters";
                    break;
                case 27:
                    objArr[1] = "setExtensionReceiverParameter";
                    break;
                case 28:
                    objArr[1] = "setDispatchReceiverParameter";
                    break;
                case 29:
                    objArr[1] = "setOriginal";
                    break;
                case 30:
                    objArr[1] = "setSignatureChange";
                    break;
                case 31:
                    objArr[1] = "setPreserveSourceElement";
                    break;
                case 32:
                    objArr[1] = "setDropOriginalInContainingParts";
                    break;
                case Build.API_LEVELS.API_33 /* 33 */:
                    objArr[1] = "setHiddenToOvercomeSignatureClash";
                    break;
                case Build.API_LEVELS.API_34 /* 34 */:
                    objArr[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                    break;
                case Build.API_LEVELS.API_36 /* 36 */:
                    objArr[1] = "setAdditionalAnnotations";
                    break;
                case 38:
                    objArr[1] = "setSubstitution";
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    objArr[1] = "putUserData";
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    objArr[1] = "getSubstitution";
                    break;
                case 42:
                    objArr[1] = "setJustForTypeSubstitution";
                    break;
            }
            switch (i10) {
                case 8:
                    objArr[2] = "setOwner";
                    break;
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case Build.API_LEVELS.API_22 /* 22 */:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case Build.API_LEVELS.API_33 /* 33 */:
                case Build.API_LEVELS.API_34 /* 34 */:
                case Build.API_LEVELS.API_36 /* 36 */:
                case 38:
                case RequestError.NETWORK_FAILURE /* 40 */:
                case RequestError.NO_DEV_KEY /* 41 */:
                case 42:
                    break;
                case 10:
                    objArr[2] = "setModality";
                    break;
                case 12:
                    objArr[2] = "setVisibility";
                    break;
                case 14:
                    objArr[2] = "setKind";
                    break;
                case 17:
                    objArr[2] = "setName";
                    break;
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    objArr[2] = "setValueParameters";
                    break;
                case 21:
                    objArr[2] = "setTypeParameters";
                    break;
                case Build.API_LEVELS.API_23 /* 23 */:
                    objArr[2] = "setReturnType";
                    break;
                case 25:
                    objArr[2] = "setContextReceiverParameters";
                    break;
                case 35:
                    objArr[2] = "setAdditionalAnnotations";
                    break;
                case 37:
                    objArr[2] = "setSubstitution";
                    break;
                case 39:
                    objArr[2] = "putUserData";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            switch (i10) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case Build.API_LEVELS.API_22 /* 22 */:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case Build.API_LEVELS.API_33 /* 33 */:
                case Build.API_LEVELS.API_34 /* 34 */:
                case Build.API_LEVELS.API_36 /* 36 */:
                case 38:
                case RequestError.NETWORK_FAILURE /* 40 */:
                case RequestError.NO_DEV_KEY /* 41 */:
                case 42:
                    throw new IllegalStateException(str2);
                case 10:
                case 12:
                case 14:
                case 17:
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                case 21:
                case Build.API_LEVELS.API_23 /* 23 */:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    throw new IllegalArgumentException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.e.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.e.a a(@NotNull EmptyList emptyList) {
            if (emptyList != null) {
                this.f842r = emptyList;
                return this;
            }
            t(21);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.e.a
        @Nullable
        public final p174kotlin.reflect.jvm.internal.impl.descriptors.e b() {
            return this.f848x.L0(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.e.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.e.a c(@NotNull List list) {
            if (list != null) {
                this.f831g = list;
                return this;
            }
            t(19);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.e.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.e.a d(@Nullable p174kotlin.reflect.jvm.internal.impl.descriptors.b bVar) {
            this.f829e = bVar;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.e.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.e.a e(@NotNull InterfaceC3364b interfaceC3364b) {
            if (interfaceC3364b != null) {
                this.f826b = interfaceC3364b;
                return this;
            }
            t(8);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.e.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.e.a f(@NotNull p409zd.g gVar) {
            if (gVar != null) {
                this.f843s = gVar;
                return this;
            }
            t(35);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.e.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.e.a g(@NotNull Modality modality) {
            if (modality != null) {
                this.f827c = modality;
                return this;
            }
            t(10);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.e.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.e.a h() {
            this.f839o = true;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.e.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.e.a i(@NotNull p174kotlin.reflect.jvm.internal.impl.types.P p10) {
            if (p10 != null) {
                this.f835k = p10;
                return this;
            }
            t(23);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.e.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.e.a j(@Nullable p394yd.P p10) {
            this.f834j = p10;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.e.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.e.a k(@NotNull AbstractC3377o abstractC3377o) {
            if (abstractC3377o != null) {
                this.f828d = abstractC3377o;
                return this;
            }
            t(12);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.e.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.e.a l() {
            this.f844t = true;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.e.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.e.a m() {
            this.f837m = false;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.e.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.e.a n(@NotNull z0 z0Var) {
            if (z0Var != null) {
                this.f825a = z0Var;
                return this;
            }
            t(37);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.e.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.e.a o() {
            this.f841q = true;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.e.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.e.a p(@NotNull CallableMemberDescriptor.Kind kind) {
            if (kind != null) {
                this.f830f = kind;
                return this;
            }
            t(14);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.e.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.e.a q(@NotNull JavaMethodDescriptor.b bVar) {
            Boolean bool = Boolean.TRUE;
            if (bVar != null) {
                this.f845u.put(bVar, bool);
                return this;
            }
            t(39);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.e.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.e.a r(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar) {
            if (fVar != null) {
                this.f836l = fVar;
                return this;
            }
            t(17);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.e.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.e.a s() {
            this.f838n = true;
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0555x(@NotNull InterfaceC3369g interfaceC3369g, @Nullable p174kotlin.reflect.jvm.internal.impl.descriptors.e eVar, @NotNull p409zd.g gVar, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull CallableMemberDescriptor.Kind kind, @NotNull p394yd.T t10) {
        super(interfaceC3369g, gVar, fVar, t10);
        if (interfaceC3369g == null) {
            H(0);
            throw null;
        }
        if (gVar == null) {
            H(1);
            throw null;
        }
        if (fVar == null) {
            H(2);
            throw null;
        }
        if (kind == null) {
            H(3);
            throw null;
        }
        if (t10 == null) {
            H(4);
            throw null;
        }
        this.f810l = C3376n.f38050i;
        this.f811m = false;
        this.f812n = false;
        this.f813o = false;
        this.f814p = false;
        this.f815q = false;
        this.f816r = false;
        this.f817s = false;
        this.f818t = false;
        this.f819u = false;
        this.f820v = false;
        this.f821w = true;
        this.f822x = false;
        this.f823y = null;
        this.f824z = null;
        this.f801C = null;
        this.f802D = null;
        this.f799A = eVar == null ? this : eVar;
        this.f800B = kind;
    }

    public static /* synthetic */ void H(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 20:
            case 21:
            case Build.API_LEVELS.API_23 /* 23 */:
            case 26:
            case 27:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case Build.API_LEVELS.API_22 /* 22 */:
            case 24:
            case 25:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 20:
            case 21:
            case Build.API_LEVELS.API_23 /* 23 */:
            case 26:
            case 27:
                i11 = 2;
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case Build.API_LEVELS.API_22 /* 22 */:
            case 24:
            case 25:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = Constants.NAME;
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "source";
                break;
            case 5:
                objArr[0] = "contextReceiverParameters";
                break;
            case 6:
                objArr[0] = "typeParameters";
                break;
            case 7:
            case 28:
            case 30:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 8:
            case 10:
                objArr[0] = "visibility";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 20:
            case 21:
            case Build.API_LEVELS.API_23 /* 23 */:
            case 26:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 11:
                objArr[0] = "unsubstitutedReturnType";
                break;
            case 12:
                objArr[0] = "extensionReceiverParameter";
                break;
            case 17:
                objArr[0] = "overriddenDescriptors";
                break;
            case Build.API_LEVELS.API_22 /* 22 */:
                objArr[0] = "originalSubstitutor";
                break;
            case 24:
            case 29:
            case 31:
                objArr[0] = "substitutor";
                break;
            case 25:
                objArr[0] = "configuration";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 9:
                objArr[1] = "initialize";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case Build.API_LEVELS.API_22 /* 22 */:
            case 24:
            case 25:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 14:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 15:
                objArr[1] = "getModality";
                break;
            case 16:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getTypeParameters";
                break;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                objArr[1] = "getValueParameters";
                break;
            case 20:
                objArr[1] = "getOriginal";
                break;
            case 21:
                objArr[1] = "getKind";
                break;
            case Build.API_LEVELS.API_23 /* 23 */:
                objArr[1] = "newCopyBuilder";
                break;
            case 26:
                objArr[1] = "copy";
                break;
            case 27:
                objArr[1] = "getSourceToUseForCopy";
                break;
        }
        switch (i10) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 20:
            case 21:
            case Build.API_LEVELS.API_23 /* 23 */:
            case 26:
            case 27:
                break;
            case 10:
                objArr[2] = "setVisibility";
                break;
            case 11:
                objArr[2] = "setReturnType";
                break;
            case 12:
                objArr[2] = "setExtensionReceiverParameter";
                break;
            case 17:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case Build.API_LEVELS.API_22 /* 22 */:
                objArr[2] = "substitute";
                break;
            case 24:
                objArr[2] = "newCopyBuilder";
                break;
            case 25:
                objArr[2] = "doSubstitute";
                break;
            case 28:
            case 29:
            case 30:
            case 31:
                objArr[2] = "getSubstitutedValueParameters";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 20:
            case 21:
            case Build.API_LEVELS.API_23 /* 23 */:
            case 26:
            case 27:
                throw new IllegalStateException(str2);
            case 10:
            case 11:
            case 12:
            case 17:
            case Build.API_LEVELS.API_22 /* 22 */:
            case 24:
            case 25:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Nullable
    public static ArrayList M0(p174kotlin.reflect.jvm.internal.impl.descriptors.e containingDeclaration, @NotNull List list, @NotNull TypeSubstitutor typeSubstitutor, boolean z10, boolean z11, @Nullable boolean[] zArr) {
        if (list == null) {
            H(30);
            throw null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f0 f0Var = (f0) it.next();
            p174kotlin.reflect.jvm.internal.impl.types.P type = f0Var.getType();
            Variance variance = Variance.IN_VARIANCE;
            p174kotlin.reflect.jvm.internal.impl.types.P outType = typeSubstitutor.j(variance, type);
            p174kotlin.reflect.jvm.internal.impl.types.P pK0 = f0Var.k0();
            p174kotlin.reflect.jvm.internal.impl.types.P pJ = pK0 == null ? null : typeSubstitutor.j(variance, pK0);
            if (outType == null) {
                return null;
            }
            if ((outType != f0Var.getType() || pK0 != pJ) && zArr != null) {
                zArr[0] = true;
            }
            C0554w c0554w = f0Var instanceof Y.b ? new C0554w((List) ((Y.b) f0Var).f731m.getValue()) : null;
            f0 f0Var2 = z10 ? null : f0Var;
            int i10 = f0Var.i();
            p409zd.g annotations = f0Var.getAnnotations();
            p174kotlin.reflect.jvm.internal.impl.name.f name = f0Var.getName();
            boolean zU0 = f0Var.u0();
            boolean zC0 = f0Var.c0();
            boolean Z10 = f0Var.Z();
            p394yd.T source = z11 ? f0Var.j() : p394yd.T.f38018a;
            Y.f723l.getClass();
            Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
            Intrinsics.checkNotNullParameter(annotations, "annotations");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(outType, "outType");
            Intrinsics.checkNotNullParameter(source, "source");
            arrayList.add(c0554w == null ? new Y(containingDeclaration, f0Var2, i10, annotations, name, outType, zU0, zC0, Z10, pJ, source) : new Y.b(containingDeclaration, f0Var2, i10, annotations, name, outType, zU0, zC0, Z10, pJ, source, c0554w));
        }
        return arrayList;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.e
    public final boolean C0() {
        return this.f819u;
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.descriptors.e.a<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.e> D0() {
        return O0(TypeSubstitutor.f32732b);
    }

    @Override // p394yd.InterfaceC3383v
    public final boolean F0() {
        return this.f817s;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    public boolean G() {
        return this.f822x;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public p174kotlin.reflect.jvm.internal.impl.descriptors.e Y(InterfaceC3364b interfaceC3364b, Modality modality, AbstractC3374l abstractC3374l, CallableMemberDescriptor.Kind kind) {
        p174kotlin.reflect.jvm.internal.impl.descriptors.e eVarB = D0().e(interfaceC3364b).g(modality).k(abstractC3374l).p(kind).m().b();
        if (eVarB != null) {
            return eVarB;
        }
        H(26);
        throw null;
    }

    @NotNull
    public abstract AbstractC0555x K0(@NotNull InterfaceC3369g interfaceC3369g, @Nullable p174kotlin.reflect.jvm.internal.impl.descriptors.e eVar, @NotNull p409zd.g gVar, @Nullable p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull CallableMemberDescriptor.Kind kind, @NotNull p394yd.T t10);

    @Override // p394yd.InterfaceC3383v
    public final boolean L() {
        return this.f816r;
    }

    @Nullable
    public AbstractC0555x L0(@NotNull a aVar) {
        Q q10;
        AbstractC0536d abstractC0536d;
        if (aVar == null) {
            H(25);
            throw null;
        }
        boolean[] zArr = new boolean[1];
        p409zd.g gVarA = aVar.f843s != null ? p409zd.i.a(getAnnotations(), aVar.f843s) : getAnnotations();
        InterfaceC3369g interfaceC3369g = aVar.f826b;
        p174kotlin.reflect.jvm.internal.impl.descriptors.e eVar = aVar.f829e;
        CallableMemberDescriptor.Kind kind = aVar.f830f;
        p174kotlin.reflect.jvm.internal.impl.name.f fVar = aVar.f836l;
        p394yd.T tJ = aVar.f839o ? (eVar != null ? eVar : G0()).j() : p394yd.T.f38018a;
        if (tJ == null) {
            H(27);
            throw null;
        }
        AbstractC0555x abstractC0555xK0 = K0(interfaceC3369g, eVar, gVarA, fVar, kind, tJ);
        List<p394yd.Y> typeParameters = aVar.f842r;
        if (typeParameters == null) {
            typeParameters = getTypeParameters();
        }
        zArr[0] = zArr[0] | (!typeParameters.isEmpty());
        ArrayList arrayList = new ArrayList(typeParameters.size());
        TypeSubstitutor typeSubstitutorF = p174kotlin.reflect.jvm.internal.impl.types.A.f(typeParameters, aVar.f825a, abstractC0555xK0, arrayList, zArr);
        if (typeSubstitutorF == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        if (!aVar.f832h.isEmpty()) {
            int i10 = 0;
            for (p394yd.P p10 : aVar.f832h) {
                p174kotlin.reflect.jvm.internal.impl.types.P pJ = typeSubstitutorF.j(Variance.IN_VARIANCE, p10.getType());
                if (pJ == null) {
                    return null;
                }
                int i11 = i10 + 1;
                arrayList2.add(Td.h.b(abstractC0555xK0, pJ, ((p014ae.f) p10.getValue()).a(), p10.getAnnotations(), i10));
                zArr[0] = zArr[0] | (pJ != p10.getType());
                i10 = i11;
            }
        }
        p394yd.P p11 = aVar.f833i;
        if (p11 != null) {
            p174kotlin.reflect.jvm.internal.impl.types.P pJ2 = typeSubstitutorF.j(Variance.IN_VARIANCE, p11.getType());
            if (pJ2 == null) {
                return null;
            }
            Q q11 = new Q(abstractC0555xK0, new p014ae.d(abstractC0555xK0, pJ2, aVar.f833i.getValue()), aVar.f833i.getAnnotations());
            zArr[0] = (pJ2 != aVar.f833i.getType()) | zArr[0];
            q10 = q11;
        } else {
            q10 = null;
        }
        p394yd.P p12 = aVar.f834j;
        if (p12 != null) {
            AbstractC0536d abstractC0536dB = p12.b(typeSubstitutorF);
            if (abstractC0536dB == null) {
                return null;
            }
            zArr[0] = zArr[0] | (abstractC0536dB != aVar.f834j);
            abstractC0536d = abstractC0536dB;
        } else {
            abstractC0536d = null;
        }
        ArrayList arrayListM0 = M0(abstractC0555xK0, aVar.f831g, typeSubstitutorF, aVar.f840p, aVar.f839o, zArr);
        if (arrayListM0 == null) {
            return null;
        }
        p174kotlin.reflect.jvm.internal.impl.types.P pJ3 = typeSubstitutorF.j(Variance.OUT_VARIANCE, aVar.f835k);
        if (pJ3 == null) {
            return null;
        }
        boolean z10 = zArr[0] | (pJ3 != aVar.f835k);
        zArr[0] = z10;
        if (!z10 && aVar.f847w) {
            return this;
        }
        abstractC0555xK0.N0(q10, abstractC0536d, arrayList2, arrayList, arrayListM0, pJ3, aVar.f827c, aVar.f828d);
        abstractC0555xK0.f811m = this.f811m;
        abstractC0555xK0.f812n = this.f812n;
        abstractC0555xK0.f813o = this.f813o;
        abstractC0555xK0.f814p = this.f814p;
        abstractC0555xK0.f815q = this.f815q;
        abstractC0555xK0.f820v = this.f820v;
        abstractC0555xK0.f816r = this.f816r;
        abstractC0555xK0.f817s = this.f817s;
        abstractC0555xK0.Q0(this.f821w);
        abstractC0555xK0.f818t = aVar.f841q;
        abstractC0555xK0.f819u = aVar.f844t;
        Boolean bool = aVar.f846v;
        abstractC0555xK0.R0(bool != null ? bool.booleanValue() : this.f822x);
        if (!aVar.f845u.isEmpty() || this.f802D != null) {
            LinkedHashMap linkedHashMap = aVar.f845u;
            Map<p174kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0393a<?>, Object> map = this.f802D;
            if (map != null) {
                for (Map.Entry<p174kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0393a<?>, Object> entry : map.entrySet()) {
                    if (!linkedHashMap.containsKey(entry.getKey())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (linkedHashMap.size() == 1) {
                abstractC0555xK0.f802D = Collections.singletonMap(linkedHashMap.keySet().iterator().next(), linkedHashMap.values().iterator().next());
            } else {
                abstractC0555xK0.f802D = linkedHashMap;
            }
        }
        if (aVar.f838n || this.f801C != null) {
            p174kotlin.reflect.jvm.internal.impl.descriptors.e eVar2 = this.f801C;
            if (eVar2 == null) {
                eVar2 = this;
            }
            abstractC0555xK0.f801C = eVar2.b(typeSubstitutorF);
        }
        if (aVar.f837m && !G0().q().isEmpty()) {
            if (aVar.f825a.f()) {
                C0553v c0553v = this.f824z;
                if (c0553v != null) {
                    abstractC0555xK0.f824z = c0553v;
                } else {
                    abstractC0555xK0.x0(q());
                }
            } else {
                abstractC0555xK0.f824z = new C0553v(this, typeSubstitutorF);
            }
        }
        return abstractC0555xK0;
    }

    @NotNull
    public void N0(@Nullable Q q10, @Nullable p394yd.P p10, @NotNull List list, @NotNull List list2, @NotNull List list3, @Nullable p174kotlin.reflect.jvm.internal.impl.types.P p11, @Nullable Modality modality, @NotNull AbstractC3377o abstractC3377o) {
        if (list == null) {
            H(5);
            throw null;
        }
        if (list2 == null) {
            H(6);
            throw null;
        }
        if (list3 == null) {
            H(7);
            throw null;
        }
        if (abstractC3377o == null) {
            H(8);
            throw null;
        }
        this.f803e = CollectionsKt.i0(list2);
        this.f804f = CollectionsKt.i0(list3);
        this.f805g = p11;
        this.f809k = modality;
        this.f810l = abstractC3377o;
        this.f807i = q10;
        this.f808j = p10;
        this.f806h = list;
        for (int i10 = 0; i10 < list2.size(); i10++) {
            p394yd.Y y10 = (p394yd.Y) list2.get(i10);
            if (y10.i() != i10) {
                throw new IllegalStateException(y10 + " index is " + y10.i() + " but position is " + i10);
            }
        }
        for (int i11 = 0; i11 < list3.size(); i11++) {
            f0 f0Var = (f0) list3.get(i11);
            if (f0Var.i() != i11) {
                throw new IllegalStateException(f0Var + "index is " + f0Var.i() + " but position is " + i11);
            }
        }
    }

    @NotNull
    public final a O0(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor != null) {
            return new a(this, typeSubstitutor.g(), e(), l(), getVisibility(), f(), h(), r0(), this.f807i, getReturnType(), null);
        }
        H(24);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.e
    public boolean P() {
        return this.f815q;
    }

    public final <V> void P0(p174kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0393a<V> interfaceC0393a, Object obj) {
        if (this.f802D == null) {
            this.f802D = new LinkedHashMap();
        }
        this.f802D.put(interfaceC0393a, obj);
    }

    public void Q0(boolean z10) {
        this.f821w = z10;
    }

    public void R0(boolean z10) {
        this.f822x = z10;
    }

    public final void S0(@NotNull p174kotlin.reflect.jvm.internal.impl.types.Y y10) {
        if (y10 != null) {
            this.f805g = y10;
        } else {
            H(11);
            throw null;
        }
    }

    @Override // Bd.AbstractC0548p, Bd.AbstractC0547o, p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public p174kotlin.reflect.jvm.internal.impl.descriptors.e G0() {
        p174kotlin.reflect.jvm.internal.impl.descriptors.e eVar = this.f799A;
        p174kotlin.reflect.jvm.internal.impl.descriptors.e eVarG0 = eVar == this ? this : eVar.G0();
        if (eVarG0 != null) {
            return eVarG0;
        }
        H(20);
        throw null;
    }

    @Override // p394yd.V
    public p174kotlin.reflect.jvm.internal.impl.descriptors.e b(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            H(22);
            throw null;
        }
        if (typeSubstitutor.f32733a.f()) {
            return this;
        }
        a aVarO0 = O0(typeSubstitutor);
        aVarO0.f829e = G0();
        aVarO0.f839o = true;
        aVarO0.f847w = true;
        return aVarO0.f848x.L0(aVarO0);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.e
    @Nullable
    public final p174kotlin.reflect.jvm.internal.impl.descriptors.e e0() {
        return this.f801C;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    public final CallableMemberDescriptor.Kind f() {
        CallableMemberDescriptor.Kind kind = this.f800B;
        if (kind != null) {
            return kind;
        }
        H(21);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final p394yd.P f0() {
        return this.f808j;
    }

    public p174kotlin.reflect.jvm.internal.impl.types.P getReturnType() {
        return this.f805g;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final List<p394yd.Y> getTypeParameters() {
        List<p394yd.Y> list = this.f803e;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // p394yd.InterfaceC3373k
    @NotNull
    public final AbstractC3377o getVisibility() {
        AbstractC3377o abstractC3377o = this.f810l;
        if (abstractC3377o != null) {
            return abstractC3377o;
        }
        H(16);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final List<f0> h() {
        List<f0> list = this.f804f;
        if (list != null) {
            return list;
        }
        H(19);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    public <V> V i0(p174kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0393a<V> interfaceC0393a) {
        Map<p174kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0393a<?>, Object> map = this.f802D;
        if (map == null) {
            return null;
        }
        return (V) map.get(interfaceC0393a);
    }

    @Override // p394yd.InterfaceC3383v
    public boolean isExternal() {
        return this.f813o;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.e
    public final boolean isInfix() {
        if (this.f812n) {
            return true;
        }
        Iterator<? extends CallableMemberDescriptor> it = G0().q().iterator();
        while (it.hasNext()) {
            if (((p174kotlin.reflect.jvm.internal.impl.descriptors.e) it.next()).isInfix()) {
                return true;
            }
        }
        return false;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.e
    public boolean isInline() {
        return this.f814p;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.e
    public final boolean isOperator() {
        if (this.f811m) {
            return true;
        }
        Iterator<? extends CallableMemberDescriptor> it = G0().q().iterator();
        while (it.hasNext()) {
            if (((p174kotlin.reflect.jvm.internal.impl.descriptors.e) it.next()).isOperator()) {
                return true;
            }
        }
        return false;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.e
    public boolean isSuspend() {
        return this.f820v;
    }

    @Override // p394yd.InterfaceC3383v
    @NotNull
    public final Modality l() {
        Modality modality = this.f809k;
        if (modality != null) {
            return modality;
        }
        H(15);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final p394yd.P l0() {
        return this.f807i;
    }

    @NotNull
    public Collection<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.e> q() {
        C0553v c0553v = this.f824z;
        if (c0553v != null) {
            this.f823y = c0553v.invoke();
            this.f824z = null;
        }
        Collection<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.e> collectionEmptyList = this.f823y;
        if (collectionEmptyList == null) {
            collectionEmptyList = Collections.emptyList();
        }
        if (collectionEmptyList != null) {
            return collectionEmptyList;
        }
        H(14);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final List<p394yd.P> r0() {
        List<p394yd.P> list = this.f806h;
        if (list != null) {
            return list;
        }
        H(13);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.e
    public final boolean w0() {
        return this.f818t;
    }

    public <R, D> R x(InterfaceC3371i<R, D> interfaceC3371i, D d10) {
        return interfaceC3371i.d(this, d10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void x0(@NotNull Collection<? extends CallableMemberDescriptor> collection) {
        if (collection == 0) {
            H(17);
            throw null;
        }
        this.f823y = collection;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((p174kotlin.reflect.jvm.internal.impl.descriptors.e) it.next()).C0()) {
                this.f819u = true;
                return;
            }
        }
    }
}
