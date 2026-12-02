package androidx.room;

import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.io.File;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class i implements SupportSQLiteOpenHelper.Factory {

    /* renamed from: a, reason: collision with root package name */
    private final String f4434a;

    /* renamed from: b, reason: collision with root package name */
    private final File f4435b;

    /* renamed from: c, reason: collision with root package name */
    private final SupportSQLiteOpenHelper.Factory f4436c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(String str, File file, SupportSQLiteOpenHelper.Factory factory) {
        this.f4434a = str;
        this.f4435b = file;
        this.f4436c = factory;
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Factory
    public SupportSQLiteOpenHelper a(SupportSQLiteOpenHelper.b bVar) {
        return new h(bVar.f4454a, this.f4434a, this.f4435b, bVar.f4456c.f4453a, this.f4436c.a(bVar));
    }
}
