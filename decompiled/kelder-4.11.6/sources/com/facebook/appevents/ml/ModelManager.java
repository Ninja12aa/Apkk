package com.facebook.appevents.ml;

import B.J;
import F4.f;
import G4.l;
import G4.m;
import H1.F;
import H1.RunnableC0146c;
import H1.w;
import N1.C0176q;
import N1.EnumC0174o;
import N1.K;
import S1.a;
import W2.u;
import X2.AbstractC0333u3;
import X4.b;
import X4.c;
import a5.o;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.integrity.IntegrityManager;
import com.facebook.appevents.internal.FileDownloadTask;
import com.facebook.appevents.suggestedevents.SuggestedEventsManager;
import com.facebook.appevents.suggestedevents.ViewOnClickListener;
import com.google.firebase.messaging.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ModelManager {
    private static final String ASSET_URI_KEY = "asset_uri";
    private static final String CACHE_KEY_MODELS = "models";
    private static final String CACHE_KEY_REQUEST_TIMESTAMP = "model_request_timestamp";
    private static final String MODEL_ASSERT_STORE = "com.facebook.internal.MODEL_STORE";
    public static final int MODEL_REQUEST_INTERVAL_MILLISECONDS = 259200000;
    private static final String MTML_USE_CASE = "MTML";
    private static final String RULES_URI_KEY = "rules_uri";
    private static final String THRESHOLD_KEY = "thresholds";
    private static final String USE_CASE_KEY = "use_case";
    private static final String VERSION_ID_KEY = "version_id";
    public static final ModelManager INSTANCE = new ModelManager();
    private static final Map<String, TaskHandler> taskHandlers = new ConcurrentHashMap();
    private static final List<String> MTML_SUGGESTED_EVENTS_PREDICTION = l.f(ViewOnClickListener.OTHER_EVENT, AppEventsConstants.EVENT_NAME_COMPLETED_REGISTRATION, AppEventsConstants.EVENT_NAME_ADDED_TO_CART, AppEventsConstants.EVENT_NAME_PURCHASED, AppEventsConstants.EVENT_NAME_INITIATED_CHECKOUT);
    private static final List<String> MTML_INTEGRITY_DETECT_PREDICTION = l.f(IntegrityManager.INTEGRITY_TYPE_NONE, IntegrityManager.INTEGRITY_TYPE_ADDRESS, IntegrityManager.INTEGRITY_TYPE_HEALTH);

    public enum Task {
        MTML_INTEGRITY_DETECT,
        MTML_APP_EVENT_PREDICTION;

        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Task.values().length];
                try {
                    iArr[Task.MTML_INTEGRITY_DETECT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Task.MTML_APP_EVENT_PREDICTION.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public final String toKey() {
            int i5 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i5 == 1) {
                return "integrity_detect";
            }
            if (i5 == 2) {
                return "app_event_pred";
            }
            throw new f();
        }

        public final String toUseCase() {
            int i5 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i5 == 1) {
                return "MTML_INTEGRITY_DETECT";
            }
            if (i5 == 2) {
                return "MTML_APP_EVENT_PRED";
            }
            throw new f();
        }
    }

    public static final class TaskHandler {
        public static final Companion Companion = new Companion(null);
        private String assetUri;
        private Model model;
        private Runnable onPostExecute;
        private File ruleFile;
        private String ruleUri;
        private float[] thresholds;
        private String useCase;
        private int versionId;

        public static final class Companion {
            public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
                this();
            }

            private final void deleteOldFiles(String str, int i5) {
                File[] listFiles;
                File mlDir = Utils.getMlDir();
                if (mlDir == null || (listFiles = mlDir.listFiles()) == null || listFiles.length == 0) {
                    return;
                }
                String str2 = str + '_' + i5;
                for (File file : listFiles) {
                    String name = file.getName();
                    kotlin.jvm.internal.l.e(name, "name");
                    if (o.o(name, str) && !o.o(name, str2)) {
                        file.delete();
                    }
                }
            }

            private final void download(String str, String str2, FileDownloadTask.Callback callback) {
                File file = new File(Utils.getMlDir(), str2);
                if (str == null || file.exists()) {
                    callback.onComplete(file);
                } else {
                    new FileDownloadTask(str, file, callback).execute(new String[0]);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void execute$lambda$1(List slaves, File file) {
                kotlin.jvm.internal.l.f(slaves, "$slaves");
                kotlin.jvm.internal.l.f(file, "file");
                Model build = Model.Companion.build(file);
                if (build != null) {
                    Iterator it = slaves.iterator();
                    while (it.hasNext()) {
                        TaskHandler taskHandler = (TaskHandler) it.next();
                        TaskHandler.Companion.download(taskHandler.getRuleUri(), taskHandler.getUseCase() + '_' + taskHandler.getVersionId() + "_rule", new A.f(5, taskHandler, build));
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void execute$lambda$1$lambda$0(TaskHandler slave, Model model, File file) {
                kotlin.jvm.internal.l.f(slave, "$slave");
                kotlin.jvm.internal.l.f(file, "file");
                slave.setModel(model);
                slave.setRuleFile(file);
                Runnable runnable = slave.onPostExecute;
                if (runnable != null) {
                    runnable.run();
                }
            }

            public final TaskHandler build(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return null;
                }
                try {
                    String useCase = jSONObject.getString(ModelManager.USE_CASE_KEY);
                    String assetUri = jSONObject.getString(ModelManager.ASSET_URI_KEY);
                    String optString = jSONObject.optString(ModelManager.RULES_URI_KEY, null);
                    int i5 = jSONObject.getInt(ModelManager.VERSION_ID_KEY);
                    float[] access$parseJsonArray = ModelManager.access$parseJsonArray(ModelManager.INSTANCE, jSONObject.getJSONArray(ModelManager.THRESHOLD_KEY));
                    kotlin.jvm.internal.l.e(useCase, "useCase");
                    kotlin.jvm.internal.l.e(assetUri, "assetUri");
                    return new TaskHandler(useCase, assetUri, optString, i5, access$parseJsonArray);
                } catch (Exception unused) {
                    return null;
                }
            }

            public final void execute(TaskHandler handler) {
                kotlin.jvm.internal.l.f(handler, "handler");
                execute(handler, l.e(handler));
            }

            private Companion() {
            }

            public final void execute(TaskHandler master, List<TaskHandler> slaves) {
                kotlin.jvm.internal.l.f(master, "master");
                kotlin.jvm.internal.l.f(slaves, "slaves");
                deleteOldFiles(master.getUseCase(), master.getVersionId());
                download(master.getAssetUri(), master.getUseCase() + '_' + master.getVersionId(), new J(9, slaves));
            }
        }

        public TaskHandler(String useCase, String assetUri, String str, int i5, float[] fArr) {
            kotlin.jvm.internal.l.f(useCase, "useCase");
            kotlin.jvm.internal.l.f(assetUri, "assetUri");
            this.useCase = useCase;
            this.assetUri = assetUri;
            this.ruleUri = str;
            this.versionId = i5;
            this.thresholds = fArr;
        }

        public final String getAssetUri() {
            return this.assetUri;
        }

        public final Model getModel() {
            return this.model;
        }

        public final File getRuleFile() {
            return this.ruleFile;
        }

        public final String getRuleUri() {
            return this.ruleUri;
        }

        public final float[] getThresholds() {
            return this.thresholds;
        }

        public final String getUseCase() {
            return this.useCase;
        }

        public final int getVersionId() {
            return this.versionId;
        }

        public final void setAssetUri(String str) {
            kotlin.jvm.internal.l.f(str, "<set-?>");
            this.assetUri = str;
        }

        public final void setModel(Model model) {
            this.model = model;
        }

        public final TaskHandler setOnPostExecute(Runnable runnable) {
            this.onPostExecute = runnable;
            return this;
        }

        public final void setRuleFile(File file) {
            this.ruleFile = file;
        }

        public final void setRuleUri(String str) {
            this.ruleUri = str;
        }

        public final void setThresholds(float[] fArr) {
            this.thresholds = fArr;
        }

        public final void setUseCase(String str) {
            kotlin.jvm.internal.l.f(str, "<set-?>");
            this.useCase = str;
        }

        public final void setVersionId(int i5) {
            this.versionId = i5;
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Task.values().length];
            try {
                iArr[Task.MTML_APP_EVENT_PREDICTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Task.MTML_INTEGRITY_DETECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ModelManager() {
    }

    public static final /* synthetic */ float[] access$parseJsonArray(ModelManager modelManager, JSONArray jSONArray) {
        if (a.b(ModelManager.class)) {
            return null;
        }
        try {
            return modelManager.parseJsonArray(jSONArray);
        } catch (Throwable th) {
            a.a(ModelManager.class, th);
            return null;
        }
    }

    private final void addModels(JSONObject jSONObject) {
        if (a.b(this)) {
            return;
        }
        try {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                try {
                    TaskHandler build = TaskHandler.Companion.build(jSONObject.getJSONObject(keys.next()));
                    if (build != null) {
                        taskHandlers.put(build.getUseCase(), build);
                    }
                } catch (JSONException unused) {
                    return;
                }
            }
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    public static final void enable() {
        if (a.b(ModelManager.class)) {
            return;
        }
        try {
            K.H(new RunnableC0146c(4));
        } catch (Throwable th) {
            a.a(ModelManager.class, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0058 A[Catch: all -> 0x002c, Exception -> 0x007b, TryCatch #2 {Exception -> 0x007b, all -> 0x002c, blocks: (B:4:0x000d, B:6:0x001f, B:9:0x0026, B:10:0x0033, B:12:0x0041, B:14:0x0047, B:16:0x006f, B:20:0x004f, B:24:0x0058, B:25:0x002e), top: B:3:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void enable$lambda$0() {
        /*
            java.lang.String r0 = "model_request_timestamp"
            java.lang.String r1 = "models"
            java.lang.Class<com.facebook.appevents.ml.ModelManager> r2 = com.facebook.appevents.ml.ModelManager.class
            boolean r3 = S1.a.b(r2)
            if (r3 == 0) goto Ld
            goto L7b
        Ld:
            android.content.Context r3 = H1.w.a()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L7b
            java.lang.String r4 = "com.facebook.internal.MODEL_STORE"
            r5 = 0
            android.content.SharedPreferences r3 = r3.getSharedPreferences(r4, r5)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L7b
            r4 = 0
            java.lang.String r4 = r3.getString(r1, r4)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L7b
            if (r4 == 0) goto L2e
            int r5 = r4.length()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L7b
            if (r5 != 0) goto L26
            goto L2e
        L26:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L7b
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L7b
            goto L33
        L2c:
            r0 = move-exception
            goto L78
        L2e:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L7b
            r5.<init>()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L7b
        L33:
            r6 = 0
            long r6 = r3.getLong(r0, r6)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L7b
            N1.o r4 = N1.EnumC0174o.ModelRequest     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L7b
            boolean r4 = N1.C0176q.b(r4)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L7b
            if (r4 == 0) goto L4f
            int r4 = r5.length()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L7b
            if (r4 == 0) goto L4f
            com.facebook.appevents.ml.ModelManager r4 = com.facebook.appevents.ml.ModelManager.INSTANCE     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L7b
            boolean r4 = r4.isValidTimestamp(r6)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L7b
            if (r4 != 0) goto L6f
        L4f:
            com.facebook.appevents.ml.ModelManager r4 = com.facebook.appevents.ml.ModelManager.INSTANCE     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L7b
            org.json.JSONObject r5 = r4.fetchModels()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L7b
            if (r5 != 0) goto L58
            goto L7b
        L58:
            android.content.SharedPreferences$Editor r3 = r3.edit()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L7b
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L7b
            android.content.SharedPreferences$Editor r1 = r3.putString(r1, r4)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L7b
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L7b
            android.content.SharedPreferences$Editor r0 = r1.putLong(r0, r3)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L7b
            r0.apply()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L7b
        L6f:
            com.facebook.appevents.ml.ModelManager r0 = com.facebook.appevents.ml.ModelManager.INSTANCE     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L7b
            r0.addModels(r5)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L7b
            r0.enableMTML()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L7b
            return
        L78:
            S1.a.a(r2, r0)
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.ml.ModelManager.enable$lambda$0():void");
    }

    private final void enableMTML() {
        if (a.b(this)) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            String str = null;
            int i5 = 0;
            for (Map.Entry<String, TaskHandler> entry : taskHandlers.entrySet()) {
                String key = entry.getKey();
                TaskHandler value = entry.getValue();
                if (kotlin.jvm.internal.l.a(key, Task.MTML_APP_EVENT_PREDICTION.toUseCase())) {
                    String assetUri = value.getAssetUri();
                    int max = Math.max(i5, value.getVersionId());
                    if (C0176q.b(EnumC0174o.SuggestedEvents) && isLocaleEnglish()) {
                        arrayList.add(value.setOnPostExecute(new RunnableC0146c(2)));
                    }
                    str = assetUri;
                    i5 = max;
                }
                if (kotlin.jvm.internal.l.a(key, Task.MTML_INTEGRITY_DETECT.toUseCase())) {
                    str = value.getAssetUri();
                    i5 = Math.max(i5, value.getVersionId());
                    if (C0176q.b(EnumC0174o.IntelligentIntegrity)) {
                        arrayList.add(value.setOnPostExecute(new RunnableC0146c(3)));
                    }
                }
            }
            if (str == null || i5 <= 0 || arrayList.isEmpty()) {
                return;
            }
            TaskHandler.Companion.execute(new TaskHandler(MTML_USE_CASE, str, null, i5, null), arrayList);
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enableMTML$lambda$1() {
        if (a.b(ModelManager.class)) {
            return;
        }
        try {
            SuggestedEventsManager.enable();
        } catch (Throwable th) {
            a.a(ModelManager.class, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enableMTML$lambda$2() {
        if (a.b(ModelManager.class)) {
            return;
        }
        try {
            IntegrityManager.enable();
        } catch (Throwable th) {
            a.a(ModelManager.class, th);
        }
    }

    private final JSONObject fetchModels() {
        if (!a.b(this)) {
            try {
                String[] strArr = {USE_CASE_KEY, VERSION_ID_KEY, ASSET_URI_KEY, RULES_URI_KEY, THRESHOLD_KEY};
                Bundle bundle = new Bundle();
                bundle.putString("fields", TextUtils.join(",", strArr));
                String str = F.j;
                F p6 = u.p(null, "app/model_asset", null);
                p6.f1840d = bundle;
                JSONObject jSONObject = p6.c().f1855b;
                if (jSONObject != null) {
                    return parseRawJsonObject(jSONObject);
                }
            } catch (Throwable th) {
                a.a(this, th);
                return null;
            }
        }
        return null;
    }

    public static final File getRuleFile(Task task) {
        if (a.b(ModelManager.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.l.f(task, "task");
            TaskHandler taskHandler = taskHandlers.get(task.toUseCase());
            if (taskHandler == null) {
                return null;
            }
            return taskHandler.getRuleFile();
        } catch (Throwable th) {
            a.a(ModelManager.class, th);
            return null;
        }
    }

    private final boolean isLocaleEnglish() {
        Locale locale;
        if (!a.b(this)) {
            try {
                try {
                    locale = w.a().getResources().getConfiguration().locale;
                } catch (Exception unused) {
                    locale = null;
                }
                if (locale == null) {
                    return true;
                }
                String language = locale.getLanguage();
                kotlin.jvm.internal.l.e(language, "locale.language");
                if (o.c(language, "en")) {
                    return true;
                }
            } catch (Throwable th) {
                a.a(this, th);
                return false;
            }
        }
        return false;
    }

    private final boolean isValidTimestamp(long j) {
        if (a.b(this) || j == 0) {
            return false;
        }
        try {
            return System.currentTimeMillis() - j < 259200000;
        } catch (Throwable th) {
            a.a(this, th);
            return false;
        }
    }

    private final float[] parseJsonArray(JSONArray jSONArray) {
        if (a.b(this) || jSONArray == null) {
            return null;
        }
        try {
            float[] fArr = new float[jSONArray.length()];
            int length = jSONArray.length();
            for (int i5 = 0; i5 < length; i5++) {
                try {
                    String string = jSONArray.getString(i5);
                    kotlin.jvm.internal.l.e(string, "jsonArray.getString(i)");
                    fArr[i5] = Float.parseFloat(string);
                } catch (JSONException unused) {
                }
            }
            return fArr;
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    private final JSONObject parseRawJsonObject(JSONObject jSONObject) {
        if (a.b(this)) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONArray jSONArray = jSONObject.getJSONArray(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
                int length = jSONArray.length();
                for (int i5 = 0; i5 < length; i5++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i5);
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put(VERSION_ID_KEY, jSONObject3.getString(VERSION_ID_KEY));
                    jSONObject4.put(USE_CASE_KEY, jSONObject3.getString(USE_CASE_KEY));
                    jSONObject4.put(THRESHOLD_KEY, jSONObject3.getJSONArray(THRESHOLD_KEY));
                    jSONObject4.put(ASSET_URI_KEY, jSONObject3.getString(ASSET_URI_KEY));
                    if (jSONObject3.has(RULES_URI_KEY)) {
                        jSONObject4.put(RULES_URI_KEY, jSONObject3.getString(RULES_URI_KEY));
                    }
                    jSONObject2.put(jSONObject3.getString(USE_CASE_KEY), jSONObject4);
                }
                return jSONObject2;
            } catch (JSONException unused) {
                return new JSONObject();
            }
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    public static final String[] predict(Task task, float[][] denses, String[] texts) {
        Model model;
        if (a.b(ModelManager.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.l.f(task, "task");
            kotlin.jvm.internal.l.f(denses, "denses");
            kotlin.jvm.internal.l.f(texts, "texts");
            TaskHandler taskHandler = taskHandlers.get(task.toUseCase());
            if (taskHandler != null && (model = taskHandler.getModel()) != null) {
                float[] thresholds = taskHandler.getThresholds();
                int length = texts.length;
                int length2 = denses[0].length;
                MTensor mTensor = new MTensor(new int[]{length, length2});
                for (int i5 = 0; i5 < length; i5++) {
                    System.arraycopy(denses[i5], 0, mTensor.getData(), i5 * length2, length2);
                }
                MTensor predictOnMTML = model.predictOnMTML(mTensor, texts, task.toKey());
                if (predictOnMTML != null && thresholds != null && predictOnMTML.getData().length != 0 && thresholds.length != 0) {
                    int i6 = WhenMappings.$EnumSwitchMapping$0[task.ordinal()];
                    if (i6 == 1) {
                        return INSTANCE.processSuggestedEventResult(predictOnMTML, thresholds);
                    }
                    if (i6 == 2) {
                        return INSTANCE.processIntegrityDetectionResult(predictOnMTML, thresholds);
                    }
                    throw new f();
                }
            }
            return null;
        } catch (Throwable th) {
            a.a(ModelManager.class, th);
            return null;
        }
    }

    private final String[] processIntegrityDetectionResult(MTensor mTensor, float[] fArr) {
        if (a.b(this)) {
            return null;
        }
        try {
            int shape = mTensor.getShape(0);
            int shape2 = mTensor.getShape(1);
            float[] data = mTensor.getData();
            if (shape2 != fArr.length) {
                return null;
            }
            c a3 = AbstractC0333u3.a(0, shape);
            ArrayList arrayList = new ArrayList(m.i(a3, 10));
            Iterator it = a3.iterator();
            while (it.hasNext()) {
                int a6 = ((b) it).a();
                String str = IntegrityManager.INTEGRITY_TYPE_NONE;
                int length = fArr.length;
                int i5 = 0;
                int i6 = 0;
                while (i5 < length) {
                    int i7 = i6 + 1;
                    if (data[(a6 * shape2) + i6] >= fArr[i5]) {
                        str = MTML_INTEGRITY_DETECT_PREDICTION.get(i6);
                    }
                    i5++;
                    i6 = i7;
                }
                arrayList.add(str);
            }
            return (String[]) arrayList.toArray(new String[0]);
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    private final String[] processSuggestedEventResult(MTensor mTensor, float[] fArr) {
        if (a.b(this)) {
            return null;
        }
        try {
            int shape = mTensor.getShape(0);
            int shape2 = mTensor.getShape(1);
            float[] data = mTensor.getData();
            if (shape2 != fArr.length) {
                return null;
            }
            c a3 = AbstractC0333u3.a(0, shape);
            ArrayList arrayList = new ArrayList(m.i(a3, 10));
            Iterator it = a3.iterator();
            while (it.hasNext()) {
                int a6 = ((b) it).a();
                String str = ViewOnClickListener.OTHER_EVENT;
                int length = fArr.length;
                int i5 = 0;
                int i6 = 0;
                while (i5 < length) {
                    int i7 = i6 + 1;
                    if (data[(a6 * shape2) + i6] >= fArr[i5]) {
                        str = MTML_SUGGESTED_EVENTS_PREDICTION.get(i6);
                    }
                    i5++;
                    i6 = i7;
                }
                arrayList.add(str);
            }
            return (String[]) arrayList.toArray(new String[0]);
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }
}
