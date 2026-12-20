package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class CrashlyticsReport {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f21655a = Charset.forName("UTF-8");

    public enum Type {
        INCOMPLETE,
        JAVA,
        NATIVE
    }

    public static abstract class a {

        /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC0251a {

            /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$a$a$a, reason: collision with other inner class name */
            public static abstract class AbstractC0252a {
            }

            @NonNull
            public abstract String a();

            @NonNull
            public abstract String b();

            @NonNull
            public abstract String c();
        }

        public static abstract class b {
        }

        public abstract List<AbstractC0251a> a();

        @NonNull
        public abstract int b();

        @NonNull
        public abstract int c();

        @NonNull
        public abstract String d();

        @NonNull
        public abstract long e();

        @NonNull
        public abstract int f();

        @NonNull
        public abstract long g();

        @NonNull
        public abstract long h();

        public abstract String i();
    }

    public static abstract class b {
    }

    public static abstract class c {

        public static abstract class a {
        }

        @NonNull
        public abstract String a();

        @NonNull
        public abstract String b();
    }

    public static abstract class d {

        public static abstract class a {
        }

        public static abstract class b {

            public static abstract class a {
            }

            @NonNull
            public abstract byte[] a();

            @NonNull
            public abstract String b();
        }

        @NonNull
        public abstract List<b> a();

        public abstract String b();
    }

    public static abstract class e {

        public static abstract class a {
        }

        public static abstract class b {

            public static abstract class a {
            }

            public abstract boolean a();

            public abstract int b();

            public abstract boolean c();
        }

        @NonNull
        public abstract b a();
    }

    public static abstract class f {

        public static abstract class a {

            /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$f$a$a, reason: collision with other inner class name */
            public static abstract class AbstractC0253a {
            }

            public static abstract class b {
                @NonNull
                public abstract String a();
            }

            public abstract String a();

            public abstract String b();

            public abstract String c();

            @NonNull
            public abstract String d();

            public abstract String e();

            public abstract b f();

            @NonNull
            public abstract String g();
        }

        public static abstract class b {
        }

        public static abstract class c {

            public static abstract class a {
            }

            @NonNull
            public abstract int a();

            public abstract int b();

            public abstract long c();

            @NonNull
            public abstract String d();

            @NonNull
            public abstract String e();

            @NonNull
            public abstract String f();

            public abstract long g();

            public abstract int h();

            public abstract boolean i();
        }

        public static abstract class d {

            public static abstract class a {

                /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$f$d$a$a, reason: collision with other inner class name */
                public static abstract class AbstractC0254a {
                }

                public static abstract class b {

                    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$f$d$a$b$a, reason: collision with other inner class name */
                    public static abstract class AbstractC0255a {

                        /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$f$d$a$b$a$a, reason: collision with other inner class name */
                        public static abstract class AbstractC0256a {
                        }

                        @NonNull
                        public abstract long a();

                        @NonNull
                        public abstract String b();

                        public abstract long c();

                        public abstract String d();
                    }

                    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$f$d$a$b$b, reason: collision with other inner class name */
                    public static abstract class AbstractC0257b {
                    }

                    public static abstract class c {

                        /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$f$d$a$b$c$a, reason: collision with other inner class name */
                        public static abstract class AbstractC0258a {
                        }

                        public abstract c a();

                        @NonNull
                        public abstract List<e.AbstractC0262b> b();

                        public abstract int c();

                        public abstract String d();

                        @NonNull
                        public abstract String e();
                    }

                    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$f$d$a$b$d, reason: collision with other inner class name */
                    public static abstract class AbstractC0259d {

                        /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$f$d$a$b$d$a, reason: collision with other inner class name */
                        public static abstract class AbstractC0260a {
                        }

                        @NonNull
                        public abstract long a();

                        @NonNull
                        public abstract String b();

                        @NonNull
                        public abstract String c();
                    }

                    public static abstract class e {

                        /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$f$d$a$b$e$a, reason: collision with other inner class name */
                        public static abstract class AbstractC0261a {
                        }

                        /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$f$d$a$b$e$b, reason: collision with other inner class name */
                        public static abstract class AbstractC0262b {

                            /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$f$d$a$b$e$b$a, reason: collision with other inner class name */
                            public static abstract class AbstractC0263a {
                            }

                            public abstract String a();

                            public abstract int b();

                            public abstract long c();

                            public abstract long d();

                            @NonNull
                            public abstract String e();
                        }

                        @NonNull
                        public abstract List<AbstractC0262b> a();

                        public abstract int b();

                        @NonNull
                        public abstract String c();
                    }

                    public abstract a a();

                    @NonNull
                    public abstract List<AbstractC0255a> b();

                    public abstract c c();

                    public abstract e d();

                    @NonNull
                    public abstract AbstractC0259d e();

                    public abstract List<e> f();

                    @NonNull
                    public abstract p.b g();
                }

                public static abstract class c {

                    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$f$d$a$c$a, reason: collision with other inner class name */
                    public static abstract class AbstractC0264a {
                    }

                    public abstract int a();

                    public abstract int b();

                    @NonNull
                    public abstract String c();

                    public abstract boolean d();
                }

                public abstract List<c> a();

                public abstract Boolean b();

                public abstract c c();

                public abstract List<c> d();

                @NonNull
                public abstract b e();

                public abstract List<c> f();

                public abstract int g();

                @NonNull
                public abstract o.b h();
            }

            public static abstract class b {
            }

            public static abstract class c {

                public static abstract class a {
                }

                public abstract Double a();

                public abstract int b();

                public abstract long c();

                public abstract int d();

                public abstract long e();

                public abstract boolean f();
            }

            /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$f$d$d, reason: collision with other inner class name */
            public static abstract class AbstractC0265d {

                /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$f$d$d$a */
                public static abstract class a {
                }

                @NonNull
                public abstract String a();
            }

            public static abstract class e {

                public static abstract class a {
                }

                public static abstract class b {

                    public static abstract class a {
                    }

                    @NonNull
                    public abstract String a();

                    @NonNull
                    public abstract String b();
                }

                @NonNull
                public abstract String a();

                @NonNull
                public abstract String b();

                @NonNull
                public abstract b c();

                @NonNull
                public abstract long d();
            }

            /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$f$d$f, reason: collision with other inner class name */
            public static abstract class AbstractC0266f {

                /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$f$d$f$a */
                public static abstract class a {
                }

                @NonNull
                public abstract List<e> a();
            }

            @NonNull
            public abstract a a();

            @NonNull
            public abstract c b();

            public abstract AbstractC0265d c();

            public abstract AbstractC0266f d();

            public abstract long e();

            @NonNull
            public abstract String f();

            @NonNull
            public abstract n.b g();
        }

        public static abstract class e {

            public static abstract class a {
            }

            @NonNull
            public abstract String a();

            public abstract int b();

            @NonNull
            public abstract String c();

            public abstract boolean d();
        }

        /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$f$f, reason: collision with other inner class name */
        public static abstract class AbstractC0267f {

            /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$f$f$a */
            public static abstract class a {
            }

            @NonNull
            public abstract String a();
        }

        @NonNull
        public abstract a a();

        public abstract String b();

        public abstract c c();

        public abstract Long d();

        public abstract List<d> e();

        @NonNull
        public abstract String f();

        public abstract int g();

        @NonNull
        public abstract String h();

        public abstract e i();

        public abstract long j();

        public abstract AbstractC0267f k();

        public abstract boolean l();

        @NonNull
        public abstract j.b m();
    }

    public abstract a a();

    public abstract String b();

    @NonNull
    public abstract String c();

    @NonNull
    public abstract String d();

    public abstract String e();

    public abstract String f();

    @NonNull
    public abstract String g();

    @NonNull
    public abstract String h();

    public abstract d i();

    public abstract int j();

    @NonNull
    public abstract String k();

    public abstract f l();

    @NonNull
    public abstract C2460b.C0269b m();

    @NonNull
    public final CrashlyticsReport n(String str) {
        C2460b.C0269b c0269bM = m();
        c0269bM.f21828g = str;
        if (l() != null) {
            j.b bVarM = l().m();
            bVarM.f21895c = str;
            c0269bM.f21831j = bVarM.a();
        }
        return c0269bM.a();
    }

    @NonNull
    public final CrashlyticsReport o(long j10, String str, boolean z10) {
        C2460b.C0269b c0269bM = m();
        if (l() != null) {
            j.b bVarM = l().m();
            bVarM.f21897e = Long.valueOf(j10);
            bVarM.b(z10);
            if (str != null) {
                new C.b().f21654a = str;
                bVarM.f21900h = new C(str);
            }
            c0269bM.f21831j = bVarM.a();
        }
        return c0269bM.a();
    }
}
