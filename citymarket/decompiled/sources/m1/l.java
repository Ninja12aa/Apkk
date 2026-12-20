package m1;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import r1.i;

/* loaded from: classes.dex */
public class l implements m, j {

    /* renamed from: d, reason: collision with root package name */
    private final String f30906d;

    /* renamed from: f, reason: collision with root package name */
    private final r1.i f30908f;

    /* renamed from: a, reason: collision with root package name */
    private final Path f30903a = new Path();

    /* renamed from: b, reason: collision with root package name */
    private final Path f30904b = new Path();

    /* renamed from: c, reason: collision with root package name */
    private final Path f30905c = new Path();

    /* renamed from: e, reason: collision with root package name */
    private final List f30907e = new ArrayList();

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f30909a;

        static {
            int[] iArr = new int[i.a.values().length];
            f30909a = iArr;
            try {
                iArr[i.a.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30909a[i.a.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30909a[i.a.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30909a[i.a.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f30909a[i.a.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public l(r1.i iVar) {
        this.f30906d = iVar.c();
        this.f30908f = iVar;
    }

    private void a() {
        for (int i10 = 0; i10 < this.f30907e.size(); i10++) {
            this.f30905c.addPath(((m) this.f30907e.get(i10)).getPath());
        }
    }

    private void e(Path.Op op) {
        this.f30904b.reset();
        this.f30903a.reset();
        for (int size = this.f30907e.size() - 1; size >= 1; size--) {
            m mVar = (m) this.f30907e.get(size);
            if (mVar instanceof d) {
                d dVar = (d) mVar;
                List k10 = dVar.k();
                for (int size2 = k10.size() - 1; size2 >= 0; size2--) {
                    Path path = ((m) k10.get(size2)).getPath();
                    path.transform(dVar.l());
                    this.f30904b.addPath(path);
                }
            } else {
                this.f30904b.addPath(mVar.getPath());
            }
        }
        m mVar2 = (m) this.f30907e.get(0);
        if (mVar2 instanceof d) {
            d dVar2 = (d) mVar2;
            List k11 = dVar2.k();
            for (int i10 = 0; i10 < k11.size(); i10++) {
                Path path2 = ((m) k11.get(i10)).getPath();
                path2.transform(dVar2.l());
                this.f30903a.addPath(path2);
            }
        } else {
            this.f30903a.set(mVar2.getPath());
        }
        this.f30905c.op(this.f30903a, this.f30904b, op);
    }

    @Override // m1.c
    public void b(List list, List list2) {
        for (int i10 = 0; i10 < this.f30907e.size(); i10++) {
            ((m) this.f30907e.get(i10)).b(list, list2);
        }
    }

    @Override // m1.j
    public void d(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            c cVar = (c) listIterator.previous();
            if (cVar instanceof m) {
                this.f30907e.add((m) cVar);
                listIterator.remove();
            }
        }
    }

    @Override // m1.m
    public Path getPath() {
        Path.Op op;
        this.f30905c.reset();
        if (this.f30908f.d()) {
            return this.f30905c;
        }
        int i10 = a.f30909a[this.f30908f.b().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                op = Path.Op.UNION;
            } else if (i10 == 3) {
                op = Path.Op.REVERSE_DIFFERENCE;
            } else if (i10 == 4) {
                op = Path.Op.INTERSECT;
            } else if (i10 == 5) {
                op = Path.Op.XOR;
            }
            e(op);
        } else {
            a();
        }
        return this.f30905c;
    }
}
