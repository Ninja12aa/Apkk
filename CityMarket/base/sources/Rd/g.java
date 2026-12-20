package Rd;

import androidx.camera.camera2.pipe.internal.j;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.H;
import p174kotlin.collections.IndexedValue;
import p174kotlin.collections.IndexingIterable;
import p174kotlin.collections.IndexingIterator;
import p174kotlin.collections.p;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import p174kotlin.text.n;

/* JADX INFO: compiled from: JvmNameResolverBase.kt */
/* JADX INFO: loaded from: classes3.dex */
public class g implements Qd.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final List<String> f6628d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String[] f6629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Set<Integer> f6630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<JvmProtoBuf.StringTableTypes.Record> f6631c;

    /* JADX INFO: compiled from: JvmNameResolverBase.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: JvmNameResolverBase.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6632a;

        static {
            int[] iArr = new int[JvmProtoBuf.StringTableTypes.Record.Operation.values().length];
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.INTERNAL_TO_CLASS_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.DESC_TO_CLASS_ID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f6632a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        new a(null);
        String strN = CollectionsKt.N(p.g('k', 'o', 't', 'l', 'i', 'n'), "", null, null, 0, null, 62);
        List<String> listG = p.g(j.l(strN, "/Any"), j.l(strN, "/Nothing"), j.l(strN, "/Unit"), j.l(strN, "/Throwable"), j.l(strN, "/Number"), j.l(strN, "/Byte"), j.l(strN, "/Double"), j.l(strN, "/Float"), j.l(strN, "/Int"), j.l(strN, "/Long"), j.l(strN, "/Short"), j.l(strN, "/Boolean"), j.l(strN, "/Char"), j.l(strN, "/CharSequence"), j.l(strN, "/String"), j.l(strN, "/Comparable"), j.l(strN, "/Enum"), j.l(strN, "/Array"), j.l(strN, "/ByteArray"), j.l(strN, "/DoubleArray"), j.l(strN, "/FloatArray"), j.l(strN, "/IntArray"), j.l(strN, "/LongArray"), j.l(strN, "/ShortArray"), j.l(strN, "/BooleanArray"), j.l(strN, "/CharArray"), j.l(strN, "/Cloneable"), j.l(strN, "/Annotation"), j.l(strN, "/collections/Iterable"), j.l(strN, "/collections/MutableIterable"), j.l(strN, "/collections/Collection"), j.l(strN, "/collections/MutableCollection"), j.l(strN, "/collections/List"), j.l(strN, "/collections/MutableList"), j.l(strN, "/collections/Set"), j.l(strN, "/collections/MutableSet"), j.l(strN, "/collections/Map"), j.l(strN, "/collections/MutableMap"), j.l(strN, "/collections/Map.Entry"), j.l(strN, "/collections/MutableMap.MutableEntry"), j.l(strN, "/collections/Iterator"), j.l(strN, "/collections/MutableIterator"), j.l(strN, "/collections/ListIterator"), j.l(strN, "/collections/MutableListIterator"));
        f6628d = listG;
        IndexingIterable indexingIterableM0 = CollectionsKt.m0(listG);
        int iC = H.c(q.m(indexingIterableM0, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        Iterator it = indexingIterableM0.iterator();
        while (true) {
            IndexingIterator indexingIterator = (IndexingIterator) it;
            if (!indexingIterator.f31180a.hasNext()) {
                return;
            }
            IndexedValue indexedValue = (IndexedValue) indexingIterator.next();
            linkedHashMap.put((String) indexedValue.f31183b, Integer.valueOf(indexedValue.f31182a));
        }
    }

    public g(@NotNull String[] strings, @NotNull Set<Integer> localNameIndices, @NotNull List<JvmProtoBuf.StringTableTypes.Record> records) {
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(localNameIndices, "localNameIndices");
        Intrinsics.checkNotNullParameter(records, "records");
        this.f6629a = strings;
        this.f6630b = localNameIndices;
        this.f6631c = records;
    }

    @Override // Qd.c
    @NotNull
    public final String a(int i10) {
        return getString(i10);
    }

    @Override // Qd.c
    public final boolean b(int i10) {
        return this.f6630b.contains(Integer.valueOf(i10));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    @Override // Qd.c
    @NotNull
    public final String getString(int i10) {
        String strN;
        JvmProtoBuf.StringTableTypes.Record record = this.f6631c.get(i10);
        int i11 = record.f32294b;
        if ((i11 & 4) == 4) {
            Object obj = record.f32297e;
            if (obj instanceof String) {
                strN = (String) obj;
            } else {
                p174kotlin.reflect.jvm.internal.impl.protobuf.c cVar = (p174kotlin.reflect.jvm.internal.impl.protobuf.c) obj;
                String strW = cVar.w();
                if (cVar.h()) {
                    record.f32297e = strW;
                }
                strN = strW;
            }
        } else if ((i11 & 2) == 2) {
            List<String> list = f6628d;
            int size = list.size();
            int i12 = record.f32296d;
            if (i12 < 0 || i12 >= size) {
                strN = this.f6629a[i10];
            } else {
                strN = list.get(i12);
            }
        } else {
            strN = this.f6629a[i10];
        }
        if (record.f32299g.size() >= 2) {
            List<Integer> list2 = record.f32299g;
            Intrinsics.c(list2);
            Integer num = list2.get(0);
            Integer num2 = list2.get(1);
            if (num.intValue() >= 0 && num.intValue() <= num2.intValue() && num2.intValue() <= strN.length()) {
                strN = strN.substring(num.intValue(), num2.intValue());
                Intrinsics.checkNotNullExpressionValue(strN, "substring(...)");
            }
        }
        if (record.f32301i.size() >= 2) {
            List<Integer> list3 = record.f32301i;
            Intrinsics.c(list3);
            Integer num3 = list3.get(0);
            Integer num4 = list3.get(1);
            Intrinsics.c(strN);
            strN = n.n(strN, (char) num3.intValue(), (char) num4.intValue());
        }
        JvmProtoBuf.StringTableTypes.Record.Operation operation = record.f32298f;
        if (operation == null) {
            operation = JvmProtoBuf.StringTableTypes.Record.Operation.NONE;
        }
        int i13 = b.f6632a[operation.ordinal()];
        if (i13 != 1) {
            if (i13 == 2) {
                Intrinsics.c(strN);
                strN = n.n(strN, '$', '.');
            } else {
                if (i13 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (strN.length() >= 2) {
                    strN = strN.substring(1, strN.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strN, "substring(...)");
                }
                Intrinsics.c(strN);
                strN = n.n(strN, '$', '.');
            }
        }
        Intrinsics.c(strN);
        return strN;
    }
}
