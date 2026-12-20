package com.medallia.digital.mobilesdk;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public enum MDFormAlternativeOrder {
    RANDOM_ALL,
    RANDOM_EXCEPT_FOR_LAST,
    NONE;


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ p092fd.a f23979b = p092fd.b.a(a());

    @NotNull
    public static final a Companion = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MDFormAlternativeOrder a(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (Intrinsics.a(value, "RANDOM_ALL")) {
                return MDFormAlternativeOrder.RANDOM_ALL;
            }
            return Intrinsics.a(value, "RANDOM_EXCEPT_FOR_LAST") ? MDFormAlternativeOrder.RANDOM_EXCEPT_FOR_LAST : MDFormAlternativeOrder.NONE;
        }
    }

    @NotNull
    public static p092fd.a<MDFormAlternativeOrder> getEntries() {
        return f23979b;
    }
}
