package S3;

import F2.C;
import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.facebook.appevents.internal.Constants;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1086i3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1110l3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1127n4;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1135o4;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1143p4;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1158r4;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.D1;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.F1;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.W2;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.Y2;
import com.google.android.libraries.vision.visionkit.pipeline.AndroidAssetUtil;
import com.google.android.libraries.vision.visionkit.pipeline.alt.PipelineException;
import l3.B;
import l3.C1533A;
import l3.C1551s;
import l3.C1552t;
import l3.I;
import l3.J;
import l3.Y;
import l3.Z;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3051a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3052b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f3053c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f3054d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f3055e;

    /* renamed from: f, reason: collision with root package name */
    public Object f3056f;

    public e(Context context, c cVar) {
        this.f3051a = 0;
        this.f3053c = true;
        this.f3054d = context;
        this.f3055e = cVar;
    }

    public b a() {
        boolean z2 = this.f3052b;
        C1086i3 c1086i3 = C1086i3.f7884S;
        if (z2) {
            return new b(0, c1086i3);
        }
        if (((d) this.f3056f) == null) {
            if (!AndroidAssetUtil.a((Context) this.f3054d)) {
                Log.d("PipelineManager", "Failed to initiate native asset manager.");
            }
            c cVar = (c) this.f3055e;
            C1551s p6 = C1552t.p();
            int i5 = 4;
            char c6 = cVar.f3050d ? (char) 4 : (char) 0;
            I o6 = J.o();
            D1 o7 = F1.o();
            o7.g();
            F1.p((F1) o7.f7964T, cVar.f3048b);
            o7.g();
            F1.q((F1) o7.f7964T, cVar.f3047a);
            o7.g();
            F1.r((F1) o7.f7964T);
            o7.g();
            F1.t((F1) o7.f7964T);
            String str = cVar.f3049c;
            if (!str.isEmpty()) {
                C1127n4 o8 = C1135o4.o();
                C1143p4 o9 = C1158r4.o();
                o9.g();
                ((C1158r4) o9.f7964T).zbe = str;
                o8.g();
                C1135o4.p((C1135o4) o8.f7964T, (C1158r4) o9.b());
                o7.g();
                F1.s((F1) o7.f7964T, (C1135o4) o8.b());
            }
            o6.g();
            J.p((J) o6.f7964T, (F1) o7.b());
            if (c6 == 0) {
                i5 = 1;
            } else if (c6 == 1) {
                i5 = 2;
            } else if (c6 == 2) {
                i5 = 3;
            } else if (c6 != 3) {
                i5 = c6 != 4 ? 0 : 5;
            }
            C1533A o10 = B.o();
            o10.g();
            B.p((B) o10.f7964T, i5);
            o6.g();
            J.r((J) o6.f7964T, (B) o10.b());
            W2 o11 = Y2.o();
            o11.g();
            Y2.p((Y2) o11.f7964T);
            o6.g();
            J.q((J) o6.f7964T, (Y2) o11.b());
            p6.g();
            C1552t.r((C1552t) p6.f7964T, (J) o6.b());
            Y o12 = Z.o();
            o12.g();
            Z.p((Z) o12.f7964T);
            p6.g();
            C1552t.q((C1552t) p6.f7964T, (Z) o12.b());
            this.f3056f = new d((C1552t) p6.b());
        }
        try {
            d dVar = (d) this.f3056f;
            C.h(dVar);
            com.google.android.libraries.vision.visionkit.pipeline.alt.a aVar = dVar.f8030b;
            long j = dVar.f8031c;
            if (j == 0) {
                throw new PipelineException(9, "Pipeline has been closed or was not initialized");
            }
            try {
                aVar.start(j);
                aVar.waitUntilIdle(dVar.f8031c);
                this.f3052b = true;
                return new b(0, c1086i3);
            } catch (PipelineException e6) {
                aVar.stop(dVar.f8031c);
                throw e6;
            }
        } catch (PipelineException e7) {
            return new b(1, new C1110l3(new RemoteException("Failed to initialize detector. ".concat((String) e7.getRootCauseMessage().b()))));
        }
    }

    public String toString() {
        switch (this.f3051a) {
            case 1:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=" + this.f3052b + ", prettyPrintIndent='" + ((String) this.f3054d) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.f3055e) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=" + this.f3053c + ", namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((r5.a) this.f3056f) + ')';
            default:
                return super.toString();
        }
    }

    public e() {
        this.f3051a = 1;
        r5.a aVar = r5.a.f11701S;
        this.f3052b = true;
        this.f3054d = "    ";
        this.f3055e = Constants.GP_IAP_TYPE;
        this.f3053c = true;
        this.f3056f = aVar;
    }
}
