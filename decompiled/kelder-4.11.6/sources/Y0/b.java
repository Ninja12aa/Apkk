package Y0;

import B.C0007b0;
import android.content.res.AssetManager;
import android.os.Build;
import io.flutter.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class b implements p5.c, p5.a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f4124a;

    /* renamed from: b, reason: collision with root package name */
    public String f4125b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f4126c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f4127d;

    /* renamed from: e, reason: collision with root package name */
    public final Serializable f4128e;

    /* renamed from: f, reason: collision with root package name */
    public Object f4129f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f4130g;

    /* renamed from: h, reason: collision with root package name */
    public Serializable f4131h;

    public b(C0007b0 composer, r5.b json, s5.k kVar, b[] bVarArr) {
        l.f(composer, "composer");
        l.f(json, "json");
        this.f4126c = composer;
        this.f4127d = json;
        this.f4128e = kVar;
        this.f4129f = bVarArr;
        this.f4130g = json.f11704a;
        int ordinal = kVar.ordinal();
        if (bVarArr != null) {
            b bVar = bVarArr[ordinal];
            if (bVar == null && bVar == this) {
                return;
            }
            bVarArr[ordinal] = this;
        }
    }

    @Override // p5.c
    public p5.a a(o5.d descriptor) {
        b bVar;
        l.f(descriptor, "descriptor");
        r5.b bVar2 = (r5.b) this.f4127d;
        s5.k g2 = s5.h.g(descriptor, bVar2);
        char c6 = g2.f11771S;
        C0007b0 c0007b0 = (C0007b0) this.f4126c;
        c0007b0.d(c6);
        c0007b0.f186b = true;
        String str = this.f4125b;
        if (str != null) {
            String str2 = (String) this.f4131h;
            if (str2 == null) {
                str2 = descriptor.b();
            }
            c0007b0.c();
            j(str);
            c0007b0.d(':');
            j(str2);
            this.f4125b = null;
            this.f4131h = null;
        }
        if (((s5.k) this.f4128e) == g2) {
            return this;
        }
        b[] bVarArr = (b[]) this.f4129f;
        return (bVarArr == null || (bVar = bVarArr[g2.ordinal()]) == null) ? new b(c0007b0, bVar2, g2, bVarArr) : bVar;
    }

    @Override // p5.a
    public void b(o5.d descriptor) {
        l.f(descriptor, "descriptor");
        s5.k kVar = (s5.k) this.f4128e;
        C0007b0 c0007b0 = (C0007b0) this.f4126c;
        c0007b0.getClass();
        c0007b0.f186b = false;
        c0007b0.d(kVar.f11772T);
    }

    @Override // p5.c
    public void c() {
        C0007b0 c0007b0 = (C0007b0) this.f4126c;
        c0007b0.getClass();
        l.f("null", "v");
        ((c4.a) c0007b0.f187c).h("null");
    }

    @Override // p5.c
    public void d(double d4) {
        boolean z2 = this.f4124a;
        C0007b0 c0007b0 = (C0007b0) this.f4126c;
        if (z2) {
            j(String.valueOf(d4));
        } else {
            ((c4.a) c0007b0.f187c).h(String.valueOf(d4));
        }
        ((S3.e) this.f4130g).getClass();
        if (Double.isInfinite(d4) || Double.isNaN(d4)) {
            throw new s5.d("Unexpected special floating-point value " + Double.valueOf(d4) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) s5.h.e(((c4.a) c0007b0.f187c).toString(), -1)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    @Override // p5.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void e(m5.a r5, java.lang.Object r6) {
        /*
            r4 = this;
            java.lang.String r0 = "serializer"
            kotlin.jvm.internal.l.f(r5, r0)
            java.lang.Object r0 = r4.f4127d
            r5.b r0 = (r5.b) r0
            S3.e r1 = r0.f11704a
            r1.getClass()
            java.lang.Object r1 = r1.f3056f
            r5.a r1 = (r5.a) r1
            int r1 = r1.ordinal()
            if (r1 == 0) goto L6c
            r2 = 1
            if (r1 == r2) goto L25
            r0 = 2
            if (r1 != r0) goto L1f
            goto L6c
        L1f:
            F4.f r5 = new F4.f
            r5.<init>()
            throw r5
        L25:
            o5.d r1 = r5.getDescriptor()
            Y2.f0 r1 = r1.c()
            o5.f r2 = o5.f.f11449b
            boolean r2 = kotlin.jvm.internal.l.a(r1, r2)
            if (r2 != 0) goto L3d
            o5.f r2 = o5.f.f11452e
            boolean r1 = kotlin.jvm.internal.l.a(r1, r2)
            if (r1 == 0) goto L6c
        L3d:
            o5.d r1 = r5.getDescriptor()
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.f(r1, r2)
            java.util.List r1 = r1.getAnnotations()
            java.util.Iterator r1 = r1.iterator()
        L4e:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L65
            java.lang.Object r2 = r1.next()
            java.lang.annotation.Annotation r2 = (java.lang.annotation.Annotation) r2
            boolean r3 = r2 instanceof r5.c
            if (r3 == 0) goto L4e
            r5.c r2 = (r5.c) r2
            java.lang.String r0 = r2.discriminator()
            goto L6d
        L65:
            S3.e r0 = r0.f11704a
            java.lang.Object r0 = r0.f3055e
            java.lang.String r0 = (java.lang.String) r0
            goto L6d
        L6c:
            r0 = 0
        L6d:
            if (r0 == 0) goto L7b
            o5.d r1 = r5.getDescriptor()
            java.lang.String r1 = r1.b()
            r4.f4125b = r0
            r4.f4131h = r1
        L7b:
            r5.serialize(r4, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y0.b.e(m5.a, java.lang.Object):void");
    }

    @Override // p5.a
    public void f(o5.d descriptor, int i5, m5.a serializer, Object obj) {
        l.f(descriptor, "descriptor");
        l.f(serializer, "serializer");
        if (obj != null || ((S3.e) this.f4130g).f3052b) {
            l.f(descriptor, "descriptor");
            l.f(serializer, "serializer");
            l(descriptor, i5);
            if (serializer.getDescriptor().g()) {
                e(serializer, obj);
            } else if (obj == null) {
                c();
            } else {
                e(serializer, obj);
            }
        }
    }

    @Override // p5.c
    public void g(boolean z2) {
        if (this.f4124a) {
            j(String.valueOf(z2));
        } else {
            ((c4.a) ((C0007b0) this.f4126c).f187c).h(String.valueOf(z2));
        }
    }

    @Override // p5.c
    public void h(int i5) {
        if (this.f4124a) {
            j(String.valueOf(i5));
        } else {
            ((c4.a) ((C0007b0) this.f4126c).f187c).h(String.valueOf(i5));
        }
    }

    @Override // p5.c
    public void i(long j) {
        if (this.f4124a) {
            j(String.valueOf(j));
        } else {
            ((c4.a) ((C0007b0) this.f4126c).f187c).h(String.valueOf(j));
        }
    }

    @Override // p5.c
    public void j(String value) {
        int i5;
        l.f(value, "value");
        C0007b0 c0007b0 = (C0007b0) this.f4126c;
        c0007b0.getClass();
        l.f(value, "value");
        c4.a aVar = (c4.a) c0007b0.f187c;
        aVar.b(aVar.f6550T, value.length() + 2);
        char[] cArr = (char[]) aVar.f6551U;
        int i6 = aVar.f6550T;
        int i7 = i6 + 1;
        cArr[i6] = '\"';
        int length = value.length();
        value.getChars(0, length, cArr, i7);
        int i8 = length + i7;
        int i9 = i7;
        while (i9 < i8) {
            char c6 = cArr[i9];
            byte[] bArr = s5.j.f11764b;
            if (c6 < bArr.length && bArr[c6] != 0) {
                int length2 = value.length();
                for (int i10 = i9 - i7; i10 < length2; i10++) {
                    aVar.b(i9, 2);
                    char charAt = value.charAt(i10);
                    byte[] bArr2 = s5.j.f11764b;
                    if (charAt < bArr2.length) {
                        byte b2 = bArr2[charAt];
                        if (b2 == 0) {
                            i5 = i9 + 1;
                            ((char[]) aVar.f6551U)[i9] = charAt;
                        } else {
                            if (b2 == 1) {
                                String str = s5.j.f11763a[charAt];
                                l.c(str);
                                aVar.b(i9, str.length());
                                str.getChars(0, str.length(), (char[]) aVar.f6551U, i9);
                                int length3 = str.length() + i9;
                                aVar.f6550T = length3;
                                i9 = length3;
                            } else {
                                char[] cArr2 = (char[]) aVar.f6551U;
                                cArr2[i9] = '\\';
                                cArr2[i9 + 1] = (char) b2;
                                i9 += 2;
                                aVar.f6550T = i9;
                            }
                        }
                    } else {
                        i5 = i9 + 1;
                        ((char[]) aVar.f6551U)[i9] = charAt;
                    }
                    i9 = i5;
                }
                aVar.b(i9, 1);
                ((char[]) aVar.f6551U)[i9] = '\"';
                aVar.f6550T = i9 + 1;
                return;
            }
            i9++;
        }
        cArr[i8] = '\"';
        aVar.f6550T = i8 + 1;
    }

    @Override // p5.a
    public boolean k(o5.d dVar) {
        ((S3.e) this.f4130g).getClass();
        return false;
    }

    public void l(o5.d descriptor, int i5) {
        l.f(descriptor, "descriptor");
        int ordinal = ((s5.k) this.f4128e).ordinal();
        boolean z2 = true;
        C0007b0 c0007b0 = (C0007b0) this.f4126c;
        if (ordinal == 1) {
            if (!c0007b0.f186b) {
                c0007b0.d(',');
            }
            c0007b0.c();
            return;
        }
        if (ordinal == 2) {
            if (c0007b0.f186b) {
                this.f4124a = true;
                c0007b0.c();
                return;
            }
            if (i5 % 2 == 0) {
                c0007b0.d(',');
                c0007b0.c();
            } else {
                c0007b0.d(':');
                c0007b0.e();
                z2 = false;
            }
            this.f4124a = z2;
            return;
        }
        if (ordinal == 3) {
            if (i5 == 0) {
                this.f4124a = true;
            }
            if (i5 == 1) {
                c0007b0.d(',');
                c0007b0.e();
                this.f4124a = false;
                return;
            }
            return;
        }
        if (!c0007b0.f186b) {
            c0007b0.d(',');
        }
        c0007b0.c();
        r5.b json = (r5.b) this.f4127d;
        l.f(json, "json");
        s5.h.f(descriptor, json);
        j(descriptor.e(i5));
        c0007b0.d(':');
        c0007b0.e();
    }

    public void m(o5.d descriptor, int i5, long j) {
        l.f(descriptor, "descriptor");
        l(descriptor, i5);
        i(j);
    }

    public void n(o5.d descriptor, int i5, m5.a serializer, Object obj) {
        l.f(descriptor, "descriptor");
        l.f(serializer, "serializer");
        l(descriptor, i5);
        e(serializer, obj);
    }

    public void o(o5.d descriptor, int i5, String value) {
        l.f(descriptor, "descriptor");
        l.f(value, "value");
        l(descriptor, i5);
        j(value);
    }

    public FileInputStream p(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e6) {
            String message = e6.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            ((d) this.f4127d).m();
            return null;
        }
    }

    public void q(int i5, Serializable serializable) {
        ((Executor) this.f4126c).execute(new a(this, i5, serializable, 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.io.Serializable] */
    public b(AssetManager assetManager, Executor executor, d dVar, String str, File file) {
        ?? r12;
        this.f4124a = false;
        this.f4126c = executor;
        this.f4127d = dVar;
        this.f4125b = str;
        this.f4130g = file;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 31) {
            r12 = e.f4144d;
        } else {
            switch (i5) {
                case 24:
                case 25:
                    r12 = e.f4148h;
                    break;
                case Build.API_LEVELS.API_26 /* 26 */:
                    r12 = e.f4147g;
                    break;
                case Build.API_LEVELS.API_27 /* 27 */:
                    r12 = e.f4146f;
                    break;
                case Build.API_LEVELS.API_28 /* 28 */:
                case Build.API_LEVELS.API_29 /* 29 */:
                case Build.API_LEVELS.API_30 /* 30 */:
                    r12 = e.f4145e;
                    break;
                default:
                    r12 = 0;
                    break;
            }
        }
        this.f4128e = r12;
    }
}
