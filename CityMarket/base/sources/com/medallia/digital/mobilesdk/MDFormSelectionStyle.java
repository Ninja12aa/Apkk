package com.medallia.digital.mobilesdk;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public enum MDFormSelectionStyle {
    ACCUMULATE,
    SINGLE,
    UNKNOWN;


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ p092fd.a f24004b = p092fd.b.a(a());

    @NotNull
    public static final a Companion = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MDFormSelectionStyle a(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (Intrinsics.a(value, "accumulate")) {
                return MDFormSelectionStyle.ACCUMULATE;
            }
            return Intrinsics.a(value, "single") ? MDFormSelectionStyle.SINGLE : MDFormSelectionStyle.UNKNOWN;
        }
    }

    @NotNull
    public static p092fd.a<MDFormSelectionStyle> getEntries() {
        return f24004b;
    }
}
