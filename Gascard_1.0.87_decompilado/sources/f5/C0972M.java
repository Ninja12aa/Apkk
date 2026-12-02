package f5;

import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.lang.reflect.Field;
import n0.AbstractC1472t;
import n0.T;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f5.M, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0972M implements io.flutter.plugin.common.d {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ V0.a f7516H;

    public C0972M(V0.a aVar) {
        this.f7516H = aVar;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        Bundle bundle;
        V0.a aVar = this.f7516H;
        F3.j jVar = (F3.j) aVar.f4559M;
        if (jVar != null) {
            String str = methodCall.f7810a;
            Object obj = methodCall.f7811b;
            char c6 = 65535;
            switch (str.hashCode()) {
                case -1779068172:
                    if (str.equals("TextInput.setPlatformViewClient")) {
                        c6 = 0;
                        break;
                    }
                    break;
                case -1015421462:
                    if (str.equals("TextInput.setEditingState")) {
                        c6 = 1;
                        break;
                    }
                    break;
                case -37561188:
                    if (str.equals("TextInput.setClient")) {
                        c6 = 2;
                        break;
                    }
                    break;
                case 270476819:
                    if (str.equals("TextInput.hide")) {
                        c6 = 3;
                        break;
                    }
                    break;
                case 270803918:
                    if (str.equals("TextInput.show")) {
                        c6 = 4;
                        break;
                    }
                    break;
                case 649192816:
                    if (str.equals("TextInput.sendAppPrivateCommand")) {
                        c6 = 5;
                        break;
                    }
                    break;
                case 1204752139:
                    if (str.equals("TextInput.setEditableSizeAndTransform")) {
                        c6 = 6;
                        break;
                    }
                    break;
                case 1727570905:
                    if (str.equals("TextInput.finishAutofillContext")) {
                        c6 = 7;
                        break;
                    }
                    break;
                case 1904427655:
                    if (str.equals("TextInput.clearClient")) {
                        c6 = '\b';
                        break;
                    }
                    break;
                case 2113369584:
                    if (str.equals("TextInput.requestAutofill")) {
                        c6 = '\t';
                        break;
                    }
                    break;
            }
            switch (c6) {
                case 0:
                    try {
                        JSONObject jSONObject = (JSONObject) obj;
                        ((F3.j) aVar.f4559M).k(jSONObject.getInt("platformViewId"), jSONObject.optBoolean("usesVirtualDisplay", false));
                        ((io.flutter.plugin.common.a) result).a(null);
                        return;
                    } catch (JSONException e5) {
                        ((io.flutter.plugin.common.a) result).c("error", e5.getMessage(), null);
                        return;
                    }
                case 1:
                    try {
                        jVar.j(C0976Q.a((JSONObject) obj));
                        ((io.flutter.plugin.common.a) result).a(null);
                        return;
                    } catch (JSONException e6) {
                        ((io.flutter.plugin.common.a) result).c("error", e6.getMessage(), null);
                        return;
                    }
                case 2:
                    try {
                        JSONArray jSONArray = (JSONArray) obj;
                        ((F3.j) aVar.f4559M).h(jSONArray.getInt(0), C0973N.a(jSONArray.getJSONObject(1)));
                        ((io.flutter.plugin.common.a) result).a(null);
                        return;
                    } catch (NoSuchFieldException | JSONException e7) {
                        ((io.flutter.plugin.common.a) result).c("error", e7.getMessage(), null);
                        return;
                    }
                case 3:
                    io.flutter.plugin.editing.l lVar = (io.flutter.plugin.editing.l) jVar.f994a;
                    if (((io.flutter.plugin.editing.k) lVar.f7869e.f748b) == io.flutter.plugin.editing.k.PHYSICAL_DISPLAY_PLATFORM_VIEW) {
                        lVar.f();
                    } else {
                        View view = lVar.f7865a;
                        lVar.f();
                        lVar.f7866b.hideSoftInputFromWindow(view.getApplicationWindowToken(), 0);
                    }
                    ((io.flutter.plugin.common.a) result).a(null);
                    return;
                case 4:
                    io.flutter.plugin.editing.l lVar2 = (io.flutter.plugin.editing.l) jVar.f994a;
                    InputMethodManager inputMethodManager = lVar2.f7866b;
                    View view2 = lVar2.f7865a;
                    C0973N c0973n = lVar2.f7870f;
                    if (c0973n != null && c0973n.f7523g.f7529a == EnumC0977S.NONE) {
                        lVar2.f();
                        inputMethodManager.hideSoftInputFromWindow(view2.getApplicationWindowToken(), 0);
                    } else {
                        view2.requestFocus();
                        inputMethodManager.showSoftInput(view2, 0);
                    }
                    ((io.flutter.plugin.common.a) result).a(null);
                    return;
                case 5:
                    try {
                        JSONObject jSONObject2 = (JSONObject) obj;
                        String string = jSONObject2.getString("action");
                        String string2 = jSONObject2.getString("data");
                        if (string2 != null && !string2.isEmpty()) {
                            bundle = new Bundle();
                            bundle.putString("data", string2);
                        } else {
                            bundle = null;
                        }
                        io.flutter.plugin.editing.l lVar3 = (io.flutter.plugin.editing.l) ((F3.j) aVar.f4559M).f994a;
                        lVar3.f7866b.sendAppPrivateCommand(lVar3.f7865a, string, bundle);
                        ((io.flutter.plugin.common.a) result).a(null);
                        return;
                    } catch (JSONException e8) {
                        ((io.flutter.plugin.common.a) result).c("error", e8.getMessage(), null);
                        return;
                    }
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    try {
                        JSONObject jSONObject3 = (JSONObject) obj;
                        double d6 = jSONObject3.getDouble("width");
                        double d7 = jSONObject3.getDouble("height");
                        JSONArray jSONArray2 = jSONObject3.getJSONArray("transform");
                        double[] dArr = new double[16];
                        for (int i6 = 0; i6 < 16; i6++) {
                            dArr[i6] = jSONArray2.getDouble(i6);
                        }
                        ((F3.j) aVar.f4559M).i(d6, d7, dArr);
                        ((io.flutter.plugin.common.a) result).a(null);
                        return;
                    } catch (JSONException e9) {
                        ((io.flutter.plugin.common.a) result).c("error", e9.getMessage(), null);
                        return;
                    }
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    jVar.c(((Boolean) obj).booleanValue());
                    ((io.flutter.plugin.common.a) result).a(null);
                    return;
                case '\b':
                    io.flutter.plugin.editing.l lVar4 = (io.flutter.plugin.editing.l) jVar.f994a;
                    View view3 = lVar4.f7865a;
                    io.flutter.plugin.editing.k kVar = (io.flutter.plugin.editing.k) lVar4.f7869e.f748b;
                    io.flutter.plugin.editing.k kVar2 = io.flutter.plugin.editing.k.VIRTUAL_DISPLAY_PLATFORM_VIEW;
                    if (kVar != kVar2) {
                        lVar4.f7872h.e(lVar4);
                        lVar4.f();
                        lVar4.f7870f = null;
                        lVar4.g(null);
                        io.flutter.plugin.editing.k kVar3 = io.flutter.plugin.editing.k.NO_TARGET;
                        lVar4.f7869e = new D3.b(0, kVar3);
                        if (kVar3 == kVar2) {
                            lVar4.f7879p = false;
                        }
                        lVar4.f7876m = null;
                        Field field = n0.z.f12105a;
                        T a6 = AbstractC1472t.a(view3);
                        if (a6 != null && !a6.f12062a.n(8)) {
                            lVar4.f7866b.restartInput(view3);
                        }
                    }
                    ((io.flutter.plugin.common.a) result).a(null);
                    return;
                case '\t':
                    io.flutter.plugin.editing.l.b((io.flutter.plugin.editing.l) jVar.f994a);
                    ((io.flutter.plugin.common.a) result).a(null);
                    return;
                default:
                    ((io.flutter.plugin.common.a) result).b();
                    return;
            }
        }
    }
}
