package p378xd;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.H;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.builtins.UnsignedArrayType;
import p174kotlin.reflect.jvm.internal.impl.builtins.UnsignedType;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p394yd.C;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;

/* JADX INFO: compiled from: UnsignedType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final r f37520a = new r();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Set<f> f37521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final HashMap<b, b> f37522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final HashMap<b, b> f37523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final LinkedHashSet f37524e;

    static {
        UnsignedType[] unsignedTypeArrValues = UnsignedType.values();
        ArrayList arrayList = new ArrayList(unsignedTypeArrValues.length);
        for (UnsignedType unsignedType : unsignedTypeArrValues) {
            arrayList.add(unsignedType.getTypeName());
        }
        f37521b = CollectionsKt.l0(arrayList);
        UnsignedArrayType[] unsignedArrayTypeArrValues = UnsignedArrayType.values();
        ArrayList arrayList2 = new ArrayList(unsignedArrayTypeArrValues.length);
        for (UnsignedArrayType unsignedArrayType : unsignedArrayTypeArrValues) {
            arrayList2.add(unsignedArrayType.getTypeName());
        }
        CollectionsKt.l0(arrayList2);
        f37522c = new HashMap<>();
        f37523d = new HashMap<>();
        Pair[] pairs = {new Pair(UnsignedArrayType.UBYTEARRAY, f.j("ubyteArrayOf")), new Pair(UnsignedArrayType.USHORTARRAY, f.j("ushortArrayOf")), new Pair(UnsignedArrayType.UINTARRAY, f.j("uintArrayOf")), new Pair(UnsignedArrayType.ULONGARRAY, f.j("ulongArrayOf"))};
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        I.l(new HashMap(H.c(4)), pairs);
        UnsignedType[] unsignedTypeArrValues2 = UnsignedType.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (UnsignedType unsignedType2 : unsignedTypeArrValues2) {
            linkedHashSet.add(unsignedType2.getArrayClassId().f());
        }
        f37524e = linkedHashSet;
        for (UnsignedType unsignedType3 : UnsignedType.values()) {
            f37522c.put(unsignedType3.getArrayClassId(), unsignedType3.getClassId());
            f37523d.put(unsignedType3.getClassId(), unsignedType3.getArrayClassId());
        }
    }

    private r() {
    }

    public static final boolean a(@NotNull P type) {
        InterfaceC3366d descriptor;
        Intrinsics.checkNotNullParameter(type, "type");
        if (D0.o(type) || (descriptor = type.M0().q()) == null) {
            return false;
        }
        f37520a.getClass();
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        InterfaceC3369g interfaceC3369gE = descriptor.e();
        return (interfaceC3369gE instanceof C) && Intrinsics.a(((C) interfaceC3369gE).d(), p.f37456l) && f37521b.contains(descriptor.getName());
    }
}
