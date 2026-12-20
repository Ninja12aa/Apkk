package db;

import java.util.List;

/* loaded from: classes3.dex */
public interface l {

    /* renamed from: b, reason: collision with root package name */
    public static final a f26426b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    public static final l f26425a = new a.C0193a();

    public static final class a {

        /* renamed from: db.l$a$a, reason: collision with other inner class name */
        private static final class C0193a implements l {
            @Override // db.l
            public boolean a(int i10, List list) {
                aa.k.f(list, "requestHeaders");
                return true;
            }

            @Override // db.l
            public boolean b(int i10, List list, boolean z10) {
                aa.k.f(list, "responseHeaders");
                return true;
            }

            @Override // db.l
            public boolean c(int i10, kb.h hVar, int i11, boolean z10) {
                aa.k.f(hVar, "source");
                hVar.skip(i11);
                return true;
            }

            @Override // db.l
            public void d(int i10, b bVar) {
                aa.k.f(bVar, "errorCode");
            }
        }

        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    boolean a(int i10, List list);

    boolean b(int i10, List list, boolean z10);

    boolean c(int i10, kb.h hVar, int i11, boolean z10);

    void d(int i10, b bVar);
}
