package z6;

import V6.b;
import Y6.i;
import Z6.o;
import Z6.p;
import Z6.q;
import Z6.r;
import Z6.t;
import android.content.ContentResolver;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import java.util.HashMap;
import kotlin.jvm.internal.k;
import l0.AbstractActivityC0918A;
import org.apache.tika.utils.StringUtils;
import q.f1;
import r2.AbstractC1198l;

/* renamed from: z6.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1566a implements b, p, W6.a, t {

    /* renamed from: a, reason: collision with root package name */
    public r f18062a;

    /* renamed from: b, reason: collision with root package name */
    public AbstractActivityC0918A f18063b;

    /* renamed from: c, reason: collision with root package name */
    public i f18064c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f18065d;

    @Override // Z6.t
    public final boolean onActivityResult(int i9, int i10, Intent intent) {
        ContentResolver contentResolver;
        Cursor query;
        if (i9 != 2015) {
            return false;
        }
        if (i10 == -1) {
            if ((intent != null ? intent.getData() : null) != null) {
                try {
                    Uri data = intent.getData();
                    k.c(data);
                    AbstractActivityC0918A abstractActivityC0918A = this.f18063b;
                    if (abstractActivityC0918A != null && (contentResolver = abstractActivityC0918A.getContentResolver()) != null && (query = contentResolver.query(data, new String[]{"display_name", "data1"}, null, null, null)) != null) {
                        try {
                            if (query.moveToFirst()) {
                                int columnIndex = query.getColumnIndex("display_name");
                                int columnIndex2 = query.getColumnIndex("data1");
                                if (columnIndex != -1 && columnIndex2 != -1) {
                                    String string = query.getString(columnIndex);
                                    String str = StringUtils.EMPTY;
                                    if (string == null) {
                                        string = StringUtils.EMPTY;
                                    }
                                    String string2 = query.getString(columnIndex2);
                                    if (string2 != null) {
                                        str = string2;
                                    }
                                    HashMap hashMap = new HashMap();
                                    hashMap.put("fullName", string);
                                    hashMap.put("phoneNumbers", AbstractC1198l.m(str));
                                    if (this.f18065d) {
                                        hashMap.put("selectedPhoneNumber", str);
                                    }
                                    i iVar = this.f18064c;
                                    if (iVar != null) {
                                        iVar.c(hashMap);
                                    }
                                    this.f18064c = null;
                                    query.close();
                                    return true;
                                }
                                i iVar2 = this.f18064c;
                                if (iVar2 != null) {
                                    iVar2.a(null, "invalid_cursor", "Could not find required columns in contact data");
                                }
                                this.f18064c = null;
                                query.close();
                                return true;
                            }
                            query.close();
                        } finally {
                        }
                    }
                    i iVar3 = this.f18064c;
                    if (iVar3 != null) {
                        iVar3.a(null, "no_contact", "Could not read contact data");
                    }
                    this.f18064c = null;
                    return true;
                } catch (Exception e9) {
                    i iVar4 = this.f18064c;
                    if (iVar4 != null) {
                        iVar4.a(null, "contact_picker_error", e9.getMessage());
                    }
                    this.f18064c = null;
                    return true;
                }
            }
        }
        i iVar5 = this.f18064c;
        if (iVar5 != null) {
            iVar5.c(null);
        }
        this.f18064c = null;
        return true;
    }

    @Override // W6.a
    public final void onAttachedToActivity(W6.b binding) {
        k.f(binding, "binding");
        f1 f1Var = (f1) binding;
        this.f18063b = (AbstractActivityC0918A) f1Var.f15288a;
        f1Var.a(this);
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a flutterPluginBinding) {
        k.f(flutterPluginBinding, "flutterPluginBinding");
        r rVar = new r(flutterPluginBinding.f7107b.f5321c, "flutter_native_contact_picker");
        this.f18062a = rVar;
        rVar.b(this);
    }

    @Override // W6.a
    public final void onDetachedFromActivity() {
        this.f18063b = null;
    }

    @Override // W6.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.f18063b = null;
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a binding) {
        k.f(binding, "binding");
        r rVar = this.f18062a;
        if (rVar != null) {
            rVar.b(null);
        } else {
            k.k("channel");
            throw null;
        }
    }

    @Override // Z6.p
    public final void onMethodCall(o call, q qVar) {
        k.f(call, "call");
        String str = call.f8214a;
        if (!k.a(str, "selectContact") && !k.a(str, "selectPhoneNumber")) {
            ((i) qVar).b();
            return;
        }
        i iVar = this.f18064c;
        if (iVar != null) {
            iVar.a(null, "multiple_requests", "Cancelled by a second request.");
            this.f18064c = null;
        }
        this.f18064c = (i) qVar;
        this.f18065d = k.a(str, "selectPhoneNumber");
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("vnd.android.cursor.dir/phone_v2");
            AbstractActivityC0918A abstractActivityC0918A = this.f18063b;
            if (abstractActivityC0918A != null) {
                abstractActivityC0918A.startActivityForResult(intent, 2015);
            }
        } catch (Exception unused) {
            i iVar2 = this.f18064c;
            if (iVar2 != null) {
                iVar2.a(null, "intent_error", "Could not launch contact picker");
            }
            this.f18064c = null;
        }
    }

    @Override // W6.a
    public final void onReattachedToActivityForConfigChanges(W6.b binding) {
        k.f(binding, "binding");
        f1 f1Var = (f1) binding;
        this.f18063b = (AbstractActivityC0918A) f1Var.f15288a;
        f1Var.a(this);
    }
}
