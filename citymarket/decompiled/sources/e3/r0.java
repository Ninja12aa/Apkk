package e3;

/* loaded from: classes.dex */
public abstract class r0 {

    /* renamed from: a, reason: collision with root package name */
    public static final a f27191a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final r0 a(int i10, String str) {
            if (i10 == 12) {
                return new b(str);
            }
            if (i10 == 15) {
                return new d();
            }
            if (i10 == 41) {
                return new c();
            }
            throw new IllegalArgumentException("Invalid server type id '" + i10 + '\'');
        }
    }

    public static final class b extends r0 {

        /* renamed from: d, reason: collision with root package name */
        public static final a f27192d = new a(null);

        /* renamed from: b, reason: collision with root package name */
        private final String f27193b;

        /* renamed from: c, reason: collision with root package name */
        private final int f27194c;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(aa.g gVar) {
                this();
            }
        }

        public b(String str) {
            super(null);
            this.f27193b = str;
            this.f27194c = 12;
        }

        @Override // e3.r0
        public int a() {
            return this.f27194c;
        }

        public final String d() {
            return this.f27193b;
        }
    }

    public static final class c extends r0 {

        /* renamed from: c, reason: collision with root package name */
        public static final a f27195c = new a(null);

        /* renamed from: b, reason: collision with root package name */
        private final int f27196b;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(aa.g gVar) {
                this();
            }
        }

        public c() {
            super(null);
            this.f27196b = 41;
        }

        @Override // e3.r0
        public int a() {
            return this.f27196b;
        }
    }

    public static final class d extends r0 {

        /* renamed from: c, reason: collision with root package name */
        public static final a f27197c = new a(null);

        /* renamed from: b, reason: collision with root package name */
        private final int f27198b;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(aa.g gVar) {
                this();
            }
        }

        public d() {
            super(null);
            this.f27198b = 15;
        }

        @Override // e3.r0
        public int a() {
            return this.f27198b;
        }
    }

    private r0() {
    }

    public /* synthetic */ r0(aa.g gVar) {
        this();
    }

    public abstract int a();

    public final boolean b() {
        return this instanceof b;
    }

    public final boolean c() {
        return (this instanceof d) || (this instanceof c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!aa.k.a(getClass(), obj != null ? obj.getClass() : null)) {
            return false;
        }
        int a10 = a();
        aa.k.d(obj, "null cannot be cast to non-null type com.genexus.android.core.base.metadata.ServerType");
        return a10 == ((r0) obj).a();
    }

    public int hashCode() {
        return a();
    }
}
