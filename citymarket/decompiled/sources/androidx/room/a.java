package androidx.room;

import android.content.Context;
import androidx.room.h;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import t0.c;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final c.InterfaceC0289c f4456a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f4457b;

    /* renamed from: c, reason: collision with root package name */
    public final String f4458c;

    /* renamed from: d, reason: collision with root package name */
    public final h.d f4459d;

    /* renamed from: e, reason: collision with root package name */
    public final List f4460e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f4461f;

    /* renamed from: g, reason: collision with root package name */
    public final h.c f4462g;

    /* renamed from: h, reason: collision with root package name */
    public final Executor f4463h;

    /* renamed from: i, reason: collision with root package name */
    public final Executor f4464i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f4465j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f4466k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f4467l;

    /* renamed from: m, reason: collision with root package name */
    private final Set f4468m;

    /* renamed from: n, reason: collision with root package name */
    public final String f4469n;

    /* renamed from: o, reason: collision with root package name */
    public final File f4470o;

    public a(Context context, String str, c.InterfaceC0289c interfaceC0289c, h.d dVar, List list, boolean z10, h.c cVar, Executor executor, Executor executor2, boolean z11, boolean z12, boolean z13, Set set, String str2, File file) {
        this.f4456a = interfaceC0289c;
        this.f4457b = context;
        this.f4458c = str;
        this.f4459d = dVar;
        this.f4460e = list;
        this.f4461f = z10;
        this.f4462g = cVar;
        this.f4463h = executor;
        this.f4464i = executor2;
        this.f4465j = z11;
        this.f4466k = z12;
        this.f4467l = z13;
        this.f4468m = set;
        this.f4469n = str2;
        this.f4470o = file;
    }

    public boolean a(int i10, int i11) {
        if ((i10 > i11 && this.f4467l) || !this.f4466k) {
            return false;
        }
        Set set = this.f4468m;
        return set == null || !set.contains(Integer.valueOf(i10));
    }
}
