package io.opencensus.trace;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;
import p246p8.a;

/* JADX INFO: loaded from: classes3.dex */
public final class Status {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List<Status> f29181c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CanonicalCode f29182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29183b;

    public enum CanonicalCode {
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

        private final int value;

        CanonicalCode(int i10) {
            this.value = i10;
        }

        public Status toStatus() {
            return Status.f29181c.get(this.value);
        }

        public int value() {
            return this.value;
        }
    }

    static {
        TreeMap treeMap = new TreeMap();
        for (CanonicalCode canonicalCode : CanonicalCode.values()) {
            Status status = (Status) treeMap.put(Integer.valueOf(canonicalCode.value()), new Status(canonicalCode, null));
            if (status != null) {
                throw new IllegalStateException("Code value duplication between " + status.f29182a.name() + " & " + canonicalCode.name());
            }
        }
        f29181c = Collections.unmodifiableList(new ArrayList(treeMap.values()));
        CanonicalCode.OK.toStatus();
        CanonicalCode.CANCELLED.toStatus();
        CanonicalCode.UNKNOWN.toStatus();
        CanonicalCode.INVALID_ARGUMENT.toStatus();
        CanonicalCode.DEADLINE_EXCEEDED.toStatus();
        CanonicalCode.NOT_FOUND.toStatus();
        CanonicalCode.ALREADY_EXISTS.toStatus();
        CanonicalCode.PERMISSION_DENIED.toStatus();
        CanonicalCode.UNAUTHENTICATED.toStatus();
        CanonicalCode.RESOURCE_EXHAUSTED.toStatus();
        CanonicalCode.FAILED_PRECONDITION.toStatus();
        CanonicalCode.ABORTED.toStatus();
        CanonicalCode.OUT_OF_RANGE.toStatus();
        CanonicalCode.UNIMPLEMENTED.toStatus();
        CanonicalCode.INTERNAL.toStatus();
        CanonicalCode.UNAVAILABLE.toStatus();
        CanonicalCode.DATA_LOSS.toStatus();
    }

    private Status(CanonicalCode canonicalCode, String str) {
        if (canonicalCode == null) {
            throw new NullPointerException("canonicalCode");
        }
        this.f29182a = canonicalCode;
        this.f29183b = str;
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        if (this.f29182a == status.f29182a) {
            String str = this.f29183b;
            String str2 = status.f29183b;
            if (str == null) {
                zEquals = str2 == null;
            } else {
                zEquals = str.equals(str2);
            }
            if (zEquals) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f29182a, this.f29183b});
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Status{canonicalCode=");
        sb2.append(this.f29182a);
        sb2.append(", description=");
        return a.h(this.f29183b, "}", sb2);
    }
}
