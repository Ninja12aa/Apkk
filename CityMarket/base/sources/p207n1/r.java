package p207n1;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p287s1.i;
import p287s1.j;

/* JADX INFO: compiled from: RoomSQLiteQuery.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Ln1/r;", "Ls1/j;", "Ls1/i;", "", "capacity", "<init>", "(I)V", "a", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class r implements j, i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final a f33530i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final TreeMap<Integer, r> f33531j = new TreeMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public volatile String f33533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final long[] f33534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final double[] f33535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String[] f33536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final byte[][] f33537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final int[] f33538g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f33539h;

    /* JADX INFO: compiled from: RoomSQLiteQuery.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Ln1/r$a;", "", "<init>", "()V", "", "BLOB", "I", "DOUBLE", "LONG", "NULL", "STRING", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private r(int i10) {
        this.f33532a = i10;
        int i11 = i10 + 1;
        this.f33538g = new int[i11];
        this.f33534c = new long[i11];
        this.f33535d = new double[i11];
        this.f33536e = new String[i11];
        this.f33537f = new byte[i11][];
    }

    public /* synthetic */ r(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10);
    }

    @NotNull
    public static final r c(int i10, @NotNull String query) {
        f33530i.getClass();
        Intrinsics.checkNotNullParameter(query, "query");
        TreeMap<Integer, r> treeMap = f33531j;
        synchronized (treeMap) {
            Map.Entry<Integer, r> entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i10));
            if (entryCeilingEntry == null) {
                Unit unit = Unit.f31176a;
                r rVar = new r(i10, null);
                Intrinsics.checkNotNullParameter(query, "query");
                rVar.f33533b = query;
                rVar.f33539h = i10;
                return rVar;
            }
            treeMap.remove(entryCeilingEntry.getKey());
            r sqliteQuery = entryCeilingEntry.getValue();
            sqliteQuery.getClass();
            Intrinsics.checkNotNullParameter(query, "query");
            sqliteQuery.f33533b = query;
            sqliteQuery.f33539h = i10;
            Intrinsics.checkNotNullExpressionValue(sqliteQuery, "sqliteQuery");
            return sqliteQuery;
        }
    }

    @Override // p287s1.i
    public final void A(int i10, @NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f33538g[i10] = 4;
        this.f33536e[i10] = value;
    }

    @Override // p287s1.i
    public final void A0(int i10) {
        this.f33538g[i10] = 1;
    }

    @Override // p287s1.i
    public final void N(int i10, double d10) {
        this.f33538g[i10] = 3;
        this.f33535d[i10] = d10;
    }

    @Override // p287s1.i
    public final void X(int i10, long j10) {
        this.f33538g[i10] = 2;
        this.f33534c[i10] = j10;
    }

    @Override // p287s1.j
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String getF35735a() {
        String str = this.f33533b;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // p287s1.i
    public final void a0(int i10, @NotNull byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f33538g[i10] = 5;
        this.f33537f[i10] = value;
    }

    @Override // p287s1.j
    public final void b(@NotNull i statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        int i10 = this.f33539h;
        if (1 > i10) {
            return;
        }
        int i11 = 1;
        while (true) {
            int i12 = this.f33538g[i11];
            if (i12 == 1) {
                statement.A0(i11);
            } else if (i12 == 2) {
                statement.X(i11, this.f33534c[i11]);
            } else if (i12 == 3) {
                statement.N(i11, this.f33535d[i11]);
            } else if (i12 == 4) {
                String str = this.f33536e[i11];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.A(i11, str);
            } else if (i12 == 5) {
                byte[] bArr = this.f33537f[i11];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.a0(i11, bArr);
            }
            if (i11 == i10) {
                return;
            } else {
                i11++;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    public final void e() {
        TreeMap<Integer, r> treeMap = f33531j;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f33532a), this);
            f33530i.getClass();
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator<Integer> it = treeMap.descendingKeySet().iterator();
                Intrinsics.checkNotNullExpressionValue(it, "queryPool.descendingKeySet().iterator()");
                while (true) {
                    int i10 = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i10;
                }
            }
            Unit unit = Unit.f31176a;
        }
    }
}
