package io.constructor.data.model.dataadapter;

import com.squareup.moshi.FromJson;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonReader;
import io.constructor.data.model.common.ResultData;
import io.constructor.data.model.common.ResultFacet;
import io.constructor.data.model.common.ResultGroup;
import java.util.HashMap;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResultDataAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0005¢\u0006\u0002\u0010\u0002J8\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\t0\bH\u0007¨\u0006\u000e"}, d2 = {"Lio/constructor/data/model/dataadapter/ResultDataAdapter;", "", "()V", "fromJson", "Lio/constructor/data/model/common/ResultData;", "jsonReader", "Lcom/squareup/moshi/JsonReader;", "facetDelegate", "Lcom/squareup/moshi/JsonAdapter;", "", "Lio/constructor/data/model/common/ResultFacet;", "resultGroupDelegate", "Lio/constructor/data/model/common/ResultGroup;", "Companion", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ResultDataAdapter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final JsonReader.Options NAMES = JsonReader.Options.of("id", "description", "image_url", "url", "facets", "groups");

    /* JADX INFO: compiled from: ResultDataAdapter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lio/constructor/data/model/dataadapter/ResultDataAdapter$Companion;", "", "()V", "NAMES", "Lcom/squareup/moshi/JsonReader$Options;", "kotlin.jvm.PlatformType", "getNAMES", "()Lcom/squareup/moshi/JsonReader$Options;", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final JsonReader.Options getNAMES() {
            return ResultDataAdapter.NAMES;
        }
    }

    @FromJson
    @NotNull
    public final ResultData fromJson(@NotNull JsonReader jsonReader, @NotNull JsonAdapter<List<ResultFacet>> facetDelegate, @NotNull JsonAdapter<List<ResultGroup>> resultGroupDelegate) {
        Intrinsics.checkNotNullParameter(jsonReader, "jsonReader");
        Intrinsics.checkNotNullParameter(facetDelegate, "facetDelegate");
        Intrinsics.checkNotNullParameter(resultGroupDelegate, "resultGroupDelegate");
        jsonReader.beginObject();
        HashMap map = new HashMap();
        String strNextString = "";
        String strNextString2 = null;
        String strNextString3 = null;
        String strNextString4 = null;
        List<ResultGroup> listFromJsonValue = null;
        List<ResultFacet> listFromJsonValue2 = null;
        while (jsonReader.hasNext()) {
            int iSelectName = jsonReader.selectName(NAMES);
            if (iSelectName == 0) {
                strNextString = jsonReader.nextString();
                Intrinsics.checkNotNullExpressionValue(strNextString, "jsonReader.nextString()");
            } else if (iSelectName == 1) {
                strNextString2 = jsonReader.nextString();
            } else if (iSelectName == 2) {
                strNextString4 = jsonReader.nextString();
            } else if (iSelectName == 3) {
                strNextString3 = jsonReader.nextString();
            } else if (iSelectName == 4) {
                listFromJsonValue2 = facetDelegate.fromJsonValue(jsonReader.readJsonValue());
            } else if (iSelectName != 5) {
                String strNextName = jsonReader.nextName();
                Intrinsics.checkNotNullExpressionValue(strNextName, "jsonReader.nextName()");
                map.put(strNextName, jsonReader.readJsonValue());
            } else {
                listFromJsonValue = resultGroupDelegate.fromJsonValue(jsonReader.readJsonValue());
            }
        }
        jsonReader.endObject();
        return new ResultData(strNextString2, strNextString, strNextString3, strNextString4, listFromJsonValue, listFromJsonValue2, map);
    }
}
