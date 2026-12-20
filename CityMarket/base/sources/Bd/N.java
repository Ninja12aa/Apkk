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
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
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

/* JADX INFO: compiled from: PropertyDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class N extends b0 implements p394yd.M {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public C0552u f674A;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Modality f675i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public AbstractC3377o f676j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Collection<? extends p394yd.M> f677k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p394yd.M f678l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CallableMemberDescriptor.Kind f679m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f680n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f681o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f682p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f683q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f684r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f685s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public List<p394yd.P> f686t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public p394yd.P f687u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Q f688v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ArrayList f689w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public O f690x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public P f691y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public C0552u f692z;

    /* JADX INFO: compiled from: PropertyDescriptorImpl.java */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC3369g f693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Modality f694b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public AbstractC3377o f695c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public CallableMemberDescriptor.Kind f697e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final p394yd.P f700h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final p174kotlin.reflect.jvm.internal.impl.name.f f701i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final p174kotlin.reflect.jvm.internal.impl.types.P f702j;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p394yd.M f696d = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public z0 f698f = z0.f32856a;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f699g = true;

        public a() {
            this.f693a = N.this.e();
            this.f694b = N.this.l();
            this.f695c = N.this.getVisibility();
            this.f697e = N.this.f();
            this.f700h = N.this.f687u;
            this.f701i = N.this.getName();
            this.f702j = N.this.getType();
        }

        public static /* synthetic */ void a(int i10) {
            String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 5 || i10 == 7 || i10 == 9 || i10 == 11 || i10 == 19 || i10 == 13 || i10 == 14 || i10 == 16 || i10 == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 5 || i10 == 7 || i10 == 9 || i10 == 11 || i10 == 19 || i10 == 13 || i10 == 14 || i10 == 16 || i10 == 17) ? 2 : 3];
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 13:
                case 14:
                case 16:
                case 17:
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                    break;
                case 4:
                    objArr[0] = S0.f24292a;
                    break;
                case 6:
                    objArr[0] = "modality";
                    break;
                case 8:
                    objArr[0] = "visibility";
                    break;
                case 10:
                    objArr[0] = "kind";
                    break;
                case 12:
                    objArr[0] = "typeParameters";
                    break;
                case 15:
                    objArr[0] = "substitution";
                    break;
                case 18:
                    objArr[0] = Constants.NAME;
                    break;
                default:
                    objArr[0] = "owner";
                    break;
            }
            if (i10 == 1) {
                objArr[1] = "setOwner";
            } else if (i10 == 2) {
                objArr[1] = "setOriginal";
            } else if (i10 == 3) {
                objArr[1] = "setPreserveSourceElement";
            } else if (i10 == 5) {
                objArr[1] = "setReturnType";
            } else if (i10 == 7) {
                objArr[1] = "setModality";
            } else if (i10 == 9) {
                objArr[1] = "setVisibility";
            } else if (i10 == 11) {
                objArr[1] = "setKind";
            } else if (i10 == 19) {
                objArr[1] = "setName";
            } else if (i10 == 13) {
                objArr[1] = "setTypeParameters";
            } else if (i10 == 14) {
                objArr[1] = "setDispatchReceiverParameter";
            } else if (i10 == 16) {
                objArr[1] = "setSubstitution";
            } else if (i10 != 17) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
            } else {
                objArr[1] = "setCopyOverrides";
            }
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 13:
                case 14:
                case 16:
                case 17:
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    break;
                case 4:
                    objArr[2] = "setReturnType";
                    break;
                case 6:
                    objArr[2] = "setModality";
                    break;
                case 8:
                    objArr[2] = "setVisibility";
                    break;
                case 10:
                    objArr[2] = "setKind";
                    break;
                case 12:
                    objArr[2] = "setTypeParameters";
                    break;
                case 15:
                    objArr[2] = "setSubstitution";
                    break;
                case 18:
                    objArr[2] = "setName";
                    break;
                default:
                    objArr[2] = "setOwner";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 5 && i10 != 7 && i10 != 9 && i10 != 11 && i10 != 19 && i10 != 13 && i10 != 14 && i10 != 16 && i10 != 17) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        @Nullable
        public final N b() {
            AbstractC0536d abstractC0536d;
            Q q10;
            O o10;
            P p10;
            Function0<p174kotlin.reflect.jvm.internal.impl.storage.j<p174kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>>> function0;
            N n10 = N.this;
            n10.getClass();
            InterfaceC3369g interfaceC3369g = this.f693a;
            Modality modality = this.f694b;
            AbstractC3377o abstractC3377o = this.f695c;
            p394yd.M m10 = this.f696d;
            CallableMemberDescriptor.Kind kind = this.f697e;
            yd.T.a aVar = p394yd.T.f38018a;
            if (aVar == null) {
                N.H(28);
                throw null;
            }
            N nN0 = n10.N0(interfaceC3369g, modality, abstractC3377o, m10, kind, this.f701i, aVar);
            List<p394yd.Y> typeParameters = n10.getTypeParameters();
            ArrayList arrayList = new ArrayList(((ArrayList) typeParameters).size());
            TypeSubstitutor typeSubstitutorE = p174kotlin.reflect.jvm.internal.impl.types.A.e(typeParameters, this.f698f, nN0, arrayList);
            Variance variance = Variance.OUT_VARIANCE;
            p174kotlin.reflect.jvm.internal.impl.types.P p11 = this.f702j;
            p174kotlin.reflect.jvm.internal.impl.types.P pJ = typeSubstitutorE.j(variance, p11);
            if (pJ != null) {
                Variance variance2 = Variance.IN_VARIANCE;
                p174kotlin.reflect.jvm.internal.impl.types.P pJ2 = typeSubstitutorE.j(variance2, p11);
                if (pJ2 != null) {
                    nN0.P0(pJ2);
                }
                p394yd.P p12 = this.f700h;
                if (p12 != null) {
                    AbstractC0536d abstractC0536dB = p12.b(typeSubstitutorE);
                    abstractC0536d = abstractC0536dB != null ? abstractC0536dB : null;
                }
                Q q11 = n10.f688v;
                if (q11 != null) {
                    p174kotlin.reflect.jvm.internal.impl.types.P pJ3 = typeSubstitutorE.j(variance2, q11.getType());
                    q10 = pJ3 == null ? null : new Q(nN0, new p014ae.d(nN0, pJ3, q11.getValue()), q11.getAnnotations());
                } else {
                    q10 = null;
                }
                ArrayList arrayList2 = new ArrayList();
                for (p394yd.P p13 : n10.f686t) {
                    p174kotlin.reflect.jvm.internal.impl.types.P pJ4 = typeSubstitutorE.j(Variance.IN_VARIANCE, p13.getType());
                    Q q12 = pJ4 == null ? null : new Q(nN0, new p014ae.c(nN0, pJ4, ((p014ae.f) p13.getValue()).a(), p13.getValue()), p13.getAnnotations());
                    if (q12 != null) {
                        arrayList2.add(q12);
                    }
                }
                nN0.Q0(pJ, arrayList, abstractC0536d, q10, arrayList2);
                O o11 = n10.f690x;
                if (o11 == null) {
                    o10 = null;
                } else {
                    p409zd.g annotations = o11.getAnnotations();
                    Modality modality2 = this.f694b;
                    AbstractC3377o visibility = n10.f690x.getVisibility();
                    if (this.f697e == CallableMemberDescriptor.Kind.FAKE_OVERRIDE && C3376n.e(visibility.d())) {
                        visibility = C3376n.f38049h;
                    }
                    AbstractC3377o abstractC3377o2 = visibility;
                    O o12 = n10.f690x;
                    boolean z10 = o12.f666e;
                    CallableMemberDescriptor.Kind kind2 = this.f697e;
                    p394yd.M m11 = this.f696d;
                    o10 = new O(nN0, annotations, modality2, abstractC3377o2, z10, o12.f667f, o12.f670i, kind2, m11 == null ? null : m11.c(), p394yd.T.f38018a);
                }
                if (o10 != null) {
                    O o13 = n10.f690x;
                    p174kotlin.reflect.jvm.internal.impl.types.P p14 = o13.f704m;
                    o10.f673l = o13.e0() != null ? o13.e0().b(typeSubstitutorE) : null;
                    o10.M0(p14 != null ? typeSubstitutorE.j(Variance.OUT_VARIANCE, p14) : null);
                }
                P p15 = n10.f691y;
                if (p15 == null) {
                    p10 = null;
                } else {
                    p409zd.g annotations2 = p15.getAnnotations();
                    Modality modality3 = this.f694b;
                    AbstractC3377o visibility2 = n10.f691y.getVisibility();
                    if (this.f697e == CallableMemberDescriptor.Kind.FAKE_OVERRIDE && C3376n.e(visibility2.d())) {
                        visibility2 = C3376n.f38049h;
                    }
                    AbstractC3377o abstractC3377o3 = visibility2;
                    P p16 = n10.f691y;
                    boolean z11 = p16.f666e;
                    boolean z12 = p16.f667f;
                    boolean z13 = p16.f670i;
                    CallableMemberDescriptor.Kind kind3 = this.f697e;
                    p394yd.M m12 = this.f696d;
                    p10 = new P(nN0, annotations2, modality3, abstractC3377o3, z11, z12, z13, kind3, m12 == null ? null : m12.g(), p394yd.T.f38018a);
                }
                if (p10 != null) {
                    List listM0 = AbstractC0555x.M0(p10, n10.f691y.h(), typeSubstitutorE, false, false, null);
                    if (listM0 == null) {
                        listM0 = Collections.singletonList(P.L0(p10, Wd.e.e(this.f693a).o(), n10.f691y.h().get(0).getAnnotations()));
                    }
                    if (listM0.size() != 1) {
                        throw new IllegalStateException();
                    }
                    P p17 = n10.f691y;
                    if (p17 == null) {
                        N.H(31);
                        throw null;
                    }
                    p10.f673l = p17.e0() != null ? p17.e0().b(typeSubstitutorE) : null;
                    f0 f0Var = (f0) listM0.get(0);
                    if (f0Var == null) {
                        P.H(6);
                        throw null;
                    }
                    p10.f706m = f0Var;
                }
                C0552u c0552u = n10.f692z;
                C0552u c0552u2 = c0552u == null ? null : new C0552u(c0552u.getAnnotations(), nN0);
                C0552u c0552u3 = n10.f674A;
                nN0.O0(o10, p10, c0552u2, c0552u3 == null ? null : new C0552u(c0552u3.getAnnotations(), nN0));
                if (this.f699g) {
                    p220ne.l.f33750c.getClass();
                    p220ne.l lVarA = ne.l.b.a();
                    Iterator<? extends p394yd.M> it = n10.q().iterator();
                    while (it.hasNext()) {
                        lVarA.add(it.next().b(typeSubstitutorE));
                    }
                    nN0.f677k = lVarA;
                }
                if (n10.A() && (function0 = n10.f744h) != null) {
                    nN0.K0(n10.f743g, function0);
                }
                return nN0;
            }
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(@NotNull InterfaceC3369g interfaceC3369g, @Nullable p394yd.M m10, @NotNull p409zd.g gVar, @NotNull Modality modality, @NotNull AbstractC3377o abstractC3377o, boolean z10, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull CallableMemberDescriptor.Kind kind, @NotNull p394yd.T t10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        super(interfaceC3369g, gVar, fVar, null, z10, t10);
        if (interfaceC3369g == null) {
            H(0);
            throw null;
        }
        if (gVar == null) {
            H(1);
            throw null;
        }
        if (modality == null) {
            H(2);
            throw null;
        }
        if (abstractC3377o == null) {
            H(3);
            throw null;
        }
        if (fVar == null) {
            H(4);
            throw null;
        }
        if (kind == null) {
            H(5);
            throw null;
        }
        if (t10 == null) {
            H(6);
            throw null;
        }
        this.f677k = null;
        this.f686t = Collections.emptyList();
        this.f675i = modality;
        this.f676j = abstractC3377o;
        this.f678l = m10 == null ? this : m10;
        this.f679m = kind;
        this.f680n = z11;
        this.f681o = z12;
        this.f682p = z13;
        this.f683q = z14;
        this.f684r = z15;
        this.f685s = z16;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    public static /* synthetic */ void H(int i10) {
        String str;
        int i11;
        if (i10 != 28 && i10 != 38 && i10 != 39 && i10 != 41 && i10 != 42) {
            switch (i10) {
                case 21:
                case Build.API_LEVELS.API_22 /* 22 */:
                case Build.API_LEVELS.API_23 /* 23 */:
                case 24:
                case 25:
                case 26:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 28 && i10 != 38 && i10 != 39 && i10 != 41 && i10 != 42) {
            switch (i10) {
                case 21:
                case Build.API_LEVELS.API_22 /* 22 */:
                case Build.API_LEVELS.API_23 /* 23 */:
                case 24:
                case 25:
                case 26:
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
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
            case 20:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = Constants.NAME;
                break;
            case 5:
            case 12:
            case 35:
                objArr[0] = "kind";
                break;
            case 6:
            case 13:
            case 37:
                objArr[0] = "source";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 14:
                objArr[0] = "inType";
                break;
            case 15:
            case 17:
                objArr[0] = "outType";
                break;
            case 16:
            case 18:
                objArr[0] = "typeParameters";
                break;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                objArr[0] = "contextReceiverParameters";
                break;
            case 21:
            case Build.API_LEVELS.API_22 /* 22 */:
            case Build.API_LEVELS.API_23 /* 23 */:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case RequestError.NO_DEV_KEY /* 41 */:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                break;
            case 27:
                objArr[0] = "originalSubstitutor";
                break;
            case 29:
                objArr[0] = "copyConfiguration";
                break;
            case 30:
                objArr[0] = "substitutor";
                break;
            case 31:
                objArr[0] = "accessorDescriptor";
                break;
            case 32:
                objArr[0] = "newOwner";
                break;
            case Build.API_LEVELS.API_33 /* 33 */:
                objArr[0] = "newModality";
                break;
            case Build.API_LEVELS.API_34 /* 34 */:
                objArr[0] = "newVisibility";
                break;
            case Build.API_LEVELS.API_36 /* 36 */:
                objArr[0] = "newName";
                break;
            case RequestError.NETWORK_FAILURE /* 40 */:
                objArr[0] = "overriddenDescriptors";
                break;
        }
        if (i10 == 28) {
            objArr[1] = "getSourceToUseForCopy";
        } else if (i10 == 38) {
            objArr[1] = "getOriginal";
        } else if (i10 == 39) {
            objArr[1] = "getKind";
        } else if (i10 == 41) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 != 42) {
            switch (i10) {
                case 21:
                    objArr[1] = "getTypeParameters";
                    break;
                case Build.API_LEVELS.API_22 /* 22 */:
                    objArr[1] = "getContextReceiverParameters";
                    break;
                case Build.API_LEVELS.API_23 /* 23 */:
                    objArr[1] = "getReturnType";
                    break;
                case 24:
                    objArr[1] = "getModality";
                    break;
                case 25:
                    objArr[1] = "getVisibility";
                    break;
                case 26:
                    objArr[1] = "getAccessors";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[2] = "create";
                break;
            case 14:
                objArr[2] = "setInType";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                objArr[2] = "setType";
                break;
            case 20:
                objArr[2] = "setVisibility";
                break;
            case 21:
            case Build.API_LEVELS.API_22 /* 22 */:
            case Build.API_LEVELS.API_23 /* 23 */:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case RequestError.NO_DEV_KEY /* 41 */:
            case 42:
                break;
            case 27:
                objArr[2] = "substitute";
                break;
            case 29:
                objArr[2] = "doSubstitute";
                break;
            case 30:
            case 31:
                objArr[2] = "getSubstitutedInitialSignatureDescriptor";
                break;
            case 32:
            case Build.API_LEVELS.API_33 /* 33 */:
            case Build.API_LEVELS.API_34 /* 34 */:
            case 35:
            case Build.API_LEVELS.API_36 /* 36 */:
            case 37:
                objArr[2] = "createSubstitutedCopy";
                break;
            case RequestError.NETWORK_FAILURE /* 40 */:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 28 && i10 != 38 && i10 != 39 && i10 != 41 && i10 != 42) {
            switch (i10) {
                case 21:
                case Build.API_LEVELS.API_22 /* 22 */:
                case Build.API_LEVELS.API_23 /* 23 */:
                case 24:
                case 25:
                case 26:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    @NotNull
    public static N M0(@NotNull InterfaceC3364b interfaceC3364b, @NotNull zd.g.a.C0515a c0515a, @NotNull Modality modality, @NotNull C3376n.h hVar, boolean z10, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull CallableMemberDescriptor.Kind kind, @NotNull p394yd.T t10) {
        if (interfaceC3364b == null) {
            H(7);
            throw null;
        }
        if (c0515a == null) {
            H(8);
            throw null;
        }
        if (modality == null) {
            H(9);
            throw null;
        }
        if (hVar == null) {
            H(10);
            throw null;
        }
        if (fVar == null) {
            H(11);
            throw null;
        }
        if (kind == null) {
            H(12);
            throw null;
        }
        if (t10 != null) {
            return new N(interfaceC3364b, null, c0515a, modality, hVar, z10, fVar, kind, t10, false, false, false, false, false, false);
        }
        H(13);
        throw null;
    }

    @Override // p394yd.g0
    public boolean A() {
        return this.f681o;
    }

    @Override // p394yd.InterfaceC3383v
    public final boolean F0() {
        return this.f683q;
    }

    @Override // p394yd.InterfaceC3383v
    public final boolean L() {
        return this.f682p;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public final N Y(InterfaceC3364b interfaceC3364b, Modality modality, AbstractC3374l abstractC3374l, CallableMemberDescriptor.Kind kind) {
        a aVar = new a();
        if (interfaceC3364b == null) {
            a.a(0);
            throw null;
        }
        aVar.f693a = interfaceC3364b;
        aVar.f696d = null;
        aVar.f694b = modality;
        if (abstractC3374l == null) {
            a.a(8);
            throw null;
        }
        aVar.f695c = abstractC3374l;
        if (kind == null) {
            a.a(10);
            throw null;
        }
        aVar.f697e = kind;
        aVar.f699g = false;
        N nB = aVar.b();
        if (nB != null) {
            return nB;
        }
        H(42);
        throw null;
    }

    @NotNull
    public N N0(@NotNull InterfaceC3369g interfaceC3369g, @NotNull Modality modality, @NotNull AbstractC3377o abstractC3377o, @Nullable p394yd.M m10, @NotNull CallableMemberDescriptor.Kind kind, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull yd.T.a aVar) {
        if (interfaceC3369g == null) {
            H(32);
            throw null;
        }
        if (modality == null) {
            H(33);
            throw null;
        }
        if (abstractC3377o == null) {
            H(34);
            throw null;
        }
        if (kind == null) {
            H(35);
            throw null;
        }
        if (fVar == null) {
            H(36);
            throw null;
        }
        if (aVar == null) {
            H(37);
            throw null;
        }
        p409zd.g annotations = getAnnotations();
        boolean zA = A();
        boolean zIsExternal = isExternal();
        return new N(interfaceC3369g, m10, annotations, modality, abstractC3377o, this.f742f, fVar, kind, aVar, this.f680n, zA, this.f682p, this.f683q, zIsExternal, this.f685s);
    }

    @Override // p394yd.M
    public final boolean O() {
        return this.f685s;
    }

    public final void O0(@Nullable O o10, @Nullable P p10, @Nullable C0552u c0552u, @Nullable C0552u c0552u2) {
        this.f690x = o10;
        this.f691y = p10;
        this.f692z = c0552u;
        this.f674A = c0552u2;
    }

    public void P0(@NotNull p174kotlin.reflect.jvm.internal.impl.types.P p10) {
    }

    public final void Q0(@NotNull p174kotlin.reflect.jvm.internal.impl.types.P p10, @NotNull List list, @Nullable p394yd.P p11, @Nullable Q q10, @NotNull List list2) {
        if (p10 == null) {
            H(17);
            throw null;
        }
        if (list == null) {
            H(18);
            throw null;
        }
        if (list2 == null) {
            H(19);
            throw null;
        }
        this.f734e = p10;
        this.f689w = new ArrayList(list);
        this.f688v = q10;
        this.f687u = p11;
        this.f686t = list2;
    }

    @Override // Bd.a0, Bd.AbstractC0548p, Bd.AbstractC0547o, p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final p394yd.M G0() {
        p394yd.M m10 = this.f678l;
        p394yd.M mA = m10 == this ? this : m10.G0();
        if (mA != null) {
            return mA;
        }
        H(38);
        throw null;
    }

    @Override // Bd.a0, p394yd.g0, p394yd.V
    public final p394yd.M b(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            H(27);
            throw null;
        }
        if (typeSubstitutor.f32733a.f()) {
            return this;
        }
        a aVar = new a();
        z0 z0VarG = typeSubstitutor.g();
        if (z0VarG == null) {
            a.a(15);
            throw null;
        }
        aVar.f698f = z0VarG;
        aVar.f696d = G0();
        return aVar.b();
    }

    @Override // p394yd.M
    @Nullable
    public final O c() {
        return this.f690x;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    public final CallableMemberDescriptor.Kind f() {
        CallableMemberDescriptor.Kind kind = this.f679m;
        if (kind != null) {
            return kind;
        }
        H(39);
        throw null;
    }

    @Override // Bd.a0, p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final p394yd.P f0() {
        return this.f687u;
    }

    @Override // p394yd.M
    @Nullable
    public final p394yd.O g() {
        return this.f691y;
    }

    @Override // Bd.a0, p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.types.P getReturnType() {
        p174kotlin.reflect.jvm.internal.impl.types.P type = getType();
        if (type != null) {
            return type;
        }
        H(23);
        throw null;
    }

    @Override // Bd.a0, p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final List<p394yd.Y> getTypeParameters() {
        ArrayList arrayList = this.f689w;
        if (arrayList != null) {
            return arrayList;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // p394yd.InterfaceC3373k
    @NotNull
    public final AbstractC3377o getVisibility() {
        AbstractC3377o abstractC3377o = this.f676j;
        if (abstractC3377o != null) {
            return abstractC3377o;
        }
        H(25);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public <V> V i0(p174kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0393a<V> interfaceC0393a) {
        throw null;
    }

    @Override // p394yd.InterfaceC3383v
    public boolean isExternal() {
        return this.f684r;
    }

    @Override // p394yd.InterfaceC3383v
    @NotNull
    public final Modality l() {
        Modality modality = this.f675i;
        if (modality != null) {
            return modality;
        }
        H(24);
        throw null;
    }

    @Override // Bd.a0, p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final p394yd.P l0() {
        return this.f688v;
    }

    @Override // p394yd.M
    @Nullable
    public final C0552u m0() {
        return this.f674A;
    }

    @Override // Bd.a0, p174kotlin.reflect.jvm.internal.impl.descriptors.a, p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    public final Collection<? extends p394yd.M> q() {
        Collection<? extends p394yd.M> collectionEmptyList = this.f677k;
        if (collectionEmptyList == null) {
            collectionEmptyList = Collections.emptyList();
        }
        if (collectionEmptyList != null) {
            return collectionEmptyList;
        }
        H(41);
        throw null;
    }

    @Override // p394yd.M
    @Nullable
    public final C0552u q0() {
        return this.f692z;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final List<p394yd.P> r0() {
        List<p394yd.P> list = this.f686t;
        if (list != null) {
            return list;
        }
        H(22);
        throw null;
    }

    @Override // p394yd.g0
    public final boolean s0() {
        return this.f680n;
    }

    @Override // p394yd.M
    @NotNull
    public final ArrayList w() {
        ArrayList arrayList = new ArrayList(2);
        O o10 = this.f690x;
        if (o10 != null) {
            arrayList.add(o10);
        }
        P p10 = this.f691y;
        if (p10 != null) {
            arrayList.add(p10);
        }
        return arrayList;
    }

    @Override // p394yd.InterfaceC3369g
    public final <R, D> R x(InterfaceC3371i<R, D> interfaceC3371i, D d10) {
        return (R) interfaceC3371i.b(this, d10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    public final void x0(@NotNull Collection<? extends CallableMemberDescriptor> collection) {
        if (collection != 0) {
            this.f677k = collection;
        } else {
            H(40);
            throw null;
        }
    }
}
