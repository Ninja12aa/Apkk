package Y2;

import java.util.List;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public abstract class U {
    public static Object a(List list) {
        if (list.isEmpty()) {
            throw new NoSuchElementException();
        }
        return list.get(list.size() - 1);
    }
}
