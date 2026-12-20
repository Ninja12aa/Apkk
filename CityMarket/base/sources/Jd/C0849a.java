package Jd;

import java.util.ArrayList;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Jd.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0849a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0850b f3961a;

    public C0849a(C0850b c0850b) {
        this.f3961a = c0850b;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009b  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ab  */
    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z10;
        boolean zIsEmpty;
        p174kotlin.reflect.jvm.internal.impl.name.c cVarD;
        Md.q m10 = (Md.q) obj;
        Intrinsics.checkNotNullParameter(m10, "m");
        boolean z11 = false;
        if (this.f3961a.f3964b.invoke(m10).booleanValue()) {
            Intrinsics.checkNotNullParameter(m10, "<this>");
            if (m10.g().f1793a.isInterface()) {
                String strC = m10.getName().c();
                int iHashCode = strC.hashCode();
                if (iHashCode != -1776922004) {
                    if (iHashCode != -1295482945) {
                        if (iHashCode == 147696667 && strC.equals("hashCode")) {
                            zIsEmpty = ((ArrayList) m10.h()).isEmpty();
                        }
                    } else if (strC.equals("equals")) {
                        Md.z zVar = (Md.z) CollectionsKt.b0(m10.h());
                        Md.w type = zVar != null ? zVar.getType() : null;
                        Md.j jVar = type instanceof Md.j ? (Md.j) type : null;
                        if (jVar != null) {
                            Md.i iVarJ = jVar.j();
                            if ((iVarJ instanceof Md.g) && (cVarD = ((Md.g) iVarJ).d()) != null && Intrinsics.a(cVarD.f32390a.f32394a, "java.lang.Object")) {
                                zIsEmpty = true;
                            }
                        }
                    }
                    zIsEmpty = false;
                } else if (strC.equals("toString")) {
                    zIsEmpty = ((ArrayList) m10.h()).isEmpty();
                } else {
                    zIsEmpty = false;
                }
                if (zIsEmpty) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (!z10) {
                z11 = true;
            }
        }
        return Boolean.valueOf(z11);
    }
}
