package x5;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final c f12628a = new c(new byte[0], 0, 0, false);

    /* renamed from: b, reason: collision with root package name */
    public static final int f12629b;

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicReference[] f12630c;

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f12629b = highestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i5 = 0; i5 < highestOneBit; i5++) {
            atomicReferenceArr[i5] = new AtomicReference();
        }
        f12630c = atomicReferenceArr;
    }

    public static final void a(c segment) {
        l.f(segment, "segment");
        if (segment.f12626f != null || segment.f12627g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (segment.f12624d) {
            return;
        }
        AtomicReference atomicReference = f12630c[(int) (Thread.currentThread().getId() & (f12629b - 1))];
        c cVar = f12628a;
        c cVar2 = (c) atomicReference.getAndSet(cVar);
        if (cVar2 == cVar) {
            return;
        }
        int i5 = cVar2 != null ? cVar2.f12623c : 0;
        if (i5 >= 65536) {
            atomicReference.set(cVar2);
            return;
        }
        segment.f12626f = cVar2;
        segment.f12622b = 0;
        segment.f12623c = i5 + UserMetadata.MAX_INTERNAL_KEY_SIZE;
        atomicReference.set(segment);
    }

    public static final c b() {
        AtomicReference atomicReference = f12630c[(int) (Thread.currentThread().getId() & (f12629b - 1))];
        c cVar = f12628a;
        c cVar2 = (c) atomicReference.getAndSet(cVar);
        if (cVar2 == cVar) {
            return new c();
        }
        if (cVar2 == null) {
            atomicReference.set(null);
            return new c();
        }
        atomicReference.set(cVar2.f12626f);
        cVar2.f12626f = null;
        cVar2.f12623c = 0;
        return cVar2;
    }
}
