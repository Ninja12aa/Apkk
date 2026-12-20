package C1;

import android.os.Build;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: compiled from: ApiFeature.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements C1.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashSet f947c = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f949b;

    /* JADX INFO: renamed from: C1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ApiFeature.java */
    public static class C0012a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final HashSet f950a = new HashSet(Arrays.asList(C1.i.b.f959a.a()));

        private C0012a() {
        }
    }

    /* JADX INFO: compiled from: ApiFeature.java */
    public static class b extends a {
        public b(String str, String str2) {
            super(str, str2);
        }

        @Override // C1.a
        public final boolean b() {
            return true;
        }
    }

    /* JADX INFO: compiled from: ApiFeature.java */
    public static class c extends a {
        public c(String str, String str2) {
            super(str, str2);
        }

        @Override // C1.a
        public final boolean b() {
            return true;
        }
    }

    /* JADX INFO: compiled from: ApiFeature.java */
    public static class d extends a {
        public d(String str, String str2) {
            super(str, str2);
        }

        @Override // C1.a
        public final boolean b() {
            return false;
        }
    }

    /* JADX INFO: compiled from: ApiFeature.java */
    public static class e extends a {
        public e(String str) {
            super("IMPLEMENTATION_ONLY_FEATURE", str);
        }

        @Override // C1.a
        public final boolean b() {
            return false;
        }
    }

    /* JADX INFO: compiled from: ApiFeature.java */
    public static class f extends a {
        public f(String str, String str2) {
            super(str, str2);
        }

        @Override // C1.a
        public final boolean b() {
            return true;
        }
    }

    /* JADX INFO: compiled from: ApiFeature.java */
    public static class g extends a {
        public g(String str, String str2) {
            super(str, str2);
        }

        @Override // C1.a
        public final boolean b() {
            return Build.VERSION.SDK_INT >= 27;
        }
    }

    /* JADX INFO: compiled from: ApiFeature.java */
    public static class h extends a {
        public h(String str, String str2) {
            super(str, str2);
        }

        @Override // C1.a
        public final boolean b() {
            return Build.VERSION.SDK_INT >= 28;
        }
    }

    /* JADX INFO: compiled from: ApiFeature.java */
    public static class i extends a {
        public i(String str, String str2) {
            super(str, str2);
        }

        @Override // C1.a
        public final boolean b() {
            return Build.VERSION.SDK_INT >= 29;
        }
    }

    /* JADX INFO: compiled from: ApiFeature.java */
    public static class j extends a {
        public j(String str, String str2) {
            super(str, str2);
        }

        @Override // C1.a
        public final boolean b() {
            return Build.VERSION.SDK_INT >= 33;
        }
    }

    public a(String str, String str2) {
        this.f948a = str;
        this.f949b = str2;
        f947c.add(this);
    }

    @Override // C1.c
    public final String a() {
        return this.f948a;
    }

    public abstract boolean b();

    public boolean c() {
        HashSet hashSet = C0012a.f950a;
        String str = this.f949b;
        if (!hashSet.contains(str)) {
            String str2 = Build.TYPE;
            if ("eng".equals(str2) || "userdebug".equals(str2)) {
                if (hashSet.contains(str + ":dev")) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // C1.c
    public final boolean isSupported() {
        return b() || c();
    }
}
