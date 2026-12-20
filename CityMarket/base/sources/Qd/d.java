package Qd;

import com.medallia.digital.mobilesdk.W0;
import java.util.LinkedList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$QualifiedNameTable;

/* JADX INFO: compiled from: NameResolverImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.metadata.h f6405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ProtoBuf$QualifiedNameTable f6406b;

    /* JADX INFO: compiled from: NameResolverImpl.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6407a;

        static {
            int[] iArr = new int[ProtoBuf$QualifiedNameTable.QualifiedName.Kind.values().length];
            try {
                iArr[ProtoBuf$QualifiedNameTable.QualifiedName.Kind.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProtoBuf$QualifiedNameTable.QualifiedName.Kind.PACKAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProtoBuf$QualifiedNameTable.QualifiedName.Kind.LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f6407a = iArr;
        }
    }

    public d(@NotNull p174kotlin.reflect.jvm.internal.impl.metadata.h strings, @NotNull ProtoBuf$QualifiedNameTable qualifiedNames) {
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(qualifiedNames, "qualifiedNames");
        this.f6405a = strings;
        this.f6406b = qualifiedNames;
    }

    @Override // Qd.c
    @NotNull
    public final String a(int i10) {
        Triple<List<String>, List<String>, Boolean> tripleC = c(i10);
        List<String> list = tripleC.f10360a;
        String strN = CollectionsKt.N(tripleC.f10361b, ".", null, null, 0, null, 62);
        if (list.isEmpty()) {
            return strN;
        }
        return CollectionsKt.N(list, W0.f24417c, null, null, 0, null, 62) + '/' + strN;
    }

    @Override // Qd.c
    public final boolean b(int i10) {
        return c(i10).f10362c.booleanValue();
    }

    public final Triple<List<String>, List<String>, Boolean> c(int i10) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z10 = false;
        while (i10 != -1) {
            ProtoBuf$QualifiedNameTable.QualifiedName qualifiedName = this.f6406b.f31986b.get(i10);
            String str = (String) this.f6405a.f32228b.get(qualifiedName.f31994d);
            ProtoBuf$QualifiedNameTable.QualifiedName.Kind kind = qualifiedName.f31995e;
            Intrinsics.c(kind);
            int i11 = a.f6407a[kind.ordinal()];
            if (i11 == 1) {
                linkedList2.addFirst(str);
            } else if (i11 == 2) {
                linkedList.addFirst(str);
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                linkedList2.addFirst(str);
                z10 = true;
            }
            i10 = qualifiedName.f31993c;
        }
        return new Triple<>(linkedList, linkedList2, Boolean.valueOf(z10));
    }

    @Override // Qd.c
    @NotNull
    public final String getString(int i10) {
        String str = (String) this.f6405a.f32228b.get(i10);
        Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
        return str;
    }
}
