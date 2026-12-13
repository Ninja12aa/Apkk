package E4;

import Z6.h;
import android.content.Context;
import android.content.IntentFilter;
import android.view.MenuItem;
import b5.C0445b;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.HashMap;
import javax.crypto.AEADBadTagException;
import k.x;
import p.s;
import r2.AbstractC1198l;
import v6.k;
import x.C1432j;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public Object f2062a;

    /* renamed from: b, reason: collision with root package name */
    public Object f2063b;

    public g(h hVar, String str) {
        this.f2062a = hVar;
        this.f2063b = str;
    }

    public static byte[] l(byte[] bArr, ByteBuffer byteBuffer) {
        int length = bArr.length % 16 == 0 ? bArr.length : (bArr.length + 16) - (bArr.length % 16);
        int remaining = byteBuffer.remaining();
        int i9 = remaining % 16;
        int i10 = (i9 == 0 ? remaining : (remaining + 16) - i9) + length;
        ByteBuffer order = ByteBuffer.allocate(i10 + 16).order(ByteOrder.LITTLE_ENDIAN);
        order.put(bArr);
        order.position(length);
        order.put(byteBuffer);
        order.position(i10);
        order.putLong(bArr.length);
        order.putLong(remaining);
        return order.array();
    }

    public void d() {
        k kVar = (k) this.f2062a;
        if (kVar != null) {
            try {
                ((x) this.f2063b).f13656x.unregisterReceiver(kVar);
            } catch (IllegalArgumentException unused) {
            }
            this.f2062a = null;
        }
    }

    public abstract boolean e();

    public abstract IntentFilter g();

    public byte[] h(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) {
        if (byteBuffer.remaining() < 16) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        int position = byteBuffer.position();
        byte[] bArr3 = new byte[16];
        byteBuffer.position(byteBuffer.limit() - 16);
        byteBuffer.get(bArr3);
        byteBuffer.position(position);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        try {
            byte[] bArr4 = new byte[32];
            ((e) this.f2063b).a(bArr, 0).get(bArr4);
            if (!MessageDigest.isEqual(AbstractC1198l.d(bArr4, l(bArr2, byteBuffer)), bArr3)) {
                throw new GeneralSecurityException("invalid MAC");
            }
            byteBuffer.position(position);
            e eVar = (e) this.f2062a;
            eVar.getClass();
            ByteBuffer allocate = ByteBuffer.allocate(byteBuffer.remaining());
            eVar.k(bArr, allocate, byteBuffer);
            return allocate.array();
        } catch (GeneralSecurityException e9) {
            throw new AEADBadTagException(e9.toString());
        }
    }

    public void i(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (byteBuffer.remaining() < bArr2.length + 16) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        int position = byteBuffer.position();
        e eVar = (e) this.f2062a;
        eVar.getClass();
        if (byteBuffer.remaining() < bArr2.length) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        eVar.k(bArr, byteBuffer, ByteBuffer.wrap(bArr2));
        byteBuffer.position(position);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr3 == null) {
            bArr3 = new byte[0];
        }
        byte[] bArr4 = new byte[32];
        ((e) this.f2063b).a(bArr, 0).get(bArr4);
        byte[] d4 = AbstractC1198l.d(bArr4, l(bArr3, byteBuffer));
        byteBuffer.limit(byteBuffer.limit() + 16);
        byteBuffer.put(d4);
    }

    public abstract int j();

    public MenuItem k(MenuItem menuItem) {
        if (!(menuItem instanceof O.a)) {
            return menuItem;
        }
        O.a aVar = (O.a) menuItem;
        if (((C1432j) this.f2063b) == null) {
            this.f2063b = new C1432j(0);
        }
        MenuItem menuItem2 = (MenuItem) ((C1432j) this.f2063b).get(aVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        s sVar = new s((Context) this.f2062a, aVar);
        ((C1432j) this.f2063b).put(aVar, sVar);
        return sVar;
    }

    public abstract e m(byte[] bArr, int i9);

    public abstract void n();

    public abstract String o();

    public void p(String str, C0445b c0445b, String str2) {
        if (((String) this.f2063b).equals(str)) {
            P6.f fVar = new P6.f(c0445b);
            HashMap hashMap = new HashMap();
            hashMap.put("eventType", str);
            if (str2 != null) {
                hashMap.put("previousChildKey", str2);
            }
            HashMap hashMap2 = fVar.f5346a;
            HashMap hashMap3 = new HashMap();
            fVar.f5346a = hashMap3;
            hashMap3.putAll(hashMap2);
            fVar.f5346a.putAll(hashMap);
            ((h) this.f2062a).b(fVar.f5346a);
        }
    }

    public void q() {
        d();
        IntentFilter g2 = g();
        if (g2.countActions() == 0) {
            return;
        }
        if (((k) this.f2062a) == null) {
            this.f2062a = new k(this, 2);
        }
        ((x) this.f2063b).f13656x.registerReceiver((k) this.f2062a, g2);
    }

    public abstract boolean r(byte[] bArr);

    public g(Context context) {
        this.f2062a = context;
    }

    public g(Z5.a aVar) {
        this.f2062a = aVar;
        this.f2063b = new p2.b(aVar);
    }

    public g(x xVar) {
        this.f2063b = xVar;
    }
}
