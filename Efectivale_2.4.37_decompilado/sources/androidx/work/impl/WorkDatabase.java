package androidx.work.impl;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.room.Database;
import androidx.room.TypeConverters;
import androidx.room.e;
import androidx.room.f;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.work.impl.a;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.PreferenceDao;
import androidx.work.impl.model.SystemIdInfoDao;
import androidx.work.impl.model.WorkNameDao;
import androidx.work.impl.model.WorkProgressDao;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.WorkTagDao;
import g0.c;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@TypeConverters
@Database
@RestrictTo
/* loaded from: classes.dex */
public abstract class WorkDatabase extends f {

    /* renamed from: l, reason: collision with root package name */
    private static final long f4988l = TimeUnit.DAYS.toMillis(1);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements SupportSQLiteOpenHelper.Factory {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f4989a;

        a(Context context) {
            this.f4989a = context;
        }

        @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Factory
        public SupportSQLiteOpenHelper a(SupportSQLiteOpenHelper.b bVar) {
            SupportSQLiteOpenHelper.b.a a7 = SupportSQLiteOpenHelper.b.a(this.f4989a);
            a7.c(bVar.f4455b).b(bVar.f4456c).d(true);
            return new c().a(a7.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b extends f.b {
        b() {
        }

        @Override // androidx.room.f.b
        public void c(SupportSQLiteDatabase supportSQLiteDatabase) {
            super.c(supportSQLiteDatabase);
            supportSQLiteDatabase.d();
            try {
                supportSQLiteDatabase.k(WorkDatabase.w());
                supportSQLiteDatabase.E();
            } finally {
                supportSQLiteDatabase.L();
            }
        }
    }

    public static WorkDatabase s(Context context, Executor executor, boolean z6) {
        f.a a7;
        if (z6) {
            a7 = e.c(context, WorkDatabase.class).c();
        } else {
            a7 = e.a(context, WorkDatabase.class, k0.f.d());
            a7.f(new a(context));
        }
        return (WorkDatabase) a7.g(executor).a(u()).b(androidx.work.impl.a.f4998a).b(new a.h(context, 2, 3)).b(androidx.work.impl.a.f4999b).b(androidx.work.impl.a.f5000c).b(new a.h(context, 5, 6)).b(androidx.work.impl.a.f5001d).b(androidx.work.impl.a.f5002e).b(androidx.work.impl.a.f5003f).b(new a.i(context)).b(new a.h(context, 10, 11)).b(androidx.work.impl.a.f5004g).e().d();
    }

    static f.b u() {
        return new b();
    }

    static long v() {
        return System.currentTimeMillis() - f4988l;
    }

    static String w() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (period_start_time + minimum_retention_duration) < " + v() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }

    public abstract WorkProgressDao A();

    public abstract WorkSpecDao B();

    public abstract WorkTagDao C();

    public abstract DependencyDao t();

    public abstract PreferenceDao x();

    public abstract SystemIdInfoDao y();

    public abstract WorkNameDao z();
}
