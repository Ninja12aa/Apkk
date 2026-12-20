package c9;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;

/* loaded from: classes3.dex */
public final class p {

    /* renamed from: c, reason: collision with root package name */
    private static final List f5834c = b();

    /* renamed from: d, reason: collision with root package name */
    public static final p f5835d = a.OK.a();

    /* renamed from: e, reason: collision with root package name */
    public static final p f5836e = a.CANCELLED.a();

    /* renamed from: f, reason: collision with root package name */
    public static final p f5837f = a.UNKNOWN.a();

    /* renamed from: g, reason: collision with root package name */
    public static final p f5838g = a.INVALID_ARGUMENT.a();

    /* renamed from: h, reason: collision with root package name */
    public static final p f5839h = a.DEADLINE_EXCEEDED.a();

    /* renamed from: i, reason: collision with root package name */
    public static final p f5840i = a.NOT_FOUND.a();

    /* renamed from: j, reason: collision with root package name */
    public static final p f5841j = a.ALREADY_EXISTS.a();

    /* renamed from: k, reason: collision with root package name */
    public static final p f5842k = a.PERMISSION_DENIED.a();

    /* renamed from: l, reason: collision with root package name */
    public static final p f5843l = a.UNAUTHENTICATED.a();

    /* renamed from: m, reason: collision with root package name */
    public static final p f5844m = a.RESOURCE_EXHAUSTED.a();

    /* renamed from: n, reason: collision with root package name */
    public static final p f5845n = a.FAILED_PRECONDITION.a();

    /* renamed from: o, reason: collision with root package name */
    public static final p f5846o = a.ABORTED.a();

    /* renamed from: p, reason: collision with root package name */
    public static final p f5847p = a.OUT_OF_RANGE.a();

    /* renamed from: q, reason: collision with root package name */
    public static final p f5848q = a.UNIMPLEMENTED.a();

    /* renamed from: r, reason: collision with root package name */
    public static final p f5849r = a.INTERNAL.a();

    /* renamed from: s, reason: collision with root package name */
    public static final p f5850s = a.UNAVAILABLE.a();

    /* renamed from: t, reason: collision with root package name */
    public static final p f5851t = a.DATA_LOSS.a();

    /* renamed from: a, reason: collision with root package name */
    private final a f5852a;

    /* renamed from: b, reason: collision with root package name */
    private final String f5853b;

    public enum a {
        OK(0),
        CANCELLED(1),
        UNKNOWN(2),
        INVALID_ARGUMENT(3),
        DEADLINE_EXCEEDED(4),
        NOT_FOUND(5),
        ALREADY_EXISTS(6),
        PERMISSION_DENIED(7),
        RESOURCE_EXHAUSTED(8),
        FAILED_PRECONDITION(9),
        ABORTED(10),
        OUT_OF_RANGE(11),
        UNIMPLEMENTED(12),
        INTERNAL(13),
        UNAVAILABLE(14),
        DATA_LOSS(15),
        UNAUTHENTICATED(16);


        /* renamed from: a, reason: collision with root package name */
        private final int f5872a;

        a(int i10) {
            this.f5872a = i10;
        }

        public p a() {
            return (p) p.f5834c.get(this.f5872a);
        }

        public int b() {
            return this.f5872a;
        }
    }

    private p(a aVar, String str) {
        this.f5852a = (a) b9.b.b(aVar, "canonicalCode");
        this.f5853b = str;
    }

    private static List b() {
        TreeMap treeMap = new TreeMap();
        for (a aVar : a.values()) {
            p pVar = (p) treeMap.put(Integer.valueOf(aVar.b()), new p(aVar, null));
            if (pVar != null) {
                throw new IllegalStateException("Code value duplication between " + pVar.c().name() + " & " + aVar.name());
            }
        }
        return Collections.unmodifiableList(new ArrayList(treeMap.values()));
    }

    public a c() {
        return this.f5852a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f5852a == pVar.f5852a && b9.b.d(this.f5853b, pVar.f5853b);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5852a, this.f5853b});
    }

    public String toString() {
        return "Status{canonicalCode=" + this.f5852a + ", description=" + this.f5853b + "}";
    }
}
