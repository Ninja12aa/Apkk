package com.medallia.digital.mobilesdk;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.k3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2556k3 extends Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f25013a = new b(null);

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.k3$a */
    public static final class a extends AbstractC2556k3 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f25014b = new a();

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
            return -884122953;
        }

        @NotNull
        public String toString() {
            return "AnyOf";
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.k3$b */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Nullable
        public final AbstractC2556k3 a(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -1850931927:
                    if (value.equals("Regexp")) {
                        return l.f25024b;
                    }
                    return null;
                case -1407319752:
                    if (value.equals("Has No Value")) {
                        return f.f25018b;
                    }
                    return null;
                case -1269496249:
                    if (value.equals("Greater Than")) {
                        return i.f25021b;
                    }
                    return null;
                case -502801857:
                    if (value.equals("Contains")) {
                        return c.f25015b;
                    }
                    return null;
                case 155958510:
                    if (value.equals("Ends With")) {
                        return g.f25019b;
                    }
                    return null;
                case 243436587:
                    if (value.equals("Has Value")) {
                        return j.f25022b;
                    }
                    return null;
                case 639467317:
                    if (value.equals("Starts With")) {
                        return m.f25025b;
                    }
                    return null;
                case 688999744:
                    if (value.equals("Does Not Contain")) {
                        return d.f25016b;
                    }
                    return null;
                case 1227209376:
                    if (value.equals("Does Not Equal")) {
                        return e.f25017b;
                    }
                    return null;
                case 1966121131:
                    if (value.equals("Any of")) {
                        return a.f25014b;
                    }
                    return null;
                case 1995629197:
                    if (value.equals("Smaller Than")) {
                        return k.f25023b;
                    }
                    return null;
                case 2083351519:
                    if (value.equals("Equals")) {
                        return h.f25020b;
                    }
                    return null;
                default:
                    return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.k3$c */
    public static final class c extends AbstractC2556k3 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final c f25015b = new c();

        private c() {
            super(null);
        }

        @Override // com.medallia.digital.mobilesdk.Q
        public void a(@NotNull F2 visitor) {
            Intrinsics.checkNotNullParameter(visitor, "visitor");
            visitor.a(this);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof c);
        }

        public int hashCode() {
            return 1924895691;
        }

        @NotNull
        public String toString() {
            return "Contains";
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.k3$d */
    public static final class d extends AbstractC2556k3 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final d f25016b = new d();

        private d() {
            super(null);
        }

        @Override // com.medallia.digital.mobilesdk.Q
        public void a(@NotNull F2 visitor) {
            Intrinsics.checkNotNullParameter(visitor, "visitor");
            visitor.a(this);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof d);
        }

        public int hashCode() {
            return 146667142;
        }

        @NotNull
        public String toString() {
            return "DoesNotContain";
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.k3$e */
    public static final class e extends AbstractC2556k3 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final e f25017b = new e();

        private e() {
            super(null);
        }

        @Override // com.medallia.digital.mobilesdk.Q
        public void a(@NotNull F2 visitor) {
            Intrinsics.checkNotNullParameter(visitor, "visitor");
            visitor.a(this);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof e);
        }

        public int hashCode() {
            return 743964006;
        }

        @NotNull
        public String toString() {
            return "DoesNotEqual";
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.k3$f */
    public static final class f extends AbstractC2556k3 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final f f25018b = new f();

        private f() {
            super(null);
        }

        @Override // com.medallia.digital.mobilesdk.Q
        public void a(@NotNull F2 visitor) {
            Intrinsics.checkNotNullParameter(visitor, "visitor");
            visitor.a(this);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof f);
        }

        public int hashCode() {
            return -1793413605;
        }

        @NotNull
        public String toString() {
            return "DoesNotHaveValue";
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.k3$g */
    public static final class g extends AbstractC2556k3 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final g f25019b = new g();

        private g() {
            super(null);
        }

        @Override // com.medallia.digital.mobilesdk.Q
        public void a(@NotNull F2 visitor) {
            Intrinsics.checkNotNullParameter(visitor, "visitor");
            visitor.a(this);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof g);
        }

        public int hashCode() {
            return -59467382;
        }

        @NotNull
        public String toString() {
            return "EndsWith";
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.k3$h */
    public static final class h extends AbstractC2556k3 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final h f25020b = new h();

        private h() {
            super(null);
        }

        @Override // com.medallia.digital.mobilesdk.Q
        public void a(@NotNull F2 visitor) {
            Intrinsics.checkNotNullParameter(visitor, "visitor");
            visitor.a(this);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof h);
        }

        public int hashCode() {
            return -1520822165;
        }

        @NotNull
        public String toString() {
            return "Equals";
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.k3$i */
    public static final class i extends AbstractC2556k3 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final i f25021b = new i();

        private i() {
            super(null);
        }

        @Override // com.medallia.digital.mobilesdk.Q
        public void a(@NotNull F2 visitor) {
            Intrinsics.checkNotNullParameter(visitor, "visitor");
            visitor.a(this);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof i);
        }

        public int hashCode() {
            return -1118596209;
        }

        @NotNull
        public String toString() {
            return "GreaterThan";
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.k3$j */
    public static final class j extends AbstractC2556k3 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final j f25022b = new j();

        private j() {
            super(null);
        }

        @Override // com.medallia.digital.mobilesdk.Q
        public void a(@NotNull F2 visitor) {
            Intrinsics.checkNotNullParameter(visitor, "visitor");
            visitor.a(this);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof j);
        }

        public int hashCode() {
            return -1670660957;
        }

        @NotNull
        public String toString() {
            return "HasValue";
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.k3$k */
    public static final class k extends AbstractC2556k3 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final k f25023b = new k();

        private k() {
            super(null);
        }

        @Override // com.medallia.digital.mobilesdk.Q
        public void a(@NotNull F2 visitor) {
            Intrinsics.checkNotNullParameter(visitor, "visitor");
            visitor.a(this);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof k);
        }

        public int hashCode() {
            return 287050886;
        }

        @NotNull
        public String toString() {
            return "LessThan";
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.k3$l */
    public static final class l extends AbstractC2556k3 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final l f25024b = new l();

        private l() {
            super(null);
        }

        @Override // com.medallia.digital.mobilesdk.Q
        public void a(@NotNull F2 visitor) {
            Intrinsics.checkNotNullParameter(visitor, "visitor");
            visitor.a(this);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof l);
        }

        public int hashCode() {
            return -868707813;
        }

        @NotNull
        public String toString() {
            return "Regex";
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.k3$m */
    public static final class m extends AbstractC2556k3 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final m f25025b = new m();

        private m() {
            super(null);
        }

        @Override // com.medallia.digital.mobilesdk.Q
        public void a(@NotNull F2 visitor) {
            Intrinsics.checkNotNullParameter(visitor, "visitor");
            visitor.a(this);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof m);
        }

        public int hashCode() {
            return 1288028003;
        }

        @NotNull
        public String toString() {
            return "StartsWith";
        }
    }

    private AbstractC2556k3() {
    }

    public /* synthetic */ AbstractC2556k3(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
