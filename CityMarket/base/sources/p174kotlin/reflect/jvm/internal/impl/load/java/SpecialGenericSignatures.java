package p174kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p092fd.b;
import p174kotlin.Pair;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.H;
import p174kotlin.collections.I;
import p174kotlin.collections.O;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.F;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import p183l7.h;
import p183l7.i;

/* JADX INFO: compiled from: SpecialGenericSignatures.kt */
/* JADX INFO: loaded from: classes3.dex */
public class SpecialGenericSignatures {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f31635a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final ArrayList f31636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final ArrayList f31637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final Object f31638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f31639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final Set<f> f31640f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final Set<String> f31641g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final a.C0394a f31642h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final Object f31643i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f31644j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final HashSet f31645k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f31646l;

    /* JADX INFO: compiled from: SpecialGenericSignatures.kt */
    public enum SpecialSignatureInfo {
        ONE_COLLECTION_PARAMETER("Ljava/util/Collection<+Ljava/lang/Object;>;", false),
        OBJECT_PARAMETER_NON_GENERIC(null, true),
        OBJECT_PARAMETER_GENERIC("Ljava/lang/Object;", true);

        private static final /* synthetic */ p092fd.a $ENTRIES = b.a(values());
        private final boolean isObjectReplacedWithTypeParameter;

        @Nullable
        private final String valueParametersSignature;

