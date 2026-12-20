package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: ManifestSchemaFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f21210b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P f21211a;

    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    public class a implements P {
        @Override // com.google.crypto.tink.shaded.protobuf.P
        public final O a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.P
        public final boolean b(Class<?> cls) {
            return false;
        }
    }

    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21212a;

        static {
            int[] iArr = new int[ProtoSyntax.values().length];
            f21212a = iArr;
            try {
                iArr[ProtoSyntax.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    public static class c implements P {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final P[] f21213a;

        public c(P... pArr) {
            this.f21213a = pArr;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.P
        public final O a(Class<?> cls) {
            for (P p10 : this.f21213a) {
                if (p10.b(cls)) {
                    return p10.a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.P
        public final boolean b(Class<?> cls) {
            for (P p10 : this.f21213a) {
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
        b0 b0Var = b0.f21257c;
        try {
            p10 = (P) Class.forName("com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            p10 = f21210b;
        }
        this(new c(C2430x.f21402a, p10));
    }

    private I(P p10) {
        C2432z.a(p10, "messageInfoFactory");
        this.f21211a = p10;
    }
}
