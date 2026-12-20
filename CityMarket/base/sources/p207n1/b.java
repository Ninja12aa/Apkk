package p207n1;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p287s1.e;
import p287s1.f;
import p287s1.g;
import p287s1.h;
import p287s1.j;
import p287s1.k;

/* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\b\t\nB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Ln1/b;", "Ls1/h;", "Ln1/f;", "delegate", "Ln1/a;", "autoCloser", "<init>", "(Ls1/h;Ln1/a;)V", "a", "b", "c", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class b implements h, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final h f33440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p207n1.a f33441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final a f33442c;

    /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Ln1/b$a;", "Ls1/g;", "Ln1/a;", "autoCloser", "<init>", "(Ln1/a;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final p207n1.a f33443a;

        /* JADX INFO: renamed from: n1.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ls1/g;", "db", "", "invoke", "(Ls1/g;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        public static final class C0419a extends Lambda implements Function1<g, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f33444a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0419a(String str) {
                super(1);
                this.f33444a = str;
            }

            @Override // p174kotlin.jvm.functions.Function1
            public final Object invoke(g gVar) {
                g db2 = gVar;
                Intrinsics.checkNotNullParameter(db2, "db");
                db2.y(this.f33444a);
                return null;
            }
        }

        /* JADX INFO: renamed from: n1.b$a$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class C0420b extends C2986p implements Function1<g, Boolean> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0420b f33445a = new C0420b();

            public C0420b() {
                super(1, g.class, "inTransaction", "inTransaction()Z", 0);
            }

            @Override // p174kotlin.jvm.functions.Function1
            public final Boolean invoke(g gVar) {
                g p10 = gVar;
                Intrinsics.checkNotNullParameter(p10, "p0");
                return Boolean.valueOf(p10.J0());
            }
        }

        /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ls1/g;", "db", "", "invoke", "(Ls1/g;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        public static final class c extends Lambda implements Function1<g, Boolean> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final c f33446a = new c();

            public c() {
                super(1);
            }

            @Override // p174kotlin.jvm.functions.Function1
            public final Boolean invoke(g gVar) {
                g db2 = gVar;
                Intrinsics.checkNotNullParameter(db2, "db");
                return Boolean.valueOf(db2.R0());
            }
        }

        public a(@NotNull p207n1.a autoCloser) {
            Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
            this.f33443a = autoCloser;
        }

        @Override // p287s1.g
        @NotNull
        public final k I(@NotNull String sql) {
            Intrinsics.checkNotNullParameter(sql, "sql");
            return new C0421b(sql, this.f33443a);
        }

        @Override // p287s1.g
        public final boolean J0() {
            p207n1.a aVar = this.f33443a;
            if (aVar.f33436i == null) {
                return false;
            }
            return ((Boolean) aVar.b(C0420b.f33445a)).booleanValue();
        }

        @Override // p287s1.g
        public final boolean R0() {
            return ((Boolean) this.f33443a.b(c.f33446a)).booleanValue();
        }

        @Override // p287s1.g
        @NotNull
        public final Cursor T(@NotNull j query) {
            p207n1.a aVar = this.f33443a;
            Intrinsics.checkNotNullParameter(query, "query");
            try {
                return new c(aVar.c().T(query), aVar);
            } catch (Throwable th) {
                aVar.a();
                throw th;
            }
        }

        @Override // p287s1.g
        public final void Y() {
            Unit unit;
            g gVar = this.f33443a.f33436i;
            if (gVar != null) {
                gVar.Y();
                unit = Unit.f31176a;
            } else {
                unit = null;
            }
            if (unit == null) {
                throw new IllegalStateException("setTransactionSuccessful called but delegateDb is null");
            }
        }

        @Override // p287s1.g
        public final void Z() {
            p207n1.a aVar = this.f33443a;
            try {
                aVar.c().Z();
            } catch (Throwable th) {
                aVar.a();
                throw th;
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            p207n1.a aVar = this.f33443a;
            synchronized (aVar.f33431d) {
                try {
                    aVar.f33437j = true;
                    g gVar = aVar.f33436i;
                    if (gVar != null) {
                        gVar.close();
                    }
                    aVar.f33436i = null;
                    Unit unit = Unit.f31176a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // p287s1.g
        public final boolean isOpen() {
            g gVar = this.f33443a.f33436i;
            if (gVar == null) {
                return false;
            }
            return gVar.isOpen();
        }

        @Override // p287s1.g
        public final void k0() {
            p207n1.a aVar = this.f33443a;
            g gVar = aVar.f33436i;
            if (gVar == null) {
                throw new IllegalStateException("End transaction called but delegateDb is null");
            }
            try {
                Intrinsics.c(gVar);
                gVar.k0();
            } finally {
                aVar.a();
            }
        }

        @Override // p287s1.g
        public final void s() {
            p207n1.a aVar = this.f33443a;
            try {
                aVar.c().s();
            } catch (Throwable th) {
                aVar.a();
                throw th;
            }
        }

        @Override // p287s1.g
        @NotNull
        public final Cursor x(@NotNull j query, @Nullable CancellationSignal cancellationSignal) {
            p207n1.a aVar = this.f33443a;
            Intrinsics.checkNotNullParameter(query, "query");
            try {
                return new c(aVar.c().x(query, cancellationSignal), aVar);
            } catch (Throwable th) {
                aVar.a();
                throw th;
            }
        }

        @Override // p287s1.g
        public final void y(@NotNull String sql) {
            Intrinsics.checkNotNullParameter(sql, "sql");
            this.f33443a.b(new C0419a(sql));
        }
    }

    /* JADX INFO: renamed from: n1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ln1/b$b;", "Ls1/k;", "", "sql", "Ln1/a;", "autoCloser", "<init>", "(Ljava/lang/String;Ln1/a;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class C0421b implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f33447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final p207n1.a f33448b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final ArrayList<Object> f33449c;

        /* JADX INFO: renamed from: n1.b$b$a */
        /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ls1/k;", "obj", "", "invoke", "(Ls1/k;)Ljava/lang/Long;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        public static final class a extends Lambda implements Function1<k, Long> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f33450a = new a();

            public a() {
                super(1);
            }

            @Override // p174kotlin.jvm.functions.Function1
            public final Long invoke(k kVar) {
                k obj = kVar;
                Intrinsics.checkNotNullParameter(obj, "obj");
                return Long.valueOf(obj.a1());
            }
        }

        /* JADX INFO: renamed from: n1.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ls1/k;", "obj", "", "invoke", "(Ls1/k;)Ljava/lang/Integer;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        public static final class C0422b extends Lambda implements Function1<k, Integer> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0422b f33451a = new C0422b();

            public C0422b() {
                super(1);
            }

            @Override // p174kotlin.jvm.functions.Function1
            public final Integer invoke(k kVar) {
                k obj = kVar;
                Intrinsics.checkNotNullParameter(obj, "obj");
                return Integer.valueOf(obj.G());
            }
        }

        public C0421b(@NotNull String sql, @NotNull p207n1.a autoCloser) {
            Intrinsics.checkNotNullParameter(sql, "sql");
            Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
            this.f33447a = sql;
            this.f33448b = autoCloser;
            this.f33449c = new ArrayList<>();
        }

        @Override // p287s1.i
        public final void A(int i10, @NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            a(i10, value);
        }

        @Override // p287s1.i
        public final void A0(int i10) {
            a(i10, null);
        }

        @Override // p287s1.k
        public final int G() {
            return ((Number) this.f33448b.b(new d(this, C0422b.f33451a))).intValue();
        }

        @Override // p287s1.i
        public final void N(int i10, double d10) {
            a(i10, Double.valueOf(d10));
        }

        @Override // p287s1.i
        public final void X(int i10, long j10) {
            a(i10, Long.valueOf(j10));
        }

        public final void a(int i10, Object obj) {
            int size;
            int i11 = i10 - 1;
            ArrayList<Object> arrayList = this.f33449c;
            if (i11 >= arrayList.size() && (size = arrayList.size()) <= i11) {
                while (true) {
                    arrayList.add(null);
                    if (size == i11) {
                        break;
                    } else {
                        size++;
                    }
                }
            }
            arrayList.set(i11, obj);
        }

        @Override // p287s1.i
        public final void a0(int i10, @NotNull byte[] value) {
            Intrinsics.checkNotNullParameter(value, "value");
            a(i10, value);
        }

        @Override // p287s1.k
        public final long a1() {
            return ((Number) this.f33448b.b(new d(this, a.f33450a))).longValue();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }

    /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ln1/b$c;", "Landroid/database/Cursor;", "delegate", "Ln1/a;", "autoCloser", "<init>", "(Landroid/database/Cursor;Ln1/a;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class c implements Cursor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Cursor f33452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final p207n1.a f33453b;

        public c(@NotNull Cursor delegate, @NotNull p207n1.a autoCloser) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
            this.f33452a = delegate;
            this.f33453b = autoCloser;
        }

        @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            this.f33452a.close();
            this.f33453b.a();
        }

        @Override // android.database.Cursor
        public final void copyStringToBuffer(int i10, CharArrayBuffer charArrayBuffer) {
            this.f33452a.copyStringToBuffer(i10, charArrayBuffer);
        }

        @Override // android.database.Cursor
        public final void deactivate() {
            this.f33452a.deactivate();
        }

        @Override // android.database.Cursor
        public final byte[] getBlob(int i10) {
            return this.f33452a.getBlob(i10);
        }

        @Override // android.database.Cursor
        public final int getColumnCount() {
            return this.f33452a.getColumnCount();
        }

        @Override // android.database.Cursor
        public final int getColumnIndex(String str) {
            return this.f33452a.getColumnIndex(str);
        }

        @Override // android.database.Cursor
        public final int getColumnIndexOrThrow(String str) {
            return this.f33452a.getColumnIndexOrThrow(str);
        }

        @Override // android.database.Cursor
        public final String getColumnName(int i10) {
            return this.f33452a.getColumnName(i10);
        }

        @Override // android.database.Cursor
        public final String[] getColumnNames() {
            return this.f33452a.getColumnNames();
        }

        @Override // android.database.Cursor
        public final int getCount() {
            return this.f33452a.getCount();
        }

        @Override // android.database.Cursor
        public final double getDouble(int i10) {
            return this.f33452a.getDouble(i10);
        }

        @Override // android.database.Cursor
        public final Bundle getExtras() {
            return this.f33452a.getExtras();
        }

        @Override // android.database.Cursor
        public final float getFloat(int i10) {
            return this.f33452a.getFloat(i10);
        }

        @Override // android.database.Cursor
        public final int getInt(int i10) {
            return this.f33452a.getInt(i10);
        }

        @Override // android.database.Cursor
        public final long getLong(int i10) {
            return this.f33452a.getLong(i10);
        }

        @Override // android.database.Cursor
        @NotNull
        public final Uri getNotificationUri() {
            int i10 = p287s1.c.f35738a;
            Cursor cursor = this.f33452a;
            Intrinsics.checkNotNullParameter(cursor, "cursor");
            Uri notificationUri = cursor.getNotificationUri();
            Intrinsics.checkNotNullExpressionValue(notificationUri, "cursor.notificationUri");
            return notificationUri;
        }

        @Override // android.database.Cursor
        @NotNull
        public final List<Uri> getNotificationUris() {
            return f.a(this.f33452a);
        }

        @Override // android.database.Cursor
        public final int getPosition() {
            return this.f33452a.getPosition();
        }

        @Override // android.database.Cursor
        public final short getShort(int i10) {
            return this.f33452a.getShort(i10);
        }

        @Override // android.database.Cursor
        public final String getString(int i10) {
            return this.f33452a.getString(i10);
        }

        @Override // android.database.Cursor
        public final int getType(int i10) {
            return this.f33452a.getType(i10);
        }

        @Override // android.database.Cursor
        public final boolean getWantsAllOnMoveCalls() {
            return this.f33452a.getWantsAllOnMoveCalls();
        }

        @Override // android.database.Cursor
        public final boolean isAfterLast() {
            return this.f33452a.isAfterLast();
        }

        @Override // android.database.Cursor
        public final boolean isBeforeFirst() {
            return this.f33452a.isBeforeFirst();
        }

        @Override // android.database.Cursor
        public final boolean isClosed() {
            return this.f33452a.isClosed();
        }

        @Override // android.database.Cursor
        public final boolean isFirst() {
            return this.f33452a.isFirst();
        }

        @Override // android.database.Cursor
        public final boolean isLast() {
            return this.f33452a.isLast();
        }

        @Override // android.database.Cursor
        public final boolean isNull(int i10) {
            return this.f33452a.isNull(i10);
        }

        @Override // android.database.Cursor
        public final boolean move(int i10) {
            return this.f33452a.move(i10);
        }

        @Override // android.database.Cursor
        public final boolean moveToFirst() {
            return this.f33452a.moveToFirst();
        }

        @Override // android.database.Cursor
        public final boolean moveToLast() {
            return this.f33452a.moveToLast();
        }

        @Override // android.database.Cursor
        public final boolean moveToNext() {
            return this.f33452a.moveToNext();
        }

        @Override // android.database.Cursor
        public final boolean moveToPosition(int i10) {
            return this.f33452a.moveToPosition(i10);
        }

        @Override // android.database.Cursor
        public final boolean moveToPrevious() {
            return this.f33452a.moveToPrevious();
        }

        @Override // android.database.Cursor
        public final void registerContentObserver(ContentObserver contentObserver) {
            this.f33452a.registerContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public final void registerDataSetObserver(DataSetObserver dataSetObserver) {
            this.f33452a.registerDataSetObserver(dataSetObserver);
        }

        @Override // android.database.Cursor
        public final boolean requery() {
            return this.f33452a.requery();
        }

        @Override // android.database.Cursor
        public final Bundle respond(Bundle bundle) {
            return this.f33452a.respond(bundle);
        }

        @Override // android.database.Cursor
        public final void setExtras(@NotNull Bundle extras) {
            Intrinsics.checkNotNullParameter(extras, "extras");
            int i10 = e.f35740a;
            Cursor cursor = this.f33452a;
            Intrinsics.checkNotNullParameter(cursor, "cursor");
            Intrinsics.checkNotNullParameter(extras, "extras");
            cursor.setExtras(extras);
        }

        @Override // android.database.Cursor
        public final void setNotificationUri(ContentResolver contentResolver, Uri uri) {
            this.f33452a.setNotificationUri(contentResolver, uri);
        }

        @Override // android.database.Cursor
        public final void setNotificationUris(@NotNull ContentResolver cr, @NotNull List<? extends Uri> uris) {
            Intrinsics.checkNotNullParameter(cr, "cr");
            Intrinsics.checkNotNullParameter(uris, "uris");
            f.b(this.f33452a, cr, uris);
        }

        @Override // android.database.Cursor
        public final void unregisterContentObserver(ContentObserver contentObserver) {
            this.f33452a.unregisterContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public final void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            this.f33452a.unregisterDataSetObserver(dataSetObserver);
        }
    }

    public b(@NotNull h delegateOpenHelper, @NotNull p207n1.a autoCloser) {
        Intrinsics.checkNotNullParameter(delegateOpenHelper, "delegate");
        Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
        this.f33440a = delegateOpenHelper;
        this.f33441b = autoCloser;
        autoCloser.getClass();
        Intrinsics.checkNotNullParameter(delegateOpenHelper, "delegateOpenHelper");
        Intrinsics.checkNotNullParameter(delegateOpenHelper, "<set-?>");
        autoCloser.f33428a = delegateOpenHelper;
        this.f33442c = new a(autoCloser);
    }

    @Override // p207n1.f
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final h getF33440a() {
        return this.f33440a;
    }

    @Override // p287s1.h
    @NotNull
    public final g c0() {
        a aVar = this.f33442c;
        aVar.f33443a.b(p207n1.c.f33454a);
        return aVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f33442c.close();
    }

    @Override // p287s1.h
    @Nullable
    /* JADX INFO: renamed from: getDatabaseName */
    public final String getF15969b() {
        return this.f33440a.getF15969b();
    }

    @Override // p287s1.h
    public final void setWriteAheadLoggingEnabled(boolean z10) {
        this.f33440a.setWriteAheadLoggingEnabled(z10);
    }
}
