package p234oc;

import Ae.a;
import O.P;
import androidx.camera.core.InterfaceC1433u;
import androidx.camera.core.t0;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import dev.steenbakker.mobile_scanner.objects.DetectionSpeed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p032c0.b;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p203md.o;
import p316te.C3279g;
import p316te.H;
import p316te.X;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f34021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f34022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InputImage f34023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f34024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ I f34025e;

    public /* synthetic */ j(m mVar, t0 t0Var, InputImage inputImage, AtomicBoolean atomicBoolean, I i10) {
        this.f34021a = mVar;
        this.f34022b = t0Var;
        this.f34023c = inputImage;
        this.f34024d = atomicBoolean;
        this.f34025e = i10;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC1433u interfaceC1433uA;
        m mVar = this.f34021a;
        t0 t0Var = this.f34022b;
        AtomicBoolean atomicBoolean = this.f34024d;
        I i10 = this.f34025e;
        List<Barcode> list = (List) obj;
        m.c cVar = m.f34041z;
        try {
            if (mVar.f34062u == DetectionSpeed.NO_DUPLICATES) {
                Intrinsics.c(list);
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String rawValue = ((Barcode) it.next()).getRawValue();
                    if (rawValue != null) {
                        arrayList.add(rawValue);
                    }
                }
                List<String> listD0 = CollectionsKt.d0(arrayList);
                if (Intrinsics.a(listD0, mVar.f34054m)) {
                    m.a(atomicBoolean, i10, t0Var);
                    return Unit.f31176a;
                }
                if (!listD0.isEmpty()) {
                    mVar.f34054m = listD0;
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Barcode barcode : list) {
                List<Float> list2 = mVar.f34060s;
                if (list2 == null) {
                    Intrinsics.c(barcode);
                    arrayList2.add(y.c(barcode));
                } else {
                    Intrinsics.c(barcode);
                    if (m.b(list2, barcode, t0Var)) {
                        arrayList2.add(y.c(barcode));
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                m.a(atomicBoolean, i10, t0Var);
                return Unit.f31176a;
            }
            b bVar = mVar.f34050i;
            boolean z10 = ((bVar == null || (interfaceC1433uA = bVar.a()) == null) ? 0 : ((P) interfaceC1433uA).d()) % 180 == 0;
            if (mVar.f34064w) {
                Ae.b bVar2 = X.f36277a;
                C3279g.e(H.a(a.f186c), null, null, new m.e(i10, t0Var, mVar, arrayList2, atomicBoolean, null), 3);
                return Unit.f31176a;
            }
            try {
                o<List<? extends Map<String, ? extends Object>>, byte[], Integer, Integer, Unit> oVar = mVar.f34044c;
                InputImage inputImage = this.f34023c;
                oVar.k(arrayList2, null, Integer.valueOf(z10 ? inputImage.getWidth() : inputImage.getHeight()), Integer.valueOf(z10 ? inputImage.getHeight() : inputImage.getWidth()));
                return Unit.f31176a;
            } finally {
                m.a(atomicBoolean, i10, t0Var);
            }
        } catch (Exception e10) {
            m.a(atomicBoolean, i10, t0Var);
            Function1<String, Unit> function1 = mVar.f34045d;
            String localizedMessage = e10.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = e10.toString();
            }
            function1.invoke(localizedMessage);
        }
    }
}
