package androidx.room;

import android.content.Context;
import androidx.room.f;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final SupportSQLiteOpenHelper.Factory f4325a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f4326b;

    /* renamed from: c, reason: collision with root package name */
    public final String f4327c;

    /* renamed from: d, reason: collision with root package name */
    public final f.d f4328d;

    /* renamed from: e, reason: collision with root package name */
    public final List f4329e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f4330f;

    /* renamed from: g, reason: collision with root package name */
    public final f.c f4331g;

    /* renamed from: h, reason: collision with root package name */
    public final Executor f4332h;

    /* renamed from: i, reason: collision with root package name */
    public final Executor f4333i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f4334j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f4335k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f4336l;

    /* renamed from: m, reason: collision with root package name */
    private final Set f4337m;

    /* renamed from: n, reason: collision with root package name */
    public final String f4338n;

    /* renamed from: o, reason: collision with root package name */
    public final File f4339o;

    public a(Context context, String str, SupportSQLiteOpenHelper.Factory factory, f.d dVar, List list, boolean z6, f.c cVar, Executor executor, Executor executor2, boolean z7, boolean z8, boolean z9, Set set, String str2, File file) {
        this.f4325a = factory;
        this.f4326b = context;
        this.f4327c = str;
        this.f4328d = dVar;
        this.f4329e = list;
        this.f4330f = z6;
        this.f4331g = cVar;
        this.f4332h = executor;
        this.f4333i = executor2;
        this.f4334j = z7;
        this.f4335k = z8;
        this.f4336l = z9;
        this.f4337m = set;
        this.f4338n = str2;
        this.f4339o = file;
    }

    public boolean a(int i6, int i7) {
        Set set;
        if ((i6 > i7 && this.f4336l) || !this.f4335k || ((set = this.f4337m) != null && set.contains(Integer.valueOf(i6)))) {
            return false;
        }
        return true;
    }
}
