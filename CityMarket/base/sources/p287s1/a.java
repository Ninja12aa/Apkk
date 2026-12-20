package p287s1;

import android.annotation.SuppressLint;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SimpleSQLiteQuery.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\nB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\t¨\u0006\u000b"}, d2 = {"Ls1/a;", "Ls1/j;", "", "query", "", "", "bindArgs", "<init>", "(Ljava/lang/String;[Ljava/lang/Object;)V", "(Ljava/lang/String;)V", "a", "sqlite_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class a implements j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final C0456a f35734c = new C0456a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f35735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Object[] f35736b;

    /* JADX INFO: renamed from: s1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SimpleSQLiteQuery.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ls1/a$a;", "", "<init>", "()V", "sqlite_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class C0456a {
        private C0456a() {
        }

        public /* synthetic */ C0456a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @SuppressLint({"SyntheticAccessor"})
        public static void a(@NotNull i statement, @Nullable Object[] objArr) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            if (objArr == null) {
                return;
            }
            int length = objArr.length;
            int i10 = 0;
            while (i10 < length) {
                Object obj = objArr[i10];
                i10++;
                if (obj == null) {
                    statement.A0(i10);
                } else if (obj instanceof byte[]) {
                    statement.a0(i10, (byte[]) obj);
                } else if (obj instanceof Float) {
                    statement.N(i10, ((Number) obj).floatValue());
                } else if (obj instanceof Double) {
                    statement.N(i10, ((Number) obj).doubleValue());
                } else if (obj instanceof Long) {
                    statement.X(i10, ((Number) obj).longValue());
                } else if (obj instanceof Integer) {
                    statement.X(i10, ((Number) obj).intValue());
                } else if (obj instanceof Short) {
                    statement.X(i10, ((Number) obj).shortValue());
                } else if (obj instanceof Byte) {
                    statement.X(i10, ((Number) obj).byteValue());
                } else if (obj instanceof String) {
                    statement.A(i10, (String) obj);
                } else {
                    if (!(obj instanceof Boolean)) {
                        throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i10 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                    }
                    statement.X(i10, ((Boolean) obj).booleanValue() ? 1L : 0L);
                }
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@NotNull String query) {
        this(query, null);
        Intrinsics.checkNotNullParameter(query, "query");
    }

    public a(@NotNull String query, @Nullable Object[] objArr) {
        Intrinsics.checkNotNullParameter(query, "query");
        this.f35735a = query;
        this.f35736b = objArr;
    }

    @Override // p287s1.j
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getF35735a() {
        return this.f35735a;
    }

    @Override // p287s1.j
    public final void b(@NotNull i statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        f35734c.getClass();
        C0456a.a(statement, this.f35736b);
    }
}
