package v6;

import java.util.Vector;

/* loaded from: classes.dex */
public abstract class a0 {
    protected static int a(Vector vector, int i10, int i11, d dVar) {
        Object elementAt = vector.elementAt(i11);
        int i12 = i10 - 1;
        int i13 = i11;
        while (true) {
            i12++;
            if (dVar.compare(elementAt, vector.elementAt(i12)) < 1 || i12 == i11) {
                do {
                    i13--;
                    if (dVar.compare(elementAt, vector.elementAt(i13)) > -1) {
                        break;
                    }
                } while (i13 != i10);
                if (i12 >= i13) {
                    d(vector, i12, i11);
                    return i12;
                }
                d(vector, i12, i13);
            }
        }
    }

    public static void b(Vector vector, int i10, int i11, d dVar) {
        if (i11 > i10) {
            int a10 = a(vector, i10, i11, dVar);
            b(vector, i10, a10 - 1, dVar);
            b(vector, a10 + 1, i11, dVar);
        }
    }

    public static void c(Vector vector, d dVar) {
        b(vector, 0, vector.size() - 1, dVar);
    }

    protected static void d(Vector vector, int i10, int i11) {
        Object elementAt = vector.elementAt(i10);
        vector.setElementAt(vector.elementAt(i11), i10);
        vector.setElementAt(elementAt, i11);
    }
}
