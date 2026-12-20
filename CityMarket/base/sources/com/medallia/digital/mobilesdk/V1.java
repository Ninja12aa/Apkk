package com.medallia.digital.mobilesdk;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public enum V1 {
    AND,
    OR,
    UNKNOWN;


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ p092fd.a f24409f = p092fd.b.a(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f24404a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final V1 a(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (Intrinsics.a(value, "and")) {
                return V1.AND;
            }
            return Intrinsics.a(value, "or") ? V1.OR : V1.UNKNOWN;
        }
    }

    @NotNull
    public static p092fd.a<V1> b() {
        return f24409f;
    }
}
