package O6;

import android.util.Log;
import android.view.KeyEvent;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class A implements C {

    /* renamed from: a, reason: collision with root package name */
    public final Z6.f f5041a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f5042b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f5043c;

    /* renamed from: d, reason: collision with root package name */
    public final J2.D f5044d;

    public A(Z6.f fVar) {
        HashMap hashMap = new HashMap();
        this.f5043c = hashMap;
        this.f5044d = new J2.D();
        this.f5041a = fVar;
        E e9 = I.f5053a;
        H h9 = new H();
        h9.f5052a = false;
        H h10 = new H[]{h9}[0];
        h10.getClass();
        hashMap.put(4294967556L, h10);
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02ee  */
    @Override // O6.C
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F(KeyEvent keyEvent, D2.p pVar) {
        Long l;
        long j9;
        boolean z8;
        Long l8;
        String str;
        int i9;
        H h9;
        int i10;
        boolean[] zArr;
        long j10;
        int i11;
        Boolean[] boolArr;
        HashMap hashMap;
        boolean z9;
        int i12;
        long j11;
        boolean z10;
        int i13;
        HashMap hashMap2;
        HashMap hashMap3;
        long j12;
        boolean z11;
        int i14;
        A a2 = this;
        long j13 = 0;
        if (keyEvent.getScanCode() == 0 && keyEvent.getKeyCode() == 0) {
            j9 = 0;
        } else {
            long scanCode = keyEvent.getScanCode();
            if (scanCode == 0) {
                l = Long.valueOf((keyEvent.getKeyCode() & 4294967295L) | 73014444032L);
            } else {
                l = (Long) I.f5053a.get(Long.valueOf(scanCode));
                if (l == null) {
                    l = Long.valueOf((keyEvent.getScanCode() & 4294967295L) | 73014444032L);
                }
            }
            Long l9 = l;
            Long l10 = (Long) I.f5054b.get(Long.valueOf(keyEvent.getKeyCode()));
            if (l10 == null) {
                l10 = Long.valueOf((keyEvent.getKeyCode() & 4294967295L) | 73014444032L);
            }
            Long l11 = l10;
            ArrayList arrayList = new ArrayList();
            L0.w[] wVarArr = I.f5055c;
            int length = wVarArr.length;
            int i15 = 0;
            while (true) {
                HashMap hashMap4 = a2.f5042b;
                int i16 = 2;
                if (i15 >= length) {
                    j9 = j13;
                    HashMap hashMap5 = a2.f5043c;
                    for (H h10 : hashMap5.values()) {
                        int metaState = keyEvent.getMetaState();
                        h10.getClass();
                        boolean z12 = (metaState & 1048576) != 0;
                        if (4294967556L != l11.longValue() && h10.f5052a != z12) {
                            boolean containsKey = hashMap4.containsKey(458809L);
                            boolean z13 = !containsKey;
                            if (!containsKey) {
                                h10.f5052a = !h10.f5052a;
                            }
                            a2.b(z13, 4294967556L, 458809L, keyEvent.getEventTime());
                            if (containsKey) {
                                h10.f5052a = !h10.f5052a;
                            }
                            b(containsKey, 4294967556L, 458809L, keyEvent.getEventTime());
                        }
                        a2 = this;
                    }
                    int action = keyEvent.getAction();
                    if (action == 0) {
                        z8 = true;
                    } else if (action != 1) {
                        a2 = this;
                    } else {
                        z8 = false;
                    }
                    Long l12 = (Long) hashMap4.get(l9);
                    if (z8) {
                        if (l12 == null) {
                            i10 = 1;
                            a2 = this;
                        } else if (keyEvent.getRepeatCount() > 0) {
                            a2 = this;
                            i10 = 3;
                        } else {
                            a2 = this;
                            l8 = l9;
                            a2.b(false, l12, l8, keyEvent.getEventTime());
                            i10 = 1;
                            char charValue = a2.f5044d.a(keyEvent.getUnicodeChar()).charValue();
                            str = charValue == 0 ? StringUtils.EMPTY + charValue : null;
                            i9 = i10;
                        }
                        l8 = l9;
                        char charValue2 = a2.f5044d.a(keyEvent.getUnicodeChar()).charValue();
                        if (charValue2 == 0) {
                        }
                        str = charValue2 == 0 ? StringUtils.EMPTY + charValue2 : null;
                        i9 = i10;
                    } else {
                        a2 = this;
                        l8 = l9;
                        if (l12 != null) {
                            str = null;
                            i9 = 2;
                        }
                    }
                    if (i9 != 3) {
                        a2.c(l8, z8 ? l11 : null);
                    }
                    if (i9 == 1 && (h9 = (H) hashMap5.get(l11)) != null) {
                        h9.f5052a = !h9.f5052a;
                    }
                    x xVar = new x();
                    int source = keyEvent.getSource();
                    if (source == 513) {
                        xVar.f5179f = 2;
                    } else if (source == 1025) {
                        xVar.f5179f = 3;
                    } else if (source == 16777232) {
                        xVar.f5179f = 4;
                    } else if (source != 33554433) {
                        xVar.f5179f = 1;
                    } else {
                        xVar.f5179f = 5;
                    }
                    xVar.f5174a = keyEvent.getEventTime();
                    xVar.f5175b = i9;
                    xVar.f5177d = l11.longValue();
                    xVar.f5176c = l8.longValue();
                    xVar.f5180g = str;
                    xVar.f5178e = false;
                    a2.a(xVar, pVar);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    return;
                }
                L0.w wVar = wVarArr[i15];
                boolean z14 = (keyEvent.getMetaState() & wVar.f4273a) != 0;
                long longValue = l11.longValue();
                long longValue2 = l9.longValue();
                G[] gArr = (G[]) wVar.f4274b;
                boolean[] zArr2 = new boolean[2];
                Boolean[] boolArr2 = new Boolean[2];
                long j14 = j13;
                int i17 = 0;
                boolean z15 = false;
                while (i17 < i16) {
                    int i18 = i15;
                    G g2 = gArr[i17];
                    boolean containsKey2 = hashMap4.containsKey(Long.valueOf(g2.f5050a));
                    zArr2[i17] = containsKey2;
                    int i19 = i17;
                    if (g2.f5051b == longValue) {
                        boolean z16 = keyEvent.getRepeatCount() > 0;
                        int action2 = keyEvent.getAction();
                        if (action2 == 0) {
                            i12 = z16 ? 3 : 1;
                        } else {
                            if (action2 != 1) {
                                throw new AssertionError("Unexpected event type");
                            }
                            i12 = 2;
                        }
                        int d4 = B.j.d(i12);
                        if (d4 != 0) {
                            if (d4 == 1) {
                                zArr = zArr2;
                                hashMap3 = hashMap4;
                                j12 = longValue2;
                                z11 = false;
                                i14 = 2;
                                boolArr = boolArr2;
                                boolArr[i19] = Boolean.valueOf(zArr[i19]);
                            } else if (d4 != 2) {
                                zArr = zArr2;
                                hashMap3 = hashMap4;
                                i14 = 2;
                                j12 = longValue2;
                                z11 = false;
                                boolArr = boolArr2;
                            } else {
                                if (z14) {
                                    zArr = zArr2;
                                    hashMap2 = hashMap4;
                                    i13 = 2;
                                    j11 = longValue2;
                                    z10 = false;
                                    boolArr = boolArr2;
                                } else {
                                    z10 = false;
                                    zArr = zArr2;
                                    hashMap2 = hashMap4;
                                    i13 = 2;
                                    long j15 = longValue2;
                                    boolArr = boolArr2;
                                    j11 = j15;
                                    arrayList.add(new z(this, g2, j11, keyEvent, 1));
                                }
                                boolArr[i19] = Boolean.valueOf(zArr[i19]);
                            }
                            z9 = z15;
                            i11 = i14;
                            hashMap2 = hashMap3;
                            j10 = j12;
                            hashMap = hashMap2;
                        } else {
                            zArr = zArr2;
                            HashMap hashMap6 = hashMap4;
                            j11 = longValue2;
                            z10 = false;
                            i13 = 2;
                            boolArr = boolArr2;
                            boolArr[i19] = Boolean.FALSE;
                            hashMap2 = hashMap6;
                            if (!z14) {
                                i11 = 2;
                                j10 = j11;
                                arrayList.add(new z(this, g2, j11, keyEvent, 0));
                                z9 = true;
                                hashMap = hashMap2;
                            }
                        }
                        j10 = j11;
                        i11 = i13;
                        z9 = true;
                        hashMap = hashMap2;
                    } else {
                        zArr = zArr2;
                        j10 = longValue2;
                        i11 = 2;
                        boolArr = boolArr2;
                        hashMap = hashMap4;
                        z9 = z15 || containsKey2;
                    }
                    z15 = z9;
                    i17 = i19 + 1;
                    hashMap4 = hashMap;
                    i16 = i11;
                    boolArr2 = boolArr;
                    i15 = i18;
                    longValue2 = j10;
                    zArr2 = zArr;
                }
                boolean[] zArr3 = zArr2;
                int i20 = i15;
                int i21 = i16;
                Boolean[] boolArr3 = boolArr2;
                if (z14) {
                    for (int i22 = 0; i22 < i21; i22++) {
                        if (boolArr3[i22] == null) {
                            if (z15) {
                                boolArr3[i22] = Boolean.valueOf(zArr3[i22]);
                            } else {
                                boolArr3[i22] = Boolean.TRUE;
                                z15 = true;
                            }
                        }
                    }
                    if (!z15) {
                        boolArr3[0] = Boolean.TRUE;
                    }
                } else {
                    for (int i23 = 0; i23 < i21; i23++) {
                        if (boolArr3[i23] == null) {
                            boolArr3[i23] = Boolean.FALSE;
                        }
                    }
                }
                for (int i24 = 0; i24 < i21; i24++) {
                    if (zArr3[i24] != boolArr3[i24].booleanValue()) {
                        G g9 = gArr[i24];
                        b(boolArr3[i24].booleanValue(), Long.valueOf(g9.f5051b), Long.valueOf(g9.f5050a), keyEvent.getEventTime());
                    }
                }
                a2 = this;
                i15 = i20 + 1;
                j13 = j14;
            }
        }
        a2.b(true, Long.valueOf(j9), Long.valueOf(j9), 0L);
        pVar.h(true);
    }

    public final void a(x xVar, final D2.p pVar) {
        long j9;
        long j10;
        byte[] bArr = null;
        Z6.e eVar = pVar == null ? null : new Z6.e() { // from class: O6.y
            @Override // Z6.e
            public final void a(ByteBuffer byteBuffer) {
                Boolean bool = Boolean.FALSE;
                if (byteBuffer != null) {
                    byteBuffer.rewind();
                    if (byteBuffer.capacity() != 0) {
                        bool = Boolean.valueOf(byteBuffer.get() != 0);
                    }
                } else {
                    Log.w("KeyEmbedderResponder", "A null reply was received when sending a key event to the framework.");
                }
                D2.p.this.h(bool.booleanValue());
            }
        };
        try {
            String str = xVar.f5180g;
            if (str != null) {
                bArr = str.getBytes("UTF-8");
            }
            int length = bArr == null ? 0 : bArr.length;
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(length + 56);
            allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
            allocateDirect.putLong(length);
            allocateDirect.putLong(xVar.f5174a);
            int i9 = xVar.f5175b;
            if (i9 == 1) {
                j9 = 0;
            } else if (i9 == 2) {
                j9 = 1;
            } else {
                if (i9 != 3) {
                    throw null;
                }
                j9 = 2;
            }
            allocateDirect.putLong(j9);
            allocateDirect.putLong(xVar.f5176c);
            allocateDirect.putLong(xVar.f5177d);
            allocateDirect.putLong(xVar.f5178e ? 1L : 0L);
            int i10 = xVar.f5179f;
            if (i10 == 1) {
                j10 = 0;
            } else if (i10 == 2) {
                j10 = 1;
            } else if (i10 == 3) {
                j10 = 2;
            } else if (i10 == 4) {
                j10 = 3;
            } else {
                if (i10 != 5) {
                    throw null;
                }
                j10 = 4;
            }
            allocateDirect.putLong(j10);
            if (bArr != null) {
                allocateDirect.put(bArr);
            }
            this.f5041a.s("flutter/keydata", allocateDirect, eVar);
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError("UTF-8 not supported");
        }
    }

    public final void b(boolean z8, Long l, Long l8, long j9) {
        x xVar = new x();
        xVar.f5174a = j9;
        xVar.f5175b = z8 ? 1 : 2;
        xVar.f5177d = l.longValue();
        xVar.f5176c = l8.longValue();
        xVar.f5180g = null;
        xVar.f5178e = true;
        xVar.f5179f = 1;
        if (l8.longValue() != 0 && l.longValue() != 0) {
            if (!z8) {
                l = null;
            }
            c(l8, l);
        }
        a(xVar, null);
    }

    public final void c(Long l, Long l8) {
        HashMap hashMap = this.f5042b;
        if (l8 != null) {
            if (((Long) hashMap.put(l, l8)) != null) {
                throw new AssertionError("The key was not empty");
            }
        } else if (((Long) hashMap.remove(l)) == null) {
            throw new AssertionError("The key was empty");
        }
    }
}