        SpecialSignatureInfo(String str, boolean z10) {
            this.valueParametersSignature = str;
            this.isObjectReplacedWithTypeParameter = z10;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: SpecialGenericSignatures.kt */
    public static final class TypeSafeBarrierDescription {
        private static final /* synthetic */ p092fd.a $ENTRIES;
        private static final /* synthetic */ TypeSafeBarrierDescription[] $VALUES;

        @Nullable
        private final Object defaultValue;
        public static final TypeSafeBarrierDescription NULL = new TypeSafeBarrierDescription("NULL", 0, null);
        public static final TypeSafeBarrierDescription INDEX = new TypeSafeBarrierDescription("INDEX", 1, -1);
        public static final TypeSafeBarrierDescription FALSE = new TypeSafeBarrierDescription("FALSE", 2, Boolean.FALSE);
        public static final TypeSafeBarrierDescription MAP_GET_OR_DEFAULT = new MAP_GET_OR_DEFAULT("MAP_GET_OR_DEFAULT", 3);

        /* JADX INFO: compiled from: SpecialGenericSignatures.kt */
        public static final class MAP_GET_OR_DEFAULT extends TypeSafeBarrierDescription {
            /* JADX WARN: Illegal instructions before constructor call */
            public MAP_GET_OR_DEFAULT(String str, int i10) {
                DefaultConstructorMarker defaultConstructorMarker = null;
                super(str, i10, defaultConstructorMarker, defaultConstructorMarker);
            }
        }

        private static final /* synthetic */ TypeSafeBarrierDescription[] $values() {
            return new TypeSafeBarrierDescription[]{NULL, INDEX, FALSE, MAP_GET_OR_DEFAULT};
        }

        static {
            TypeSafeBarrierDescription[] typeSafeBarrierDescriptionArr$values = $values();
            $VALUES = typeSafeBarrierDescriptionArr$values;
            $ENTRIES = b.a(typeSafeBarrierDescriptionArr$values);
        }

        private TypeSafeBarrierDescription(String str, int i10, Object obj) {
            super(str, i10);
            this.defaultValue = obj;
        }

        public /* synthetic */ TypeSafeBarrierDescription(String str, int i10, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10, obj);
        }

        public static TypeSafeBarrierDescription valueOf(String str) {
            return (TypeSafeBarrierDescription) Enum.valueOf(TypeSafeBarrierDescription.class, str);
        }

        public static TypeSafeBarrierDescription[] values() {
            return (TypeSafeBarrierDescription[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: SpecialGenericSignatures.kt */
    public static final class a {

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.SpecialGenericSignatures$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SpecialGenericSignatures.kt */
        public static final class C0394a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public final String f31647a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @NotNull
            public final f f31648b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @NotNull
            public final String f31649c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            @NotNull
            public final String f31650d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            @NotNull
            public final String f31651e;

            public C0394a(@NotNull String classInternalName, @NotNull f name, @NotNull String parameters, @NotNull String returnType) {
                Intrinsics.checkNotNullParameter(classInternalName, "classInternalName");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(parameters, "parameters");
                Intrinsics.checkNotNullParameter(returnType, "returnType");
                this.f31647a = classInternalName;
                this.f31648b = name;
                this.f31649c = parameters;
                this.f31650d = returnType;
                F.f31718a.getClass();
                this.f31651e = F.h(classInternalName, name + '(' + parameters + ')' + returnType);
            }

            public final boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0394a)) {
                    return false;
                }
                C0394a c0394a = (C0394a) obj;
                return Intrinsics.a(this.f31647a, c0394a.f31647a) && Intrinsics.a(this.f31648b, c0394a.f31648b) && Intrinsics.a(this.f31649c, c0394a.f31649c) && Intrinsics.a(this.f31650d, c0394a.f31650d);
            }

            public final int hashCode() {
                return this.f31650d.hashCode() + i.a((this.f31648b.hashCode() + (this.f31647a.hashCode() * 31)) * 31, 31, this.f31649c);
            }

            @NotNull
            public final String toString() {
                StringBuilder sb2 = new StringBuilder("NameAndSignature(classInternalName=");
                sb2.append(this.f31647a);
                sb2.append(", name=");
                sb2.append(this.f31648b);
                sb2.append(", parameters=");
                sb2.append(this.f31649c);
                sb2.append(", returnType=");
                return h.h(sb2, this.f31650d, ')');
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final C0394a a(a aVar, String str, String str2, String str3, String str4) {
            aVar.getClass();
            f fVarJ = f.j(str2);
            Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
            return new C0394a(str, fVarJ, str3, str4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v34, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v37, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v40, types: [java.lang.Object, java.util.Map] */
    static {
        String[] elements = {"containsAll", "removeAll", "retainAll"};
        Intrinsics.checkNotNullParameter(elements, "elements");
        Set<String> setI = C2978n.I(elements);
        ArrayList arrayList = new ArrayList(q.m(setI, 10));
        for (String str : setI) {
            a aVar = f31635a;
            String desc = JvmPrimitiveType.BOOLEAN.getDesc();
            Intrinsics.checkNotNullExpressionValue(desc, "getDesc(...)");
            arrayList.add(a.a(aVar, "java/util/Collection", str, "Ljava/util/Collection;", desc));
        }
        f31636b = arrayList;
        ArrayList arrayList2 = new ArrayList(q.m(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((a.C0394a) it.next()).f31651e);
        }
        f31637c = arrayList2;
        ArrayList arrayList3 = f31636b;
        ArrayList arrayList4 = new ArrayList(q.m(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((a.C0394a) it2.next()).f31648b.c());
        }
        F f10 = F.f31718a;
        a aVar2 = f31635a;
        f10.getClass();
        String strG = F.g("Collection");
        JvmPrimitiveType jvmPrimitiveType = JvmPrimitiveType.BOOLEAN;
        String desc2 = jvmPrimitiveType.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc2, "getDesc(...)");
        a.C0394a c0394aA = a.a(aVar2, strG, "contains", "Ljava/lang/Object;", desc2);
        TypeSafeBarrierDescription typeSafeBarrierDescription = TypeSafeBarrierDescription.FALSE;
        Pair pair = new Pair(c0394aA, typeSafeBarrierDescription);
        String strG2 = F.g("Collection");
        String desc3 = jvmPrimitiveType.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc3, "getDesc(...)");
        Pair pair2 = new Pair(a.a(aVar2, strG2, "remove", "Ljava/lang/Object;", desc3), typeSafeBarrierDescription);
        String strG3 = F.g("Map");
        String desc4 = jvmPrimitiveType.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc4, "getDesc(...)");
        Pair pair3 = new Pair(a.a(aVar2, strG3, "containsKey", "Ljava/lang/Object;", desc4), typeSafeBarrierDescription);
        String strG4 = F.g("Map");
        String desc5 = jvmPrimitiveType.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc5, "getDesc(...)");
        Pair pair4 = new Pair(a.a(aVar2, strG4, "containsValue", "Ljava/lang/Object;", desc5), typeSafeBarrierDescription);
        String strG5 = F.g("Map");
        String desc6 = jvmPrimitiveType.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc6, "getDesc(...)");
        Pair pair5 = new Pair(a.a(aVar2, strG5, "remove", "Ljava/lang/Object;Ljava/lang/Object;", desc6), typeSafeBarrierDescription);
        Pair pair6 = new Pair(a.a(aVar2, F.g("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), TypeSafeBarrierDescription.MAP_GET_OR_DEFAULT);
        a.C0394a c0394aA2 = a.a(aVar2, F.g("Map"), "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        TypeSafeBarrierDescription typeSafeBarrierDescription2 = TypeSafeBarrierDescription.NULL;
        Pair pair7 = new Pair(c0394aA2, typeSafeBarrierDescription2);
        Pair pair8 = new Pair(a.a(aVar2, F.g("Map"), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), typeSafeBarrierDescription2);
        String strG6 = F.g("List");
        JvmPrimitiveType jvmPrimitiveType2 = JvmPrimitiveType.INT;
        String desc7 = jvmPrimitiveType2.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc7, "getDesc(...)");
        a.C0394a c0394aA3 = a.a(aVar2, strG6, "indexOf", "Ljava/lang/Object;", desc7);
        TypeSafeBarrierDescription typeSafeBarrierDescription3 = TypeSafeBarrierDescription.INDEX;
        Pair pair9 = new Pair(c0394aA3, typeSafeBarrierDescription3);
        String strG7 = F.g("List");
        String desc8 = jvmPrimitiveType2.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc8, "getDesc(...)");
        Map mapH = I.h(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, new Pair(a.a(aVar2, strG7, "lastIndexOf", "Ljava/lang/Object;", desc8), typeSafeBarrierDescription3));
        f31638d = mapH;
        LinkedHashMap linkedHashMap = new LinkedHashMap(H.c(mapH.size()));
        for (Map.Entry entry : mapH.entrySet()) {
            linkedHashMap.put(((a.C0394a) entry.getKey()).f31651e, entry.getValue());
        }
        f31639e = linkedHashMap;
        LinkedHashSet linkedHashSetF = O.f(f31638d.keySet(), f31636b);
        ArrayList arrayList5 = new ArrayList(q.m(linkedHashSetF, 10));
        Iterator it3 = linkedHashSetF.iterator();
        while (it3.hasNext()) {
            arrayList5.add(((a.C0394a) it3.next()).f31648b);
        }
        f31640f = CollectionsKt.l0(arrayList5);
        ArrayList arrayList6 = new ArrayList(q.m(linkedHashSetF, 10));
        Iterator it4 = linkedHashSetF.iterator();
        while (it4.hasNext()) {
            arrayList6.add(((a.C0394a) it4.next()).f31651e);
        }
        f31641g = CollectionsKt.l0(arrayList6);
        a aVar3 = f31635a;
        JvmPrimitiveType jvmPrimitiveType3 = JvmPrimitiveType.INT;
        String desc9 = jvmPrimitiveType3.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc9, "getDesc(...)");
        a.C0394a c0394aA4 = a.a(aVar3, "java/util/List", "removeAt", desc9, "Ljava/lang/Object;");
        f31642h = c0394aA4;
        F.f31718a.getClass();
        String strF = F.f("Number");
        String desc10 = JvmPrimitiveType.BYTE.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc10, "getDesc(...)");
        Pair pair10 = new Pair(a.a(aVar3, strF, "toByte", "", desc10), f.j("byteValue"));
        String strF2 = F.f("Number");
        String desc11 = JvmPrimitiveType.SHORT.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc11, "getDesc(...)");
        Pair pair11 = new Pair(a.a(aVar3, strF2, "toShort", "", desc11), f.j("shortValue"));
        String strF3 = F.f("Number");
        String desc12 = jvmPrimitiveType3.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc12, "getDesc(...)");
        Pair pair12 = new Pair(a.a(aVar3, strF3, "toInt", "", desc12), f.j("intValue"));
        String strF4 = F.f("Number");
        String desc13 = JvmPrimitiveType.LONG.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc13, "getDesc(...)");
        Pair pair13 = new Pair(a.a(aVar3, strF4, "toLong", "", desc13), f.j("longValue"));
        String strF5 = F.f("Number");
        String desc14 = JvmPrimitiveType.FLOAT.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc14, "getDesc(...)");
        Pair pair14 = new Pair(a.a(aVar3, strF5, "toFloat", "", desc14), f.j("floatValue"));
        String strF6 = F.f("Number");
        String desc15 = JvmPrimitiveType.DOUBLE.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc15, "getDesc(...)");
        Pair pair15 = new Pair(a.a(aVar3, strF6, "toDouble", "", desc15), f.j("doubleValue"));
        Pair pair16 = new Pair(c0394aA4, f.j("remove"));
        String strF7 = F.f("CharSequence");
        String desc16 = jvmPrimitiveType3.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc16, "getDesc(...)");
        String desc17 = JvmPrimitiveType.CHAR.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc17, "getDesc(...)");
        Map mapH2 = I.h(pair10, pair11, pair12, pair13, pair14, pair15, pair16, new Pair(a.a(aVar3, strF7, "get", desc16, desc17), f.j("charAt")));
        f31643i = mapH2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(H.c(mapH2.size()));
        for (Map.Entry entry2 : mapH2.entrySet()) {
            linkedHashMap2.put(((a.C0394a) entry2.getKey()).f31651e, entry2.getValue());
        }
        f31644j = linkedHashMap2;
        ?? r10 = f31643i;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : r10.entrySet()) {
            a.C0394a c0394a = (a.C0394a) entry3.getKey();
            f name = (f) entry3.getValue();
            String classInternalName = c0394a.f31647a;
            Intrinsics.checkNotNullParameter(classInternalName, "classInternalName");
            Intrinsics.checkNotNullParameter(name, "name");
            String parameters = c0394a.f31649c;
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            String returnType = c0394a.f31650d;
            Intrinsics.checkNotNullParameter(returnType, "returnType");
            linkedHashSet.add(new a.C0394a(classInternalName, name, parameters, returnType).f31651e);
        }
        Set setKeySet = f31643i.keySet();
        HashSet hashSet = new HashSet();
        Iterator it5 = setKeySet.iterator();
        while (it5.hasNext()) {
            hashSet.add(((a.C0394a) it5.next()).f31648b);
        }
        f31645k = hashSet;
        Set<Map.Entry> setEntrySet = f31643i.entrySet();
        ArrayList<Pair> arrayList7 = new ArrayList(q.m(setEntrySet, 10));
        for (Map.Entry entry4 : setEntrySet) {
            arrayList7.add(new Pair(((a.C0394a) entry4.getKey()).f31648b, entry4.getValue()));
        }
        int iC = H.c(q.m(arrayList7, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iC);
        for (Pair pair17 : arrayList7) {
            linkedHashMap3.put((f) pair17.f31175b, (f) pair17.f31174a);
        }
        f31646l = linkedHashMap3;
    }
}
