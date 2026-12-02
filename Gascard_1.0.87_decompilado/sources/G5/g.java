package G5;

import B.AbstractC0025m0;
import kotlin.Function;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class g extends c implements f, M5.a, Function {

    /* renamed from: Z, reason: collision with root package name */
    public final int f1125Z;

    /* renamed from: a0, reason: collision with root package name */
    public final int f1126a0;

    public g(int i6, Class cls, String str, String str2, int i7) {
        this(i6, b.f1114H, cls, str, str2, i7, 0);
    }

    @Override // G5.c
    public final M5.a c() {
        q.f1132a.getClass();
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof g) {
                g gVar = (g) obj;
                if (this.f1118Q.equals(gVar.f1118Q) && this.f1119X.equals(gVar.f1119X) && this.f1126a0 == gVar.f1126a0 && this.f1125Z == gVar.f1125Z && i.a(this.f1116L, gVar.f1116L) && d().equals(gVar.d())) {
                    return true;
                }
                return false;
            }
            if (obj instanceof g) {
                M5.a aVar = this.f1115H;
                if (aVar == null) {
                    c();
                    this.f1115H = this;
                    aVar = this;
                }
                return obj.equals(aVar);
            }
            return false;
        }
        return true;
    }

    @Override // G5.f
    public final int getArity() {
        return this.f1125Z;
    }

    public final int hashCode() {
        d();
        return this.f1119X.hashCode() + ((this.f1118Q.hashCode() + (d().hashCode() * 31)) * 31);
    }

    public final String toString() {
        M5.a aVar = this.f1115H;
        if (aVar == null) {
            c();
            this.f1115H = this;
            aVar = this;
        }
        if (aVar != this) {
            return aVar.toString();
        }
        String str = this.f1118Q;
        if ("<init>".equals(str)) {
            return "constructor (Kotlin reflection is not available)";
        }
        return AbstractC0025m0.D("function ", str, " (Kotlin reflection is not available)");
    }

    public g(int i6, Object obj, Class cls, String str, String str2, int i7, int i8) {
        super(obj, cls, str, str2, (i7 & 1) == 1);
        this.f1125Z = i6;
        this.f1126a0 = 0;
    }
}
