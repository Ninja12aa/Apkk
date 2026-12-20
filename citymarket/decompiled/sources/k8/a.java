package k8;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private final int f30176a;

    /* renamed from: k8.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0242a extends a {

        /* renamed from: k8.a$a$a, reason: collision with other inner class name */
        public static final class C0243a extends AbstractC0242a {

            /* renamed from: b, reason: collision with root package name */
            public static final C0243a f30177b = new C0243a();

            private C0243a() {
                super(90, null);
            }

            public String toString() {
                return "Orientation.Horizontal.Landscape";
            }
        }

        /* renamed from: k8.a$a$b */
        public static final class b extends AbstractC0242a {

            /* renamed from: b, reason: collision with root package name */
            public static final b f30178b = new b();

            private b() {
                super(270, null);
            }

            public String toString() {
                return "Orientation.Horizontal.ReverseLandscape";
            }
        }

        private AbstractC0242a(int i10) {
            super(i10, null);
        }

        public /* synthetic */ AbstractC0242a(int i10, aa.g gVar) {
            this(i10);
        }
    }

    public static abstract class b extends a {

        /* renamed from: k8.a$b$a, reason: collision with other inner class name */
        public static final class C0244a extends b {

            /* renamed from: b, reason: collision with root package name */
            public static final C0244a f30179b = new C0244a();

            private C0244a() {
                super(0, null);
            }

            public String toString() {
                return "Orientation.Vertical.Portrait";
            }
        }

        /* renamed from: k8.a$b$b, reason: collision with other inner class name */
        public static final class C0245b extends b {

            /* renamed from: b, reason: collision with root package name */
            public static final C0245b f30180b = new C0245b();

            private C0245b() {
                super(180, null);
            }

            public String toString() {
                return "Orientation.Vertical.ReversePortrait";
            }
        }

        private b(int i10) {
            super(i10, null);
        }

        public /* synthetic */ b(int i10, aa.g gVar) {
            this(i10);
        }
    }

    private a(int i10) {
        this.f30176a = i10;
    }

    public final int a() {
        return this.f30176a;
    }

    public /* synthetic */ a(int i10, aa.g gVar) {
        this(i10);
    }
}
