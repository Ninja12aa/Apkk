package com.medallia.digital.mobilesdk;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public enum MDImageAlignment {
    CENTER,
    LEFT,
    RIGHT,
    UNKNOWN;


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ p092fd.a f24015b = p092fd.b.a(a());

    @NotNull
    public static final a Companion = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MDImageAlignment a(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            int iHashCode = value.hashCode();
            if (iHashCode != -1364013995) {
                if (iHashCode != 3317767) {
                    if (iHashCode == 108511772 && value.equals("right")) {
                        return MDImageAlignment.RIGHT;
                    }
                } else if (value.equals("left")) {
                    return MDImageAlignment.LEFT;
                }
            } else if (value.equals("center")) {
                return MDImageAlignment.CENTER;
            }
            return MDImageAlignment.UNKNOWN;
        }
    }

    @NotNull
    public static p092fd.a<MDImageAlignment> getEntries() {
        return f24015b;
    }
}
