package V4;

import android.util.Log;
import android.view.KeyEvent;
import g5.InterfaceC1011e;
import g5.InterfaceC1012f;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class C implements E {

    /* renamed from: H, reason: collision with root package name */
    public final InterfaceC1012f f4670H;

    /* renamed from: L, reason: collision with root package name */
    public final HashMap f4671L = new HashMap();

    /* renamed from: M, reason: collision with root package name */
    public final HashMap f4672M;

    /* renamed from: Q, reason: collision with root package name */
    public final G2.l f4673Q;

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, V4.H] */
    public C(InterfaceC1012f interfaceC1012f) {
        HashMap hashMap = new HashMap();
        this.f4672M = hashMap;
        this.f4673Q = new G2.l();
        this.f4670H = interfaceC1012f;
        P.n nVar = I.f4681a;
        ?? obj = new Object();
        obj.f4680a = false;
        H h6 = new H[]{obj}[0];
        h6.getClass();
        hashMap.put(4294967556L, h6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0375 A[LOOP:6: B:171:0x036f->B:173:0x0375, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0319  */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, V4.y] */
    @Override // V4.E
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(final KeyEvent keyEvent, R4.s sVar) {
        Long l4;
        Long l6;
        boolean z3;
        Long l7;
        x xVar;
        C c6;
        String str;
        C c7;
        Long l8;
        int source;
        Iterator it;
        x xVar2;
        C c8;
        char charValue;
        C c9;
        boolean z4;
        boolean z6;
        boolean z7;
        final long j;
        int i6;
        Long l9;
        int i7;
        HashMap hashMap;
        boolean z8;
        boolean z9;
        int[] iArr;
        x xVar3;
        HashMap hashMap2;
        C c10 = this;
        Long l10 = 0L;
        if (keyEvent.getScanCode() == 0 && keyEvent.getKeyCode() == 0) {
            l6 = l10;
            c9 = c10;
        } else {
            long scanCode = keyEvent.getScanCode();
            if (scanCode == 0) {
                l4 = Long.valueOf((keyEvent.getKeyCode() & 4294967295L) | 73014444032L);
            } else {
                l4 = (Long) I.f4681a.get(Long.valueOf(scanCode));
                if (l4 == null) {
                    l4 = Long.valueOf((keyEvent.getScanCode() & 4294967295L) | 73014444032L);
                }
            }
            Long l11 = l4;
            Long l12 = (Long) I.f4682b.get(Long.valueOf(keyEvent.getKeyCode()));
            if (l12 == null) {
                l12 = Long.valueOf((keyEvent.getKeyCode() & 4294967295L) | 73014444032L);
            }
            Long l13 = l12;
            ArrayList arrayList = new ArrayList();
            D3.b[] bVarArr = I.f4683c;
            int length = bVarArr.length;
            int i8 = 0;
            C c11 = c10;
            while (true) {
                HashMap hashMap3 = c11.f4671L;
                if (i8 < length) {
                    D3.b bVar = bVarArr[i8];
                    if ((keyEvent.getMetaState() & bVar.f747a) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    long longValue = l13.longValue();
                    long longValue2 = l11.longValue();
                    G[] gArr = (G[]) bVar.f748b;
                    int i9 = 2;
                    boolean[] zArr = new boolean[2];
                    Boolean[] boolArr = new Boolean[2];
                    int i10 = 0;
                    boolean z10 = false;
                    while (i10 < i9) {
                        final G g6 = gArr[i10];
                        Long l14 = l13;
                        boolean containsKey = hashMap3.containsKey(Long.valueOf(g6.f4678a));
                        zArr[i10] = containsKey;
                        int i11 = i8;
                        if (g6.f4679b == longValue) {
                            int[] iArr2 = B.f4669a;
                            if (keyEvent.getRepeatCount() > 0) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            int action = keyEvent.getAction();
                            if (action != 0) {
                                iArr = iArr2;
                                if (action == 1) {
                                    xVar3 = x.kUp;
                                } else {
                                    throw new AssertionError("Unexpected event type");
                                }
                            } else {
                                iArr = iArr2;
                                if (z9) {
                                    xVar3 = x.kRepeat;
                                } else {
                                    xVar3 = x.kDown;
                                }
                            }
                            int i12 = iArr[xVar3.ordinal()];
                            if (i12 != 1) {
                                if (i12 != 2) {
                                    if (i12 != 3) {
                                        hashMap2 = hashMap3;
                                        j = longValue2;
                                        i6 = i10;
                                        l9 = l10;
                                        i7 = 2;
                                    } else {
                                        if (!z6) {
                                            int i13 = i10;
                                            final int i14 = 1;
                                            l9 = l10;
                                            i6 = i13;
                                            i7 = 2;
                                            hashMap2 = hashMap3;
                                            j = longValue2;
                                            arrayList.add(new Runnable(this) { // from class: V4.A

                                                /* renamed from: L, reason: collision with root package name */
                                                public final /* synthetic */ C f4665L;

                                                {
                                                    this.f4665L = this;
                                                }

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    switch (i14) {
                                                        case 0:
                                                            C c12 = this.f4665L;
                                                            c12.getClass();
                                                            c12.b(false, Long.valueOf(g6.f4679b), Long.valueOf(j), keyEvent.getEventTime());
                                                            return;
                                                        default:
                                                            C c13 = this.f4665L;
                                                            c13.getClass();
                                                            c13.b(false, Long.valueOf(g6.f4679b), Long.valueOf(j), keyEvent.getEventTime());
                                                            return;
                                                    }
                                                }
                                            });
                                        } else {
                                            hashMap2 = hashMap3;
                                            j = longValue2;
                                            i6 = i10;
                                            l9 = l10;
                                            i7 = 2;
                                        }
                                        boolArr[i6] = Boolean.valueOf(zArr[i6]);
                                    }
                                } else {
                                    hashMap2 = hashMap3;
                                    j = longValue2;
                                    i6 = i10;
                                    l9 = l10;
                                    i7 = 2;
                                    boolArr[i6] = Boolean.valueOf(zArr[i6]);
                                }
                                hashMap = hashMap2;
                            } else {
                                hashMap2 = hashMap3;
                                j = longValue2;
                                i6 = i10;
                                l9 = l10;
                                i7 = 2;
                                boolArr[i6] = Boolean.FALSE;
                                if (!z6) {
                                    final int i15 = 0;
                                    arrayList.add(new Runnable(this) { // from class: V4.A

                                        /* renamed from: L, reason: collision with root package name */
                                        public final /* synthetic */ C f4665L;

                                        {
                                            this.f4665L = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            switch (i15) {
                                                case 0:
                                                    C c12 = this.f4665L;
                                                    c12.getClass();
                                                    c12.b(false, Long.valueOf(g6.f4679b), Long.valueOf(j), keyEvent.getEventTime());
                                                    return;
                                                default:
                                                    C c13 = this.f4665L;
                                                    c13.getClass();
                                                    c13.b(false, Long.valueOf(g6.f4679b), Long.valueOf(j), keyEvent.getEventTime());
                                                    return;
                                            }
                                        }
                                    });
                                }
                            }
                            z10 = true;
                            hashMap = hashMap2;
                        } else {
                            j = longValue2;
                            i6 = i10;
                            l9 = l10;
                            i7 = 2;
                            hashMap = hashMap3;
                            if (!z10 && !containsKey) {
                                z8 = false;
                            } else {
                                z8 = true;
                            }
                            z10 = z8;
                        }
                        longValue2 = j;
                        hashMap3 = hashMap;
                        i9 = i7;
                        i8 = i11;
                        l13 = l14;
                        l10 = l9;
                        i10 = i6 + 1;
                    }
                    Long l15 = l10;
                    Long l16 = l13;
                    int i16 = i8;
                    int i17 = i9;
                    if (keyEvent.getDeviceId() == -1) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (z6) {
                        for (int i18 = 0; i18 < i17; i18++) {
                            if (boolArr[i18] == null) {
                                if (!z10 && !z7) {
                                    boolArr[i18] = Boolean.TRUE;
                                    z10 = true;
                                } else {
                                    boolArr[i18] = Boolean.valueOf(zArr[i18]);
                                }
                            }
                        }
                        if (!z10 && !z7) {
                            boolArr[0] = Boolean.TRUE;
                        }
                    } else {
                        for (int i19 = 0; i19 < i17; i19++) {
                            if (boolArr[i19] == null) {
                                boolArr[i19] = Boolean.FALSE;
                            }
                        }
                    }
                    for (int i20 = 0; i20 < i17; i20++) {
                        if (zArr[i20] != boolArr[i20].booleanValue()) {
                            G g7 = gArr[i20];
                            b(boolArr[i20].booleanValue(), Long.valueOf(g7.f4679b), Long.valueOf(g7.f4678a), keyEvent.getEventTime());
                        }
                    }
                    c11 = this;
                    i8 = i16 + 1;
                    l13 = l16;
                    l10 = l15;
                } else {
                    l6 = l10;
                    Long l17 = l13;
                    HashMap hashMap4 = c11.f4672M;
                    C c12 = c11;
                    for (H h6 : hashMap4.values()) {
                        int metaState = keyEvent.getMetaState();
                        h6.getClass();
                        if ((metaState & 1048576) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (4294967556L != l17.longValue() && h6.f4680a != z4) {
                            boolean containsKey2 = hashMap3.containsKey(458809L);
                            boolean z11 = !containsKey2;
                            if (!containsKey2) {
                                h6.f4680a = !h6.f4680a;
                            }
                            c12.b(z11, 4294967556L, 458809L, keyEvent.getEventTime());
                            if (containsKey2) {
                                h6.f4680a = !h6.f4680a;
                            }
                            b(containsKey2, 4294967556L, 458809L, keyEvent.getEventTime());
                        }
                        c12 = this;
                    }
                    int action2 = keyEvent.getAction();
                    if (action2 != 0) {
                        if (action2 != 1) {
                            c9 = this;
                        } else {
                            z3 = false;
                        }
                    } else {
                        z3 = true;
                    }
                    Long l18 = (Long) hashMap3.get(l11);
                    Long l19 = null;
                    if (z3) {
                        if (l18 == null) {
                            xVar2 = x.kDown;
                        } else if (keyEvent.getRepeatCount() > 0) {
                            xVar2 = x.kRepeat;
                        } else {
                            C c13 = this;
                            l7 = l11;
                            c13.b(false, l18, l7, keyEvent.getEventTime());
                            xVar = x.kDown;
                            c8 = c13;
                            charValue = c8.f4673Q.b(keyEvent.getUnicodeChar()).charValue();
                            c6 = c8;
                            if (charValue != 0) {
                                str = "" + charValue;
                                c7 = c8;
                                if (xVar != x.kRepeat) {
                                    if (z3) {
                                        l19 = l17;
                                    }
                                    c7.c(l7, l19);
                                }
                                if (xVar != x.kDown) {
                                    l8 = l17;
                                    H h7 = (H) hashMap4.get(l8);
                                    if (h7 != null) {
                                        h7.f4680a = !h7.f4680a;
                                    }
                                } else {
                                    l8 = l17;
                                }
                                ?? obj = new Object();
                                source = keyEvent.getSource();
                                if (source == 513) {
                                    if (source != 1025) {
                                        if (source != 16777232) {
                                            if (source != 33554433) {
                                                obj.f4780f = w.kKeyboard;
                                            } else {
                                                obj.f4780f = w.kHdmi;
                                            }
                                        } else {
                                            obj.f4780f = w.kJoystick;
                                        }
                                    } else {
                                        obj.f4780f = w.kGamepad;
                                    }
                                } else {
                                    obj.f4780f = w.kDirectionalPad;
                                }
                                obj.f4775a = keyEvent.getEventTime();
                                obj.f4776b = xVar;
                                obj.f4778d = l8.longValue();
                                obj.f4777c = l7.longValue();
                                obj.f4781g = str;
                                obj.f4779e = false;
                                c7.a(obj, sVar);
                                it = arrayList.iterator();
                                while (it.hasNext()) {
                                    ((Runnable) it.next()).run();
                                }
                                return;
                            }
                        }
                        xVar = xVar2;
                        l7 = l11;
                        c8 = this;
                        charValue = c8.f4673Q.b(keyEvent.getUnicodeChar()).charValue();
                        c6 = c8;
                        if (charValue != 0) {
                        }
                    } else {
                        C c14 = this;
                        l7 = l11;
                        c9 = c14;
                        if (l18 != null) {
                            xVar = x.kUp;
                            c6 = c14;
                        }
                    }
                    str = null;
                    c7 = c6;
                    if (xVar != x.kRepeat) {
                    }
                    if (xVar != x.kDown) {
                    }
                    ?? obj2 = new Object();
                    source = keyEvent.getSource();
                    if (source == 513) {
                    }
                    obj2.f4775a = keyEvent.getEventTime();
                    obj2.f4776b = xVar;
                    obj2.f4778d = l8.longValue();
                    obj2.f4777c = l7.longValue();
                    obj2.f4781g = str;
                    obj2.f4779e = false;
                    c7.a(obj2, sVar);
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                    }
                    return;
                }
            }
        }
        c9.b(true, l6, l6, 0L);
        sVar.d(true);
    }

    public final void a(y yVar, final R4.s sVar) {
        InterfaceC1011e interfaceC1011e;
        int length;
        long j;
        byte[] bArr = null;
        if (sVar == null) {
            interfaceC1011e = null;
        } else {
            interfaceC1011e = new InterfaceC1011e() { // from class: V4.z
                @Override // g5.InterfaceC1011e
                public final void a(ByteBuffer byteBuffer) {
                    boolean z3;
                    Boolean bool = Boolean.FALSE;
                    if (byteBuffer != null) {
                        byteBuffer.rewind();
                        if (byteBuffer.capacity() != 0) {
                            if (byteBuffer.get() != 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            bool = Boolean.valueOf(z3);
                        }
                    } else {
                        Log.w("KeyEmbedderResponder", "A null reply was received when sending a key event to the framework.");
                    }
                    R4.s.this.d(bool.booleanValue());
                }
            };
        }
        try {
            String str = yVar.f4781g;
            if (str != null) {
                bArr = str.getBytes("UTF-8");
            }
            if (bArr == null) {
                length = 0;
            } else {
                length = bArr.length;
            }
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(length + 56);
            allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
            allocateDirect.putLong(length);
            allocateDirect.putLong(yVar.f4775a);
            allocateDirect.putLong(yVar.f4776b.a());
            allocateDirect.putLong(yVar.f4777c);
            allocateDirect.putLong(yVar.f4778d);
            if (yVar.f4779e) {
                j = 1;
            } else {
                j = 0;
            }
            allocateDirect.putLong(j);
            allocateDirect.putLong(yVar.f4780f.a());
            if (bArr != null) {
                allocateDirect.put(bArr);
            }
            this.f4670H.j("flutter/keydata", allocateDirect, interfaceC1011e);
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError("UTF-8 not supported");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, V4.y] */
    public final void b(boolean z3, Long l4, Long l6, long j) {
        x xVar;
        ?? obj = new Object();
        obj.f4775a = j;
        if (z3) {
            xVar = x.kDown;
        } else {
            xVar = x.kUp;
        }
        obj.f4776b = xVar;
        obj.f4778d = l4.longValue();
        obj.f4777c = l6.longValue();
        obj.f4781g = null;
        obj.f4779e = true;
        obj.f4780f = w.kKeyboard;
        if (l6.longValue() != 0 && l4.longValue() != 0) {
            if (!z3) {
                l4 = null;
            }
            c(l6, l4);
        }
        a(obj, null);
    }

    public final void c(Long l4, Long l6) {
        HashMap hashMap = this.f4671L;
        if (l6 != null) {
            if (((Long) hashMap.put(l4, l6)) != null) {
                throw new AssertionError("The key was not empty");
            }
        } else if (((Long) hashMap.remove(l4)) != null) {
        } else {
            throw new AssertionError("The key was empty");
        }
    }
}
