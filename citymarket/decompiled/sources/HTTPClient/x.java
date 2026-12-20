package HTTPClient;

import com.google.api.client.http.HttpMethods;
import java.util.Enumeration;
import java.util.Hashtable;

/* loaded from: classes.dex */
class x {

    /* renamed from: g, reason: collision with root package name */
    private static final Object f285g = new Object();

    /* renamed from: e, reason: collision with root package name */
    private boolean f290e = false;

    /* renamed from: f, reason: collision with root package name */
    private Hashtable f291f = new Hashtable();

    /* renamed from: a, reason: collision with root package name */
    private int[] f286a = new int[10];

    /* renamed from: b, reason: collision with root package name */
    private String[] f287b = new String[10];

    /* renamed from: c, reason: collision with root package name */
    private int f288c = 0;

    /* renamed from: d, reason: collision with root package name */
    private int f289d = 0;

    private void b() {
        Hashtable hashtable;
        String str;
        Object obj;
        for (int i10 = 0; i10 < this.f289d; i10++) {
            Object obj2 = this.f291f.get(this.f287b[i10]);
            int i11 = this.f286a[i10];
            if (i11 == 0) {
                hashtable = this.f291f;
                str = this.f287b[i10];
            } else if (obj2 == null) {
                if (!d(i11)) {
                    hashtable = this.f291f;
                    str = this.f287b[i10];
                    obj = f285g;
                } else if (e(this.f286a[i10])) {
                    hashtable = this.f291f;
                    str = this.f287b[i10];
                    obj = Boolean.TRUE;
                } else {
                    hashtable = this.f291f;
                    str = this.f287b[i10];
                }
                hashtable.put(str, obj);
            } else {
                if (obj2 == f285g && d(i11)) {
                    hashtable = this.f291f;
                    str = this.f287b[i10];
                }
            }
            obj = Boolean.FALSE;
            hashtable.put(str, obj);
        }
        Enumeration keys = this.f291f.keys();
        while (keys.hasMoreElements()) {
            String str2 = (String) keys.nextElement();
            if (this.f291f.get(str2) == f285g) {
                this.f291f.put(str2, Boolean.TRUE);
            }
        }
    }

    private static boolean d(int i10) {
        return (i10 == 1 || i10 == 2 || i10 == 6 || i10 == 7 || i10 == 8 || i10 == 13 || i10 == 14) ? false : true;
    }

    private static boolean e(int i10) {
        switch (i10) {
            case 1:
            case 2:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 12:
            case 13:
            case 14:
                return true;
            case 3:
            case 9:
            case 10:
            default:
                return false;
        }
    }

    private static boolean f(int i10) {
        switch (i10) {
            case 1:
            case 2:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 11:
            case 12:
                return true;
            case 3:
            case 10:
            default:
                return false;
        }
    }

    public static boolean g(String str) {
        return f(h(str));
    }

    private static int h(String str) {
        if (str.equals(HttpMethods.GET)) {
            return 2;
        }
        if (str.equals(HttpMethods.POST)) {
            return 3;
        }
        if (str.equals(HttpMethods.HEAD)) {
            return 1;
        }
        if (str.equals(HttpMethods.PUT)) {
            return 4;
        }
        if (str.equals(HttpMethods.DELETE)) {
            return 5;
        }
        if (str.equals(HttpMethods.OPTIONS)) {
            return 6;
        }
        if (str.equals(HttpMethods.TRACE)) {
            return 7;
        }
        if (str.equals("PROPFIND")) {
            return 8;
        }
        if (str.equals("PROPPATCH")) {
            return 9;
        }
        if (str.equals("MKCOL")) {
            return 10;
        }
        if (str.equals("COPY")) {
            return 11;
        }
        if (str.equals("MOVE")) {
            return 12;
        }
        if (str.equals("LOCK")) {
            return 13;
        }
        return str.equals("UNLOCK") ? 14 : 0;
    }

    public void a(k0 k0Var) {
        int i10 = this.f288c;
        int[] iArr = this.f286a;
        if (i10 >= iArr.length) {
            this.f286a = b1.r(iArr, iArr.length + 10);
        }
        int[] iArr2 = this.f286a;
        int i11 = this.f288c;
        this.f288c = i11 + 1;
        iArr2[i11] = h(k0Var.getMethod());
        int i12 = this.f289d;
        String[] strArr = this.f287b;
        if (i12 >= strArr.length) {
            this.f287b = b1.v(strArr, strArr.length + 10);
        }
        String[] strArr2 = this.f287b;
        int i13 = this.f289d;
        this.f289d = i13 + 1;
        strArr2[i13] = k0Var.c();
    }

    public boolean c(k0 k0Var) {
        if (!this.f290e) {
            b();
        }
        return ((Boolean) this.f291f.get(k0Var.c())).booleanValue();
    }
}
