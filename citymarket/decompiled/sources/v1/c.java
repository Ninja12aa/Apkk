package v1;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import kb.f;
import kb.g;
import kb.h;
import kb.i;
import kb.t;

/* loaded from: classes.dex */
public abstract class c implements Closeable {

    /* renamed from: g, reason: collision with root package name */
    private static final String[] f34579g = new String[128];

    /* renamed from: a, reason: collision with root package name */
    int f34580a;

    /* renamed from: b, reason: collision with root package name */
    int[] f34581b = new int[32];

    /* renamed from: c, reason: collision with root package name */
    String[] f34582c = new String[32];

    /* renamed from: d, reason: collision with root package name */
    int[] f34583d = new int[32];

    /* renamed from: e, reason: collision with root package name */
    boolean f34584e;

    /* renamed from: f, reason: collision with root package name */
    boolean f34585f;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        final String[] f34586a;

        /* renamed from: b, reason: collision with root package name */
        final t f34587b;

        private a(String[] strArr, t tVar) {
            this.f34586a = strArr;
            this.f34587b = tVar;
        }

        public static a a(String... strArr) {
            try {
                i[] iVarArr = new i[strArr.length];
                f fVar = new f();
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    c.C(fVar, strArr[i10]);
                    fVar.readByte();
                    iVarArr[i10] = fVar.u();
                }
                return new a((String[]) strArr.clone(), t.v(iVarArr));
            } catch (IOException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    public enum b {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f34579g[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f34579g;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    c() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void C(g gVar, String str) {
        int i10;
        String str2;
        String[] strArr = f34579g;
        gVar.writeByte(34);
        int length = str.length();
        int i11 = 0;
        while (i10 < length) {
            char charAt = str.charAt(i10);
            if (charAt < 128) {
                str2 = strArr[charAt];
                i10 = str2 == null ? i10 + 1 : 0;
                if (i11 < i10) {
                    gVar.o0(str, i11, i10);
                }
                gVar.g0(str2);
                i11 = i10 + 1;
            } else {
                if (charAt == 8232) {
                    str2 = "\\u2028";
                } else if (charAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i11 < i10) {
                }
                gVar.g0(str2);
                i11 = i10 + 1;
            }
        }
        if (i11 < length) {
            gVar.o0(str, i11, length);
        }
        gVar.writeByte(34);
    }

    public static c n(h hVar) {
        return new e(hVar);
    }

    final v1.b F(String str) {
        throw new v1.b(str + " at path " + getPath());
    }

    public abstract void b();

    public abstract void c();

    public abstract void d();

    public abstract void e();

    public abstract boolean f();

    public abstract boolean g();

    public final String getPath() {
        return d.a(this.f34580a, this.f34581b, this.f34582c, this.f34583d);
    }

    public abstract double h();

    public abstract int i();

    public abstract String j();

    public abstract String k();

    public abstract b p();

    final void r(int i10) {
        int i11 = this.f34580a;
        int[] iArr = this.f34581b;
        if (i11 == iArr.length) {
            if (i11 == 256) {
                throw new v1.a("Nesting too deep at " + getPath());
            }
            this.f34581b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f34582c;
            this.f34582c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f34583d;
            this.f34583d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f34581b;
        int i12 = this.f34580a;
        this.f34580a = i12 + 1;
        iArr3[i12] = i10;
    }

    public abstract int u(a aVar);

    public abstract void v();

    public abstract void w();
}
