package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* renamed from: com.google.android.gms.internal.measurement.w5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0988w5 {

    /* renamed from: a, reason: collision with root package name */
    public static final P2 f7646a;

    static {
        X0 x02;
        ((C0852i) AbstractC0802d.f7285a).getClass();
        AtomicReference atomicReference = C0892m.f7440f;
        String str = "Phlogger";
        if (atomicReference.get() != null) {
            C0911o c0911o = (C0911o) atomicReference.get();
            c0911o.getClass();
            x02 = new C0929q("Phlogger", c0911o.f7467a, c0911o.f7468b, c0911o.f7469c);
        } else {
            int i5 = 7;
            while (true) {
                if (i5 >= 0) {
                    char charAt = "Phlogger".charAt(i5);
                    if (charAt != '$') {
                        if (charAt == '.') {
                            break;
                        } else {
                            i5--;
                        }
                    } else {
                        str = "Phlogger".replace('$', '.');
                        break;
                    }
                } else {
                    break;
                }
            }
            C0892m c0892m = new C0892m(str);
            if (C0892m.f7437c || C0892m.f7438d) {
                c0892m.f7443b = new C0920p(str);
            } else if (C0892m.f7439e) {
                C0911o c0911o2 = C0929q.f7503h;
                c0911o2.getClass();
                c0892m.f7443b = new C0929q(str, Level.OFF, c0911o2.f7468b, c0911o2.f7469c);
            } else {
                c0892m.f7443b = null;
            }
            ConcurrentLinkedQueue concurrentLinkedQueue = AbstractC0872k.f7404a;
            concurrentLinkedQueue.offer(c0892m);
            x02 = c0892m;
            if (atomicReference.get() != null) {
                while (true) {
                    C0892m c0892m2 = (C0892m) concurrentLinkedQueue.poll();
                    if (c0892m2 == null) {
                        break;
                    }
                    C0911o c0911o3 = (C0911o) atomicReference.get();
                    String str2 = (String) c0892m2.f7183a;
                    c0911o3.getClass();
                    c0892m2.f7443b = new C0929q(str2, c0911o3.f7467a, c0911o3.f7468b, c0911o3.f7469c);
                }
                C0892m.m();
                x02 = c0892m;
            }
        }
        f7646a = new P2(2, x02);
    }
}
