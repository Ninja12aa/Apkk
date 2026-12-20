package p257q3;

import android.content.SharedPreferences;
import p161k2.c;
import p193m3.n;
import p304t2.a;
import p353w3.e;
import p400z3.d;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34894a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f34895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A3.b f34896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p241p3.a f34897d;

    public /* synthetic */ b(c cVar, A3.b bVar, String str) {
        this.f34897d = cVar;
        this.f34896c = bVar;
        this.f34895b = str;
    }

    public /* synthetic */ b(e eVar, String str, A3.b bVar) {
        this.f34897d = eVar;
        this.f34895b = str;
        this.f34896c = bVar;
    }

    @Override // p304t2.a
    public final void a(Throwable th) {
        A3.b bVar = this.f34896c;
        String str = this.f34895b;
        p241p3.a aVar = this.f34897d;
        switch (this.f34894a) {
            case 0:
                c cVar = (c) aVar;
                if (th == null) {
                    SharedPreferences.Editor editorEdit = cVar.f34898a.edit();
                    editorEdit.putString("MOBILE_ENGAGE_APPLICATION_CODE", str);
                    editorEdit.apply();
                    c cVar2 = c.f31020a;
                    n.b().b(((p400z3.b) d.a()).f());
                    n.b().a(((p400z3.b) d.a()).h());
                    c.d().a(((p400z3.b) d.a()).e());
                    c.c().a(((p400z3.b) d.a()).d());
                } else {
                    SharedPreferences.Editor editorEdit2 = cVar.f34898a.edit();
                    editorEdit2.remove("MOBILE_ENGAGE_APPLICATION_CODE");
                    editorEdit2.apply();
                }
                bVar.invoke(null, th);
                break;
            default:
                ((e) aVar).f36800a.a(str);
                bVar.invoke(null, th);
                break;
        }
    }
}
