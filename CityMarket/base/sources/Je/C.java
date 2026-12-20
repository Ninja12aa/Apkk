package Je;

import Ie.G;
import Ie.H;
import Ie.h0;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: JsonElementSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"LJe/C;", "LEe/b;", "LJe/A;", "<init>", "()V", "a", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C implements Ee.b<A> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C f4036a = new C();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f4037b = a.f4038b;

    /* JADX INFO: compiled from: JsonElementSerializers.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LJe/C$a;", "LGe/f;", "<init>", "()V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Ge.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f4038b = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final String f4039c = "kotlinx.serialization.json.JsonObject";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ G f4040a;

        private a() {
            h0 keySerializer = Fe.a.b(StringCompanionObject.f31225a);
            m valueSerializer = m.f4090a;
            Intrinsics.checkNotNullParameter(keySerializer, "keySerializer");
            Intrinsics.checkNotNullParameter(valueSerializer, "valueSerializer");
            this.f4040a = new H(keySerializer, valueSerializer).f3256c;
        }

        @Override // Ge.f
        @NotNull
        /* JADX INFO: renamed from: f */
        public final Ge.k getF2488b() {
            this.f4040a.getClass();
            return Ge.l.c.f2506a;
        }

        @Override // Ge.f
        @NotNull
        /* JADX INFO: renamed from: g */
        public final String getF3294c() {
            return f4039c;
        }

        @Override // Ge.f
        @NotNull
        public final List<Annotation> getAnnotations() {
            this.f4040a.getClass();
            return EmptyList.f31207a;
        }

        @Override // Ge.f
        public final boolean h() {
            this.f4040a.getClass();
            return false;
        }

        @Override // Ge.f
        public final int i(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return this.f4040a.i(name);
        }

        @Override // Ge.f
        /* JADX INFO: renamed from: isInline */
        public final boolean getF3248l() {
            this.f4040a.getClass();
            return false;
        }

        @Override // Ge.f
        /* JADX INFO: renamed from: j */
        public final int getF3285c() {
            return this.f4040a.f3267d;
        }

        @Override // Ge.f
        @NotNull
        public final String k(int i10) {
            this.f4040a.getClass();
            return String.valueOf(i10);
        }

        @Override // Ge.f
        @NotNull
        public final List<Annotation> l(int i10) {
            return this.f4040a.l(i10);
        }

        @Override // Ge.f
        @NotNull
        public final Ge.f m(int i10) {
            return this.f4040a.m(i10);
        }

        @Override // Ge.f
        public final boolean n(int i10) {
            this.f4040a.n(i10);
            return false;
        }
    }

    private C() {
    }

    @Override // Ee.h, Ee.a
    @NotNull
    public final Ge.f a() {
        return f4037b;
    }

    @Override // Ee.a
    public final Object b(He.e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        o.b(decoder);
        h0 keySerializer = Fe.a.b(StringCompanionObject.f31225a);
        m valueSerializer = m.f4090a;
        Intrinsics.checkNotNullParameter(keySerializer, "keySerializer");
        Intrinsics.checkNotNullParameter(valueSerializer, "valueSerializer");
        H h10 = new H(keySerializer, valueSerializer);
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return new A((Map) h10.i(decoder));
    }

    @Override // Ee.h
    public final void d(He.f encoder, Object obj) {
        A value = (A) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        o.a(encoder);
        h0 keySerializer = Fe.a.b(StringCompanionObject.f31225a);
        m valueSerializer = m.f4090a;
        Intrinsics.checkNotNullParameter(keySerializer, "keySerializer");
        Intrinsics.checkNotNullParameter(valueSerializer, "valueSerializer");
        new H(keySerializer, valueSerializer).d(encoder, value);
    }
}
