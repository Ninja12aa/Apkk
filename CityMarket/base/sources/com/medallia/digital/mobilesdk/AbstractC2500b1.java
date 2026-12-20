package com.medallia.digital.mobilesdk;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.b1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2500b1 extends Q {

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.b1$a */
    public static final class a extends AbstractC2500b1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f24539a = new a();

        private a() {
            super(null);
        }

        @Override // com.medallia.digital.mobilesdk.Q
        public void a(@NotNull F2 visitor) {
            Intrinsics.checkNotNullParameter(visitor, "visitor");
            visitor.a(this);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof a);
        }

        public int hashCode() {
            return -1791836114;
        }

        @NotNull
        public String toString() {
            return "And";
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.b1$b */
    public static final class b extends AbstractC2500b1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f24540a = new b();

        private b() {
            super(null);
        }

        @Override // com.medallia.digital.mobilesdk.Q
        public void a(@NotNull F2 visitor) {
            Intrinsics.checkNotNullParameter(visitor, "visitor");
            visitor.a(this);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return -1997463380;
        }

        @NotNull
        public String toString() {
            return "Or";
        }
    }

    private AbstractC2500b1() {
    }

    public /* synthetic */ AbstractC2500b1(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
