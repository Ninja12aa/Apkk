package Je;

import Ke.AbstractC0882a;
import Ke.C0883b;
import Ke.C0893l;
import Ke.F;
import Ke.G;
import Ke.I;
import kotlinx.serialization.json.internal.WriteMode;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Je.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Json.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\bB\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"LJe/a;", "", "LJe/f;", "configuration", "LLe/c;", "serializersModule", "<init>", "(LJe/f;LLe/c;)V", "a", "LJe/a$a;", "LJe/r;", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC0874a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final C0048a f4043d = new C0048a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final f f4044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Le.c f4045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final C0893l f4046c;

    /* JADX INFO: renamed from: Je.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Json.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LJe/a$a;", "LJe/a;", "<init>", "()V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0048a extends AbstractC0874a {
        private C0048a() {
            super(new f(false, false, false, false, false, false, null, false, false, null, false, false, null, false, false, false, null, 131071, null), Le.d.f4638a, null);
        }

        public /* synthetic */ C0048a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private AbstractC0874a(f fVar, Le.c cVar) {
        this.f4044a = fVar;
        this.f4045b = cVar;
        this.f4046c = new C0893l();
    }

    public /* synthetic */ AbstractC0874a(f fVar, Le.c cVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, cVar);
    }

    public final Object a(@NotNull Ee.b deserializer, @NotNull String string) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(string, "string");
        I iA = C0883b.a(this, string);
        Object objP = new F(this, WriteMode.OBJ, iA, deserializer.a(), null).p(deserializer);
        if (iA.e() == 10) {
            return objP;
        }
        AbstractC0882a.n(iA, "Expected EOF after parsing, but had " + iA.f4459e.charAt(iA.f4462a - 1) + " instead", 0, null, 6);
        throw null;
    }

    @NotNull
    public final String b(@NotNull Ee.b serializer, Object obj) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Ke.x writer = new Ke.x();
        try {
            Intrinsics.checkNotNullParameter(this, "json");
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(serializer, "serializer");
            new G(writer, this, WriteMode.OBJ, new p[WriteMode.getEntries().size()]).k(serializer, obj);
            return writer.toString();
        } finally {
            writer.e();
        }
    }
}
