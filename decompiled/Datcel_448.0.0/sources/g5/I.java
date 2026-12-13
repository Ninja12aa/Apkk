package g5;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class I implements p5.a {

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f12152a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public int f12153b;

    public I(C0764g c0764g) {
        this.f12153b = 0;
        c0764g.getClass();
        d5.l lVar = new d5.l(c0764g);
        while (lVar.hasNext()) {
            this.f12152a.add(((o5.c) lVar.next()).f14664a);
        }
        this.f12153b = Math.max(1, this.f12152a.size());
        for (int i9 = 0; i9 < this.f12152a.size(); i9++) {
            this.f12153b = f((CharSequence) this.f12152a.get(i9)) + this.f12153b;
        }
        c();
    }

    public static int f(CharSequence charSequence) {
        int length = charSequence.length();
        int i9 = 0;
        int i10 = 0;
        while (i9 < length) {
            char charAt = charSequence.charAt(i9);
            if (charAt <= 127) {
                i10++;
            } else if (charAt <= 2047) {
                i10 += 2;
            } else if (Character.isHighSurrogate(charAt)) {
                i10 += 4;
                i9++;
            } else {
                i10 += 3;
            }
            i9++;
        }
        return i10;
    }

    @Override // p5.a
    public boolean a(byte[] bArr) {
        this.f12152a.add(bArr);
        this.f12153b += bArr.length;
        return true;
    }

    @Override // p5.a
    public p5.e b() {
        byte[] bArr = new byte[this.f12153b];
        int i9 = 0;
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f12152a;
            if (i9 >= arrayList.size()) {
                return new p5.e();
            }
            byte[] bArr2 = (byte[]) arrayList.get(i9);
            System.arraycopy(bArr2, 0, bArr, i10, bArr2.length);
            i10 += bArr2.length;
            i9++;
        }
    }

    public void c() {
        String str;
        if (this.f12153b > 768) {
            throw new b5.d(B2.v.m(new StringBuilder("Data has a key path longer than 768 bytes ("), this.f12153b, ")."));
        }
        ArrayList arrayList = this.f12152a;
        if (arrayList.size() > 32) {
            StringBuilder sb = new StringBuilder("Path specified exceeds the maximum depth that can be written (32) or object contains a cycle ");
            if (arrayList.size() != 0) {
                StringBuilder sb2 = new StringBuilder("in path '");
                StringBuilder sb3 = new StringBuilder();
                for (int i9 = 0; i9 < arrayList.size(); i9++) {
                    if (i9 > 0) {
                        sb3.append("/");
                    }
                    sb3.append((String) arrayList.get(i9));
                }
                sb2.append(sb3.toString());
                sb2.append("'");
                str = sb2.toString();
            } else {
                str = StringUtils.EMPTY;
            }
            sb.append(str);
            throw new b5.d(sb.toString());
        }
    }

    public void d() {
        ArrayList arrayList = this.f12152a;
        this.f12153b -= f((String) arrayList.remove(arrayList.size() - 1));
        if (arrayList.size() > 0) {
            this.f12153b--;
        }
    }

    public void e(String str) {
        ArrayList arrayList = this.f12152a;
        if (arrayList.size() > 0) {
            this.f12153b++;
        }
        arrayList.add(str);
        this.f12153b = f(str) + this.f12153b;
        c();
    }

    public void g(Object obj) {
        if (obj instanceof Map) {
            Map map = (Map) obj;
            for (String str : map.keySet()) {
                if (!str.startsWith(".")) {
                    e(str);
                    g(map.get(str));
                    d();
                }
            }
            return;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            for (int i9 = 0; i9 < list.size(); i9++) {
                e(Integer.toString(i9));
                g(list.get(i9));
                d();
            }
        }
    }
}
