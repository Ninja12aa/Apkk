package okio;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class l extends j {

    @NotNull
    private final j delegate;

    public l(j jVar) {
        s5.h.f(jVar, "delegate");
        this.delegate = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0 c(l lVar, o0 o0Var) {
        s5.h.f(o0Var, "it");
        return lVar.onPathResult(o0Var, "listRecursively");
    }

    @Override // okio.j
    @NotNull
    public Sink appendingSink(@NotNull o0 o0Var, boolean z6) {
        s5.h.f(o0Var, "file");
        return this.delegate.appendingSink(onPathParameter(o0Var, "appendingSink", "file"), z6);
    }

    @Override // okio.j
    public void atomicMove(@NotNull o0 o0Var, @NotNull o0 o0Var2) {
        s5.h.f(o0Var, "source");
        s5.h.f(o0Var2, "target");
        this.delegate.atomicMove(onPathParameter(o0Var, "atomicMove", "source"), onPathParameter(o0Var2, "atomicMove", "target"));
    }

    @Override // okio.j
    @NotNull
    public o0 canonicalize(@NotNull o0 o0Var) {
        s5.h.f(o0Var, "path");
        return onPathResult(this.delegate.canonicalize(onPathParameter(o0Var, "canonicalize", "path")), "canonicalize");
    }

    @Override // okio.j, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    @Override // okio.j
    public void createDirectory(@NotNull o0 o0Var, boolean z6) {
        s5.h.f(o0Var, "dir");
        this.delegate.createDirectory(onPathParameter(o0Var, "createDirectory", "dir"), z6);
    }

    @Override // okio.j
    public void createSymlink(@NotNull o0 o0Var, @NotNull o0 o0Var2) {
        s5.h.f(o0Var, "source");
        s5.h.f(o0Var2, "target");
        this.delegate.createSymlink(onPathParameter(o0Var, "createSymlink", "source"), onPathParameter(o0Var2, "createSymlink", "target"));
    }

    @JvmName
    @NotNull
    public final j delegate() {
        return this.delegate;
    }

    @Override // okio.j
    public void delete(@NotNull o0 o0Var, boolean z6) {
        s5.h.f(o0Var, "path");
        this.delegate.delete(onPathParameter(o0Var, "delete", "path"), z6);
    }

    @Override // okio.j
    @NotNull
    public List<o0> list(@NotNull o0 o0Var) {
        s5.h.f(o0Var, "dir");
        List list = this.delegate.list(onPathParameter(o0Var, "list", "dir"));
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(onPathResult((o0) it.next(), "list"));
        }
        kotlin.collections.m.u(arrayList);
        return arrayList;
    }

    @Override // okio.j
    @Nullable
    public List<o0> listOrNull(@NotNull o0 o0Var) {
        s5.h.f(o0Var, "dir");
        List listOrNull = this.delegate.listOrNull(onPathParameter(o0Var, "listOrNull", "dir"));
        if (listOrNull == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listOrNull.iterator();
        while (it.hasNext()) {
            arrayList.add(onPathResult((o0) it.next(), "listOrNull"));
        }
        kotlin.collections.m.u(arrayList);
        return arrayList;
    }

    @Override // okio.j
    @NotNull
    public Sequence<o0> listRecursively(@NotNull o0 o0Var, boolean z6) {
        s5.h.f(o0Var, "dir");
        return w5.g.m(this.delegate.listRecursively(onPathParameter(o0Var, "listRecursively", "dir"), z6), new Function1() { // from class: okio.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                o0 c7;
                c7 = l.c(l.this, (o0) obj);
                return c7;
            }
        });
    }

    @Override // okio.j
    @Nullable
    public i metadataOrNull(@NotNull o0 o0Var) {
        s5.h.f(o0Var, "path");
        i metadataOrNull = this.delegate.metadataOrNull(onPathParameter(o0Var, "metadataOrNull", "path"));
        if (metadataOrNull == null) {
            return null;
        }
        if (metadataOrNull.d() == null) {
            return metadataOrNull;
        }
        return i.b(metadataOrNull, false, false, onPathResult(metadataOrNull.d(), "metadataOrNull"), null, null, null, null, null, 251, null);
    }

    @NotNull
    public o0 onPathParameter(@NotNull o0 o0Var, @NotNull String str, @NotNull String str2) {
        s5.h.f(o0Var, "path");
        s5.h.f(str, "functionName");
        s5.h.f(str2, "parameterName");
        return o0Var;
    }

    @NotNull
    public o0 onPathResult(@NotNull o0 o0Var, @NotNull String str) {
        s5.h.f(o0Var, "path");
        s5.h.f(str, "functionName");
        return o0Var;
    }

    @Override // okio.j
    @NotNull
    public h openReadOnly(@NotNull o0 o0Var) {
        s5.h.f(o0Var, "file");
        return this.delegate.openReadOnly(onPathParameter(o0Var, "openReadOnly", "file"));
    }

    @Override // okio.j
    @NotNull
    public h openReadWrite(@NotNull o0 o0Var, boolean z6, boolean z7) {
        s5.h.f(o0Var, "file");
        return this.delegate.openReadWrite(onPathParameter(o0Var, "openReadWrite", "file"), z6, z7);
    }

    @Override // okio.j
    public Sink sink(o0 o0Var, boolean z6) {
        s5.h.f(o0Var, "file");
        return this.delegate.sink(onPathParameter(o0Var, "sink", "file"), z6);
    }

    @Override // okio.j
    @NotNull
    public Source source(@NotNull o0 o0Var) {
        s5.h.f(o0Var, "file");
        return this.delegate.source(onPathParameter(o0Var, "source", "file"));
    }

    @NotNull
    public String toString() {
        return s5.q.a(getClass()).a() + '(' + this.delegate + ')';
    }
}
