package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: ManifestSchemaFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f14650b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P f14651a;

    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    public class a implements P {
        @Override // androidx.datastore.preferences.protobuf.P
        public final O a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // androidx.datastore.preferences.protobuf.P
        public final boolean b(Class<?> cls) {
            return false;
        }
    }

    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14652a;

        static {
            int[] iArr = new int[ProtoSyntax.values().length];
            f14652a = iArr;
            try {
                iArr[ProtoSyntax.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    public static class c implements P {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final P[] f14653a;

        public c(P... pArr) {
            this.f14653a = pArr;
        }

        @Override // androidx.datastore.preferences.protobuf.P
        public final O a(Class<?> cls) {
            for (P p10 : this.f14653a) {
                if (p10.b(cls)) {
                    return p10.a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
        }

        @Override // androidx.datastore.preferences.protobuf.P
        public final boolean b(Class<?> cls) {
            for (P p10 : this.f14653a) {
                if (p10.b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public I() {
        P p10;
        c0 c0Var = c0.f14696c;
        try {
            p10 = (P) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            p10 = f14650b;
        }
        this(new c(C1461x.f14834a, p10));
    }

    private I(P p10) {
        C1463z.a(p10, "messageInfoFactory");
        this.f14651a = p10;
    }
}
