package p174kotlin.jvm.internal;

import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Collections;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.reflect.KVariance;
import p174kotlin.reflect.n;
import p174kotlin.reflect.o;

/* JADX INFO: renamed from: kotlin.jvm.internal.Q, reason: from Kotlin metadata */
/* JADX INFO: compiled from: TypeParameterReference.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B+\bF\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u0019\u001a\u00020\u001a2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0086\u0080\u0004J\u0014\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u0096\u0082\u0004J\n\u0010\u001d\u001a\u00020\u001eH\u0096\u0080\u0004J\n\u0010\u001f\u001a\u00020\u0005H\u0096\u0080\u0004R\u0011\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0084\b¢\u0006\u0002\n\u0000R\u0015\u0010\u0004\u001a\u00020\u0005X\u0096\u0084\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u00020\u0007X\u0096\u0084\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\b\u001a\u00020\tX\u0096\u0084\b¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0010R\u0017\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0082\u008e\b¢\u0006\u0002\n\u0000R!\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128VX\u0096\u0084\b¢\u0006\f\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006!"}, d2 = {"Lkotlin/jvm/internal/TypeParameterReference;", "Lkotlin/reflect/KTypeParameter;", "container", "", Constants.NAME, "", "variance", "Lkotlin/reflect/KVariance;", "isReified", "", "<init>", "(Ljava/lang/Object;Ljava/lang/String;Lkotlin/reflect/KVariance;Z)V", "getName", "()Ljava/lang/String;", "getVariance", "()Lkotlin/reflect/KVariance;", "()Z", "bounds", "", "Lkotlin/reflect/KType;", "upperBounds", "getUpperBounds$annotations", "()V", "getUpperBounds", "()Ljava/util/List;", "setUpperBounds", "", "equals", "other", "hashCode", "", "toString", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TypeParameterReference implements o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f31226e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Object f31227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f31228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final KVariance f31229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public volatile List<? extends n> f31230d;

    /* JADX INFO: renamed from: kotlin.jvm.internal.Q$a */
    /* JADX INFO: compiled from: TypeParameterReference.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\bB¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0080\u0004¨\u0006\b"}, d2 = {"Lkotlin/jvm/internal/TypeParameterReference$Companion;", "", "<init>", "()V", "toString", "", "typeParameter", "Lkotlin/reflect/KTypeParameter;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: kotlin.jvm.internal.Q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TypeParameterReference.kt */
        public static final /* synthetic */ class C0385a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f31231a;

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
                f31231a = iArr;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static String a(@NotNull o typeParameter) {
            Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
            StringBuilder sb2 = new StringBuilder();
            int i10 = C0385a.f31231a[typeParameter.getF31229c().ordinal()];
            if (i10 == 1) {
                Unit unit = Unit.f31176a;
            } else if (i10 == 2) {
                sb2.append("in ");
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                sb2.append("out ");
            }
            sb2.append(typeParameter.getF31228b());
            return sb2.toString();
        }
    }

    public TypeParameterReference(@Nullable Object obj, @NotNull String name, @NotNull KVariance variance, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(variance, "variance");
        this.f31227a = obj;
        this.f31228b = name;
        this.f31229c = variance;
    }

    public final boolean equals(@Nullable Object other) {
        if (other instanceof TypeParameterReference) {
            TypeParameterReference typeParameterReference = (TypeParameterReference) other;
            if (Intrinsics.a(this.f31227a, typeParameterReference.f31227a)) {
                if (Intrinsics.a(this.f31228b, typeParameterReference.f31228b)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p174kotlin.reflect.o
    @NotNull
    /* JADX INFO: renamed from: getName, reason: from getter */
    public final String getF31228b() {
        return this.f31228b;
    }

    @Override // p174kotlin.reflect.o
    @NotNull
    public final List<n> getUpperBounds() {
        List list = this.f31230d;
        if (list != null) {
            return list;
        }
        K k10 = J.f31221a;
        List<n> listC = C2979o.c(k10.j(k10.b(Object.class), Collections.emptyList()));
        this.f31230d = listC;
        return listC;
    }

    public final int hashCode() {
        Object obj = this.f31227a;
        return this.f31228b.hashCode() + ((obj != null ? obj.hashCode() : 0) * 31);
    }

    @Override // p174kotlin.reflect.o
    @NotNull
    /* JADX INFO: renamed from: o, reason: from getter */
    public final KVariance getF31229c() {
        return this.f31229c;
    }

    @NotNull
    public final String toString() {
        f31226e.getClass();
        return a.a(this);
    }
}
