package S5;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: S5.e6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1077e6 implements P2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f7282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s6 f7283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p6 f7284c;

    public C1077e6(p6 p6Var, String str, s6 s6Var) {
        this.f7282a = str;
        this.f7283b = s6Var;
        Objects.requireNonNull(p6Var);
        this.f7284c = p6Var;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001d A[Catch: all -> 0x000b, TRY_ENTER, TryCatch #0 {all -> 0x000b, blocks: (B:4:0x0008, B:20:0x0058, B:23:0x007c, B:14:0x001d, B:16:0x0045, B:18:0x0050, B:19:0x0054), top: B:28:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0045 A[Catch: all -> 0x000b, TryCatch #0 {all -> 0x000b, blocks: (B:4:0x0008, B:20:0x0058, B:23:0x007c, B:14:0x001d, B:16:0x0045, B:18:0x0050, B:19:0x0054), top: B:28:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0050 A[Catch: all -> 0x000b, TryCatch #0 {all -> 0x000b, blocks: (B:4:0x0008, B:20:0x0058, B:23:0x007c, B:14:0x001d, B:16:0x0045, B:18:0x0050, B:19:0x0054), top: B:28:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0054 A[Catch: all -> 0x000b, TryCatch #0 {all -> 0x000b, blocks: (B:4:0x0008, B:20:0x0058, B:23:0x007c, B:14:0x001d, B:16:0x0045, B:18:0x0050, B:19:0x0054), top: B:28:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0058 A[Catch: all -> 0x000b, PHI: r6
      0x0058: PHI (r6v8 int) = (r6v2 int), (r6v0 int) binds: [B:13:0x001b, B:11:0x0018] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x000b, blocks: (B:4:0x0008, B:20:0x0058, B:23:0x007c, B:14:0x001d, B:16:0x0045, B:18:0x0050, B:19:0x0054), top: B:28:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x007b  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // S5.P2
    public final void a(String str, int i10, Throwable th, byte[] bArr, Map map) {
        S2 s10;
        com.google.android.gms.internal.measurement.G6 g10;
        String strSubstring;
        Object obj;
        p6 p6Var = this.f7284c;
        Dc.a.o(p6Var);
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } finally {
                p6Var.f7526v = false;
                p6Var.P();
            }
        }
        s6 s6Var = this.f7283b;
        String str2 = this.f7282a;
        if (i10 == 200) {
            if (th == null) {
                com.google.android.gms.internal.measurement.G6 g11 = p6Var.f7507c;
                p6.V(g11);
                g11.s(Long.valueOf(s6Var.f7611a));
                p6Var.c().f7003n.c(str2, Integer.valueOf(i10), "Successfully uploaded batch from upload queue. appId, status");
                s10 = p6Var.f7506b;
                p6.V(s10);
                if (s10.l()) {
                    g10 = p6Var.f7507c;
                    p6.V(g10);
                    if (g10.r(str2)) {
                        p6Var.u(str2);
                    } else {
                        p6Var.O();
                    }
                } else {
                    p6Var.O();
                }
            } else {
                String str3 = new String(bArr, StandardCharsets.UTF_8);
                strSubstring = str3.substring(0, Math.min(32, str3.length()));
                L2 l9 = p6Var.c().f7000k;
                Integer numValueOf = Integer.valueOf(i10);
                obj = th;
                if (th == null) {
                    obj = strSubstring;
                }
                l9.d("Network upload failed. Will retry later. appId, status, error", str2, numValueOf, obj);
                com.google.android.gms.internal.measurement.G6 g12 = p6Var.f7507c;
                p6.V(g12);
                g12.w(Long.valueOf(s6Var.f7611a));
                p6Var.O();
            }
        } else if (i10 == 204) {
            i10 = 204;
            if (th == null) {
                com.google.android.gms.internal.measurement.G6 g13 = p6Var.f7507c;
                p6.V(g13);
                g13.s(Long.valueOf(s6Var.f7611a));
                p6Var.c().f7003n.c(str2, Integer.valueOf(i10), "Successfully uploaded batch from upload queue. appId, status");
                s10 = p6Var.f7506b;
                p6.V(s10);
                if (s10.l()) {
                    g10 = p6Var.f7507c;
                    p6.V(g10);
                    if (g10.r(str2)) {
                        p6Var.u(str2);
                    } else {
                        p6Var.O();
                    }
                } else {
                    p6Var.O();
                }
            } else {
                String str4 = new String(bArr, StandardCharsets.UTF_8);
                strSubstring = str4.substring(0, Math.min(32, str4.length()));
                L2 l10 = p6Var.c().f7000k;
                Integer numValueOf2 = Integer.valueOf(i10);
                obj = th;
                if (th == null) {
                    obj = strSubstring;
                }
                l10.d("Network upload failed. Will retry later. appId, status, error", str2, numValueOf2, obj);
                com.google.android.gms.internal.measurement.G6 g14 = p6Var.f7507c;
                p6.V(g14);
                g14.w(Long.valueOf(s6Var.f7611a));
                p6Var.O();
            }
        } else {
            String str5 = new String(bArr, StandardCharsets.UTF_8);
            strSubstring = str5.substring(0, Math.min(32, str5.length()));
            L2 l11 = p6Var.c().f7000k;
            Integer numValueOf3 = Integer.valueOf(i10);
            obj = th;
            if (th == null) {
                obj = strSubstring;
            }
            l11.d("Network upload failed. Will retry later. appId, status, error", str2, numValueOf3, obj);
            com.google.android.gms.internal.measurement.G6 g15 = p6Var.f7507c;
            p6.V(g15);
            g15.w(Long.valueOf(s6Var.f7611a));
            p6Var.O();
        }
    }
}
