package Td;

import java.util.Comparator;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;
import p394yd.M;
import p394yd.X;

/* JADX INFO: compiled from: MemberComparator.java */
/* JADX INFO: loaded from: classes3.dex */
public class k implements Comparator<InterfaceC3369g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f8220a = new k();

    private k() {
    }

    public static int a(InterfaceC3369g interfaceC3369g) {
        if (i.m(interfaceC3369g)) {
            return 8;
        }
        if (interfaceC3369g instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.c) {
            return 7;
        }
        if (interfaceC3369g instanceof M) {
            return ((M) interfaceC3369g).l0() == null ? 6 : 5;
        }
        if (interfaceC3369g instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.e) {
            return ((p174kotlin.reflect.jvm.internal.impl.descriptors.e) interfaceC3369g).l0() == null ? 4 : 3;
        }
        if (interfaceC3369g instanceof InterfaceC3364b) {
            return 2;
        }
        return interfaceC3369g instanceof X ? 1 : 0;
    }

    @Override // java.util.Comparator
    public final int compare(InterfaceC3369g interfaceC3369g, InterfaceC3369g interfaceC3369g2) {
        Integer numValueOf;
        InterfaceC3369g interfaceC3369g3 = interfaceC3369g;
        InterfaceC3369g interfaceC3369g4 = interfaceC3369g2;
        int iA = a(interfaceC3369g4) - a(interfaceC3369g3);
        if (iA != 0) {
            numValueOf = Integer.valueOf(iA);
        } else if (i.m(interfaceC3369g3) && i.m(interfaceC3369g4)) {
            numValueOf = 0;
        } else {
            int iCompareTo = interfaceC3369g3.getName().f32399a.compareTo(interfaceC3369g4.getName().f32399a);
            numValueOf = iCompareTo != 0 ? Integer.valueOf(iCompareTo) : null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
