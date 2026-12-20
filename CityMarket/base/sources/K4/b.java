package K4;

import com.fasterxml.jackson.core.JsonFactory;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: CharsToNameCanonicalizer.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f4187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a[] f4188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4190d;

    /* JADX INFO: compiled from: CharsToNameCanonicalizer.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4191a;

        public a(String str, a aVar) {
            this.f4191a = aVar != null ? 1 + aVar.f4191a : 1;
        }
    }

    /* JADX INFO: renamed from: K4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CharsToNameCanonicalizer.java */
    public static final class C0053b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4192a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4193b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String[] f4194c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final a[] f4195d;

        public C0053b(int i10, int i11, String[] strArr, a[] aVarArr) {
            this.f4192a = i10;
            this.f4193b = i11;
            this.f4194c = strArr;
            this.f4195d = aVarArr;
        }

        public C0053b(b bVar) {
            this.f4192a = bVar.f4189c;
            this.f4193b = bVar.f4190d;
            this.f4194c = bVar.f4187a;
            this.f4195d = bVar.f4188b;
        }
    }

    private b(int i10) {
        this.f4190d = 0;
        new AtomicReference(new C0053b(0, 0, new String[64], new a[32]));
    }

    private b(b bVar, int i10, int i11, C0053b c0053b) {
        JsonFactory.Feature.CANONICALIZE_FIELD_NAMES.enabledIn(i10);
        String[] strArr = c0053b.f4194c;
        this.f4187a = strArr;
        this.f4188b = c0053b.f4195d;
        this.f4189c = c0053b.f4192a;
        this.f4190d = c0053b.f4193b;
        int length = strArr.length;
    }

    public static void a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        new b((((int) jCurrentTimeMillis) + ((int) (jCurrentTimeMillis >>> 32))) | 1);
    }
}
