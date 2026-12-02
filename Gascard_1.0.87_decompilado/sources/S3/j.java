package S3;

import a4.C0673b;
import a4.C0675d;
import a4.EnumC0674c;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j extends D {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4056a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D f4057b;

    public /* synthetic */ j(D d6, int i6) {
        this.f4056a = i6;
        this.f4057b = d6;
    }

    @Override // S3.D
    public final Object a(C0673b c0673b) {
        switch (this.f4056a) {
            case 0:
                return new AtomicLong(((Number) this.f4057b.a(c0673b)).longValue());
            case 1:
                ArrayList arrayList = new ArrayList();
                c0673b.J();
                while (c0673b.hasNext()) {
                    arrayList.add(Long.valueOf(((Number) this.f4057b.a(c0673b)).longValue()));
                }
                c0673b.F();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i6 = 0; i6 < size; i6++) {
                    atomicLongArray.set(i6, ((Long) arrayList.get(i6)).longValue());
                }
                return atomicLongArray;
            default:
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                return this.f4057b.a(c0673b);
        }
    }

    @Override // S3.D
    public final void b(C0675d c0675d, Object obj) {
        switch (this.f4056a) {
            case 0:
                this.f4057b.b(c0675d, Long.valueOf(((AtomicLong) obj).get()));
                return;
            case 1:
                AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
                c0675d.J();
                int length = atomicLongArray.length();
                for (int i6 = 0; i6 < length; i6++) {
                    this.f4057b.b(c0675d, Long.valueOf(atomicLongArray.get(i6)));
                }
                c0675d.F();
                return;
            default:
                if (obj == null) {
                    c0675d.q();
                    return;
                } else {
                    this.f4057b.b(c0675d, obj);
                    return;
                }
        }
    }
}
