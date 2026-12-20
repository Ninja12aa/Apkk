package p174kotlin.reflect.jvm.internal.impl.types;

import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.M;
import p174kotlin.collections.O;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.Y;

/* JADX INFO: compiled from: ErasureTypeAttributes.kt */
/* JADX INFO: loaded from: classes3.dex */
public class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final TypeUsage f32694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Set<Y> f32695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Y f32696c;

    /* JADX WARN: Multi-variable type inference failed */
    public F(@NotNull TypeUsage howThisTypeIsUsed, @Nullable Set<? extends Y> set, @Nullable Y y10) {
        Intrinsics.checkNotNullParameter(howThisTypeIsUsed, "howThisTypeIsUsed");
        this.f32694a = howThisTypeIsUsed;
        this.f32695b = set;
        this.f32696c = y10;
    }

    @Nullable
    public Y a() {
        return this.f32696c;
    }

    @NotNull
    public TypeUsage b() {
        return this.f32694a;
    }

    @Nullable
    public Set<Y> c() {
        return this.f32695b;
    }

    @NotNull
    public F d(@NotNull Y typeParameter) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        TypeUsage typeUsageB = b();
        Set<Y> setC = c();
        return new F(typeUsageB, setC != null ? O.g(setC, typeParameter) : M.b(typeParameter), a());
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof F)) {
            return false;
        }
        F f10 = (F) obj;
        return Intrinsics.a(f10.a(), a()) && f10.b() == b();
    }

    public int hashCode() {
        Y yA = a();
        int iHashCode = yA != null ? yA.hashCode() : 0;
        return b().hashCode() + (iHashCode * 31) + iHashCode;
    }
}
