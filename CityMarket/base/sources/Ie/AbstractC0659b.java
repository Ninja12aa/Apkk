package Ie;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ie.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractPolymorphicSerializer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\t\b\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LIe/b;", "", "T", "LEe/b;", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC0659b<T> implements Ee.b<T> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // Ee.a
    @NotNull
    public final T b(@NotNull He.e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Ee.f fVar = (Ee.f) this;
        Ge.f fVarA = fVar.a();
        He.c cVarA = decoder.a(fVarA);
        p174kotlin.jvm.internal.I i10 = new p174kotlin.jvm.internal.I();
        int i11 = He.c.f2909a;
        T t10 = null;
        while (true) {
            int iL = cVarA.l(fVar.a());
            if (iL == -1) {
                if (t10 != null) {
                    cVarA.c(fVarA);
                    return t10;
                }
                throw new IllegalArgumentException(("Polymorphic value has not been read for class " + ((String) i10.f31220a)).toString());
            }
            if (iL == 0) {
                i10.f31220a = (T) cVarA.x(fVar.a(), iL);
            } else {
                if (iL != 1) {
                    StringBuilder sb2 = new StringBuilder("Invalid index in polymorphic deserialization of ");
                    String str = (String) i10.f31220a;
                    if (str == null) {
                        str = "unknown class";
                    }
                    sb2.append(str);
                    sb2.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                    sb2.append(iL);
                    throw new Ee.g(sb2.toString());
                }
                T t11 = i10.f31220a;
                if (t11 == 0) {
                    throw new IllegalArgumentException("Cannot read polymorphic value before its type token");
                }
                i10.f31220a = t11;
                t10 = (T) cVarA.d(fVar.a(), iL, Ee.d.a(this, cVarA, (String) t11), null);
            }
        }
    }

    @Override // Ee.h
    public final void d(@NotNull He.f encoder, @NotNull T value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        Ee.h<? super T> hVarB = Ee.d.b(this, encoder, value);
        Ee.f fVar = (Ee.f) this;
        Ge.f fVarA = fVar.a();
        He.d dVarA = encoder.a(fVarA);
        dVarA.f(fVar.a(), 0, hVarB.a().getF3294c());
        dVarA.v(fVar.a(), 1, hVarB, value);
        dVarA.c(fVarA);
    }

    @Nullable
    public Ee.a<T> e(@NotNull He.c decoder, @Nullable String str) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return decoder.getF4441e().c(str, g());
    }

    @Nullable
    public Ee.h<T> f(@NotNull He.f encoder, @NotNull T value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        return encoder.getF4452e().d(g(), value);
    }

    @NotNull
    public abstract p174kotlin.reflect.c<T> g();
}
