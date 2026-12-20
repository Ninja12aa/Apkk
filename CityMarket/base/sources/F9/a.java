package F9;

import Sb.p;
import Sb.q;
import Sb.r;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OperationModelStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LF9/a;", "Li9/i;", "LE9/e;", "LJ9/a;", "prefs", "<init>", "(LJ9/a;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a extends p136i9.i<E9.e> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull J9.a prefs) {
        super("operations", prefs);
        Intrinsics.checkNotNullParameter(prefs, "prefs");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p136i9.b
    public final p136i9.g s(JSONObject jSONObject) throws Exception {
        p136i9.g bVar = null;
        if (jSONObject == null) {
            S9.a.c("null jsonObject sent to OperationModelStore.create", null);
        } else if (jSONObject.has(Constants.NAME)) {
            String string = jSONObject.getString(Constants.NAME);
            String[] elements = {"login-user", "login-user-from-subscription"};
            Intrinsics.checkNotNullParameter(elements, "elements");
            Set setI = C2978n.I(elements);
            if (jSONObject.has("onesignalId") || setI.contains(string)) {
                String string2 = jSONObject.getString(Constants.NAME);
                if (string2 != null) {
                    switch (string2.hashCode()) {
                        case -1865677906:
                            if (string2.equals("delete-alias")) {
                                bVar = new Sb.b();
                                bVar.Q(jSONObject);
                            }
                            break;
                        case -1793763409:
                            if (string2.equals("login-user")) {
                                bVar = new Sb.f();
                                bVar.Q(jSONObject);
                            }
                            break;
                        case -1606689981:
                            if (string2.equals("track-purchase")) {
                                bVar = new Sb.n();
                                bVar.Q(jSONObject);
                            }
                            break;
                        case -1188793632:
                            if (string2.equals("set-property")) {
                                bVar = new Sb.k();
                                bVar.Q(jSONObject);
                            }
                            break;
                        case -1080179201:
                            if (string2.equals("delete-subscription")) {
                                bVar = new Sb.c();
                                bVar.Q(jSONObject);
                            }
                            break;
                        case -828599391:
                            if (string2.equals("update-subscription")) {
                                bVar = new r();
                                bVar.Q(jSONObject);
                            }
                            break;
                        case -713885378:
                            if (string2.equals("custom-event")) {
                                bVar = new Sb.m();
                                bVar.Q(jSONObject);
                            }
                            break;
                        case -516221659:
                            if (string2.equals("set-alias")) {
                                bVar = new Sb.j();
                                bVar.Q(jSONObject);
                            }
                            break;
                        case -92337283:
                            if (string2.equals("refresh-user")) {
                                bVar = new Sb.i();
                                bVar.Q(jSONObject);
                            }
                            break;
                        case 532599746:
                            if (string2.equals("login-user-from-subscription")) {
                                bVar = new Sb.e();
                                bVar.Q(jSONObject);
                            }
                            break;
                        case 846157390:
                            if (string2.equals("create-subscription")) {
                                bVar = new Sb.a();
                                bVar.Q(jSONObject);
                            }
                            break;
                        case 1707031487:
                            if (string2.equals("transfer-subscription")) {
                                bVar = new q();
                                bVar.Q(jSONObject);
                            }
                            break;
                        case 1763437688:
                            if (string2.equals("delete-tag")) {
                                bVar = new Sb.d();
                                bVar.Q(jSONObject);
                            }
                            break;
                        case 1852485538:
                            if (string2.equals("track-session-end")) {
                                bVar = new Sb.o();
                                bVar.Q(jSONObject);
                            }
                            break;
                        case 1983836079:
                            if (string2.equals("set-tag")) {
                                bVar = new Sb.l();
                                bVar.Q(jSONObject);
                            }
                            break;
                        case 2135250281:
                            if (string2.equals("track-session-start")) {
                                bVar = new p();
                                bVar.Q(jSONObject);
                            }
                            break;
                    }
                }
                throw new Exception(B.l.k("Unrecognized operation: ", string2));
            }
            S9.a.c(string + " jsonObject must have 'onesignalId' attribute", null);
        } else {
            S9.a.c("jsonObject must have 'name' attribute", null);
        }
        return bVar;
    }
}
