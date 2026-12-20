package p174kotlin.jvm.internal;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.reflect.KTypeProjection;
import p174kotlin.reflect.KVariance;
import p174kotlin.reflect.c;
import p174kotlin.reflect.e;
import p174kotlin.reflect.n;

/* JADX INFO: renamed from: kotlin.jvm.internal.S, reason: from Kotlin metadata */
/* JADX INFO: compiled from: TypeReference.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B1\bG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bB'\bV\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\n\u0010\u000eJ\u0014\u0010\u001e\u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0096\u0082\u0004J\n\u0010!\u001a\u00020\tH\u0096\u0080\u0004J\n\u0010\"\u001a\u00020#H\u0096\u0080\u0004J\u0012\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\rH\u0082\u0080\u0004J\u000e\u0010$\u001a\u00020#*\u00020\u0006H\u0082\u0080\u0004R\u0015\u0010\u0002\u001a\u00020\u0003X\u0096\u0084\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0084\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0007\u001a\u0004\u0018\u00010\u00018\u0000X\u0081\u0084\b¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\b\u001a\u00020\t8\u0000X\u0081\u0084\b¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00058VX\u0096\u0084\b¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0012R\u0015\u0010\f\u001a\u00020\r8VX\u0096\u0084\b¢\u0006\u0006\u001a\u0004\b\f\u0010\u001dR\u001d\u0010&\u001a\u00020#*\u0006\u0012\u0002\b\u00030'8BX\u0082\u0084\b¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lkotlin/jvm/internal/TypeReference;", "Lkotlin/reflect/KType;", "classifier", "Lkotlin/reflect/KClassifier;", "arguments", "", "Lkotlin/reflect/KTypeProjection;", "platformTypeUpperBound", "flags", "", "<init>", "(Lkotlin/reflect/KClassifier;Ljava/util/List;Lkotlin/reflect/KType;I)V", "isMarkedNullable", "", "(Lkotlin/reflect/KClassifier;Ljava/util/List;Z)V", "getClassifier", "()Lkotlin/reflect/KClassifier;", "getArguments", "()Ljava/util/List;", "getPlatformTypeUpperBound$kotlin_stdlib$annotations", "()V", "getPlatformTypeUpperBound$kotlin_stdlib", "()Lkotlin/reflect/KType;", "getFlags$kotlin_stdlib$annotations", "getFlags$kotlin_stdlib", "()I", "annotations", "", "getAnnotations", "()Z", "equals", "other", "", "hashCode", "toString", "", "asString", "convertPrimitiveToWrapper", "arrayClassName", "Ljava/lang/Class;", "getArrayClassName", "(Ljava/lang/Class;)Ljava/lang/String;", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TypeReference implements n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f31232e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f31233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<KTypeProjection> f31234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final n f31235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31236d;

    /* JADX INFO: renamed from: kotlin.jvm.internal.S$a */
    /* JADX INFO: compiled from: TypeReference.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\bB¢\u0006\u0004\b\u0002\u0010\u0003R\u000f\u0010\u0004\u001a\u00020\u0005X\u0080Ô\b¢\u0006\u0002\n\u0000R\u000f\u0010\u0006\u001a\u00020\u0005X\u0080Ô\b¢\u0006\u0002\n\u0000R\u000f\u0010\u0007\u001a\u00020\u0005X\u0080Ô\b¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lkotlin/jvm/internal/TypeReference$Companion;", "", "<init>", "()V", "IS_MARKED_NULLABLE", "", "IS_MUTABLE_COLLECTION_TYPE", "IS_NOTHING_TYPE", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: kotlin.jvm.internal.S$b */
    /* JADX INFO: compiled from: TypeReference.kt */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31237a;

        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                iArr[KVariance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KVariance.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KVariance.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f31237a = iArr;
        }
    }

    public TypeReference(@NotNull e classifier, @NotNull List<KTypeProjection> arguments, @Nullable n nVar, int i10) {
        Intrinsics.checkNotNullParameter(classifier, "classifier");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.f31233a = classifier;
        this.f31234b = arguments;
        this.f31235c = nVar;
        this.f31236d = i10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TypeReference(@NotNull e classifier, @NotNull List<KTypeProjection> arguments, boolean z10) {
        this(classifier, arguments, null, z10 ? 1 : 0);
        Intrinsics.checkNotNullParameter(classifier, "classifier");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
    }

    public final String a(boolean z10) {
        String name;
        e eVar = this.f31233a;
        c cVar = eVar instanceof c ? (c) eVar : null;
        Class clsB = cVar != null ? p188ld.a.b(cVar) : null;
        if (clsB == null) {
            name = eVar.toString();
        } else if ((this.f31236d & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (!clsB.isArray()) {
            name = (z10 && clsB.isPrimitive()) ? p188ld.a.c((c) eVar).getName() : clsB.getName();
        } else if (clsB.equals(boolean[].class)) {
            name = "kotlin.BooleanArray";
        } else if (clsB.equals(char[].class)) {
            name = "kotlin.CharArray";
        } else if (clsB.equals(byte[].class)) {
            name = "kotlin.ByteArray";
        } else if (clsB.equals(short[].class)) {
            name = "kotlin.ShortArray";
        } else if (clsB.equals(int[].class)) {
            name = "kotlin.IntArray";
        } else if (clsB.equals(float[].class)) {
            name = "kotlin.FloatArray";
        } else if (clsB.equals(long[].class)) {
            name = "kotlin.LongArray";
        } else {
            name = clsB.equals(double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
        }
        List<KTypeProjection> list = this.f31234b;
        String strL = Dc.a.l(name, list.isEmpty() ? "" : CollectionsKt.N(list, ", ", "<", ">", 0, new D7.b(this, 10), 24), d() ? "?" : "");
        n nVar = this.f31235c;
        if (!(nVar instanceof TypeReference)) {
            return strL;
        }
        String strA = ((TypeReference) nVar).a(true);
        if (Intrinsics.a(strA, strL)) {
            return strL;
        }
        if (Intrinsics.a(strA, strL + '?')) {
            return strL + '!';
        }
        return "(" + strL + ".." + strA + ')';
    }

    @Override // p174kotlin.reflect.n
    public final boolean d() {
        return (this.f31236d & 1) != 0;
    }

    @Override // p174kotlin.reflect.n
    @NotNull
    public final List<KTypeProjection> e() {
        return this.f31234b;
    }

    public final boolean equals(@Nullable Object other) {
        if (other instanceof TypeReference) {
            TypeReference typeReference = (TypeReference) other;
            if (Intrinsics.a(this.f31233a, typeReference.f31233a)) {
                if (Intrinsics.a(this.f31234b, typeReference.f31234b) && Intrinsics.a(this.f31235c, typeReference.f31235c) && this.f31236d == typeReference.f31236d) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f31236d) + Dc.a.h(this.f31233a.hashCode() * 31, 31, this.f31234b);
    }

    @Override // p174kotlin.reflect.n
    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final e getF31233a() {
        return this.f31233a;
    }

    @NotNull
    public final String toString() {
        return a(false) + " (Kotlin reflection is not available)";
    }
}
