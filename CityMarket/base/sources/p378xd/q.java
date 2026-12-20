package p378xd;

import Bd.C0543k;
import Bd.J;
import Bd.X;
import Bd.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p093fe.i;
import p174kotlin.collections.C2979o;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import p174kotlin.reflect.jvm.internal.impl.types.C3060s;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p394yd.C3376n;
import p394yd.T;
import p409zd.g;

/* JADX INFO: compiled from: suspendFunctionTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final J f37519a;

    static {
        i.f27419a.getClass();
        r rVar = new r(i.f27420b, p.f37450f);
        ClassKind classKind = ClassKind.INTERFACE;
        f fVarF = p.f37451g.f32390a.f();
        T.a aVar = T.f38018a;
        LockBasedStorageManager.a aVar2 = LockBasedStorageManager.f32657e;
        J j10 = new J(rVar, classKind, false, false, fVarF, aVar, aVar2);
        Modality modality = Modality.ABSTRACT;
        if (modality == null) {
            J.A0(6);
            throw null;
        }
        j10.f654k = modality;
        C3376n.h hVar = C3376n.f38046e;
        if (hVar == null) {
            J.A0(9);
            throw null;
        }
        j10.f655l = hVar;
        g.f38359k3.getClass();
        List listC = C2979o.c(X.N0(j10, g.a.f38361b, Variance.IN_VARIANCE, f.j("T"), 0, aVar2));
        if (listC == null) {
            J.A0(14);
            throw null;
        }
        if (j10.f657n != null) {
            throw new IllegalStateException("Type parameters are already set for " + j10.getName());
        }
        ArrayList arrayList = new ArrayList(listC);
        j10.f657n = arrayList;
        j10.f656m = new C3060s(j10, arrayList, j10.f658o, j10.f659p);
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet == null) {
            J.A0(13);
            throw null;
        }
        Iterator it = setEmptySet.iterator();
        while (it.hasNext()) {
            ((C0543k) ((e) it.next())).S0(j10.u());
        }
        f37519a = j10;
    }
}
