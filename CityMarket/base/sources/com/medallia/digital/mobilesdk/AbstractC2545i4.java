package com.medallia.digital.mobilesdk;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.i4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2545i4 {

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.i4$a */
    public static final class a extends AbstractC2545i4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f24869a = new a();

        private a() {
            super(null);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof a);
        }

        public int hashCode() {
            return -772645784;
        }

        @NotNull
        public String toString() {
            return "PostInit";
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.i4$b */
    public static final class b extends AbstractC2545i4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f24870a = new b();

        private b() {
            super(null);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return -464789746;
        }

        @NotNull
        public String toString() {
            return "SetCustomParameter";
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.i4$c */
    public static final class c extends AbstractC2545i4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final c f24871a = new c();

        private c() {
            super(null);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof c);
        }

        public int hashCode() {
            return -1523580123;
        }

        @NotNull
        public String toString() {
            return "SetCustomParameters";
        }
    }

    private AbstractC2545i4() {
    }

    public /* synthetic */ AbstractC2545i4(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
