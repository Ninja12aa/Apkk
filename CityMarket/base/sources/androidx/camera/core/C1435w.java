package androidx.camera.core;

import O.InterfaceC0969u;
import androidx.camera.core.impl.CameraInternal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: renamed from: androidx.camera.core.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraSelector.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1435w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1435w f13968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C1435w f13969d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet<InterfaceC1431s> f13970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13971b;

    /* JADX INFO: renamed from: androidx.camera.core.w$a */
    /* JADX INFO: compiled from: CameraSelector.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LinkedHashSet<InterfaceC1431s> f13972a;

        public a() {
            this.f13972a = new LinkedHashSet<>();
        }

        private a(LinkedHashSet<InterfaceC1431s> linkedHashSet) {
            this.f13972a = new LinkedHashSet<>(linkedHashSet);
        }

        public final void a(int i10) {
            D0.f.g("The specified lens facing is invalid.", i10 != -1);
            this.f13972a.add(new O.V(i10));
        }
    }

    static {
        a aVar = new a();
        aVar.a(0);
        f13968c = new C1435w(aVar.f13972a, null);
        a aVar2 = new a();
        aVar2.a(1);
        f13969d = new C1435w(aVar2.f13972a, null);
    }

    public C1435w(LinkedHashSet<InterfaceC1431s> linkedHashSet, String str) {
        this.f13970a = linkedHashSet;
        this.f13971b = str;
    }

    public final List a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        Iterator<InterfaceC1431s> it = this.f13970a.iterator();
        while (it.hasNext()) {
            arrayList2 = it.next().a(Collections.unmodifiableList(arrayList2));
        }
        arrayList2.retainAll(arrayList);
        return arrayList2;
    }

    public final Integer b() {
        Integer num = null;
        for (InterfaceC1431s interfaceC1431s : this.f13970a) {
            if (interfaceC1431s instanceof O.V) {
                Integer numValueOf = Integer.valueOf(((O.V) interfaceC1431s).f5310b);
                if (num == null) {
                    num = numValueOf;
                } else if (!num.equals(numValueOf)) {
                    throw new IllegalStateException("Multiple conflicting lens facing requirements exist.");
                }
            }
        }
        return num;
    }

    public final CameraInternal c(LinkedHashSet<CameraInternal> linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator<CameraInternal> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().a());
        }
        List listA = a(arrayList);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (CameraInternal cameraInternal : linkedHashSet) {
            if (listA.contains(cameraInternal.a())) {
                linkedHashSet2.add(cameraInternal);
            }
        }
        Iterator it2 = linkedHashSet2.iterator();
        if (it2.hasNext()) {
            return (CameraInternal) it2.next();
        }
        StringBuilder sb2 = new StringBuilder("Cams:");
        sb2.append(linkedHashSet.size());
        Iterator<CameraInternal> it3 = linkedHashSet.iterator();
        while (it3.hasNext()) {
            InterfaceC0969u interfaceC0969uP = it3.next().p();
            sb2.append(" Id:" + interfaceC0969uP.g() + "  Lens:" + interfaceC0969uP.s());
        }
        String string = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        LinkedHashSet<InterfaceC1431s> linkedHashSet3 = this.f13970a;
        sb3.append("PhyId:" + this.f13971b + "  Filters:" + linkedHashSet3.size());
        for (InterfaceC1431s interfaceC1431s : linkedHashSet3) {
            sb3.append(" Id:");
            interfaceC1431s.getClass();
            sb3.append(InterfaceC1431s.f13947a);
            if (interfaceC1431s instanceof O.V) {
                sb3.append(" LensFilter:");
                sb3.append(((O.V) interfaceC1431s).f5310b);
            }
        }
        throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.m("No available camera can be found. ", string, " ", sb3.toString()));
    }
}
