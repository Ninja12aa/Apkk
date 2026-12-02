package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.u0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0862u0 implements InterfaceC0868x0 {

    /* renamed from: b, reason: collision with root package name */
    public static final C0826c0 f6905b = new C0826c0(3);

    /* renamed from: a, reason: collision with root package name */
    public final Object f6906a;

    public C0862u0(InterfaceC0868x0... interfaceC0868x0Arr) {
        this.f6906a = interfaceC0868x0Arr;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0868x0
    public F0 a(Class cls) {
        for (int i6 = 0; i6 < 2; i6++) {
            InterfaceC0868x0 interfaceC0868x0 = ((InterfaceC0868x0[]) this.f6906a)[i6];
            if (interfaceC0868x0.b(cls)) {
                return interfaceC0868x0.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0868x0
    public boolean b(Class cls) {
        for (int i6 = 0; i6 < 2; i6++) {
            if (((InterfaceC0868x0[]) this.f6906a)[i6].b(cls)) {
                return true;
            }
        }
        return false;
    }

    public void c(T t6) {
        ArrayDeque arrayDeque = (ArrayDeque) this.f6906a;
        if (t6.j()) {
            int binarySearch = Arrays.binarySearch(I0.f6731a0, t6.g());
            if (binarySearch < 0) {
                binarySearch = (-(binarySearch + 1)) - 1;
            }
            int y2 = I0.y(binarySearch + 1);
            if (!arrayDeque.isEmpty() && ((T) arrayDeque.peek()).g() < y2) {
                int y6 = I0.y(binarySearch);
                T t7 = (T) arrayDeque.pop();
                while (!arrayDeque.isEmpty() && ((T) arrayDeque.peek()).g() < y6) {
                    t7 = new I0((T) arrayDeque.pop(), t7);
                }
                I0 i02 = new I0(t7, t6);
                while (!arrayDeque.isEmpty()) {
                    int binarySearch2 = Arrays.binarySearch(I0.f6731a0, i02.f6732M);
                    if (binarySearch2 < 0) {
                        binarySearch2 = (-(binarySearch2 + 1)) - 1;
                    }
                    if (((T) arrayDeque.peek()).g() >= I0.y(binarySearch2 + 1)) {
                        break;
                    } else {
                        i02 = new I0((T) arrayDeque.pop(), i02);
                    }
                }
                arrayDeque.push(i02);
                return;
            }
            arrayDeque.push(t6);
            return;
        }
        if (t6 instanceof I0) {
            I0 i03 = (I0) t6;
            c(i03.f6733Q);
            c(i03.f6734X);
            return;
        }
        throw new IllegalArgumentException("Has a new type of ByteString been created? Found ".concat(String.valueOf(t6.getClass())));
    }

    public void d(int i6, Object obj, J0 j02) {
        U u6 = (U) this.f6906a;
        u6.D(i6, 3);
        j02.i((J) obj, u6.f6779a);
        u6.D(i6, 4);
    }

    public void e(int i6, Object obj, J0 j02) {
        J j = (J) obj;
        U u6 = (U) this.f6906a;
        u6.F((i6 << 3) | 2);
        u6.F(j.b(j02));
        j02.i(j, u6.f6779a);
    }

    public C0862u0(int i6) {
        switch (i6) {
            case 3:
                this.f6906a = new ArrayDeque();
                return;
            default:
                D0 d02 = D0.f6711c;
                C0862u0 c0862u0 = new C0862u0(C0826c0.f6818b, f6905b);
                Charset charset = AbstractC0851o0.f6879a;
                this.f6906a = c0862u0;
                return;
        }
    }

    public C0862u0(U u6) {
        Charset charset = AbstractC0851o0.f6879a;
        this.f6906a = u6;
        u6.f6779a = this;
    }
}
