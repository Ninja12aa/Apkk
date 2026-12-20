package p239p1;

import E.z;
import android.annotation.SuppressLint;
import android.database.Cursor;
import androidx.room.Index$Order;
import com.medallia.digital.mobilesdk.S0;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013ad.h;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.collections.I;
import p174kotlin.collections.M;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;
import p174kotlin.text.n;
import p183l7.i;

/* JADX INFO: compiled from: TableInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0005\u000f\u0010\u0011\u0012\u0013BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rB3\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\f\u0010\u000e¨\u0006\u0014"}, d2 = {"Lp1/c;", "", "", Constants.NAME, "", "Lp1/c$a;", "columns", "", "Lp1/c$c;", "foreignKeys", "Lp1/c$e;", "indices", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;)V", "a", "b", "c", "d", "e", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final b f34352e = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f34353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<String, a> f34354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Set<C0434c> f34355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Set<e> f34356d;

    /* JADX INFO: compiled from: TableInfo.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u000eB9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fB)\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\r¨\u0006\u000f"}, d2 = {"Lp1/c$a;", "", "", Constants.NAME, S0.f24292a, "", "notNull", "", "primaryKeyPosition", "defaultValue", "createdFrom", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V", "(Ljava/lang/String;Ljava/lang/String;ZI)V", "a", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @NotNull
        public static final C0433a f34357h = new C0433a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f34358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f34359b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f34360c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f34361d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final String f34362e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f34363f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f34364g;

        /* JADX INFO: renamed from: p1.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TableInfo.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lp1/c$a$a;", "", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class C0433a {
            private C0433a() {
            }

            public /* synthetic */ C0433a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @SuppressLint({"SyntheticAccessor"})
            public static boolean a(@NotNull String current, @Nullable String str) {
                Intrinsics.checkNotNullParameter(current, "current");
                if (Intrinsics.a(current, str)) {
                    return true;
                }
                if (current.length() != 0) {
                    int i10 = 0;
                    int i11 = 0;
                    int i12 = 0;
                    while (i10 < current.length()) {
                        char cCharAt = current.charAt(i10);
                        int i13 = i12 + 1;
                        if (i12 != 0 || cCharAt == '(') {
                            if (cCharAt == '(') {
                                i11++;
                            } else if (cCharAt != ')' || (i11 = i11 - 1) != 0 || i12 == current.length() - 1) {
                            }
                            i10++;
                            i12 = i13;
                        }
                    }
                    if (i11 == 0) {
                        String strSubstring = current.substring(1, current.length() - 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        return Intrinsics.a(StringsKt.X(strSubstring).toString(), str);
                    }
                }
                return false;
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String name, @NotNull String type, boolean z10, int i10) {
            this(name, type, z10, i10, null, 0);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(type, "type");
        }

        public a(@NotNull String name, @NotNull String type, boolean z10, int i10, @Nullable String str, int i11) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(type, "type");
            this.f34358a = name;
            this.f34359b = type;
            this.f34360c = z10;
            this.f34361d = i10;
            this.f34362e = str;
            this.f34363f = i11;
            int i12 = 5;
            if (type != null) {
                Locale US = Locale.US;
                Intrinsics.checkNotNullExpressionValue(US, "US");
                String upperCase = type.toUpperCase(US);
                Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(locale)");
                if (StringsKt.B(upperCase, "INT", false)) {
                    i12 = 3;
                } else if (StringsKt.B(upperCase, "CHAR", false) || StringsKt.B(upperCase, "CLOB", false) || StringsKt.B(upperCase, "TEXT", false)) {
                    i12 = 2;
                } else if (!StringsKt.B(upperCase, "BLOB", false)) {
                    i12 = (StringsKt.B(upperCase, "REAL", false) || StringsKt.B(upperCase, "FLOA", false) || StringsKt.B(upperCase, "DOUB", false)) ? 4 : 1;
                }
            }
            this.f34364g = i12;
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x005d, code lost:
        
            if (p1.c.a.C0433a.a(r6, r3) == false) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0060, code lost:
        
            if (r3 != null) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0062, code lost:
        
            return false;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean equals(@org.jetbrains.annotations.Nullable java.lang.Object r10) {
            /*
                r9 = this;
                r0 = 1
                if (r9 != r10) goto L4
                return r0
            L4:
                boolean r1 = r10 instanceof p1.c.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                p1.c$a r10 = (p1.c.a) r10
                int r1 = r10.f34361d
                int r3 = r9.f34361d
                if (r3 == r1) goto L13
                return r2
            L13:
                java.lang.String r1 = r10.f34358a
                java.lang.String r3 = r9.f34358a
                boolean r1 = p174kotlin.jvm.internal.Intrinsics.a(r3, r1)
                if (r1 != 0) goto L1e
                return r2
            L1e:
                boolean r1 = r9.f34360c
                boolean r3 = r10.f34360c
                if (r1 == r3) goto L25
                return r2
            L25:
                int r1 = r10.f34363f
                java.lang.String r3 = r10.f34362e
                r4 = 2
                p1.c$a$a r5 = p1.c.a.f34357h
                java.lang.String r6 = r9.f34362e
                int r7 = r9.f34363f
                if (r7 != r0) goto L40
                if (r1 != r4) goto L40
                if (r6 == 0) goto L40
                r5.getClass()
                boolean r8 = p1.c.a.C0433a.a(r6, r3)
                if (r8 != 0) goto L40
                return r2
            L40:
                if (r7 != r4) goto L50
                if (r1 != r0) goto L50
                if (r3 == 0) goto L50
                r5.getClass()
                boolean r4 = p1.c.a.C0433a.a(r3, r6)
                if (r4 != 0) goto L50
                return r2
            L50:
                if (r7 == 0) goto L63
                if (r7 != r1) goto L63
                if (r6 == 0) goto L60
                r5.getClass()
                boolean r1 = p1.c.a.C0433a.a(r6, r3)
                if (r1 != 0) goto L63
                goto L62
            L60:
                if (r3 == 0) goto L63
            L62:
                return r2
            L63:
                int r1 = r9.f34364g
                int r10 = r10.f34364g
                if (r1 != r10) goto L6a
                goto L6b
            L6a:
                r0 = r2
            L6b:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: p1.c.a.equals(java.lang.Object):boolean");
        }

        public final int hashCode() {
            return (((((this.f34358a.hashCode() * 31) + this.f34364g) * 31) + (this.f34360c ? 1231 : 1237)) * 31) + this.f34361d;
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Column{name='");
            sb2.append(this.f34358a);
            sb2.append("', type='");
            sb2.append(this.f34359b);
            sb2.append("', affinity='");
            sb2.append(this.f34364g);
            sb2.append("', notNull=");
            sb2.append(this.f34360c);
            sb2.append(", primaryKeyPosition=");
            sb2.append(this.f34361d);
            sb2.append(", defaultValue='");
            String str = this.f34362e;
            if (str == null) {
                str = "undefined";
            }
            return p246p8.a.h(str, "'}", sb2);
        }
    }

    /* JADX INFO: compiled from: TableInfo.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lp1/c$b;", "", "<init>", "()V", "", "CREATED_FROM_DATABASE", "I", "CREATED_FROM_ENTITY", "CREATED_FROM_UNKNOWN", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: p1.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TableInfo.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lp1/c$c;", "", "", "referenceTable", "onDelete", "onUpdate", "", "columnNames", "referenceColumnNames", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class C0434c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f34365a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f34366b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final String f34367c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final List<String> f34368d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final List<String> f34369e;

        public C0434c(@NotNull String referenceTable, @NotNull String onDelete, @NotNull String onUpdate, @NotNull List<String> columnNames, @NotNull List<String> referenceColumnNames) {
            Intrinsics.checkNotNullParameter(referenceTable, "referenceTable");
            Intrinsics.checkNotNullParameter(onDelete, "onDelete");
            Intrinsics.checkNotNullParameter(onUpdate, "onUpdate");
            Intrinsics.checkNotNullParameter(columnNames, "columnNames");
            Intrinsics.checkNotNullParameter(referenceColumnNames, "referenceColumnNames");
            this.f34365a = referenceTable;
            this.f34366b = onDelete;
            this.f34367c = onUpdate;
            this.f34368d = columnNames;
            this.f34369e = referenceColumnNames;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0434c)) {
                return false;
            }
            C0434c c0434c = (C0434c) obj;
            if (Intrinsics.a(this.f34365a, c0434c.f34365a) && Intrinsics.a(this.f34366b, c0434c.f34366b) && Intrinsics.a(this.f34367c, c0434c.f34367c) && Intrinsics.a(this.f34368d, c0434c.f34368d)) {
                return Intrinsics.a(this.f34369e, c0434c.f34369e);
            }
            return false;
        }

        public final int hashCode() {
            return this.f34369e.hashCode() + Dc.a.h(i.a(i.a(this.f34365a.hashCode() * 31, 31, this.f34366b), 31, this.f34367c), 31, this.f34368d);
        }

        @NotNull
        public final String toString() {
            return "ForeignKey{referenceTable='" + this.f34365a + "', onDelete='" + this.f34366b + " +', onUpdate='" + this.f34367c + "', columnNames=" + this.f34368d + ", referenceColumnNames=" + this.f34369e + '}';
        }
    }

    /* JADX INFO: compiled from: TableInfo.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lp1/c$d;", "", "", "id", "sequence", "", "from", "to", "<init>", "(IILjava/lang/String;Ljava/lang/String;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class d implements Comparable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f34370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f34371b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final String f34372c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final String f34373d;

        public d(int i10, int i11, @NotNull String from, @NotNull String to) {
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(to, "to");
            this.f34370a = i10;
            this.f34371b = i11;
            this.f34372c = from;
            this.f34373d = to;
        }

        @Override // java.lang.Comparable
        public final int compareTo(d dVar) {
            d other = dVar;
            Intrinsics.checkNotNullParameter(other, "other");
            int i10 = this.f34370a - other.f34370a;
            return i10 == 0 ? this.f34371b - other.f34371b : i10;
        }
    }

    /* JADX INFO: compiled from: TableInfo.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\t\u0010\nB'\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\t\u0010\u000b¨\u0006\r"}, d2 = {"Lp1/c$e;", "", "", Constants.NAME, "", "unique", "", "columns", "orders", "<init>", "(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V", "(Ljava/lang/String;ZLjava/util/List;)V", "a", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f34374a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f34375b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final List<String> f34376c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final List<String> f34377d;

        /* JADX INFO: compiled from: TableInfo.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lp1/c$e$a;", "", "<init>", "()V", "", "DEFAULT_PREFIX", "Ljava/lang/String;", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            new a(null);
        }

        public e(@NotNull String name, boolean z10, @NotNull List<String> columns) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(columns, "columns");
            int size = columns.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(Index$Order.ASC.name());
            }
            this(name, z10, columns, arrayList);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
        public e(@NotNull String name, boolean z10, @NotNull List<String> columns, @NotNull List<String> orders) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(columns, "columns");
            Intrinsics.checkNotNullParameter(orders, "orders");
            this.f34374a = name;
            this.f34375b = z10;
            this.f34376c = columns;
            this.f34377d = orders;
            List<String> arrayList = orders;
            if (arrayList.isEmpty()) {
                int size = columns.size();
                arrayList = new ArrayList(size);
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList.add(Index$Order.ASC.name());
                }
            }
            this.f34377d = (List) arrayList;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (this.f34375b != eVar.f34375b || !Intrinsics.a(this.f34376c, eVar.f34376c) || !Intrinsics.a(this.f34377d, eVar.f34377d)) {
                return false;
            }
            String str = this.f34374a;
            boolean zQ = n.q(str, "index_", false);
            String str2 = eVar.f34374a;
            return zQ ? n.q(str2, "index_", false) : str.equals(str2);
        }

        public final int hashCode() {
            String str = this.f34374a;
            return this.f34377d.hashCode() + Dc.a.h((((n.q(str, "index_", false) ? -1184239155 : str.hashCode()) * 31) + (this.f34375b ? 1 : 0)) * 31, 31, this.f34376c);
        }

        @NotNull
        public final String toString() {
            return "Index{name='" + this.f34374a + "', unique=" + this.f34375b + ", columns=" + this.f34376c + ", orders=" + this.f34377d + "'}";
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(@NotNull String name, @NotNull Map<String, a> columns, @NotNull Set<C0434c> foreignKeys) {
        this(name, columns, foreignKeys, EmptySet.f31178a);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(columns, "columns");
        Intrinsics.checkNotNullParameter(foreignKeys, "foreignKeys");
    }

    public c(@NotNull String name, @NotNull Map<String, a> columns, @NotNull Set<C0434c> foreignKeys, @Nullable Set<e> set) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(columns, "columns");
        Intrinsics.checkNotNullParameter(foreignKeys, "foreignKeys");
        this.f34353a = name;
        this.f34354b = columns;
        this.f34355c = foreignKeys;
        this.f34356d = set;
    }

    public /* synthetic */ c(String str, Map map, Set set, Set set2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, map, set, (i10 & 8) != 0 ? null : set2);
    }

    @NotNull
    public static final c a(@NotNull p303t1.b database, @NotNull String tableName) {
        Map mapC;
        h hVarA;
        h hVar;
        f34352e.getClass();
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Cursor cursorB = database.b("PRAGMA table_info(`" + tableName + "`)");
        try {
            if (cursorB.getColumnCount() <= 0) {
                mapC = I.f();
                p156jd.c.a(cursorB, null);
            } else {
                int columnIndex = cursorB.getColumnIndex(Constants.NAME);
                int columnIndex2 = cursorB.getColumnIndex(S0.f24292a);
                int columnIndex3 = cursorB.getColumnIndex("notnull");
                int columnIndex4 = cursorB.getColumnIndex("pk");
                int columnIndex5 = cursorB.getColumnIndex("dflt_value");
                p013ad.d builder = new p013ad.d();
                while (cursorB.moveToNext()) {
                    String name = cursorB.getString(columnIndex);
                    String type = cursorB.getString(columnIndex2);
                    boolean z10 = cursorB.getInt(columnIndex3) != 0;
                    int i10 = cursorB.getInt(columnIndex4);
                    String string = cursorB.getString(columnIndex5);
                    Intrinsics.checkNotNullExpressionValue(name, "name");
                    Intrinsics.checkNotNullExpressionValue(type, "type");
                    builder.put(name, new a(name, type, z10, i10, string, 2));
                }
                Intrinsics.checkNotNullParameter(builder, "builder");
                mapC = builder.c();
                p156jd.c.a(cursorB, null);
            }
            Cursor cursorB2 = database.b("PRAGMA foreign_key_list(`" + tableName + "`)");
            try {
                int columnIndex6 = cursorB2.getColumnIndex("id");
                int columnIndex7 = cursorB2.getColumnIndex("seq");
                int columnIndex8 = cursorB2.getColumnIndex("table");
                int columnIndex9 = cursorB2.getColumnIndex("on_delete");
                int columnIndex10 = cursorB2.getColumnIndex("on_update");
                List listB = p239p1.a.b(cursorB2);
                cursorB2.moveToPosition(-1);
                h hVar2 = new h();
                while (cursorB2.moveToNext()) {
                    if (cursorB2.getInt(columnIndex7) == 0) {
                        int i11 = cursorB2.getInt(columnIndex6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int i12 = columnIndex6;
                        ArrayList<d> arrayList3 = new ArrayList();
                        for (Object obj : listB) {
                            int i13 = columnIndex7;
                            List list = listB;
                            if (((d) obj).f34370a == i11) {
                                arrayList3.add(obj);
                            }
                            columnIndex7 = i13;
                            listB = list;
                        }
                        int i14 = columnIndex7;
                        List list2 = listB;
                        for (d dVar : arrayList3) {
                            arrayList.add(dVar.f34372c);
                            arrayList2.add(dVar.f34373d);
                        }
                        String string2 = cursorB2.getString(columnIndex8);
                        Intrinsics.checkNotNullExpressionValue(string2, "cursor.getString(tableColumnIndex)");
                        String string3 = cursorB2.getString(columnIndex9);
                        Intrinsics.checkNotNullExpressionValue(string3, "cursor.getString(onDeleteColumnIndex)");
                        String string4 = cursorB2.getString(columnIndex10);
                        Intrinsics.checkNotNullExpressionValue(string4, "cursor.getString(onUpdateColumnIndex)");
                        hVar2.add(new C0434c(string2, string3, string4, arrayList, arrayList2));
                        columnIndex6 = i12;
                        columnIndex7 = i14;
                        listB = list2;
                        columnIndex8 = columnIndex8;
                    }
                }
                h hVarA2 = M.a(hVar2);
                p156jd.c.a(cursorB2, null);
                Cursor cursorB3 = database.b("PRAGMA index_list(`" + tableName + "`)");
                try {
                    int columnIndex11 = cursorB3.getColumnIndex(Constants.NAME);
                    int columnIndex12 = cursorB3.getColumnIndex("origin");
                    int columnIndex13 = cursorB3.getColumnIndex("unique");
                    if (columnIndex11 == -1 || columnIndex12 == -1 || columnIndex13 == -1) {
                        hVarA = null;
                        p156jd.c.a(cursorB3, null);
                    } else {
                        h hVar3 = new h();
                        while (cursorB3.moveToNext()) {
                            if ("c".equals(cursorB3.getString(columnIndex12))) {
                                String name2 = cursorB3.getString(columnIndex11);
                                boolean z11 = cursorB3.getInt(columnIndex13) == 1;
                                Intrinsics.checkNotNullExpressionValue(name2, "name");
                                e eVarC = p239p1.a.c(database, name2, z11);
                                if (eVarC == null) {
                                    p156jd.c.a(cursorB3, null);
                                    hVar = null;
                                    return new c(tableName, mapC, hVarA2, hVar);
                                }
                                hVar3.add(eVarC);
                            }
                        }
                        hVarA = M.a(hVar3);
                        p156jd.c.a(cursorB3, null);
                    }
                    hVar = hVarA;
                    return new c(tableName, mapC, hVarA2, hVar);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        p156jd.c.a(cursorB3, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    p156jd.c.a(cursorB2, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                p156jd.c.a(cursorB, th5);
                throw th6;
            }
        }
    }

    public final boolean equals(@Nullable Object obj) {
        Set<e> set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (!Intrinsics.a(this.f34353a, cVar.f34353a) || !Intrinsics.a(this.f34354b, cVar.f34354b) || !Intrinsics.a(this.f34355c, cVar.f34355c)) {
            return false;
        }
        Set<e> set2 = this.f34356d;
        if (set2 == null || (set = cVar.f34356d) == null) {
            return true;
        }
        return Intrinsics.a(set2, set);
    }

    public final int hashCode() {
        return this.f34355c.hashCode() + z.c(this.f34354b, this.f34353a.hashCode() * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "TableInfo{name='" + this.f34353a + "', columns=" + this.f34354b + ", foreignKeys=" + this.f34355c + ", indices=" + this.f34356d + '}';
    }
}
