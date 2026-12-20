package com.medallia.digital.mobilesdk;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public enum U1 {
    CUSTOM_PARAM,
    COMPONENT,
    GROUP,
    UNKNOWN;


    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ p092fd.a f24395g = p092fd.b.a(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f24389a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final U1 a(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            int iHashCode = value.hashCode();
            if (iHashCode != -1399907075) {
                if (iHashCode != -704340175) {
                    if (iHashCode == 98629247 && value.equals("group")) {
                        return U1.GROUP;
                    }
                } else if (value.equals("custom-param")) {
                    return U1.CUSTOM_PARAM;
                }
            } else if (value.equals("component")) {
                return U1.COMPONENT;
            }
            return U1.UNKNOWN;
        }
    }

    @NotNull
    public static p092fd.a<U1> b() {
        return f24395g;
    }
}
