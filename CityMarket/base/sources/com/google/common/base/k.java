package com.google.common.base;

import java.util.Arrays;

/* JADX INFO: compiled from: MoreObjects.java */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: compiled from: MoreObjects.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C0233b f20530b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public C0233b f20531c;

        /* JADX INFO: compiled from: MoreObjects.java */
        public static final class a extends C0233b {
            private a() {
                super();
            }
        }

        /* JADX INFO: renamed from: com.google.common.base.k$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MoreObjects.java */
        public static class C0233b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public String f20532a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public String f20533b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public C0233b f20534c;

            private C0233b() {
            }
        }

        private b(String str) {
            C0233b c0233b = new C0233b();
            this.f20530b = c0233b;
            this.f20531c = c0233b;
            str.getClass();
            this.f20529a = str;
        }

        public final void a(long j10, String str) {
            String strValueOf = String.valueOf(j10);
            a aVar = new a();
            this.f20531c.f20534c = aVar;
            this.f20531c = aVar;
            aVar.f20533b = strValueOf;
            aVar.f20532a = str;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder(32);
            sb2.append(this.f20529a);
            sb2.append('{');
            C0233b c0233b = this.f20530b.f20534c;
            String str = "";
            while (c0233b != null) {
                String str2 = c0233b.f20533b;
                boolean z10 = c0233b instanceof a;
                sb2.append(str);
                String str3 = c0233b.f20532a;
                if (str3 != null) {
                    sb2.append(str3);
                    sb2.append('=');
                }
                if (str2 == null || !str2.getClass().isArray()) {
                    sb2.append((Object) str2);
                } else {
                    String strDeepToString = Arrays.deepToString(new Object[]{str2});
                    sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                }
                c0233b = c0233b.f20534c;
                str = ", ";
            }
            sb2.append('}');
            return sb2.toString();
        }
    }

    private k() {
    }

    public static <T> T a(T t10, T t11) {
        if (t10 != null) {
            return t10;
        }
        if (t11 != null) {
            return t11;
        }
        throw new NullPointerException("Both parameters are null");
    }
}
