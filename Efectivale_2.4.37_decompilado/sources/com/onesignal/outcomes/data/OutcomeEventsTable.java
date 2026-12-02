package com.onesignal.outcomes.data;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class OutcomeEventsTable {

    @NotNull
    public static final String COLUMN_NAME_IAM_IDS = "iam_ids";

    @NotNull
    public static final String COLUMN_NAME_IAM_INFLUENCE_TYPE = "iam_influence_type";

    @NotNull
    public static final String COLUMN_NAME_NAME = "name";

    @NotNull
    public static final String COLUMN_NAME_NOTIFICATION_IDS = "notification_ids";

    @NotNull
    public static final String COLUMN_NAME_NOTIFICATION_INFLUENCE_TYPE = "notification_influence_type";

    @NotNull
    public static final String COLUMN_NAME_PARAMS = "params";

    @NotNull
    public static final String COLUMN_NAME_SESSION = "session";

    @NotNull
    public static final String COLUMN_NAME_TIMESTAMP = "timestamp";

    @NotNull
    public static final String COLUMN_NAME_WEIGHT = "weight";

    @NotNull
    public static final String ID = "_id";

    @NotNull
    public static final OutcomeEventsTable INSTANCE = new OutcomeEventsTable();

    @NotNull
    public static final String TABLE_NAME = "outcome";

    private OutcomeEventsTable() {
    }
}
