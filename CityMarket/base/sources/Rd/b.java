package Rd;

import B.l;
import J5.w5;
import androidx.camera.camera2.pipe.internal.j;
import androidx.datastore.preferences.protobuf.C1443e;
import java.util.LinkedHashMap;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.p;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.n;

/* JADX INFO: compiled from: ClassMapperLite.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final String f6617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f6618b;

    static {
        new b();
        f6617a = CollectionsKt.N(p.g('k', 'o', 't', 'l', 'i', 'n'), "", null, null, 0, null, 62);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listG = p.g("Boolean", "Z", "Char", "C", "Byte", "B", "Short", "S", "Int", "I", "Float", "F", "Long", "J", "Double", "D");
        int iD = w5.d(0, listG.size() - 1, 2);
        if (iD >= 0) {
            int i10 = 0;
            while (true) {
                StringBuilder sb2 = new StringBuilder();
                String str = f6617a;
                sb2.append(str);
                sb2.append('/');
                sb2.append((String) listG.get(i10));
                int i11 = i10 + 1;
                linkedHashMap.put(sb2.toString(), listG.get(i11));
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append('/');
                linkedHashMap.put(p246p8.a.h((String) listG.get(i10), "Array", sb3), "[" + ((String) listG.get(i11)));
                if (i10 == iD) {
                    break;
                } else {
                    i10 += 2;
                }
            }
        }
        linkedHashMap.put(f6617a + "/Unit", "V");
        a("Any", "java/lang/Object", linkedHashMap);
        a("Nothing", "java/lang/Void", linkedHashMap);
        a("Annotation", "java/lang/annotation/Annotation", linkedHashMap);
        for (String str2 : p.g("String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum")) {
            a(str2, "java/lang/" + str2, linkedHashMap);
        }
        for (String str3 : p.g("Iterator", "Collection", "List", "Set", "Map", "ListIterator")) {
            a(l.k("collections/", str3), "java/util/" + str3, linkedHashMap);
            a("collections/Mutable" + str3, "java/util/" + str3, linkedHashMap);
        }
        a("collections/Iterable", "java/lang/Iterable", linkedHashMap);
        a("collections/MutableIterable", "java/lang/Iterable", linkedHashMap);
        a("collections/Map.Entry", "java/util/Map$Entry", linkedHashMap);
        a("collections/MutableMap.MutableEntry", "java/util/Map$Entry", linkedHashMap);
        for (int i12 = 0; i12 < 23; i12++) {
            String strK = Dc.a.k(i12, "Function");
            StringBuilder sb4 = new StringBuilder();
            String str4 = f6617a;
            sb4.append(str4);
            sb4.append("/jvm/functions/Function");
            sb4.append(i12);
            a(strK, sb4.toString(), linkedHashMap);
            a("reflect/KFunction" + i12, str4 + "/reflect/KFunction", linkedHashMap);
        }
        for (String str5 : p.g("Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum")) {
            a(j.l(str5, ".Companion"), C1443e.o(new StringBuilder(), f6617a, "/jvm/internal/", str5, "CompanionObject"), linkedHashMap);
        }
        f6618b = linkedHashMap;
    }

    private b() {
    }

    public static final void a(String str, String str2, LinkedHashMap linkedHashMap) {
        linkedHashMap.put(f6617a + '/' + str, "L" + str2 + ';');
    }

    @NotNull
    public static final String b(@NotNull String classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        String str = (String) f6618b.get(classId);
        if (str != null) {
            return str;
        }
        return "L" + n.n(classId, '.', '$') + ';';
    }
}
