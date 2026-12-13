package u7;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.webkit.WebViewClient;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import o4.C1035e;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.utils.StringUtils;
import r2.AbstractC1198l;
import v0.C1373p;
import v7.InterfaceC1399c;
import x0.C1435b;
import x1.C1436a;
import y0.AbstractC1506a;
import y6.C1542b;
import y6.C1544d;

/* renamed from: u7.K, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1303K implements Z6.c, Z6.b, w4.d, a1.t, InterfaceC1399c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16593a;

    public /* synthetic */ C1303K(int i9) {
        this.f16593a = i9;
    }

    @Override // v7.InterfaceC1399c
    public boolean a(View view) {
        return view.hasFocus();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0318  */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v32, types: [android.text.Spannable, android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r1v4 */
    @Override // w4.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object apply(Object obj) {
        CharSequence charSequence;
        Bitmap bitmap;
        String str;
        float f9;
        int i9;
        String str2;
        float f10;
        int i10;
        String str3;
        int i11;
        int i12 = 3;
        int i13 = 2;
        boolean z8 = true;
        switch (this.f16593a) {
            case 4:
                C1373p c1373p = (C1373p) obj;
                return c1373p.f16983a + ": " + c1373p.f16984b;
            case 5:
            case 6:
            default:
                long j9 = ((C1436a) obj).f17439b;
                if (j9 == -9223372036854775807L) {
                    j9 = 0;
                }
                return Long.valueOf(j9);
            case 7:
                return Integer.valueOf(((C1435b) obj).f17418r);
            case 8:
                Bundle bundle = (Bundle) obj;
                ?? charSequence2 = bundle.getCharSequence(C1435b.f17395s);
                if (charSequence2 != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(C1435b.f17396t);
                    if (parcelableArrayList != null) {
                        charSequence2 = SpannableString.valueOf(charSequence2);
                        Iterator it = parcelableArrayList.iterator();
                        while (it.hasNext()) {
                            Bundle bundle2 = (Bundle) it.next();
                            int i14 = bundle2.getInt(x0.d.f17421a);
                            int i15 = bundle2.getInt(x0.d.f17422b);
                            int i16 = bundle2.getInt(x0.d.f17423c);
                            int i17 = bundle2.getInt(x0.d.f17424d, -1);
                            Bundle bundle3 = bundle2.getBundle(x0.d.f17425e);
                            if (i17 == 1) {
                                bundle3.getClass();
                                String string = bundle3.getString(x0.f.f17426c);
                                string.getClass();
                                charSequence2.setSpan(new x0.f(string, bundle3.getInt(x0.f.f17427d)), i14, i15, i16);
                            } else if (i17 == i13) {
                                bundle3.getClass();
                                charSequence2.setSpan(new x0.g(bundle3.getInt(x0.g.f17430d), bundle3.getInt(x0.g.f17431e), bundle3.getInt(x0.g.f17432f)), i14, i15, i16);
                            } else if (i17 == i12) {
                                charSequence2.setSpan(new x0.e(), i14, i15, i16);
                            } else if (i17 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(x0.h.f17436b);
                                string2.getClass();
                                charSequence2.setSpan(new x0.h(string2), i14, i15, i16);
                            }
                            i12 = 3;
                            i13 = 2;
                        }
                    }
                } else {
                    charSequence2 = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(C1435b.f17397u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(C1435b.f17398v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap2 = (Bitmap) bundle.getParcelable(C1435b.f17399w);
                if (bitmap2 != null) {
                    bitmap = bitmap2;
                } else {
                    byte[] byteArray = bundle.getByteArray(C1435b.f17400x);
                    if (byteArray == null) {
                        charSequence = charSequence2;
                        bitmap = null;
                        str = C1435b.f17401y;
                        if (bundle.containsKey(str)) {
                            String str4 = C1435b.f17402z;
                            if (bundle.containsKey(str4)) {
                                f9 = bundle.getFloat(str);
                                i9 = bundle.getInt(str4);
                                String str5 = C1435b.f17383A;
                                int i18 = bundle.containsKey(str5) ? bundle.getInt(str5) : Integer.MIN_VALUE;
                                String str6 = C1435b.f17384B;
                                float f11 = bundle.containsKey(str6) ? bundle.getFloat(str6) : -3.4028235E38f;
                                String str7 = C1435b.f17385C;
                                int i19 = bundle.containsKey(str7) ? bundle.getInt(str7) : Integer.MIN_VALUE;
                                str2 = C1435b.f17387E;
                                if (bundle.containsKey(str2)) {
                                    String str8 = C1435b.f17386D;
                                    if (bundle.containsKey(str8)) {
                                        f10 = bundle.getFloat(str2);
                                        i10 = bundle.getInt(str8);
                                        String str9 = C1435b.f17388F;
                                        float f12 = !bundle.containsKey(str9) ? bundle.getFloat(str9) : -3.4028235E38f;
                                        String str10 = C1435b.f17389G;
                                        float f13 = bundle.containsKey(str10) ? bundle.getFloat(str10) : -3.4028235E38f;
                                        str3 = C1435b.f17390H;
                                        if (bundle.containsKey(str3)) {
                                            i11 = -16777216;
                                            z8 = false;
                                        } else {
                                            i11 = bundle.getInt(str3);
                                        }
                                        int i20 = i11;
                                        boolean z9 = bundle.getBoolean(C1435b.f17391I, false) ? false : z8;
                                        String str11 = C1435b.f17392J;
                                        int i21 = bundle.containsKey(str11) ? bundle.getInt(str11) : Integer.MIN_VALUE;
                                        String str12 = C1435b.f17393K;
                                        float f14 = !bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f;
                                        String str13 = C1435b.f17394L;
                                        return new C1435b(charSequence, alignment2, alignment4, bitmap, f9, i9, i18, f11, i19, i10, f10, f12, f13, z9, i20, i21, f14, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
                                    }
                                }
                                f10 = -3.4028235E38f;
                                i10 = Integer.MIN_VALUE;
                                String str92 = C1435b.f17388F;
                                if (!bundle.containsKey(str92)) {
                                }
                                String str102 = C1435b.f17389G;
                                float f132 = bundle.containsKey(str102) ? bundle.getFloat(str102) : -3.4028235E38f;
                                str3 = C1435b.f17390H;
                                if (bundle.containsKey(str3)) {
                                }
                                int i202 = i11;
                                if (bundle.getBoolean(C1435b.f17391I, false)) {
                                }
                                String str112 = C1435b.f17392J;
                                int i212 = bundle.containsKey(str112) ? bundle.getInt(str112) : Integer.MIN_VALUE;
                                String str122 = C1435b.f17393K;
                                float f142 = !bundle.containsKey(str122) ? bundle.getFloat(str122) : 0.0f;
                                String str132 = C1435b.f17394L;
                                return new C1435b(charSequence, alignment2, alignment4, bitmap, f9, i9, i18, f11, i19, i10, f10, f12, f132, z9, i202, i212, f142, bundle.containsKey(str132) ? bundle.getInt(str132) : 0);
                            }
                        }
                        f9 = -3.4028235E38f;
                        i9 = Integer.MIN_VALUE;
                        String str52 = C1435b.f17383A;
                        if (bundle.containsKey(str52)) {
                        }
                        String str62 = C1435b.f17384B;
                        if (bundle.containsKey(str62)) {
                        }
                        String str72 = C1435b.f17385C;
                        if (bundle.containsKey(str72)) {
                        }
                        str2 = C1435b.f17387E;
                        if (bundle.containsKey(str2)) {
                        }
                        f10 = -3.4028235E38f;
                        i10 = Integer.MIN_VALUE;
                        String str922 = C1435b.f17388F;
                        if (!bundle.containsKey(str922)) {
                        }
                        String str1022 = C1435b.f17389G;
                        float f1322 = bundle.containsKey(str1022) ? bundle.getFloat(str1022) : -3.4028235E38f;
                        str3 = C1435b.f17390H;
                        if (bundle.containsKey(str3)) {
                        }
                        int i2022 = i11;
                        if (bundle.getBoolean(C1435b.f17391I, false)) {
                        }
                        String str1122 = C1435b.f17392J;
                        int i2122 = bundle.containsKey(str1122) ? bundle.getInt(str1122) : Integer.MIN_VALUE;
                        String str1222 = C1435b.f17393K;
                        float f1422 = !bundle.containsKey(str1222) ? bundle.getFloat(str1222) : 0.0f;
                        String str1322 = C1435b.f17394L;
                        return new C1435b(charSequence, alignment2, alignment4, bitmap, f9, i9, i18, f11, i19, i10, f10, f12, f1322, z9, i2022, i2122, f1422, bundle.containsKey(str1322) ? bundle.getInt(str1322) : 0);
                    }
                    bitmap = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                }
                charSequence = null;
                str = C1435b.f17401y;
                if (bundle.containsKey(str)) {
                }
                f9 = -3.4028235E38f;
                i9 = Integer.MIN_VALUE;
                String str522 = C1435b.f17383A;
                if (bundle.containsKey(str522)) {
                }
                String str622 = C1435b.f17384B;
                if (bundle.containsKey(str622)) {
                }
                String str722 = C1435b.f17385C;
                if (bundle.containsKey(str722)) {
                }
                str2 = C1435b.f17387E;
                if (bundle.containsKey(str2)) {
                }
                f10 = -3.4028235E38f;
                i10 = Integer.MIN_VALUE;
                String str9222 = C1435b.f17388F;
                if (!bundle.containsKey(str9222)) {
                }
                String str10222 = C1435b.f17389G;
                float f13222 = bundle.containsKey(str10222) ? bundle.getFloat(str10222) : -3.4028235E38f;
                str3 = C1435b.f17390H;
                if (bundle.containsKey(str3)) {
                }
                int i20222 = i11;
                if (bundle.getBoolean(C1435b.f17391I, false)) {
                }
                String str11222 = C1435b.f17392J;
                int i21222 = bundle.containsKey(str11222) ? bundle.getInt(str11222) : Integer.MIN_VALUE;
                String str12222 = C1435b.f17393K;
                float f14222 = !bundle.containsKey(str12222) ? bundle.getFloat(str12222) : 0.0f;
                String str13222 = C1435b.f17394L;
                return new C1435b(charSequence, alignment2, alignment4, bitmap, f9, i9, i18, f11, i19, i10, f10, f12, f13222, z9, i20222, i21222, f14222, bundle.containsKey(str13222) ? bundle.getInt(str13222) : 0);
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                C1435b c1435b = (C1435b) obj;
                c1435b.getClass();
                Bundle bundle4 = new Bundle();
                CharSequence charSequence3 = c1435b.f17403a;
                if (charSequence3 != null) {
                    bundle4.putCharSequence(C1435b.f17395s, charSequence3);
                    if (charSequence3 instanceof Spanned) {
                        Spanned spanned = (Spanned) charSequence3;
                        String str14 = x0.d.f17421a;
                        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                        for (x0.f fVar : (x0.f[]) spanned.getSpans(0, spanned.length(), x0.f.class)) {
                            fVar.getClass();
                            Bundle bundle5 = new Bundle();
                            bundle5.putString(x0.f.f17426c, fVar.f17428a);
                            bundle5.putInt(x0.f.f17427d, fVar.f17429b);
                            arrayList.add(x0.d.a(spanned, fVar, 1, bundle5));
                        }
                        for (x0.g gVar : (x0.g[]) spanned.getSpans(0, spanned.length(), x0.g.class)) {
                            gVar.getClass();
                            Bundle bundle6 = new Bundle();
                            bundle6.putInt(x0.g.f17430d, gVar.f17433a);
                            bundle6.putInt(x0.g.f17431e, gVar.f17434b);
                            bundle6.putInt(x0.g.f17432f, gVar.f17435c);
                            arrayList.add(x0.d.a(spanned, gVar, 2, bundle6));
                        }
                        for (x0.e eVar : (x0.e[]) spanned.getSpans(0, spanned.length(), x0.e.class)) {
                            arrayList.add(x0.d.a(spanned, eVar, 3, null));
                        }
                        for (x0.h hVar : (x0.h[]) spanned.getSpans(0, spanned.length(), x0.h.class)) {
                            hVar.getClass();
                            Bundle bundle7 = new Bundle();
                            bundle7.putString(x0.h.f17436b, hVar.f17437a);
                            arrayList.add(x0.d.a(spanned, hVar, 4, bundle7));
                        }
                        if (!arrayList.isEmpty()) {
                            bundle4.putParcelableArrayList(C1435b.f17396t, arrayList);
                        }
                    }
                }
                bundle4.putSerializable(C1435b.f17397u, c1435b.f17404b);
                bundle4.putSerializable(C1435b.f17398v, c1435b.f17405c);
                bundle4.putFloat(C1435b.f17401y, c1435b.f17407e);
                bundle4.putInt(C1435b.f17402z, c1435b.f17408f);
                bundle4.putInt(C1435b.f17383A, c1435b.f17409g);
                bundle4.putFloat(C1435b.f17384B, c1435b.f17410h);
                bundle4.putInt(C1435b.f17385C, c1435b.f17411i);
                bundle4.putInt(C1435b.f17386D, c1435b.f17414n);
                bundle4.putFloat(C1435b.f17387E, c1435b.f17415o);
                bundle4.putFloat(C1435b.f17388F, c1435b.f17412j);
                bundle4.putFloat(C1435b.f17389G, c1435b.f17413k);
                bundle4.putBoolean(C1435b.f17391I, c1435b.l);
                bundle4.putInt(C1435b.f17390H, c1435b.m);
                bundle4.putInt(C1435b.f17392J, c1435b.f17416p);
                bundle4.putFloat(C1435b.f17393K, c1435b.f17417q);
                bundle4.putInt(C1435b.f17394L, c1435b.f17418r);
                Bitmap bitmap3 = c1435b.f17406d;
                if (bitmap3 != null) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    AbstractC1506a.i(bitmap3.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                    bundle4.putByteArray(C1435b.f17400x, byteArrayOutputStream.toByteArray());
                }
                return bundle4;
        }
    }

    public l5.g b(Context context) {
        switch (this.f16593a) {
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                return new l5.g(context);
            default:
                return new C1542b(context);
        }
    }

    public C1035e c(Context context, l5.g gVar) {
        switch (this.f16593a) {
            case 13:
                return new C1035e(context, gVar);
            default:
                return new C1544d(context, gVar);
        }
    }

    @Override // a1.t
    public a1.q[] d() {
        return new a1.q[]{new v1.d()};
    }

    @Override // Z6.c
    public void h(Object obj) {
        switch (this.f16593a) {
            case 0:
                if (!(obj instanceof List)) {
                    h.e.n("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onScaleChanged'.", StringUtils.EMPTY);
                    int i9 = V.f16632c;
                    break;
                } else {
                    List list = (List) obj;
                    if (list.size() <= 1) {
                        int i10 = V.f16632c;
                        break;
                    } else {
                        Object obj2 = list.get(0);
                        kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.String");
                        p8.a.e(new C1311a((String) obj2, (String) obj3, (String) list.get(2)));
                        int i11 = V.f16632c;
                        break;
                    }
                }
            default:
                if (!(obj instanceof List)) {
                    h.e.n("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.doUpdateVisitedHistory'.", StringUtils.EMPTY);
                    int i12 = V.f16632c;
                    break;
                } else {
                    List list2 = (List) obj;
                    if (list2.size() <= 1) {
                        int i13 = V.f16632c;
                        break;
                    } else {
                        Object obj4 = list2.get(0);
                        kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.String");
                        Object obj5 = list2.get(1);
                        kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                        p8.a.e(new C1311a((String) obj4, (String) obj5, (String) list2.get(2)));
                        int i14 = V.f16632c;
                        break;
                    }
                }
        }
    }

    @Override // Z6.b
    public void t(Object obj, R2.C c3) {
        List K8;
        List K9;
        switch (this.f16593a) {
            case 2:
                kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type android.webkit.WebViewClient");
                WebViewClient webViewClient = (WebViewClient) obj2;
                Object obj3 = list.get(1);
                kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                boolean booleanValue = ((Boolean) obj3).booleanValue();
                try {
                } catch (Throwable th) {
                    if (th instanceof C1311a) {
                        C1311a c1311a = th;
                        K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                    } else {
                        K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                    }
                }
                if (!(webViewClient instanceof V)) {
                    throw new IllegalStateException("This WebViewClient doesn't support setting the returnValueForShouldOverrideUrlLoading.");
                }
                ((V) webViewClient).f16634b = booleanValue;
                K8 = AbstractC1198l.m(null);
                c3.h(K8);
                return;
            default:
                kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj4 = ((List) obj).get(0);
                kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.String");
                try {
                    K9 = AbstractC1198l.m(Boolean.valueOf(p8.a.n((String) obj4)));
                } catch (Throwable th2) {
                    if (th2 instanceof C1311a) {
                        C1311a c1311a2 = th2;
                        K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                    } else {
                        K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                    }
                }
                c3.h(K9);
                return;
        }
    }
}
