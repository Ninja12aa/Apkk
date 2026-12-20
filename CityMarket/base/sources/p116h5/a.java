package p116h5;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.google.android.datatransport.Priority;
import java.util.HashMap;

/* JADX INFO: compiled from: PriorityMapping.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseArray<Priority> f28652a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap<Priority, Integer> f28653b;

    static {
        HashMap<Priority, Integer> map = new HashMap<>();
        f28653b = map;
        map.put(Priority.DEFAULT, 0);
        map.put(Priority.VERY_LOW, 1);
        map.put(Priority.HIGHEST, 2);
        for (Priority priority : map.keySet()) {
            f28652a.append(f28653b.get(priority).intValue(), priority);
        }
    }

    public static int a(@NonNull Priority priority) {
        Integer num = f28653b.get(priority);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + priority);
    }

    @NonNull
    public static Priority b(int i10) {
        Priority priority = f28652a.get(i10);
        if (priority != null) {
            return priority;
        }
        throw new IllegalArgumentException(Dc.a.k(i10, "Unknown Priority for value "));
    }
}
