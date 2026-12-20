package e5;

import java.util.Collections;
import java.util.Set;
import java.util.TreeSet;

/* loaded from: classes.dex */
public class c {

    /* renamed from: c, reason: collision with root package name */
    public static final c f27324c = new c("Blank");

    /* renamed from: a, reason: collision with root package name */
    private final String f27325a;

    /* renamed from: b, reason: collision with root package name */
    private final Set f27326b;

    public c(String... strArr) {
        this.f27325a = strArr[0];
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        Collections.addAll(treeSet, strArr);
        this.f27326b = Collections.unmodifiableSet(treeSet);
    }

    public String a() {
        return this.f27325a;
    }

    public boolean b(a aVar) {
        return aVar != null && c(aVar.g());
    }

    public boolean c(String str) {
        return str != null && this.f27326b.contains(str);
    }

    public String toString() {
        return String.format("%s (%s)", this.f27325a, this.f27326b);
    }
}
