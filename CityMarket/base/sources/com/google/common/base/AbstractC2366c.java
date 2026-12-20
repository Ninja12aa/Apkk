package com.google.common.base;

/* JADX INFO: renamed from: com.google.common.base.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CharMatcher.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2366c implements p<Character> {

    /* JADX INFO: renamed from: com.google.common.base.c$a */
    /* JADX INFO: compiled from: CharMatcher.java */
    public static abstract class a extends AbstractC2366c {
        @Override // com.google.common.base.AbstractC2366c, com.google.common.base.p
        @Deprecated
        public final boolean apply(Character ch) {
            return c(ch.charValue());
        }
    }

    /* JADX INFO: renamed from: com.google.common.base.c$b */
    /* JADX INFO: compiled from: CharMatcher.java */
    public static final class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final char f20517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final char f20518b;

        public b(char c10, char c11) {
            o.e(c11 >= c10);
            this.f20517a = c10;
            this.f20518b = c11;
        }

        @Override // com.google.common.base.AbstractC2366c
        public final boolean c(char c10) {
            return this.f20517a <= c10 && c10 <= this.f20518b;
        }

        public final String toString() {
            String strA = AbstractC2366c.a(this.f20517a);
            String strA2 = AbstractC2366c.a(this.f20518b);
            StringBuilder sb2 = new StringBuilder(p183l7.i.e(p183l7.i.e(27, strA), strA2));
            sb2.append("CharMatcher.inRange('");
            sb2.append(strA);
            sb2.append("', '");
            sb2.append(strA2);
            sb2.append("')");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: com.google.common.base.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CharMatcher.java */
    public static final class C0232c extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final char f20519a;

        public C0232c(char c10) {
            this.f20519a = c10;
        }

        @Override // com.google.common.base.AbstractC2366c
        public final boolean c(char c10) {
            return c10 == this.f20519a;
        }

        public final String toString() {
            String strA = AbstractC2366c.a(this.f20519a);
            return androidx.camera.camera2.pipe.internal.j.k(p183l7.i.e(18, strA), "CharMatcher.is('", strA, "')");
        }
    }

    /* JADX INFO: renamed from: com.google.common.base.c$d */
    /* JADX INFO: compiled from: CharMatcher.java */
    public static abstract class d extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20520a;

        public d(String str) {
            str.getClass();
            this.f20520a = str;
        }

        public final String toString() {
            return this.f20520a;
        }
    }

    /* JADX INFO: renamed from: com.google.common.base.c$e */
    /* JADX INFO: compiled from: CharMatcher.java */
    public static final class e extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f20521b = new e();

        private e() {
            super("CharMatcher.none()");
        }

        @Override // com.google.common.base.AbstractC2366c
        public final int b(int i10, CharSequence charSequence) {
            o.j(i10, charSequence.length());
            return -1;
        }

        @Override // com.google.common.base.AbstractC2366c
        public final boolean c(char c10) {
            return false;
        }
    }

    public static String a(char c10) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            cArr[5 - i10] = "0123456789ABCDEF".charAt(c10 & 15);
            c10 = (char) (c10 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    @Override // com.google.common.base.p
    @Deprecated
    public boolean apply(Character ch) {
        return c(ch.charValue());
    }

    public int b(int i10, CharSequence charSequence) {
        int length = charSequence.length();
        o.j(i10, length);
        while (i10 < length) {
            if (c(charSequence.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public abstract boolean c(char c10);
}
