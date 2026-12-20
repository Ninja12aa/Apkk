package Je;

import Ie.C0661d;
import Ie.C0662e;
import java.lang.annotation.Annotation;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Je.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JsonElementSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"LJe/c;", "LEe/b;", "LJe/b;", "<init>", "()V", "a", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0876c implements Ee.b<C0875b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0876c f4048a = new C0876c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f4049b = a.f4050b;

    /* JADX INFO: renamed from: Je.c$a */
    /* JADX INFO: compiled from: JsonElementSerializers.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LJe/c$a;", "LGe/f;", "<init>", "()V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Ge.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f4050b = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final String f4051c = "kotlinx.serialization.json.JsonArray";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C0661d f4052a;

        private a() {
            m elementSerializer = m.f4090a;
            Intrinsics.checkNotNullParameter(elementSerializer, "elementSerializer");
            this.f4052a = new C0662e(elementSerializer).f3302b;
        }

        @Override // Ge.f
        @NotNull
        /* JADX INFO: renamed from: f */
        public final Ge.k getF2488b() {
            this.f4052a.getClass();
            return Ge.l.b.f2505a;
        }

        @Override // Ge.f
        @NotNull
        /* JADX INFO: renamed from: g */
        public final String getF3294c() {
            return f4051c;
        }

        @Override // Ge.f
        @NotNull
        public final List<Annotation> getAnnotations() {
            this.f4052a.getClass();
            return EmptyList.f31207a;
        }

        @Override // Ge.f
        public final boolean h() {
            this.f4052a.getClass();
            return false;
        }

        @Override // Ge.f
        public final int i(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return this.f4052a.i(name);
        }

        @Override // Ge.f
        /* JADX INFO: renamed from: isInline */
        public final boolean getF3248l() {
            this.f4052a.getClass();
            return false;
        }

        @Override // Ge.f
        /* JADX INFO: renamed from: j */
        public final int getF3285c() {
            return this.f4052a.f3258b;
        }

        @Override // Ge.f
        @NotNull
        public final String k(int i10) {
            this.f4052a.getClass();
            return String.valueOf(i10);
        }

        @Override // Ge.f
        @NotNull
        public final List<Annotation> l(int i10) {
            return this.f4052a.l(i10);
        }

        @Override // Ge.f
        @NotNull
        public final Ge.f m(int i10) {
            return this.f4052a.m(i10);
        }

        @Override // Ge.f
        public final boolean n(int i10) {
            this.f4052a.n(i10);
            return false;
        }
    }

    private C0876c() {
    }

    @Override // Ee.h, Ee.a
    @NotNull
    public final Ge.f a() {
        return f4049b;
    }

    @Override // Ee.a
    public final Object b(He.e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        o.b(decoder);
        m elementSerializer = m.f4090a;
        Intrinsics.checkNotNullParameter(elementSerializer, "elementSerializer");
        C0662e c0662e = new C0662e(elementSerializer);
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return new C0875b((List) c0662e.i(decoder));
    }

    @Override // Ee.h
    public final void d(He.f encoder, Object obj) {
        C0875b value = (C0875b) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        o.a(encoder);
        m elementSerializer = m.f4090a;
        Intrinsics.checkNotNullParameter(elementSerializer, "elementSerializer");
        new C0662e(elementSerializer).d(encoder, value);
    }
}
