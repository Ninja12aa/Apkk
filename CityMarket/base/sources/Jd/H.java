package Jd;

import kotlin.NoWhenBranchMatchedException;
import p046ce.C1509h;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import p394yd.InterfaceC3364b;

/* JADX INFO: loaded from: classes3.dex */
public class H implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f3910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Id.k f3911b;

    public H(I i10, Id.k kVar) {
        this.f3910a = i10;
        this.f3911b = kVar;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object aVar;
        InterfaceC3364b interfaceC3364bA;
        I.a request = (I.a) obj;
        int i10 = I.f3912r;
        Intrinsics.checkNotNullParameter(request, "request");
        I i11 = this.f3910a;
        p174kotlin.reflect.jvm.internal.impl.name.b bVar = new p174kotlin.reflect.jvm.internal.impl.name.b(i11.f3914o.f660e, request.f3917a);
        Id.k kVar = this.f3911b;
        Md.g gVarA = request.f3918b;
        kotlin.reflect.jvm.internal.impl.load.kotlin.v.a.b bVarC = gVarA != null ? kVar.f3236a.f3204c.c(gVarA, i11.w()) : kVar.f3236a.f3204c.a(bVar, i11.w());
        p174kotlin.reflect.jvm.internal.impl.load.kotlin.x kotlinClass = bVarC != null ? bVarC.f31832a : null;
        p174kotlin.reflect.jvm.internal.impl.name.b bVarF = kotlinClass != null ? kotlinClass.f() : null;
        if (bVarF != null && (bVarF.g() || bVarF.f32387c)) {
            return null;
        }
        if (kotlinClass == null) {
            aVar = I.b.C0047b.f3920a;
        } else if (kotlinClass.a().f31749a == KotlinClassHeader.Kind.CLASS) {
            p174kotlin.reflect.jvm.internal.impl.load.kotlin.p pVar = i11.f3939b.f3236a.f3205d;
            pVar.getClass();
            Intrinsics.checkNotNullParameter(kotlinClass, "kotlinClass");
            C1509h c1509hF = pVar.f(kotlinClass);
            if (c1509hF == null) {
                interfaceC3364bA = null;
            } else {
                interfaceC3364bA = pVar.c().f16821t.a(kotlinClass.f(), c1509hF);
            }
            aVar = interfaceC3364bA != null ? new I.b.a(interfaceC3364bA) : I.b.C0047b.f3920a;
        } else {
            aVar = I.b.c.f3921a;
        }
        if (aVar instanceof I.b.a) {
            return ((I.b.a) aVar).f3919a;
        }
        if (aVar instanceof I.b.c) {
            return null;
        }
        if (!(aVar instanceof I.b.C0047b)) {
            throw new NoWhenBranchMatchedException();
        }
        if (gVarA == null) {
            gVarA = kVar.f3236a.f3203b.a(new kotlin.reflect.jvm.internal.impl.load.java.r.a(bVar, null, null, 4, null));
        }
        Md.g javaClass = gVarA;
        if (LightClassOriginKind.BINARY != null) {
            p174kotlin.reflect.jvm.internal.impl.name.c cVarD = javaClass != null ? javaClass.d() : null;
            if (cVarD == null || cVarD.f32390a.c() || !cVarD.b().equals(i11.f3914o.f660e)) {
                return null;
            }
            C0862n c0862n = new C0862n(kVar, i11.f3914o, javaClass, null, 8, null);
            kVar.f3236a.f3220s.a(c0862n);
            return c0862n;
        }
        StringBuilder sb2 = new StringBuilder("Couldn't find kotlin binary class for light class created by kotlin binary file\nJavaClass: ");
        sb2.append(javaClass);
        sb2.append("\nClassId: ");
        sb2.append(bVar);
        sb2.append("\nfindKotlinClass(JavaClass) = ");
        p174kotlin.reflect.jvm.internal.impl.load.kotlin.v vVar = kVar.f3236a.f3204c;
        Rd.e jvmMetadataVersion = i11.w();
        Intrinsics.checkNotNullParameter(vVar, "<this>");
        Intrinsics.checkNotNullParameter(javaClass, "javaClass");
        Intrinsics.checkNotNullParameter(jvmMetadataVersion, "jvmMetadataVersion");
        kotlin.reflect.jvm.internal.impl.load.kotlin.v.a.b bVarC2 = vVar.c(javaClass, jvmMetadataVersion);
        sb2.append(bVarC2 != null ? bVarC2.f31832a : null);
        sb2.append("\nfindKotlinClass(ClassId) = ");
        sb2.append(p174kotlin.reflect.jvm.internal.impl.load.kotlin.w.a(kVar.f3236a.f3204c, bVar, i11.w()));
        sb2.append('\n');
        throw new IllegalStateException(sb2.toString());
    }
}
